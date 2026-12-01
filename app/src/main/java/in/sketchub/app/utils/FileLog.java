package in.sketchub.app.utils;

import android.os.Build;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import in.sketchub.app.MyApplication;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.Locale;
import org.telegram.messenger.time.FastDateFormat;

/* JADX INFO: loaded from: classes2.dex */
public class FileLog {
    private static volatile FileLog Instance = null;
    private static final String tag = "Sketchub";
    private boolean initied;
    String _OSVERSION = System.getProperty("os.version");
    String _RELEASE = Build.VERSION.RELEASE;
    String _DEVICE = Build.DEVICE;
    String _MODEL = Build.MODEL;
    String _PRODUCT = Build.PRODUCT;
    String _BRAND = Build.BRAND;
    String _DISPLAY = Build.DISPLAY;
    String _CPU_ABI = Build.CPU_ABI;
    String _CPU_ABI2 = Build.CPU_ABI2;
    String _UNKNOWN = EnvironmentCompat.MEDIA_UNKNOWN;
    String _HARDWARE = Build.HARDWARE;
    String _ID = Build.ID;
    String _MANUFACTURER = Build.MANUFACTURER;
    String _SERIAL = Build.SERIAL;
    String _USER = Build.USER;
    String _HOST = Build.HOST;
    private OutputStreamWriter streamWriter = null;
    private FastDateFormat dateFormat = null;
    private DispatchQueue logQueue = null;
    private File currentFile = null;
    private File networkFile = null;
    private File tonlibFile = null;

    public FileLog() {
        if (BuildVars.LOGS_ENABLED) {
            init();
        }
    }

    public static FileLog getInstance() {
        FileLog fileLog = Instance;
        if (fileLog == null) {
            synchronized (FileLog.class) {
                fileLog = Instance;
                if (fileLog == null) {
                    fileLog = new FileLog();
                    Instance = fileLog;
                }
            }
        }
        return fileLog;
    }

    public static void ensureInitied() {
        getInstance().init();
    }

