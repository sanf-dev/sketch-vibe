package in.sketchub.app.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.DocumentsContract;
import androidx.documentfile.provider.DocumentFile;
import com.google.ads.mediation.facebook.FacebookAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import in.sketchub.app.FileUtil;
import in.sketchub.app.MyApplication;
import in.sketchub.app.ui.actionbar.AlertDialog;
import in.sketchub.app.ui.actionbar.BaseFragment;
import in.sketchub.app.ui.components.AlertsCreator;
import in.sketchub.app.ui.models.SketchwareProject;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes2.dex */
public class SketchwareUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String MYSC_ERROR = "mysc_error";
    public static final String PROJECT_ERROR = "project_error";
    private static volatile SketchwareUtil instance;
    private int nextProjectId;
    private final SharedPreferences preferences;
    private UsefulDocumentFile skD;
    private final String[] resourceNames = {"images", "sounds", "fonts", "icons"};
    private final ArrayList<SketchwareProject> projects = new ArrayList<>();
    private final HashMap<String, Uri> iconUris = new HashMap<>();

    public interface EndCallback {

        /* JADX INFO: renamed from: in.sketchub.app.utils.SketchwareUtil$EndCallback$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onPostExecute(EndCallback endCallback) {
            }

            public static void $default$onPostExecute(EndCallback endCallback, String str) {
            }
        }

        void onPostExecute();

        void onPostExecute(String str);
    }

    private void installProjectCompat(String str) {
    }

    private SketchwareUtil(Context context) {
        this.preferences = context.getApplicationContext().getSharedPreferences("mainconfig", 0);
    }

    public static SketchwareUtil getInstance(Context context) {
        if (instance == null) {
            instance = new SketchwareUtil(context);
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void copyFile(FileInputStream fileInputStream, FileOutputStream fileOutputStream) {
        try {
            try {
                try {
                    byte[] bArr = new byte[8];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i > 0) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    fileInputStream.close();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    public Uri getIcon(int i) {
        return this.iconUris.get(String.valueOf(i));
    }

    public boolean permissionGranted() {
        String string = this.preferences.getString("sketchwareUri", null);
        if (string == null) {
            return false;
        }
        Uri uri = Uri.parse(string);
        for (UriPermission uriPermission : MyApplication.applicationContext.getContentResolver().getPersistedUriPermissions()) {
            if (uriPermission.isReadPermission() && uriPermission.isWritePermission() && uri.equals(uriPermission.getUri())) {
                return true;
            }
        }
        UsefulDocumentFile usefulDocumentFileFromUri = UsefulDocumentFile.fromUri(MyApplication.applicationContext, uri);
        if (!usefulDocumentFileFromUri.canWrite() || !usefulDocumentFileFromUri.canRead()) {
            return false;
        }
        this.skD = usefulDocumentFileFromUri;
        return true;
    }

    public void onActivityResult(Context context, Intent intent) {
        intent.getData();
    }

    public void requestPermission(Context context, int i) {
        if (permissionGranted()) {
            return;
        }
        new Intent("android.intent.action.OPEN_DOCUMENT_TREE").setFlags(67);
    }

    public void requestPermission(BaseFragment baseFragment, int i) {
        if (permissionGranted()) {
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.setFlags(67);
        try {
            baseFragment.startActivityForResult(Intent.createChooser(intent, "Select .sketchware folder"), i);
        } catch (ActivityNotFoundException e) {
            AlertsCreator.showSimpleAlert(baseFragment, "Unable to open document chooser", "Your device's manufacturer does not support Storage Access Framework. \n\n" + e.getLocalizedMessage());
        }
    }

    public void savePermission(Uri uri) {
        this.preferences.edit().putString("sketchwareUri", uri.toString()).commit();
        MyApplication.applicationContext.getContentResolver().takePersistableUriPermission(uri, 3);
    }

    public void refresh(Context context, EndCallback endCallback) {
        new FindProjectsAsync(null, context, endCallback).execute(new Integer[0]);
    }

    public void installProject(Context context, String str, EndCallback endCallback) {
        new InstallProjectTask(context, str, endCallback).execute(new String[0]);
    }

    public int getProjectId() {
        return this.nextProjectId;
    }

    public void encryptProject(String str, String str2) {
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

    public String decryptProject(String str) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = "sketchwaresecure".getBytes();
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            return new String(cipher.doFinal(bArr));
        } catch (Exception e) {
            FileLog.e(e.toString());
            return "null";
        }
    }

    public void copyFile(Context context, Uri uri, String str, String str2) {
        FileInputStream fileInputStream;
        DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(context, uri);
        File file = new File(str + "/" + str2);
        if (documentFileFromTreeUri.isDirectory()) {
            if (!file.exists()) {
                file.mkdirs();
            }
            for (DocumentFile documentFile : documentFileFromTreeUri.listFiles()) {
                copyFile(context, documentFile.getUri(), str + "/" + str2, documentFile.getName());
            }
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            fileInputStream = (FileInputStream) context.getContentResolver().openInputStream(uri);
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                e = e;
                FileLog.e(e.toString());
            }
        } catch (FileNotFoundException e2) {
            e = e2;
            fileInputStream = null;
        }
        if (fileInputStream == null || fileOutputStream == null) {
            return;
        }
        copyFile(fileInputStream, fileOutputStream);
    }

    public SketchwareProject findProjectById(int i) {
        for (SketchwareProject sketchwareProject : this.projects) {
            if (sketchwareProject.getId() == i) {
                return sketchwareProject;
            }
        }
        return null;
    }

    private UsefulDocumentFile[] getProjectList() {
        UsefulDocumentFile usefulDocumentFileFindFile;
        UsefulDocumentFile usefulDocumentFileFindFile2;
        if ((this.skD == null && !permissionGranted()) || (usefulDocumentFileFindFile = this.skD.findFile("mysc")) == null || (usefulDocumentFileFindFile2 = usefulDocumentFileFindFile.findFile("list")) == null) {
            return null;
        }
        return usefulDocumentFileFindFile2.listFiles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<SketchwareProject> doRefresh(Context context, UsefulDocumentFile[] usefulDocumentFileArr) {
        return new ArrayList<>(ProjectManager.getProjectsR());
    }

    private String decrypt(String str) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = "sketchwaresecure".getBytes();
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            return new String(cipher.doFinal(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public void exportProjectCompat(Context context, int i, EndCallback endCallback) {
        new ExportAsyncTask(context, i, endCallback).execute(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFileName(Uri uri, Context context) {
        String string = null;
        if (uri.getScheme() != null && uri.getScheme().equals(FirebaseAnalytics.Param.CONTENT)) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        if (string != null) {
            return string;
        }
        String path = uri.getPath();
        int iLastIndexOf = path.lastIndexOf(47);
        return iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1) : path;
    }

    private class InstallProjectTask extends AsyncTask<String, String, String> {
        private final String _path;
        private AlertDialog b;
        private final EndCallback listener;
        private final WeakReference<Context> mContext;

        public InstallProjectTask(Context context, String str, EndCallback endCallback) {
            this.mContext = new WeakReference<>(context);
            this._path = str;
            this.listener = endCallback;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            AlertDialog alertDialog = new AlertDialog(this.mContext.get(), 1);
            this.b = alertDialog;
            alertDialog.show();
        }

        @Override // android.os.AsyncTask
        public String doInBackground(String... strArr) {
            String str = Constants.ScionAnalytics.MessageType.DATA_MESSAGE;
            Context context = this.mContext.get();
            if (!SketchwareUtil.this.permissionGranted()) {
                return "Error: permission denied";
            }
            publishProgress("Refreshing project list");
            ArrayList arrayListDoRefresh = SketchwareUtil.this.doRefresh(context, null);
            if (arrayListDoRefresh.isEmpty()) {
                SketchwareUtil.this.nextProjectId = 600;
            } else {
                SketchwareUtil.this.nextProjectId = ((SketchwareProject) arrayListDoRefresh.get(0)).getId() + 1;
            }
            publishProgress("Extracting files");
            ZipUtil.unzip(this._path);
            int projectId = SketchwareUtil.this.getProjectId();
            String str2 = this._path;
            String strSubstring = str2.substring(0, str2.lastIndexOf("."));
            String strConcat = strSubstring.concat("/temp/");
            publishProgress("Copying data files");
            FileLog.d("Project path: " + strConcat);
            try {
                ArrayList arrayList = (ArrayList) new Gson().fromJson(((HashMap) new Gson().fromJson(FileUtil.readFile(strConcat + "index.json"), new TypeToken<HashMap<String, String>>() { // from class: in.sketchub.app.utils.SketchwareUtil.InstallProjectTask.1
                }.getType())).get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).toString(), new TypeToken<ArrayList<HashMap<String, String>>>() { // from class: in.sketchub.app.utils.SketchwareUtil.InstallProjectTask.2
                }.getType());
                UsefulDocumentFile usefulDocumentFileFindFile = SketchwareUtil.this.skD.findFile(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).findFile(String.valueOf(projectId));
                if (usefulDocumentFileFindFile != null && usefulDocumentFileFindFile.listFiles() == null) {
                    usefulDocumentFileFindFile.delete();
                }
                try {
                    Uri uriCreateDocument = DocumentsContract.createDocument(MyApplication.applicationContext.getContentResolver(), ProjectManager.getDataUri(), "vnd.android.document/directory", String.valueOf(projectId));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        HashMap map = (HashMap) it.next();
                        if (map != null) {
                            if (!Objects.equals(map.get("type"), str)) {
                                UsefulDocumentFile usefulDocumentFileFindFile2 = SketchwareUtil.this.skD.findFile("resources");
                                if (usefulDocumentFileFindFile2 == null) {
                                    usefulDocumentFileFindFile2 = SketchwareUtil.this.skD.createDirectory("resources");
                                }
                                usefulDocumentFileFindFile2.getUri();
                                StringBuilder sb = new StringBuilder();
                                String str3 = str;
                                Iterator it2 = it;
                                sb.append(String.valueOf(ProjectManager.getResourcesUri()).replace("/children", ""));
                                sb.append("%2F");
                                String str4 = strSubstring;
                                sb.append((String) map.get("type"));
                                sb.append("/children");
                                Uri uri = Uri.parse(sb.toString());
                                if (!UsefulDocumentFile.fromUri(this.mContext.get(), uri).exists()) {
                                    uri = usefulDocumentFileFindFile2.createDirectory((String) map.get("type")).getUri();
                                }
                                Uri uri2 = Uri.parse(String.valueOf(uri).replace("/children", "") + "%2F" + projectId + "/children");
                                if (UsefulDocumentFile.fromUri(this.mContext.get(), uri2).exists()) {
                                    FileLog.d("Conflicting resource directory " + ((String) map.get("type")) + " deleting directory");
                                } else {
                                    uri2 = UsefulDocumentFile.fromUri(this.mContext.get(), uri).createDirectory(String.valueOf(projectId)).getUri();
                                    FileLog.d("Creating resource directory " + ((String) map.get("type")) + "/" + projectId);
                                }
                                if (Objects.equals(map.get("type"), "icons")) {
                                    publishProgress("Copying icons");
                                    try {
                                        copyFile(context, strConcat + ((String) map.get(FacebookAdapter.KEY_ID)), uri2, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                    } catch (FileNotFoundException e) {
                                        FileLog.e("Unable to copy file: " + e.getMessage());
                                    }
                                } else if (Objects.equals(map.get("type"), "fonts")) {
                                    publishProgress("Copying fonts");
                                    String str5 = strConcat + ((String) map.get(FacebookAdapter.KEY_ID));
                                    try {
                                        FileLog.d("Copying image file " + ((String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME)));
                                        copyFile(context, str5, uri2, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                    } catch (FileNotFoundException e2) {
                                        FileLog.e("Unable to copy file: " + e2.getMessage());
                                    }
                                } else if (Objects.equals(map.get("type"), "sounds")) {
                                    publishProgress("Copying sounds");
                                    try {
                                        copyFile(context, strConcat + ((String) map.get(FacebookAdapter.KEY_ID)), uri2, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                    } catch (FileNotFoundException e3) {
                                        FileLog.e("Unable to copy file: " + e3.getMessage());
                                    }
                                } else if (Objects.equals(map.get("type"), "images")) {
                                    publishProgress("Copying images");
                                    String str6 = strConcat + ((String) map.get(FacebookAdapter.KEY_ID));
                                    try {
                                        FileLog.d("Copying image file " + ((String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME)));
                                        copyFile(context, str6, uri2, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                    } catch (FileNotFoundException e4) {
                                        FileLog.e("Unable to copy file: " + e4.getMessage());
                                    }
                                } else {
                                    try {
                                        if (Objects.equals(map.get("type"), "project")) {
                                            publishProgress("Copying project file");
                                            Uri myscUri = ProjectManager.getMyscUri();
                                            if (myscUri == null) {
                                                myscUri = SketchwareUtil.this.skD.createDirectory("mysc").getUri();
                                            }
                                            Uri listUri = ProjectManager.getListUri();
                                            if (listUri == null) {
                                                listUri = DocumentsContract.createDocument(MyApplication.applicationContext.getContentResolver(), myscUri, "vnd.android.document/directory", "list");
                                            }
                                            Uri uriFindFile = ProjectManager.findFile(listUri, String.valueOf(projectId));
                                            if (uriFindFile != null) {
                                                DocumentsContract.deleteDocument(MyApplication.applicationContext.getContentResolver(), uriFindFile);
                                            }
                                            Uri uriCreateDocument2 = DocumentsContract.createDocument(MyApplication.applicationContext.getContentResolver(), listUri, "vnd.android.document/directory", String.valueOf(projectId));
                                            String str7 = strConcat + ((String) map.get(FacebookAdapter.KEY_ID));
                                            SketchwareUtil.this.encryptProject(new Gson().toJson((SketchwareProject) new Gson().fromJson(SketchwareUtil.this.decryptProject(str7), SketchwareProject.class)), str7);
                                            copyFile(context, str7, uriCreateDocument2, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                        }
                                        if (((String) map.get("type")).equals("dir")) {
                                            try {
                                                copyFile(context, strConcat + ((String) map.get(FacebookAdapter.KEY_ID)), uriCreateDocument, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                            } catch (FileNotFoundException e5) {
                                                FileLog.e("Unable to copy file: " + e5.getMessage());
                                            }
                                        }
                                    } catch (Exception e6) {
                                        FileLog.e("Error copying " + ((String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME)) + " " + e6);
                                        return "Error: error copying " + ((String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                    }
                                }
                                str = str3;
                                it = it2;
                                strSubstring = str4;
                            } else {
                                publishProgress("Copying resource files");
                                String str8 = strConcat + ((String) map.get(FacebookAdapter.KEY_ID));
                                try {
                                    copyFile(context, str8, uriCreateDocument, (String) map.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                                } catch (FileNotFoundException unused) {
                                    FileLog.e("error copying file path: " + str8);
                                }
                            }
                        }
                    }
                    publishProgress("Cleaning temp files");
                    FileLog.d("Deleting files: " + strConcat);
                    FileUtil.deleteFile(strSubstring);
                    return strConcat;
                } catch (FileNotFoundException e7) {
                    return "Error: File not found : " + e7.getMessage();
                }
            } catch (Exception e8) {
                FileLog.e("Error parsing project path: " + e8.toString());
                return "Error: package is corrupt";
            }
        }

        private String installProject21(HashMap<String, Object> map, ArrayList<HashMap<String, String>> arrayList, String str, int i) {
            for (HashMap<String, String> map2 : arrayList) {
                for (String str2 : ProjectManager.RESOURCES) {
                    if (str2.equals(map2.get("type"))) {
                        try {
                            FileUtils.copyFile(new File(str + map2.get(FacebookAdapter.KEY_ID)), new File(FileUtil.getExternalStorageDir() + "/.sketchware/resources/" + str2 + "/" + i + "/" + map2.get(AppMeasurementSdk.ConditionalUserProperty.NAME)));
                        } catch (IOException e) {
                            FileLog.e("Unable to copy resource: " + str2, e);
                        }
                    }
                }
                if (!Arrays.asList(ProjectManager.RESOURCES).contains(map2.get("type"))) {
                    String str3 = map2.get("type");
                    Objects.requireNonNull(str3);
                    if (str3.equals("project")) {
                        String str4 = str + map2.get(FacebookAdapter.KEY_ID);
                        HashMap map3 = (HashMap) new Gson().fromJson(SketchwareUtil.this.decryptProject(str4), new TypeToken<HashMap<String, String>>() { // from class: in.sketchub.app.utils.SketchwareUtil.InstallProjectTask.3
                        }.getType());
                        map3.put("sc_id", Integer.valueOf(SketchwareUtil.this.nextProjectId));
                        SketchwareUtil.this.encryptProject(new Gson().toJson(map3), str4);
                        try {
                            FileUtils.copyFile(new File(str4), new File(FileUtil.getExternalStorageDir() + "/.sketchware/mysc/list/" + i + "/project"));
                        } catch (IOException e2) {
                            FileLog.e("Unable to copy project file " + e2);
                        }
                    }
                }
            }
            return str;
        }

        public void copyFile(Context context, String str, Uri uri, String str2) throws FileNotFoundException {
            FileInputStream fileInputStream;
            if (uri == null) {
                return;
            }
            File file = new File(str);
            if (file.isDirectory()) {
                Uri uriCreateDocument = DocumentsContract.createDocument(MyApplication.applicationContext.getContentResolver(), uri, "vnd.android.document/directory", str2);
                for (String str3 : file.list()) {
                    String str4 = str + "/" + str3;
                    copyFile(context, str4, uriCreateDocument, new File(str4).getName());
                }
                return;
            }
            publishProgress("Copying file " + str2);
            Uri uri2 = UsefulDocumentFile.fromUri(this.mContext.get(), uri).createFile("*/*", str2).getUri();
            FileOutputStream fileOutputStream = null;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    fileOutputStream = (FileOutputStream) context.getContentResolver().openOutputStream(uri2);
                } catch (FileNotFoundException e) {
                    e = e;
                    FileLog.e(e.toString());
                }
            } catch (FileNotFoundException e2) {
                e = e2;
                fileInputStream = null;
            }
            if (fileInputStream == null || fileOutputStream == null) {
                return;
            }
            SketchwareUtil.copyFile(fileInputStream, fileOutputStream);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String... strArr) {
            this.b.setMessage(strArr[0]);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            this.b.dismiss();
            if (str.contains("Error:")) {
                AndroidUtilities.showToast(str);
                return;
            }
            EndCallback endCallback = this.listener;
            if (endCallback != null) {
                endCallback.onPostExecute();
            }
        }
    }

    private class FindProjectsAsync extends AsyncTask<Integer, Integer, Integer> {
        UsefulDocumentFile[] data;
        private final EndCallback listener;
        private final WeakReference<Context> mContext;
        private ArrayList<SketchwareProject> out = new ArrayList<>();

        public FindProjectsAsync(UsefulDocumentFile[] usefulDocumentFileArr, Context context, EndCallback endCallback) {
            this.data = usefulDocumentFileArr;
            this.mContext = new WeakReference<>(context);
            this.listener = endCallback;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(Integer... numArr) {
            Context context = this.mContext.get();
            if (context != null) {
                this.out = SketchwareUtil.this.doRefresh(context, this.data);
                return 100;
            }
            return -2;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            ArrayList<SketchwareProject> arrayList = this.out;
            if (arrayList == null || arrayList.isEmpty()) {
                SketchwareUtil.this.nextProjectId = 600;
            } else {
                SketchwareUtil.this.nextProjectId = this.out.get(0).getId() + 1;
            }
            SketchwareUtil.this.projects.clear();
            SketchwareUtil.this.projects.addAll(this.out);
            EndCallback endCallback = this.listener;
            if (endCallback == null) {
                if (num.intValue() != -1 && num.intValue() != -2) {
                    NotificationCenter.getInstance().postNotificationName(NotificationCenter.projectFilesDidLoad, this.out);
                    return;
                } else {
                    AndroidUtilities.showToast("Error: Permission denied or project list is empty");
                    return;
                }
            }
            endCallback.onPostExecute();
        }
    }

    private class ExportAsyncTask extends AsyncTask<String, String, String> {
        private AlertDialog ab;
        private final int id;
        private final EndCallback listener;
        private final WeakReference<Context> mContext;

        public ExportAsyncTask(Context context, int i, EndCallback endCallback) {
            this.mContext = new WeakReference<>(context);
            this.id = i;
            this.listener = endCallback;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            AlertDialog alertDialog = new AlertDialog(this.mContext.get(), 1);
            this.ab = alertDialog;
            alertDialog.show();
        }

        @Override // android.os.AsyncTask
        public String doInBackground(String... strArr) {
            return doExportCompat();
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String... strArr) {
            this.ab.setMessage(strArr[0]);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            EndCallback endCallback;
            this.ab.dismiss();
            if (str.startsWith("Error") || (endCallback = this.listener) == null) {
                return;
            }
            endCallback.onPostExecute(str);
        }

        private String doExport() {
            if (this.mContext.get() == null) {
                return "Error: context is null";
            }
            return null;
        }

        private String doExportCompat() throws Throwable {
            Context context = this.mContext.get();
            if (context == null) {
                return "Error: context is null";
            }
            if (!SketchwareUtil.this.permissionGranted()) {
                return "Error: insufficient permissions";
            }
            ArrayList arrayList = new ArrayList();
            String packageDataDir = FileUtil.getPackageDataDir(context.getApplicationContext());
            String str = packageDataDir + "/PROJECTS/temp/temp";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(packageDataDir + "/temp");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(FileUtil.getExternalStorageDir() + "/.sketchware/mysc/list/" + this.id + "/project");
            HashMap map = new HashMap();
            String str2 = "path";
            map.put("path", DocumentFile.fromFile(file3).getUri().toString());
            map.put(AppMeasurementSdk.ConditionalUserProperty.NAME, "project");
            map.put("type", "project");
            arrayList.add(map);
            publishProgress("Backing up resource files");
            UsefulDocumentFile usefulDocumentFileFindFile = SketchwareUtil.this.skD.findFile("resources");
            String[] strArr = SketchwareUtil.this.resourceNames;
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str3 = strArr[i];
                try {
                    UsefulDocumentFile[] usefulDocumentFileArrListFiles = usefulDocumentFileFindFile.findFile(str3).findFile(String.valueOf(this.id)).listFiles();
                    int length2 = usefulDocumentFileArrListFiles.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        UsefulDocumentFile usefulDocumentFile = usefulDocumentFileArrListFiles[i2];
                        String[] strArr2 = strArr;
                        HashMap map2 = new HashMap();
                        map2.put(str2, usefulDocumentFile.getUri().toString());
                        map2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, SketchwareUtil.this.getFileName(usefulDocumentFile.getUri(), context));
                        map2.put("type", str3);
                        arrayList.add(map2);
                        i2++;
                        strArr = strArr2;
                        str2 = str2;
                        length = length;
                    }
                } catch (Exception unused) {
                }
                i++;
                usefulDocumentFileFindFile = usefulDocumentFileFindFile;
                strArr = strArr;
                str2 = str2;
                length = length;
            }
            ArrayList arrayList2 = new ArrayList();
            publishProgress("Copying files to internal storage");
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                HashMap map3 = (HashMap) arrayList.get(i3);
                HashMap map4 = new HashMap();
                map4.put(AppMeasurementSdk.ConditionalUserProperty.NAME, (String) map3.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                map4.put(FacebookAdapter.KEY_ID, String.valueOf(i3));
                map4.put("type", (String) map3.get("type"));
                arrayList2.add(map4);
            }
            HashMap map5 = new HashMap();
            map5.put("version", String.valueOf(368));
            map5.put("uid", String.valueOf(UserConfig.getInstance().getId()));
            map5.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new Gson().toJson(arrayList2));
            FileUtil.writeFile(str + "/index.json", new Gson().toJson(map5));
            publishProgress("Zipping files");
            String str4 = FileUtil.getPackageDataDir(context.getApplicationContext()) + "/PROJECTS/" + SketchwareUtil.this.findProjectById(this.id).getAppName() + ".zip";
            ZipUtil.zipFileAtPath(packageDataDir + "/PROJECTS/temp/temp", str4);
            publishProgress("Cleaning temp directory");
            FileUtil.deleteFile(packageDataDir + "/PROJECTS/temp");
            return str4;
        }
    }
}
