package in.sketchub.app.utils;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.ads.mediation.facebook.FacebookAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import in.sketchub.app.FileUtil;
import in.sketchub.app.MyApplication;
import in.sketchub.app.exception.CorruptProjectException;
import in.sketchub.app.ui.models.SketchwareProject;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class ProjectManager {
    public static String[] RESOURCES = {"icons", "images", "sounds", "fonts"};

    public interface ResultListener {
        void onError(String str);

        void onSuccess();
    }

    public static List<SketchwareProject> getProjects() {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new RuntimeException("getProjects() should not be called on Android R and above, consider using getProjectsR() instead");
        }
        FileLog.d("Starting project refresh");
        ArrayList arrayList = new ArrayList();
        File file = new File(FileUtil.getExternalStorageDir() + "/.sketchware/mysc/list");
        if (!file.exists()) {
            FileLog.w("Sketchware project list is empty, returning an empty list");
            return arrayList;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            FileLog.w("mysc list is empty, returning an empty list");
            return arrayList;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory() && file2.getName().matches("\\d+")) {
                SketchwareProject project = getProject(Integer.parseInt(file2.getName()));
                if (project != null) {
                    arrayList.add(project);
                } else {
                    FileLog.e("Skipping project at directory: " + file2.getPath() + " project config doesn't exist.");
                }
            } else {
                FileLog.e("File " + file2.getName() + " is not a directory or isn't a number, skipping");
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ProjectManager.lambda$getProjects$0((SketchwareProject) obj, (SketchwareProject) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getProjects$0(SketchwareProject sketchwareProject, SketchwareProject sketchwareProject2) {
        return Integer.compare(sketchwareProject2.getId(), sketchwareProject.getId());
    }

    private static ContentResolver getContentResolver() {
        return MyApplication.applicationContext.getContentResolver();
    }

    public static List<SketchwareProject> getProjectsR() {
        FileLog.d("Starting project refresh with scoped storage.");
        ContentResolver contentResolver = getContentResolver();
        ArrayList arrayList = new ArrayList();
        Uri listUri = getListUri();
        if (listUri == null || !UsefulDocumentFile.fromUri(MyApplication.applicationContext, listUri).exists()) {
            return arrayList;
        }
        Cursor cursorQuery = contentResolver.query(listUri, new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                String strValueOf = String.valueOf(getResourcesUri());
                do {
                    boolean zEquals = cursorQuery.getString(cursorQuery.getColumnIndex("mime_type")).equals("vnd.android.document/directory");
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    if (zEquals && string.matches("\\d+")) {
                        try {
                            SketchwareProject projectR = getProjectR(DocumentsContract.buildChildDocumentsUriUsingTree(listUri, cursorQuery.getString(cursorQuery.getColumnIndex("document_id"))));
                            if (projectR != null) {
                                Uri uri = Uri.parse(strValueOf.replace("/children", "").concat("%2Ficons%2F").concat(String.valueOf(projectR.getId())).concat("%2Ficon.png"));
                                projectR.setIconUri(DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getDocumentId(uri)));
                                arrayList.add(projectR);
                            }
                        } catch (FileNotFoundException unused) {
                            FileLog.e("Project could not be found: " + string);
                        }
                    } else {
                        FileLog.w("mysc list folder contains unnecessary files");
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        Collections.sort(arrayList, new Comparator() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ProjectManager.lambda$getProjectsR$1((SketchwareProject) obj, (SketchwareProject) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getProjectsR$1(SketchwareProject sketchwareProject, SketchwareProject sketchwareProject2) {
        return Integer.compare(sketchwareProject2.getId(), sketchwareProject.getId());
    }

    private static SketchwareProject getProjectR(Uri uri) throws FileNotFoundException {
        Cursor cursorQuery = getContentResolver().query(uri, new String[]{"_display_name", "document_id", "mime_type"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.moveToFirst()) {
            do {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                if (cursorQuery.getString(cursorQuery.getColumnIndex("mime_type")).equals("vnd.android.document/directory")) {
                    FileLog.w("Project list directory contains unnecessary files.");
                } else if (string.equals("project")) {
                    try {
                        return (SketchwareProject) new Gson().fromJson(decrypt(getContentResolver().openInputStream(DocumentsContract.buildChildDocumentsUriUsingTree(uri, cursorQuery.getString(cursorQuery.getColumnIndex("document_id"))))), SketchwareProject.class);
                    } catch (JsonSyntaxException unused) {
                        FileLog.e("Corrupted project file: " + string);
                    } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException unused2) {
                        FileLog.e("Unknown error has occured while decrypting the project: " + string);
                    } catch (NullPointerException e) {
                        FileLog.e(e);
                    }
                }
            } while (cursorQuery.moveToNext());
        }
        cursorQuery.close();
        return null;
    }

    public static boolean permissionGranted() {
        String string = getPreferences().getString("sketchwareUri", null);
        if (string == null) {
            return false;
        }
        UsefulDocumentFile usefulDocumentFileFromUri = UsefulDocumentFile.fromUri(MyApplication.applicationContext, Uri.parse(string));
        return usefulDocumentFileFromUri.canWrite() && usefulDocumentFileFromUri.canRead();
    }

    public static void importProject(final String str, final ResultListener resultListener) {
        Utilities.globalQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                ProjectManager.lambda$importProject$2(str, resultListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$importProject$2(String str, final ResultListener resultListener) {
        try {
            importProjectInternal(str);
            Objects.requireNonNull(resultListener);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    resultListener.onSuccess();
                }
            });
        } catch (CorruptProjectException e) {
            resultListener.onError("Project is corrupt: " + e.getMessage());
        } catch (IOException e2) {
            e = e2;
            resultListener.onError("An error has occurred: " + e.getMessage());
        } catch (NullPointerException e3) {
            e = e3;
            resultListener.onError("An error has occurred: " + e.getMessage());
        } catch (Exception e4) {
            e4.printStackTrace();
            resultListener.onError("Unknown error has occurred: " + e4.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0197  */
    /* JADX WARN: Code duplicated, block: B:88:0x03b5  */
    public static void importProjectInternal(String str) throws Exception {
        String str2;
        File file;
        byte b;
        Iterator it;
        String str3;
        Uri uri;
        if (!permissionGranted()) {
            throw new IOException("Permission denied");
        }
        List<SketchwareProject> projectsR = getProjectsR();
        int id = projectsR.isEmpty() ? 601 : projectsR.get(0).getId() + 1;
        Uri dataUri = getDataUri();
        String str4 = "ProjectManager";
        Log.d("ProjectManager", "Sketchware DATA Uri: " + dataUri);
        Uri uri2 = Uri.parse(String.valueOf(dataUri).replace("/children", "").concat("%2F").concat(String.valueOf(id)));
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri2, DocumentsContract.getDocumentId(uri2));
        Log.d("ProjectManager", "Sketchware data uri for project id " + id + " : " + dataUri);
        UsefulDocumentFile usefulDocumentFileFromUri = UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriBuildDocumentUriUsingTree);
        Log.d("ProjectManager", "Deleting data folder");
        try {
            if (usefulDocumentFileFromUri.exists()) {
                DocumentsContract.deleteDocument(getContentResolver(), uriBuildDocumentUriUsingTree);
            }
        } catch (Exception e) {
            Log.d("ProjectManager", "Failed to delete file", e);
        }
        Uri uri3 = UsefulDocumentFile.fromUri(MyApplication.applicationContext, dataUri).createDirectory(String.valueOf(id)).getUri();
        Log.d("ProjectManager", "New folder created, Uri: " + uri3);
        Log.d("ProjectManager", "Extracting project files");
        ZipUtil.unzip(str);
        String str5 = str.substring(0, str.lastIndexOf("/")) + "/temp/";
        Log.d("ProjectManager", "Starting to copy project files");
        HashMap map = (HashMap) new Gson().fromJson(FileUtil.readFile(str5 + "index.json"), new TypeToken<HashMap<String, String>>() { // from class: in.sketchub.app.utils.ProjectManager.1
        }.getType());
        if (map == null || map.isEmpty()) {
            throw new CorruptProjectException("Project contains invalid index.json");
        }
        Gson gson = new Gson();
        String str6 = Constants.ScionAnalytics.MessageType.DATA_MESSAGE;
        List list = (List) gson.fromJson((String) map.get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE), new TypeToken<ArrayList<HashMap<String, String>>>() { // from class: in.sketchub.app.utils.ProjectManager.2
        }.getType());
        if (list == null || list.isEmpty()) {
            throw new CorruptProjectException("Project files are empty");
        }
        Uri resourcesUri = getResourcesUri();
        deleteResourceFolders(id);
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                HashMap map2 = (HashMap) it2.next();
                if (map2 != null) {
                    String strValueOf = String.valueOf(map2.get("type"));
                    int iHashCode = strValueOf.hashCode();
                    if (iHashCode != -309310695) {
                        if (iHashCode != 99469) {
                            if (iHashCode == 3076010 && strValueOf.equals(str6)) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                        } else if (strValueOf.equals("dir")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (strValueOf.equals("project")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    if (b != 0) {
                        it = it2;
                        if (b == 1) {
                            str2 = str4;
                            str3 = str6;
                            copyDirectory(new File(str5 + ((String) map2.get(FacebookAdapter.KEY_ID))), uri3, (String) map2.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                        } else {
                            str3 = str6;
                            if (b == 2) {
                                str2 = str4;
                                Uri listUri = getListUri();
                                if (listUri == null) {
                                    throw new CorruptProjectException("Please create at least one sketchware project first");
                                }
                                Uri uri4 = Uri.parse(String.valueOf(listUri).replace("/children", "").concat("%2F").concat(String.valueOf(id)));
                                Uri uriBuildDocumentUriUsingTree2 = DocumentsContract.buildDocumentUriUsingTree(uri4, DocumentsContract.getDocumentId(uri4));
                                if (UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriBuildDocumentUriUsingTree2).exists()) {
                                    try {
                                        DocumentsContract.deleteDocument(getContentResolver(), uriBuildDocumentUriUsingTree2);
                                    } catch (Exception unused) {
                                    }
                                }
                                Uri uriCreateDocument = DocumentsContract.createDocument(getContentResolver(), listUri, "vnd.android.document/directory", String.valueOf(id));
                                HashMap map3 = (HashMap) new Gson().fromJson(decrypt(str5 + ((String) map2.get(FacebookAdapter.KEY_ID))), new TypeToken<HashMap<String, Object>>() { // from class: in.sketchub.app.utils.ProjectManager.3
                                }.getType());
                                map3.put("sc_id", String.valueOf(id));
                                encryptProject(new Gson().toJson(map3), str5 + ((String) map2.get(FacebookAdapter.KEY_ID)));
                                copyFile(new File(str5 + ((String) map2.get(FacebookAdapter.KEY_ID))), uriCreateDocument, (String) map2.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                            } else {
                                String[] strArr = RESOURCES;
                                int length = strArr.length;
                                str2 = str4;
                                int i = 0;
                                while (i < length) {
                                    int i2 = length;
                                    try {
                                        String str7 = strArr[i];
                                        if (strValueOf.equals(str7)) {
                                            String strConcat = String.valueOf(resourcesUri).replace("/children", "").concat("%2F").concat(str7);
                                            Uri uri5 = Uri.parse(strConcat);
                                            Uri uriBuildDocumentUriUsingTree3 = DocumentsContract.buildDocumentUriUsingTree(uri5, DocumentsContract.getDocumentId(uri5));
                                            if (!UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriBuildDocumentUriUsingTree3).exists()) {
                                                uriBuildDocumentUriUsingTree3 = DocumentsContract.createDocument(getContentResolver(), resourcesUri, "vnd.android.document/directory", str7);
                                            }
                                            Uri uri6 = Uri.parse(strConcat.concat("%2F").concat(String.valueOf(id)));
                                            Uri uriBuildDocumentUriUsingTree4 = DocumentsContract.buildDocumentUriUsingTree(uri6, DocumentsContract.getDocumentId(uri6));
                                            if (!UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriBuildDocumentUriUsingTree4).exists()) {
                                                uriBuildDocumentUriUsingTree4 = DocumentsContract.createDocument(getContentResolver(), uriBuildDocumentUriUsingTree3, "vnd.android.document/directory", String.valueOf(id));
                                            }
                                            copyFile(new File(str5 + ((String) map2.get(FacebookAdapter.KEY_ID))), uriBuildDocumentUriUsingTree4, (String) map2.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                        }
                                        i++;
                                        length = i2;
                                        strArr = strArr;
                                        strValueOf = strValueOf;
                                        uriBuildDocumentUriUsingTree = uriBuildDocumentUriUsingTree;
                                    } catch (IOException e2) {
                                        e = e2;
                                    }
                                }
                                uri = uriBuildDocumentUriUsingTree;
                            }
                            e = e2;
                            Log.e(str2, "Error copying file " + e.getMessage());
                            file = new File(str5);
                            if (file.exists()) {
                                FileUtil.deleteRecursive(file);
                            }
                        }
                        uri = uriBuildDocumentUriUsingTree;
                    } else {
                        it = it2;
                        str2 = str4;
                        str3 = str6;
                        uri = uriBuildDocumentUriUsingTree;
                        copyFile(new File(str5 + ((String) map2.get(FacebookAdapter.KEY_ID))), uri, (String) map2.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                    }
                    uriBuildDocumentUriUsingTree = uri;
                    it2 = it;
                    str6 = str3;
                    str4 = str2;
                }
            }
        } catch (IOException e3) {
            e = e3;
            str2 = str4;
        }
        file = new File(str5);
        if (file.exists()) {
            FileUtil.deleteRecursive(file);
        }
    }

    public static void importProjectInternalR(String str) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    private static void deleteResourceFolders(int i) {
        Uri resourcesUri = getResourcesUri();
        for (String str : RESOURCES) {
            try {
                String strConcat = String.valueOf(resourcesUri).replace("/children", "").concat("%2F").concat(str);
                if (!UsefulDocumentFile.fromUri(MyApplication.applicationContext, DocumentsContract.buildDocumentUriUsingTree(Uri.parse(strConcat), DocumentsContract.getDocumentId(Uri.parse(strConcat)))).exists()) {
                    DocumentsContract.createDocument(getContentResolver(), resourcesUri, "vnd.android.document/directory", str);
                }
                Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(Uri.parse(strConcat.concat("%2F").concat(String.valueOf(i))), DocumentsContract.getDocumentId(Uri.parse(strConcat.concat("%2F").concat(String.valueOf(i)))));
                if (UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriBuildDocumentUriUsingTree).exists()) {
                    UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriBuildDocumentUriUsingTree).delete();
                }
            } catch (Exception unused) {
            }
        }
    }

    public static Uri[] listFiles(Uri uri) {
        ArrayList arrayList = new ArrayList();
        if (uri == null) {
            return null;
        }
        Cursor cursorQuery = getContentResolver().query(uri, new String[]{"_display_name", "document_id"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursorQuery.getString(cursorQuery.getColumnIndex("document_id"))));
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return (Uri[]) arrayList.toArray(new Uri[0]);
    }

    public static Uri findFile(Uri uri, String str) {
        if (uri == null) {
            return null;
        }
        Cursor cursorQuery = getContentResolver().query(uri, new String[]{"_display_name", "document_id"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("document_id"));
                    if (string.equals(str)) {
                        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, string2);
                        cursorQuery.close();
                        return uriBuildChildDocumentsUriUsingTree;
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return null;
    }

    public static Uri getListUri() {
        Cursor cursorQuery;
        String string = getPreferences().getString("myscListUri", null);
        if (string == null) {
            FileLog.w("Sketchware mysc list uri not found, finding one");
            ContentResolver contentResolver = getContentResolver();
            Uri myscUri = getMyscUri();
            String[] strArr = {"_display_name", "document_id"};
            if (myscUri != null && (cursorQuery = contentResolver.query(myscUri, strArr, null, null, null)) != null) {
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("document_id"));
                        if (string2.equals("list")) {
                            Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(myscUri, string3);
                            getPreferences().edit().putString("myscListUri", String.valueOf(uriBuildChildDocumentsUriUsingTree)).apply();
                            cursorQuery.close();
                            return uriBuildChildDocumentsUriUsingTree;
                        }
                    } while (cursorQuery.moveToNext());
                }
                cursorQuery.close();
            }
            return null;
        }
        return Uri.parse(string);
    }

    public static Uri getResourcesUri() {
        String string = getPreferences().getString("resourcesUri", null);
        if (string != null) {
            return Uri.parse(string);
        }
        ContentResolver contentResolver = getContentResolver();
        String string2 = getPreferences().getString("sketchwareUri", null);
        if (string2 == null) {
            return null;
        }
        Uri uri = Uri.parse(string2);
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        Cursor cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"_display_name", "document_id"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("document_id"));
                    if (string3.equals("resources")) {
                        Uri uriBuildChildDocumentsUriUsingTree2 = DocumentsContract.buildChildDocumentsUriUsingTree(uriBuildChildDocumentsUriUsingTree, string4);
                        getPreferences().edit().putString("resourcesUri", String.valueOf(uriBuildChildDocumentsUriUsingTree2)).commit();
                        cursorQuery.close();
                        return uriBuildChildDocumentsUriUsingTree2;
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return null;
    }

    @SuppressLint({"Range"})
    public static Uri getIcon(int i) {
        Uri uriFindFile = findFile(findFile(getResourcesUri(), "icons"), String.valueOf(i));
        if (uriFindFile == null) {
            FileLog.d("Uri is null, skipping icon for project id " + i);
            return null;
        }
        Cursor cursorQuery = getContentResolver().query(uriFindFile, new String[]{"_display_name", "document_id", "_size"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("document_id"));
                    if (string.equals("icon.png")) {
                        if (cursorQuery.getLong(cursorQuery.getColumnIndex("_size")) == 0) {
                            cursorQuery.close();
                            return null;
                        }
                        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uriFindFile, string2);
                        FileLog.d("Found icon uri for project id " + i + "\n + Uri: " + uriBuildDocumentUriUsingTree);
                        cursorQuery.close();
                        return uriBuildDocumentUriUsingTree;
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return null;
    }

    public static Uri getMyscUri() {
        String string = getPreferences().getString("myscUri", null);
        if (string != null) {
            return Uri.parse(string);
        }
        ContentResolver contentResolver = getContentResolver();
        String string2 = getPreferences().getString("sketchwareUri", null);
        if (string2 == null) {
            return null;
        }
        Uri uri = Uri.parse(string2);
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        Cursor cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"_display_name", "document_id"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("document_id"));
                    if (string3.equals("mysc")) {
                        Uri uriBuildChildDocumentsUriUsingTree2 = DocumentsContract.buildChildDocumentsUriUsingTree(uriBuildChildDocumentsUriUsingTree, string4);
                        getPreferences().edit().putString("myscUri", String.valueOf(uriBuildChildDocumentsUriUsingTree2)).apply();
                        cursorQuery.close();
                        return uriBuildChildDocumentsUriUsingTree2;
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return null;
    }

    public static Uri getDataUri() {
        String string = getPreferences().getString("sketchwareData", null);
        if (string != null) {
            return Uri.parse(string);
        }
        ContentResolver contentResolver = getContentResolver();
        String string2 = getPreferences().getString("sketchwareUri", null);
        if (string2 == null) {
            return null;
        }
        Uri uri = Uri.parse(string2);
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        Cursor cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"_display_name", "document_id"}, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("document_id"));
                    if (string3.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                        Uri uriBuildChildDocumentsUriUsingTree2 = DocumentsContract.buildChildDocumentsUriUsingTree(uriBuildChildDocumentsUriUsingTree, string4);
                        getPreferences().edit().putString("sketchwareData", String.valueOf(uriBuildChildDocumentsUriUsingTree2)).apply();
                        cursorQuery.close();
                        return uriBuildChildDocumentsUriUsingTree2;
                    }
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return UsefulDocumentFile.fromUri(MyApplication.applicationContext, Uri.parse(string2)).createDirectory(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).getUri();
    }

    private static SharedPreferences getPreferences() {
        return MyApplication.applicationContext.getSharedPreferences("mainconfig", 0);
    }

    private static SharedPreferences getCachePreferences() {
        return MyApplication.applicationContext.getSharedPreferences("cache", 0);
    }

    public static SketchwareProject getProjectR(int i) {
        try {
            String strDecrypt = decrypt(getContentResolver().openInputStream(findFile(findFile(getListUri(), String.valueOf(i)), "project")));
            if (strDecrypt == null) {
                return null;
            }
            return (SketchwareProject) new Gson().fromJson(strDecrypt, SketchwareProject.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static SketchwareProject getProject(int i) {
        File file = new File(Environment.getExternalStorageDirectory(), ".sketchware/mysc/list/" + i + "/project");
        if (!file.exists()) {
            return null;
        }
        try {
            return (SketchwareProject) new Gson().fromJson(decrypt(file.getAbsolutePath()), SketchwareProject.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void exportProject(final int i, final SketchwareUtil.EndCallback endCallback) {
        Utilities.globalQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ProjectManager.exportProjectInternal(i, endCallback);
            }
        });
    }

    @RequiresApi(29)
    public static Uri CheckIfUriExistOnPublicDirectory(Context context, String[] strArr, String str) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), strArr, str, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
            cursorQuery.getString(0);
            long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
            cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
            cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("relative_path"));
            cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("date_modified"));
            return ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), j);
        }
        cursorQuery.close();
        return null;
    }

    private static void saveToFiles(File file, String str) throws Exception {
        if (!file.exists()) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", file.getName());
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            contentValues.put("relative_path", str);
        }
        contentValues.put("mime_type", "*/*");
        if (i >= 29) {
            contentValues.put("is_pending", Boolean.TRUE);
        }
        Uri uriCheckIfUriExistOnPublicDirectory = i >= 29 ? CheckIfUriExistOnPublicDirectory(MyApplication.applicationContext, new String[]{"_id", "_display_name", "relative_path", "date_modified"}, "relative_path='" + Environment.DIRECTORY_DOCUMENTS + "/Sketchware Projects/Exports/' AND _display_name='" + file.getName() + "'") : null;
        if (uriCheckIfUriExistOnPublicDirectory != null) {
            getContentResolver().update(uriCheckIfUriExistOnPublicDirectory, contentValues, null, null);
        } else {
            uriCheckIfUriExistOnPublicDirectory = getContentResolver().insert(MediaStore.Files.getContentUri("external"), contentValues);
        }
        if (uriCheckIfUriExistOnPublicDirectory == null) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            OutputStream outputStreamOpenOutputStream = MyApplication.applicationContext.getContentResolver().openOutputStream(uriCheckIfUriExistOnPublicDirectory, "wt");
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 > 0) {
                    outputStreamOpenOutputStream.write(bArr, 0, i2);
                } else {
                    outputStreamOpenOutputStream.close();
                    fileInputStream.close();
                    contentValues.put("is_pending", Boolean.FALSE);
                    MyApplication.applicationContext.getContentResolver().update(uriCheckIfUriExistOnPublicDirectory, contentValues, null, null);
                    return;
                }
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public static void exportProjectInternal(int i, final SketchwareUtil.EndCallback endCallback) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = FileUtil.getPackageDataDir(MyApplication.applicationContext) + "/PROJECTS/temp/temp";
        new File(FileUtil.getExternalStorageDir() + "/.sketchware/data/" + i).listFiles();
        Uri[] uriArrListFiles = listFiles(findFile(getDataUri(), "" + i));
        if (uriArrListFiles != null) {
            int length = uriArrListFiles.length;
            int i2 = 0;
            while (i2 < length) {
                UsefulDocumentFile usefulDocumentFileFromUri = UsefulDocumentFile.fromUri(MyApplication.applicationContext, uriArrListFiles[i2]);
                if (!usefulDocumentFileFromUri.isDirectory()) {
                    HashMap map = new HashMap();
                    map.put("path", usefulDocumentFileFromUri.getUri().toString());
                    map.put(AppMeasurementSdk.ConditionalUserProperty.NAME, usefulDocumentFileFromUri.getName());
                    map.put("type", Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                    arrayList.add(map);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("path", usefulDocumentFileFromUri.getUri().toString());
                    map2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, usefulDocumentFileFromUri.getName());
                    map2.put("type", "dir");
                    arrayList.add(map2);
                }
                i2++;
                uriArrListFiles = uriArrListFiles;
            }
        }
        String strReplace = getResourcesUri().toString().replace("/children", "");
        String[] strArr = RESOURCES;
        int length2 = strArr.length;
        int i3 = 0;
        while (i3 < length2) {
            int i4 = length2;
            String str2 = strArr[i3];
            arrayList.addAll(getDataFiles(UsefulDocumentFile.fromUri(MyApplication.applicationContext, Uri.parse(strReplace + "%2F" + str2 + "%2F" + i)), str2));
            i3++;
            length2 = i4;
            strArr = strArr;
        }
        arrayList.addAll(getDataFiles(UsefulDocumentFile.fromUri(MyApplication.applicationContext, Uri.parse(getListUri().toString().replace("/children", "") + "%2F" + i + "%2Fproject")), "project"));
        StringBuilder sb = new StringBuilder();
        sb.append(FileUtil.getPackageDataDir(MyApplication.applicationContext));
        sb.append("/PROJECTS/temp/temp/");
        String string = sb.toString();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            HashMap map3 = (HashMap) arrayList.get(i5);
            HashMap map4 = new HashMap();
            map4.put(AppMeasurementSdk.ConditionalUserProperty.NAME, (String) map3.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
            map4.put(FacebookAdapter.KEY_ID, String.valueOf(i5));
            map4.put("type", (String) map3.get("type"));
            arrayList2.add(map4);
            if (((String) map3.get("type")).equals("dir")) {
                try {
                    copyDirectory(Uri.parse((String) map3.get("path")), new File(string + i5));
                } catch (Exception e) {
                    FileLog.e(e);
                }
            } else {
                try {
                    File file = new File(string, String.valueOf(i5));
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                    copyFile(getContentResolver().openInputStream(Uri.parse((String) map3.get("path"))), new FileOutputStream(file));
                } catch (Exception e2) {
                    FileLog.e(e2);
                }
            }
            FileLog.d("Copying file " + FileUtil.getPackageDataDir(MyApplication.applicationContext) + "/PROJECTS/temp/temp/" + i5);
        }
        HashMap map5 = new HashMap();
        map5.put("version", "368");
        map5.put(FacebookAdapter.KEY_ID, String.valueOf(UserConfig.getInstance().getId()));
        map5.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new Gson().toJson(arrayList2));
        FileUtil.writeFile(str + "/index.json", new Gson().toJson(map5));
        final String str3 = FileUtil.getPackageDataDir(MyApplication.applicationContext) + "/PROJECTS/" + getProjectR(i).getAppName() + ".zip";
        final File file2 = new File(str3);
        ZipUtil.zipFileAtPath(str, str3);
        try {
            saveToFiles(file2, "Documents/Sketchware Projects/Exports");
        } catch (Exception e3) {
            FileLog.w(e3.getMessage() + "\n");
        }
        FileUtil.deleteFile(str);
        if (Build.VERSION.SDK_INT >= 29) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ProjectManager.lambda$exportProjectInternal$4(endCallback, file2);
                }
            });
        } else {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: in.sketchub.app.utils.ProjectManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    endCallback.onPostExecute(str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$exportProjectInternal$4(SketchwareUtil.EndCallback endCallback, File file) {
        endCallback.onPostExecute(fixPath(Environment.getExternalStorageDirectory().getAbsolutePath()) + "Documents/Sketchware Projects/Exports/" + file.getName());
    }

    private static String fixPath(String str) {
        if (str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    private static List<HashMap<String, String>> getDataFiles(UsefulDocumentFile usefulDocumentFile, String str) {
        ArrayList arrayList = new ArrayList();
        if (!usefulDocumentFile.exists()) {
            return arrayList;
        }
        if (usefulDocumentFile.isDirectory()) {
            UsefulDocumentFile[] usefulDocumentFileArrListFiles = usefulDocumentFile.listFiles();
            if (usefulDocumentFileArrListFiles == null) {
                return arrayList;
            }
            for (UsefulDocumentFile usefulDocumentFile2 : usefulDocumentFileArrListFiles) {
                arrayList.addAll(getDataFiles(usefulDocumentFile2, str));
            }
        } else {
            HashMap map = new HashMap();
            map.put("path", usefulDocumentFile.getUri().toString());
            map.put(AppMeasurementSdk.ConditionalUserProperty.NAME, usefulDocumentFile.getName());
            map.put("type", str);
            arrayList.add(map);
            FileLog.d("Adding " + usefulDocumentFile.getName() + " to export dir");
        }
        return arrayList;
    }

    private static long copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8196];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    private static void copyFile(File file, OutputStream outputStream) throws IOException {
        copyFile(new FileInputStream(file), outputStream);
    }

    private static void copyFile(File file, Uri uri, String str) throws IOException {
        Log.d("ProjectManager", "Copying file: " + file.getName());
        copyFile(new FileInputStream(file), getContentResolver().openOutputStream(DocumentsContract.createDocument(getContentResolver(), uri, "*/*", str)));
    }

    private static void copyDirectory(File file, Uri uri, String str) throws IOException {
        Log.d("ProjectManager", "Copying directory " + file);
        Uri uriCreateDocument = DocumentsContract.createDocument(getContentResolver(), uri, "vnd.android.document/directory", str);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            Log.d("ProjectManager", "Directory is empty, skipping copy");
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                copyDirectory(file2, uriCreateDocument, file2.getName());
            } else {
                Log.d("ProjectManager", "Copying file from directory: " + file2.getName());
                copyFile(file2, uriCreateDocument, file2.getName());
            }
        }
    }

    private static void copyDirectory(Uri uri, File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
        }
        UsefulDocumentFile[] usefulDocumentFileArrListFiles = UsefulDocumentFile.fromUri(MyApplication.applicationContext, uri).listFiles();
        if (usefulDocumentFileArrListFiles == null) {
            return;
        }
        for (UsefulDocumentFile usefulDocumentFile : usefulDocumentFileArrListFiles) {
            if (usefulDocumentFile.isDirectory()) {
                copyDirectory(usefulDocumentFile.getUri(), new File(file + "/" + usefulDocumentFile.getName()));
            } else {
                file.createNewFile();
                copyFile(getContentResolver().openInputStream(usefulDocumentFile.getUri()), new FileOutputStream(file + "/" + usefulDocumentFile.getName()));
            }
        }
    }

    private static String decrypt(String str) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = "sketchwaresecure".getBytes();
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            return new String(cipher.doFinal(bArr));
        } catch (Exception e) {
            FileLog.e(e);
            return null;
        }
    }

    public static byte[] readBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private static String decrypt(InputStream inputStream) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = "sketchwaresecure".getBytes();
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            return new String(cipher.doFinal(readBytes(inputStream)), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void encryptProject(String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = "sketchwaresecure".getBytes();
            cipher.init(1, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            byte[] bArrDoFinal = cipher.doFinal(str.trim().getBytes());
            RandomAccessFile randomAccessFile = new RandomAccessFile(str2, "rw");
            randomAccessFile.setLength(0L);
            randomAccessFile.write(bArrDoFinal);
        } catch (Exception e) {
            FileLog.e("Error encrypting project: " + e.toString());
        }
    }
}
