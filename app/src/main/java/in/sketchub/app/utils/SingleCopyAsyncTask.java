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
        super.onProgressUpdate((Object[]) numArr);
        this.callback.onCopyProgressUpdate(numArr[0].intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    @Override // android.os.AsyncTask
    public String doInBackground(Uri... uriArr) {
        File file;
        int i;
        long length;
        File file2 = null;
        try {
            try {
                Cursor cursor = this.returnCursor;
                if (cursor == null || !cursor.moveToFirst() || this.mUri.getScheme() == null) {
                    i = -1;
                } else {
                    if (this.mUri.getScheme().equals(FirebaseAnalytics.Param.CONTENT)) {
                        length = this.returnCursor.getLong(this.returnCursor.getColumnIndex("_size"));
                    } else if (this.mUri.getScheme().equals("file")) {
                        length = new File(this.mUri.getPath()).length();
                    } else {
                        i = -1;
                    }
                    i = (int) length;
                }
                Cursor cursor2 = this.returnCursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                this.pathPlusName = this.folder + "/" + getFileName(this.mUri, this.mContext.get());
                file = new File(this.folder + "/" + getFileName(this.mUri, this.mContext.get()));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(this.is);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    long j = 0;
                    while (true) {
                        int i2 = bufferedInputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        if (!isCancelled()) {
                            j += (long) i2;
                            if (i != -1) {
                                try {
                                    publishProgress(Integer.valueOf((int) ((100 * j) / ((long) i))));
                                } catch (Exception e) {
                                    FileLog.e(e);
                                }
                            }
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        e = e;
                        file2 = file;
                        this.errorReason = e.getMessage();
                        file = file2;
                        return file.getAbsolutePath();
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    file2 = file;
                }
            } catch (IOException e3) {
                e = e3;
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            Cursor cursor3 = this.returnCursor;
            if (cursor3 != null) {
                cursor3.close();
            }
            throw th;
        }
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