    public static String getNetworkLogPath() {
        if (!BuildVars.LOGS_ENABLED) {
            return "";
        }
        try {
            File externalFilesDir = MyApplication.applicationContext.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return "";
            }
            File file = new File(externalFilesDir.getAbsolutePath() + "/logs");
            file.mkdirs();
            getInstance().networkFile = new File(file, getInstance().dateFormat.format(System.currentTimeMillis()) + "_net.txt");
            return getInstance().networkFile.getAbsolutePath();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String getTonlibLogPath() {
        if (!BuildVars.LOGS_ENABLED) {
            return "";
        }
        try {
            File externalFilesDir = MyApplication.applicationContext.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return "";
            }
            File file = new File(externalFilesDir.getAbsolutePath() + "/logs");
            file.mkdirs();
            getInstance().tonlibFile = new File(file, getInstance().dateFormat.format(System.currentTimeMillis()) + "_tonlib.txt");
            return getInstance().tonlibFile.getAbsolutePath();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static void e(final String str, final Throwable th) {
        if (BuildVars.LOGS_ENABLED) {
            ensureInitied();
            Log.e(tag, str, th);
            if (getInstance().streamWriter != null) {
                getInstance().logQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.FileLog$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        FileLog.lambda$e$0(str, th);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$e$0(String str, Throwable th) {
        try {
            getInstance().streamWriter.write("[" + getInstance().dateFormat.format(System.currentTimeMillis()) + "] E/Sketchub: " + str + "\n");
            getInstance().streamWriter.write(th.toString());
            getInstance().streamWriter.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void e(final String str) {
        if (BuildVars.LOGS_ENABLED) {
            ensureInitied();
            Log.e(tag, str);
            if (getInstance().streamWriter != null) {
                getInstance().logQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.FileLog$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        FileLog.lambda$e$1(str);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$e$1(String str) {
        try {
            getInstance().streamWriter.write("[" + getInstance().dateFormat.format(System.currentTimeMillis()) + "] E/Sketchub: " + str + "\n");
            getInstance().streamWriter.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void e(final Throwable th) {
        if (BuildVars.LOGS_ENABLED) {
            ensureInitied();
            th.printStackTrace();
            if (getInstance().streamWriter != null) {
                getInstance().logQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.FileLog$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        FileLog.lambda$e$2(th);
                    }
                });
            } else {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$e$2(Throwable th) {
        try {
            getInstance().streamWriter.write(getInstance().dateFormat.format(System.currentTimeMillis()) + " E/Sketchub: " + th + "\n");
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                getInstance().streamWriter.write(getInstance().dateFormat.format(System.currentTimeMillis()) + " E/Sketchub: " + stackTraceElement + "\n");
            }
            getInstance().streamWriter.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void d(final String str) {
        if (BuildVars.LOGS_ENABLED) {
            ensureInitied();
            Log.d(tag, str);
            if (getInstance().streamWriter != null) {
                getInstance().logQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.FileLog$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FileLog.lambda$d$3(str);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$d$3(String str) {
        try {
            getInstance().streamWriter.write(getInstance().dateFormat.format(System.currentTimeMillis()) + " D/Sketchub: " + str + "\n");
            getInstance().streamWriter.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void w(final String str) {
        if (BuildVars.LOGS_ENABLED) {
            ensureInitied();
            Log.w(tag, str);
            if (getInstance().streamWriter != null) {
                getInstance().logQueue.postRunnable(new Runnable() { // from class: in.sketchub.app.utils.FileLog$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        FileLog.lambda$w$4(str);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$w$4(String str) {
        try {
            getInstance().streamWriter.write(getInstance().dateFormat.format(System.currentTimeMillis()) + " W/Sketchub: " + str + "\n");
            getInstance().streamWriter.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void cleanupLogs() {
        ensureInitied();
        File externalFilesDir = MyApplication.applicationContext.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return;
        }
        File[] fileArrListFiles = new File(externalFilesDir.getAbsolutePath() + "/logs").listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if ((getInstance().currentFile == null || !file.getAbsolutePath().equals(getInstance().currentFile.getAbsolutePath())) && ((getInstance().networkFile == null || !file.getAbsolutePath().equals(getInstance().networkFile.getAbsolutePath())) && (getInstance().tonlibFile == null || !file.getAbsolutePath().equals(getInstance().tonlibFile.getAbsolutePath())))) {
                    file.delete();
                }
            }
        }
    }

    public void init() {
        if (this.initied) {
            return;
        }
        this.dateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", Locale.US);
        try {
            File externalFilesDir = MyApplication.applicationContext.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return;
            }
            File file = new File(externalFilesDir.getAbsolutePath() + "/logs");
            file.mkdirs();
            this.currentFile = new File(file, this.dateFormat.format(System.currentTimeMillis()) + ".txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.logQueue = new DispatchQueue("logQueue");
            this.currentFile.createNewFile();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(this.currentFile));
            this.streamWriter = outputStreamWriter;
            outputStreamWriter.write("----------START HEADER " + this.dateFormat.format(System.currentTimeMillis()) + "----------\n");
            this.streamWriter.write("KERNEL VERSION: " + this._OSVERSION + "\n");
            this.streamWriter.write("DEVICE: " + this._DEVICE + "\n");
            this.streamWriter.write("MODEL: " + this._MODEL + "\n");
            this.streamWriter.write("RELEASE: " + this._RELEASE + "\n");
            this.streamWriter.write("MANUFACTURER: " + this._MANUFACTURER + "\n");
            this.streamWriter.write("DISPLAY: " + this._DISPLAY + "\n");
            OutputStreamWriter outputStreamWriter2 = this.streamWriter;
            StringBuilder sb = new StringBuilder();
            sb.append("IS LOGGED IN: ");
            sb.append(UserConfig.getInstance().isLoggedIn() ? "TRUE" : "FALSE");
            sb.append("\n");
            outputStreamWriter2.write(sb.toString());
            OutputStreamWriter outputStreamWriter3 = this.streamWriter;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("USERID: ");
            sb2.append(UserConfig.getInstance().getId() == 0 ? "UNKNOWN" : Integer.valueOf(UserConfig.getInstance().getId()));
            sb2.append("\n");
            outputStreamWriter3.write(sb2.toString());
            this.streamWriter.write("APP VERSION: VERSION 3.4\n");
            this.streamWriter.write("---------- END HEADER ----------\n");
            this.streamWriter.write("\n---------- LOG START ------- ---\n");
            this.streamWriter.flush();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.initied = true;
    }
}
