package in.sketchub.app.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.content.FileProvider;
import in.sketchub.app.MyApplication;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class ApkInstaller {
    public static void install(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriFromFile(context, new File(str)), "application/vnd.android.package-archive");
        intent.addFlags(268435456);
        intent.addFlags(1);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
            Log.e(in.sketchub.app.BuildConfig.APPLICATION_ID, "Error in opening the file!");
        }
    }

    public static Uri uriFromFile(Context context, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            return FileProvider.getUriForFile(context, MyApplication.applicationContext.getPackageName() + ".provider", file);
        }
        return Uri.fromFile(file);
    }
}
