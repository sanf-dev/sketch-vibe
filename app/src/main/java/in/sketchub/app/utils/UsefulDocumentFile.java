package in.sketchub.app.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import in.sketchub.app.FileUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class UsefulDocumentFile {
    private static final String TAG = "UsefulDocumentFile";
    private final Context mContext;
    private FileData mFileData;
    private final UsefulDocumentFile mParent;
    private Uri mUri;

    UsefulDocumentFile(UsefulDocumentFile usefulDocumentFile, Context context, Uri uri) {
        this.mParent = usefulDocumentFile;
        this.mContext = context;
        this.mUri = uri;
    }

    public static UsefulDocumentFile fromUri(@NonNull Context context, @NonNull Uri uri) {
        if (DocumentUtil.isTreeUri(uri)) {
            uri = DocumentsContractApi21.prepareTreeUri(uri);
        }
        return new UsefulDocumentFile(null, context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getName(Uri uri) {
        String[] pathSegments = DocumentUtil.getPathSegments(uri);
        if (pathSegments != null) {
            return pathSegments[pathSegments.length - 1];
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getType(File file) {
        if (file.isDirectory()) {
            return null;
        }
        return getTypeForName(file.getName());
    }

    private static String getTypeForName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iLastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    private static boolean canRead(Context context, Uri uri) {
        return DocumentsContractApi19.canRead(context, uri);
    }

    private static boolean canWrite(Context context, Uri uri) {
        return DocumentsContractApi19.canWrite(context, uri);
    }

    private static boolean deleteContents(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteContents = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zDeleteContents &= deleteContents(file2);
                }
                if (!file2.delete()) {
                    Log.w(TAG, "Failed to delete " + file2);
                    zDeleteContents = false;
                }
            }
        }
        return zDeleteContents;
    }

    @Nullable
    public UsefulDocumentFile getParentFile() {
        UsefulDocumentFile usefulDocumentFile = this.mParent;
        return usefulDocumentFile != null ? usefulDocumentFile : getParentDocument();
    }

    public String getDocumentId() {
        try {
            if (DocumentsContract.isDocumentUri(this.mContext, this.mUri)) {
                return DocumentsContract.getDocumentId(this.mUri);
            }
            return DocumentsContract.getTreeDocumentId(this.mUri);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    protected UsefulDocumentFile getParentDocument() {
        Uri uriBuildDocumentUri;
        if (FileUtil.isFileScheme(this.mUri)) {
            File parentFile = new File(this.mUri.getPath()).getParentFile();
            if (parentFile == null) {
                return null;
            }
            return new UsefulDocumentFile(null, this.mContext, Uri.fromFile(parentFile));
        }
        String documentId = getDocumentId();
        String[] pathSegments = DocumentUtil.getPathSegments(documentId);
        if (pathSegments == null) {
            try {
                return fromUri(this.mContext, DocumentsContract.buildTreeDocumentUri(this.mUri.getAuthority(), DocumentsContract.getTreeDocumentId(this.mUri)));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        String strCreateNewDocumentId = DocumentUtil.createNewDocumentId(DocumentUtil.getRoot(documentId), TextUtils.join("/", (String[]) Arrays.copyOfRange(pathSegments, 0, pathSegments.length - 1)));
        if (DocumentUtil.hasTreeDocumentId(this.mUri)) {
            uriBuildDocumentUri = DocumentsContract.buildDocumentUriUsingTree(this.mUri, strCreateNewDocumentId);
        } else {
            uriBuildDocumentUri = DocumentsContract.buildDocumentUri(this.mUri.getAuthority(), strCreateNewDocumentId);
        }
        return fromUri(this.mContext, uriBuildDocumentUri);
    }

    public UsefulDocumentFile findFile(String str) {
        for (UsefulDocumentFile usefulDocumentFile : listFiles()) {
            if (str.equals(usefulDocumentFile.getName())) {
                return usefulDocumentFile;
            }
        }
        return null;
    }

    public Uri getUri() {
        return this.mUri;
    }

    public UsefulDocumentFile createFile(String str, String str2) {
        if (FileUtil.isFileScheme(this.mUri)) {
            return createFileFile(str, str2);
        }
        return createFileUri(str, str2);
    }

    private UsefulDocumentFile createFileFile(String str, String str2) {
        File file = new File(this.mUri.getPath());
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file2 = new File(file, str2);
        try {
            if (file2.createNewFile()) {
                return new UsefulDocumentFile(this, this.mContext, Uri.fromFile(file2));
            }
            return null;
        } catch (IOException e) {
            Log.w(TAG, "Failed to createFile: " + e);
            return null;
        }
    }

    private UsefulDocumentFile createFileUri(String str, String str2) {
        if (Build.VERSION.SDK_INT < 21) {
            throw new UnsupportedOperationException();
        }
        try {
            Uri uriCreateFile = DocumentsContractApi21.createFile(this.mContext, this.mUri, str, str2);
            if (uriCreateFile != null) {
                return new UsefulDocumentFile(this, this.mContext, uriCreateFile);
            }
            return null;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public UsefulDocumentFile createDirectory(String str) {
        if (FileUtil.isFileScheme(this.mUri)) {
            return createDirectoryFile(str);
        }
        return createDirectoryUri(str);
    }

    private UsefulDocumentFile createDirectoryFile(String str) {
        File file = new File(new File(this.mUri.getPath()), str);
        if (file.isDirectory() || file.mkdir()) {
            return new UsefulDocumentFile(this, this.mContext, Uri.fromFile(file));
        }
        return null;
    }

    private UsefulDocumentFile createDirectoryUri(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            throw new UnsupportedOperationException();
        }
        try {
            Uri uriCreateDirectory = DocumentsContractApi21.createDirectory(this.mContext, this.mUri, str);
            if (uriCreateDirectory != null) {
                return new UsefulDocumentFile(this, this.mContext, uriCreateDirectory);
            }
            return null;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public String getName() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return getNameFile();
        }
        return getNameUri();
    }

    private String getNameFile() {
        return new File(this.mUri.getPath()).getName();
    }

    private String getNameUri() {
        String name = DocumentsContractApi19.getName(this.mContext, this.mUri);
        return name == null ? getName(this.mUri) : name;
    }

    public String getType() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return getTypeFile();
        }
        return getTypeUri();
    }

    private String getTypeFile() {
        return getType(new File(this.mUri.getPath()));
    }

    private String getTypeUri() {
        return DocumentsContractApi19.getType(this.mContext, this.mUri);
    }

    public boolean isDirectory() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return isDirectoryFile();
        }
        return isDirectoryUri();
    }

    private boolean isDirectoryFile() {
        return new File(this.mUri.getPath()).isDirectory();
    }

    private boolean isDirectoryUri() {
        return DocumentsContractApi19.isDirectory(this.mContext, this.mUri);
    }

    public boolean isFile() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return isFileFile();
        }
        return isFileUri();
    }

    private boolean isFileFile() {
        return new File(this.mUri.getPath()).isFile();
    }

    private boolean isFileUri() {
        return DocumentsContractApi19.isFile(this.mContext, this.mUri);
    }

    public long lastModified() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return lastModifiedFile();
        }
        return lastModifiedUri();
    }

    private long lastModifiedFile() {
        return new File(this.mUri.getPath()).lastModified();
    }

    private long lastModifiedUri() {
        return DocumentsContractApi19.lastModified(this.mContext, this.mUri);
    }

    public long length() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return lengthFile();
        }
        return lengthUri();
    }

    private long lengthFile() {
        return new File(this.mUri.getPath()).length();
    }

    private long lengthUri() {
        return DocumentsContractApi19.length(this.mContext, this.mUri);
    }

    public boolean canRead() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return canReadFile();
        }
        return canReadUri();
    }

    private boolean canReadFile() {
        return new File(this.mUri.getPath()).canRead();
    }

    private boolean canReadUri() {
        return canRead(this.mContext, this.mUri);
    }

    public boolean canWrite() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return canWriteFile();
        }
        return canWriteUri();
    }

    private boolean canWriteFile() {
        return new File(this.mUri.getPath()).canWrite();
    }

    private boolean canWriteUri() {
        return canWrite(this.mContext, this.mUri);
    }

    public boolean delete() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return deleteFile();
        }
        return deleteUri();
    }

    private boolean deleteFile() {
        File file = new File(this.mUri.getPath());
        deleteContents(file);
        return file.delete();
    }

    private boolean deleteUri() {
        return DocumentsContractApi19.delete(this.mContext, this.mUri);
    }

    public boolean exists() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return existsFile();
        }
        return existsUri();
    }

    private boolean existsFile() {
        return new File(this.mUri.getPath()).exists();
    }

    private boolean existsUri() {
        return DocumentsContractApi19.exists(this.mContext, this.mUri);
    }

    public UsefulDocumentFile[] listFiles() {
        if (FileUtil.isFileScheme(this.mUri)) {
            return listFilesFile();
        }
        return listFilesUri();
    }

    private UsefulDocumentFile[] listFilesFile() {
        File file = new File(this.mUri.getPath());
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                arrayList.add(new UsefulDocumentFile(this, this.mContext, Uri.fromFile(file2)));
            }
        }
        return (UsefulDocumentFile[]) arrayList.toArray(new UsefulDocumentFile[arrayList.size()]);
    }

    private UsefulDocumentFile[] listFilesUri() {
        if (Build.VERSION.SDK_INT < 21) {
            throw new UnsupportedOperationException();
        }
        Uri[] uriArrListFiles = DocumentsContractApi21.listFiles(this.mContext, this.mUri);
        UsefulDocumentFile[] usefulDocumentFileArr = new UsefulDocumentFile[uriArrListFiles.length];
        for (int i = 0; i < uriArrListFiles.length; i++) {
            usefulDocumentFileArr[i] = new UsefulDocumentFile(this, this.mContext, uriArrListFiles[i]);
        }
        return usefulDocumentFileArr;
    }

    public boolean renameTo(String str) {
        if (FileUtil.isFileScheme(this.mUri)) {
            return renameToFile(str);
        }
        return renameToUri(str);
    }

    private boolean renameToFile(String str) {
        File file = new File(this.mUri.getPath());
        File file2 = new File(file.getParentFile(), str);
        if (!file.renameTo(file2)) {
            return false;
        }
        this.mUri = Uri.fromFile(file2);
        return true;
    }

    private boolean renameToUri(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            throw new UnsupportedOperationException();
        }
        try {
            Uri uriRenameTo = DocumentsContractApi21.renameTo(this.mContext, this.mUri, str);
            if (uriRenameTo != null) {
                this.mUri = uriRenameTo;
                return true;
            }
        } catch (FileNotFoundException unused) {
        }
        return false;
    }

    @Nullable
    public FileData getCachedData() {
        if (this.mFileData == null) {
            this.mFileData = getData();
        }
        return this.mFileData;
    }

    @Nullable
    public FileData getData() {
        if (!FileUtil.isFileScheme(this.mUri)) {
            UsefulDocumentFile parentFile = getParentFile();
            return FileData.fromUri(this.mContext, this.mUri, parentFile != null ? parentFile.getUri() : null);
        }
        return FileData.fromFile(new File(this.mUri.getPath()));
    }

    public static class FileData {
        public boolean canRead;
        public boolean canWrite;
        public boolean exists;
        public boolean isDirectory;
        public boolean isFile;
        public long lastModified;
        public long length;
        public String name;
        public Uri parent;
        public String type;
        public Uri uri;

        /* JADX INFO: Access modifiers changed from: private */
        public static FileData fromFile(File file) {
            FileData fileData = new FileData();
            fileData.canRead = file.canRead();
            fileData.canWrite = file.canWrite();
            fileData.exists = file.exists();
            fileData.type = UsefulDocumentFile.getType(file);
            fileData.uri = Uri.fromFile(file);
            fileData.isDirectory = file.isDirectory();
            fileData.isFile = file.isFile();
            fileData.lastModified = file.lastModified();
            fileData.length = file.length();
            fileData.name = file.getName();
            fileData.parent = Uri.fromFile(file.getParentFile());
            return fileData;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003b  */
        @Nullable
        public static FileData fromUri(Context context, Uri uri, Uri uri2) {
            boolean z;
            FileData fileData = new FileData();
            fileData.uri = uri;
            fileData.parent = uri2;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"mime_type", "last_modified", "_size", "flags", "_display_name"}, null, null, null);
                boolean z2 = false;
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        if (cursorQuery == null) {
                            throw th;
                        }
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } else {
                    z = false;
                }
                fileData.exists = z;
                if (!z) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return fileData;
                }
                cursorQuery.moveToFirst();
                boolean z3 = context.checkCallingOrSelfUriPermission(uri, 1) == 0;
                boolean z4 = context.checkCallingOrSelfUriPermission(uri, 2) == 0;
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("mime_type"));
                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("flags"));
                boolean z5 = !TextUtils.isEmpty(string);
                boolean z6 = (i & 4) != 0;
                boolean z7 = (i & 8) != 0;
                boolean z8 = (2 & i) != 0;
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                boolean zEquals = "vnd.android.document/directory".equals(string);
                fileData.isDirectory = zEquals;
                if (zEquals) {
                    fileData.type = null;
                    fileData.isFile = false;
                } else {
                    fileData.type = string;
                    fileData.isFile = z5;
                }
                if (string2 == null) {
                    string2 = UsefulDocumentFile.getName(uri);
                }
                fileData.name = string2;
                fileData.canRead = z3 && z5;
                if (z4 && (z6 || ((fileData.isDirectory && z7) || (z5 && z8)))) {
                    z2 = true;
                }
                fileData.canWrite = z2;
                fileData.lastModified = cursorQuery.getLong(cursorQuery.getColumnIndex("last_modified"));
                fileData.length = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
                DocumentsContractApi19.closeQuietly(cursorQuery);
                cursorQuery.close();
                return fileData;
            } catch (Exception unused) {
                return null;
            }
        }
    }
}
