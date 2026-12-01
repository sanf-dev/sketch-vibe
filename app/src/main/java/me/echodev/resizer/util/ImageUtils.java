package me.echodev.resizer.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class ImageUtils {
    public static File getScaledImage(int i, int i2, Bitmap.CompressFormat compressFormat, String str, String str2, File file) throws java.io.IOException {
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String outputFilePath = FileUtils.getOutputFilePath(compressFormat, str, str2, file);
        FileUtils.writeBitmapToFile(getScaledBitmap(i, file), compressFormat, i2, outputFilePath);
        return new File(outputFilePath);
    }

    public static Bitmap getScaledBitmap(int i, File file) {
        int iRound;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        float f = i2 / i3;
        if (i2 > i3) {
            iRound = Math.round(i / f);
        } else {
            iRound = i;
            i = Math.round(i / (1.0f / f));
        }
        return Bitmap.createScaledBitmap(bitmapDecodeFile, i, iRound, true);
    }
}
