package in.sketchub.app.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class NativeLoader {
    private static final String LIB_NAME = "tmessages.35";
    private static final String LIB_SO_NAME = "libtmessages.35.so";
    private static final int LIB_VERSION = 35;
    private static final String LOCALE_LIB_SO_NAME = "libtmessages.35loc.so";
    private static volatile boolean nativeLoaded = false;
    private final String crashPath = "";

    private static native void init(String str, boolean z);

    private static File getNativeLibraryDir(Context context) {
        File file;
        if (context != null) {
            try {
                file = new File((String) ApplicationInfo.class.getField("nativeLibraryDir").get(context.getApplicationInfo()));
            } catch (Throwable th) {
                th.printStackTrace();
                file = null;
            }
        } else {
            file = null;
        }
        if (file == null) {
            file = new File(context.getApplicationInfo().dataDir, "lib");
        }
        if (file.isDirectory()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    @SuppressLint({"UnsafeDynamicallyLoadedCode", "SetWorldReadable"})
    private static boolean loadFromZip(Context context, File file, File file2, String str) throws Throwable {
        ?? r2;
        ZipFile zipFile;
        try {
            for (File file3 : file.listFiles()) {
                file3.delete();
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        InputStream inputStream = null;
        try {
            try {
                zipFile = new ZipFile(context.getApplicationInfo().sourceDir);
                try {
                    ZipEntry entry = zipFile.getEntry("lib/" + str + "/" + LIB_SO_NAME);
                    if (entry == null) {
                        throw new Exception("Unable to find file in apk:lib/" + str + "/" + LIB_NAME);
                    }
                    InputStream inputStream2 = zipFile.getInputStream(entry);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStream2.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        Thread.yield();
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.close();
                    file2.setReadable(true, false);
                    file2.setExecutable(true, false);
                    file2.setWritable(true);
                    try {
                        System.load(file2.getAbsolutePath());
                        nativeLoaded = true;
                    } catch (Error e2) {
                        FileLog.e(e2);
                    }
                    try {
                        inputStream2.close();
                    } catch (Exception e3) {
                        FileLog.e(e3);
                    }
                    try {
                        zipFile.close();
                    } catch (Exception e4) {
                        FileLog.e(e4);
                    }
                    return true;
                } catch (Exception e5) {
                    e = e5;
                    FileLog.e(e);
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Exception e6) {
                            FileLog.e(e6);
                        }
                    }
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Exception e7) {
                            FileLog.e(e7);
                        }
                    }
                    return false;
                }
            } catch (Exception e8) {
                e = e8;
                zipFile = null;
            } catch (Throwable th) {
                th = th;
                r2 = 0;
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (Exception e9) {
                        FileLog.e(e9);
                    }
                }
                if (r2 != 0) {
                    try {
                        r2.close();
                        throw th;
                    } catch (Exception e10) {
                        FileLog.e(e10);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                inputStream.close();
            }
            if (r2 != 0) {
                r2.close();
                throw th;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d5 A[Catch: all -> 0x001c, TryCatch #4 {all -> 0x001c, blocks: (B:9:0x000a, B:11:0x0015, B:17:0x0020, B:18:0x0023, B:42:0x0089, B:44:0x0091, B:47:0x009b, B:49:0x00b6, B:51:0x00ba, B:52:0x00bf, B:57:0x00d1, B:59:0x00d5, B:60:0x00e9, B:56:0x00cb, B:21:0x0030, B:24:0x003b, B:27:0x0046, B:30:0x0051, B:33:0x005c, B:36:0x0067, B:38:0x006d, B:41:0x0084), top: B:75:0x000a, outer: #0, inners: #1, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x00d5, please report this as an issue */
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public static synchronized void initNativeLibs(Context context) {
        String str;
        if (nativeLoaded) {
            return;
        }
        try {
            try {
                System.loadLibrary(LIB_NAME);
                nativeLoaded = true;
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("loaded normal lib");
                }
            } catch (Throwable th) {
                th.printStackTrace();
                try {
                    System.loadLibrary(LIB_NAME);
                    nativeLoaded = true;
                } catch (Error e) {
                    FileLog.e(e);
                }
            }
        } catch (Error e2) {
            FileLog.e(e2);
            try {
                String str2 = Build.CPU_ABI;
                if (str2.equalsIgnoreCase("x86_64")) {
                    str = "x86_64";
                } else if (str2.equalsIgnoreCase("arm64-v8a")) {
                    str = "arm64-v8a";
                } else if (str2.equalsIgnoreCase("armeabi-v7a")) {
                    str = "armeabi-v7a";
                } else if (str2.equalsIgnoreCase("armeabi")) {
                    str = "armeabi";
                } else if (str2.equalsIgnoreCase("x86")) {
                    str = "x86";
                } else if (str2.equalsIgnoreCase("mips")) {
                    str = "mips";
                } else {
                    if (BuildVars.LOGS_ENABLED) {
                        FileLog.e("Unsupported arch: " + str2);
                    }
                    str = "armeabi";
                }
            } catch (Exception e3) {
                FileLog.e(e3);
                str = "armeabi";
            }
            String property = System.getProperty("os.arch");
            if (property != null && property.contains("686")) {
                str = "x86";
            }
            File file = new File(context.getFilesDir(), "lib");
            file.mkdirs();
            File file2 = new File(file, LOCALE_LIB_SO_NAME);
            if (file2.exists()) {
                try {
                    if (BuildVars.LOGS_ENABLED) {
                        FileLog.d("Load local lib");
                    }
                    System.load(file2.getAbsolutePath());
                    nativeLoaded = true;
                    return;
                } catch (Error e4) {
                    FileLog.e(e4);
                    file2.delete();
                    if (BuildVars.LOGS_ENABLED) {
                        FileLog.e("Library not found, arch = " + str);
                    }
                    if (loadFromZip(context, file, file2, str)) {
                        return;
                    }
                    System.loadLibrary(LIB_NAME);
                    nativeLoaded = true;
                }
            }
            if (BuildVars.LOGS_ENABLED) {
                FileLog.e("Library not found, arch = " + str);
            }
            if (loadFromZip(context, file, file2, str)) {
                return;
            }
            System.loadLibrary(LIB_NAME);
            nativeLoaded = true;
        }
    }
}
