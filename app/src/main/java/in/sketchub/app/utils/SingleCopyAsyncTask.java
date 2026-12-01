package in.sketchub.app.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class SingleCopyAsyncTask extends AsyncTask<Uri, Integer, String> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final CallBackTask callback;
    private File folder;
    private final WeakReference<Context> mContext;
    private final Uri mUri;
    private String pathPlusName;
    private Cursor returnCursor;
    private InputStream is = null;
    private String errorReason = "";

    public SingleCopyAsyncTask(Uri uri, Context context, CallBackTask callBackTask) {
        this.mUri = uri;
        this.mContext = new WeakReference<>(context);
        this.callback = callBackTask;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        this.callback.onCopyPreExecute();
        Context context = this.mContext.get();
        if (context != null) {
            this.folder = context.getExternalFilesDir("Temp");
            this.returnCursor = context.getContentResolver().query(this.mUri, null, null, null, null);
            try {
                this.is = context.getContentResolver().openInputStream(this.mUri);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... numArr) {
        super.onProgressUpdate(numArr);
        this.callback.onCopyProgressUpdate(numArr[0].intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    @Override // android.os.AsyncTask
    public String doInBackground(Uri... uriArr) {
        File file = null;
        try {
            int size = -1;
            Cursor cursor = this.returnCursor;
            if (cursor != null && cursor.moveToFirst() && this.mUri.getScheme() != null) {
                if (this.mUri.getScheme().equals(FirebaseAnalytics.Param.CONTENT)) {
                    size = (int) cursor.getLong(cursor.getColumnIndex("_size"));
                } else if (this.mUri.getScheme().equals("file")) {
                    size = (int) new File(this.mUri.getPath()).length();
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            this.pathPlusName = this.folder + "/" + getFileName(this.mUri, this.mContext.get());
            file = new File(this.pathPlusName);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.is);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            long j = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1 || isCancelled()) {
                    break;
                }
                j += (long) read;
                if (size != -1) {
                    try {
                        publishProgress(Integer.valueOf((int) ((100 * j) / ((long) size))));
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e2) {
            this.errorReason = e2.getMessage();
        }
        if (file == null) {
            return null;
        }
        return file.getAbsolutePath();
    }

    private String getFileName(Uri uri, Context context) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        if (str == null) {
            this.callback.onCopyPostExecute(this.pathPlusName, false, this.errorReason);
        } else {
            this.callback.onCopyPostExecute(this.pathPlusName, true, "");
        }
    }
}
