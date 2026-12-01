package in.sketchub.app.net;

import android.content.ContextWrapper;
import android.os.AsyncTask;
import android.os.Environment;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.sketchub.app.MyApplication;
import in.sketchub.app.utils.FileLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadFileAsyncTask extends AsyncTask<String, Integer, String> {
    private final DownloadCallback callback;
    private final String dpath;
    private final String fileName;

    public interface DownloadCallback {
        void onPostExecute(String str);

        void onPreExecute();

        void onProgressUpdate(Integer num);
    }

    public DownloadFileAsyncTask(String str, String str2, DownloadCallback downloadCallback) {
        this.dpath = Environment.getExternalStorageDirectory() + "/Download/Sketchub" + str2;
        this.fileName = str;
        this.callback = downloadCallback;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        checkAndCreateDirectory(this.dpath);
        this.callback.onPreExecute();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(String... strArr) {
        try {
            URL url = new URL(strArr[0]);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.connect();
            int contentLength = uRLConnectionOpenConnection.getContentLength();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream());
            new ContextWrapper(MyApplication.applicationContext);
            File file = new File(this.dpath);
            if (!file.exists()) {
                file.mkdir();
            }
            File file2 = new File(file, this.fileName);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            long j = 0;
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i != -1) {
                    j += (long) i;
                    publishProgress(Integer.valueOf((int) ((100 * j) / ((long) contentLength))));
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    return FirebaseAnalytics.Param.SUCCESS;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "failed";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... numArr) {
        this.callback.onProgressUpdate(numArr[0]);
        FileLog.e("progress " + numArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        this.callback.onPostExecute(str);
    }

    public void checkAndCreateDirectory(String str) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }
}
