package me.echodev.resizer;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import io.reactivex.Flowable;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import me.echodev.resizer.util.ImageUtils;

/* JADX INFO: loaded from: classes3.dex */
public class Resizer {
    private String outputDirPath;
    private File sourceImage;
    private int targetLength = 1080;
    private int quality = 80;
    private Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
    private String outputFilename = null;

    public Resizer(Context context) {
        this.outputDirPath = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath();
    }

    public Resizer setTargetLength(int i) {
        if (i < 0) {
            i = 0;
        }
        this.targetLength = i;
        return this;
    }

    public Resizer setQuality(int i) {
        if (i < 0) {
            this.quality = 0;
        } else if (i > 100) {
            this.quality = 100;
        } else {
            this.quality = i;
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Resizer setOutputFormat(String str) {
        str.hashCode();
        switch (str) {
            case "PNG":
                this.compressFormat = Bitmap.CompressFormat.PNG;
                return this;
            case "JPEG":
                this.compressFormat = Bitmap.CompressFormat.JPEG;
                return this;
            case "WEBP":
                this.compressFormat = Bitmap.CompressFormat.WEBP;
                return this;
            default:
                return this;
        }
    }

    public Resizer setOutputFormat(Bitmap.CompressFormat compressFormat) {
        Objects.requireNonNull(compressFormat, "compressFormat null");
        this.compressFormat = compressFormat;
        return this;
    }

    public Resizer setOutputFilename(String str) {
        Objects.requireNonNull(str, "filename null");
        Locale locale = Locale.US;
        if (str.toLowerCase(locale).endsWith(".jpg") || str.toLowerCase(locale).endsWith(".jpeg") || str.toLowerCase(locale).endsWith(".png") || str.toLowerCase(locale).endsWith(".webp")) {
            throw new IllegalStateException("Filename should be provided without extension. See setOutputFormat(String).");
        }
        this.outputFilename = str;
        return this;
    }

    public Resizer setOutputDirPath(String str) {
        this.outputDirPath = str;
        return this;
    }

    public Resizer setSourceImage(File file) {
        this.sourceImage = file;
        return this;
    }

    public File getResizedFile() throws IOException {
        return ImageUtils.getScaledImage(this.targetLength, this.quality, this.compressFormat, this.outputDirPath, this.outputFilename, this.sourceImage);
    }

    public Bitmap getResizedBitmap() throws IOException {
        return ImageUtils.getScaledBitmap(this.targetLength, this.sourceImage);
    }

    public Flowable<File> getResizedFileAsFlowable() {
        return Flowable.defer(new Callable<Flowable<File>>() { // from class: me.echodev.resizer.Resizer.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Flowable<File> call() {
                try {
                    return Flowable.just(Resizer.this.getResizedFile());
                } catch (IOException e) {
                    return Flowable.error(e);
                }
            }
        });
    }

    public Flowable<Bitmap> getResizedBitmapAsFlowable() {
        return Flowable.defer(new Callable<Flowable<Bitmap>>() { // from class: me.echodev.resizer.Resizer.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Flowable<Bitmap> call() {
                try {
                    return Flowable.just(Resizer.this.getResizedBitmap());
                } catch (IOException e) {
                    return Flowable.error(e);
                }
            }
        });
    }
}
