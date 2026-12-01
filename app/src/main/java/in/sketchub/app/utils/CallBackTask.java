package in.sketchub.app.utils;

/* JADX INFO: loaded from: classes2.dex */
public interface CallBackTask {
    void onCopyPostExecute(String str, boolean z, String str2);

    void onCopyPreExecute();

    void onCopyProgressUpdate(int i);
}
