package me.echodev.resizer.util;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class FileUtils {
    public static String getOutputFilePath(Bitmap.CompressFormat compressFormat, String str, String str2, File file) {
        String str3;
        String name = file.getName();
        String str4 = "." + compressFormat.name().toLowerCase(Locale.US).replace("jpeg", "jpg");
        if (str2 == null) {
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                str3 = name + str4;
            } else {
                str3 = name.substring(0, iLastIndexOf) + str4;
            }
        } else {
            str3 = str2 + str4;
        }
        return str + File.separator + str3;
    }

    public static void writeBitmapToFile(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, String str) throws java.io.IOException {
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(str);
            bitmap.compress(compressFormat, i, fileOutputStream);
            fileOutputStream.flush();
        } finally {
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
    }
}
