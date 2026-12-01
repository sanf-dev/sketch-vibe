package in.sketchub.app.utils.blur;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class JavaBlurProcess implements BlurProcess {
    public static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    private static final short[] stackblur_mul = {512, 512, 456, 512, 328, 456, 335, 512, 405, 328, 271, 456, 388, 335, 292, 512, 454, 405, 364, 328, 298, 271, 496, 456, 420, 388, 360, 335, 312, 292, 273, 512, 482, 454, 428, 405, 383, 364, 345, 328, 312, 298, 284, 271, 259, 496, 475, 456, 437, 420, 404, 388, 374, 360, 347, 335, 323, 312, 302, 292, 282, 273, 265, 512, 497, 482, 468, 454, 441, 428, 417, 405, 394, 383, 373, 364, 354, 345, 337, 328, 320, 312, 305, 298, 291, 284, 278, 271, 265, 259, 507, 496, 485, 475, 465, 456, 446, 437, 428, 420, 412, 404, 396, 388, 381, 374, 367, 360, 354, 347, 341, 335, 329, 323, 318, 312, 307, 302, 297, 292, 287, 282, 278, 273, 269, 265, 261, 512, 505, 497, 489, 482, 475, 468, 461, 454, 447, 441, 435, 428, 422, 417, 411, 405, 399, 394, 389, 383, 378, 373, 368, 364, 359, 354, 350, 345, 341, 337, 332, 328, 324, 320, 316, 312, 309, 305, 301, 298, 294, 291, 287, 284, 281, 278, 274, 271, 268, 265, 262, 259, 257, 507, 501, 496, 491, 485, 480, 475, 470, 465, 460, 456, 451, 446, 442, 437, 433, 428, 424, 420, 416, 412, 408, 404, 400, 396, 392, 388, 385, 381, 377, 374, 370, 367, 363, 360, 357, 354, 350, 347, 344, 341, 338, 335, 332, 329, 326, 323, 320, 318, 315, 312, 310, 307, 304, 302, 299, 297, 294, 292, 289, 287, 285, 282, 280, 278, 275, 273, 271, 269, 267, 265, 263, 261, 259};
    private static final byte[] stackblur_shr = {9, 11, 12, 13, 13, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24};

    /* JADX INFO: Access modifiers changed from: private */
    public static void blurIteration(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8 = i - 1;
        int i9 = i2 - 1;
        int i10 = (i3 * 2) + 1;
        short s = stackblur_mul[i3];
        byte b = stackblur_shr[i3];
        int[] iArr2 = new int[i10];
        if (i6 == 1) {
            int i11 = ((i5 + 1) * i2) / i4;
            for (int i12 = (i5 * i2) / i4; i12 < i11; i12++) {
                int i13 = i * i12;
                int i14 = 0;
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                while (i14 <= i3) {
                    iArr2[i14] = iArr[i13];
                    i14++;
                    j += (long) (((iArr[i13] >>> 16) & 255) * i14);
                    j2 += (long) (((iArr[i13] >>> 8) & 255) * i14);
                    j3 += (long) ((iArr[i13] & 255) * i14);
                    j4 += (long) ((iArr[i13] >>> 16) & 255);
                    j5 += (long) ((iArr[i13] >>> 8) & 255);
                    j6 += (long) (iArr[i13] & 255);
                }
                int i15 = i13;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                for (int i16 = 1; i16 <= i3; i16++) {
                    if (i16 <= i8) {
                        i15++;
                    }
                    iArr2[i16 + i3] = iArr[i15];
                    int i17 = (i3 + 1) - i16;
                    j += (long) (((iArr[i15] >>> 16) & 255) * i17);
                    j2 += (long) (((iArr[i15] >>> 8) & 255) * i17);
                    j3 += (long) ((iArr[i15] & 255) * i17);
                    j7 += (long) ((iArr[i15] >>> 16) & 255);
                    j8 += (long) ((iArr[i15] >>> 8) & 255);
                    j9 += (long) (iArr[i15] & 255);
                }
                int i18 = i3 > i8 ? i8 : i3;
                int i19 = i18 + i13;
                int i20 = i3;
                int i21 = 0;
                while (i21 < i) {
                    int i22 = i11;
                    long j10 = j7;
                    int i23 = i19;
                    int i24 = i21;
                    long j11 = s;
                    iArr[i13] = (int) ((((j11 * j3) >>> b) & 255) | ((long) (iArr[i13] & ViewCompat.MEASURED_STATE_MASK)) | ((((j * j11) >>> b) & 255) << 16) | ((((j2 * j11) >>> b) & 255) << 8));
                    i13++;
                    long j12 = j - j4;
                    long j13 = j2 - j5;
                    long j14 = j3 - j6;
                    int i25 = (i20 + i10) - i3;
                    if (i25 >= i10) {
                        i25 -= i10;
                    }
                    long j15 = j4 - ((long) ((iArr2[i25] >>> 16) & 255));
                    long j16 = j5 - ((long) ((iArr2[i25] >>> 8) & 255));
                    long j17 = j6 - ((long) (iArr2[i25] & 255));
                    if (i18 < i8) {
                        i7 = i23 + 1;
                        i18++;
                    } else {
                        i7 = i23;
                    }
                    iArr2[i25] = iArr[i7];
                    long j18 = j10 + ((long) ((iArr[i7] >>> 16) & 255));
                    int i26 = i18;
                    short s2 = s;
                    long j19 = j8 + ((long) ((iArr[i7] >>> 8) & 255));
                    long j20 = j9 + ((long) (iArr[i7] & 255));
                    j = j12 + j18;
                    j2 = j13 + j19;
                    j3 = j14 + j20;
                    i20++;
                    if (i20 >= i10) {
                        i20 = 0;
                    }
                    j4 = j15 + ((long) ((iArr2[i20] >>> 16) & 255));
                    j5 = j16 + ((long) ((iArr2[i20] >>> 8) & 255));
                    j6 = j17 + ((long) (iArr2[i20] & 255));
                    j7 = j18 - ((long) ((iArr2[i20] >>> 16) & 255));
                    j8 = j19 - ((long) ((iArr2[i20] >>> 8) & 255));
                    j9 = j20 - ((long) (iArr2[i20] & 255));
                    i18 = i26;
                    i19 = i7;
                    s = s2;
                    i21 = i24 + 1;
                    i11 = i22;
                }
            }
            return;
        }
        short s3 = s;
        if (i6 == 2) {
            int i27 = (i5 * i) / i4;
            int i28 = ((i5 + 1) * i) / i4;
            while (i27 < i28) {
                int i29 = 0;
                long j21 = 0;
                long j22 = 0;
                long j23 = 0;
                long j24 = 0;
                long j25 = 0;
                long j26 = 0;
                while (i29 <= i3) {
                    iArr2[i29] = iArr[i27];
                    i29++;
                    j21 += (long) (((iArr[i27] >>> 16) & 255) * i29);
                    j22 += (long) (((iArr[i27] >>> 8) & 255) * i29);
                    j23 += (long) ((iArr[i27] & 255) * i29);
                    j24 += (long) ((iArr[i27] >>> 16) & 255);
                    j25 += (long) ((iArr[i27] >>> 8) & 255);
                    j26 += (long) (iArr[i27] & 255);
                    b = b;
                }
                byte b2 = b;
                int i30 = i27;
                int i31 = 1;
                long j27 = 0;
                long j28 = 0;
                long j29 = 0;
                while (i31 <= i3) {
                    if (i31 <= i9) {
                        i30 += i;
                    }
                    iArr2[i31 + i3] = iArr[i30];
                    int i32 = (i3 + 1) - i31;
                    j21 += (long) (((iArr[i30] >>> 16) & 255) * i32);
                    j22 += (long) (((iArr[i30] >>> 8) & 255) * i32);
                    j23 += (long) ((iArr[i30] & 255) * i32);
                    j27 += (long) ((iArr[i30] >>> 16) & 255);
                    j28 += (long) ((iArr[i30] >>> 8) & 255);
                    j29 += (long) (iArr[i30] & 255);
                    i31++;
                    iArr2 = iArr2;
                }
                int[] iArr3 = iArr2;
                int i33 = i3 > i9 ? i9 : i3;
                int i34 = (i33 * i) + i27;
                int i35 = i3;
                int i36 = i27;
                int i37 = 0;
                while (i37 < i2) {
                    int i38 = i27;
                    int i39 = i28;
                    int i40 = i34;
                    short s4 = s3;
                    int i41 = i37;
                    long j30 = s4;
                    iArr[i36] = (int) (((long) (iArr[i36] & ViewCompat.MEASURED_STATE_MASK)) | ((((j21 * j30) >>> b2) & 255) << 16) | ((((j22 * j30) >>> b2) & 255) << 8) | (((j30 * j23) >>> b2) & 255));
                    i36 += i;
                    long j31 = j21 - j24;
                    long j32 = j22 - j25;
                    long j33 = j23 - j26;
                    int i42 = (i35 + i10) - i3;
                    if (i42 >= i10) {
                        i42 -= i10;
                    }
                    long j34 = j24 - ((long) ((iArr3[i42] >>> 16) & 255));
                    long j35 = j25 - ((long) ((iArr3[i42] >>> 8) & 255));
                    long j36 = j26 - ((long) (iArr3[i42] & 255));
                    if (i33 < i9) {
                        i34 = i40 + i;
                        i33++;
                    } else {
                        i34 = i40;
                    }
                    iArr3[i42] = iArr[i34];
                    long j37 = j27 + ((long) ((iArr[i34] >>> 16) & 255));
                    long j38 = j28 + ((long) ((iArr[i34] >>> 8) & 255));
                    long j39 = j29 + ((long) (iArr[i34] & 255));
                    j21 = j31 + j37;
                    j22 = j32 + j38;
                    j23 = j33 + j39;
                    int i43 = i35 + 1;
                    i35 = i43 >= i10 ? 0 : i43;
                    j24 = j34 + ((long) ((iArr3[i35] >>> 16) & 255));
                    j25 = j35 + ((long) ((iArr3[i35] >>> 8) & 255));
                    j26 = j36 + ((long) (iArr3[i35] & 255));
                    j27 = j37 - ((long) ((iArr3[i35] >>> 16) & 255));
                    j28 = j38 - ((long) ((iArr3[i35] >>> 8) & 255));
                    j29 = j39 - ((long) (iArr3[i35] & 255));
                    i37 = i41 + 1;
                    i28 = i39;
                    s3 = s4;
                    i27 = i38;
                }
                i27++;
                b = b2;
                iArr2 = iArr3;
            }
        }
    }

    @Override // in.sketchub.app.utils.blur.BlurProcess
    public Bitmap blur(Bitmap bitmap, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ArrayList arrayList = new ArrayList(iAvailableProcessors);
        ArrayList arrayList2 = new ArrayList(iAvailableProcessors);
        for (int i = 0; i < iAvailableProcessors; i++) {
            int i2 = (int) f;
            int i3 = i;
            arrayList.add(new BlurTask(iArr, width, height, i2, iAvailableProcessors, i3, 1));
            arrayList2.add(new BlurTask(iArr, width, height, i2, iAvailableProcessors, i3, 2));
        }
        try {
            ExecutorService executorService = EXECUTOR;
            executorService.invokeAll(arrayList);
            executorService.invokeAll(arrayList2);
            return Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_8888);
        } catch (InterruptedException unused) {
            return null;
        }
    }

    private static class BlurTask implements Callable<Void> {
        private final int _coreIndex;
        private final int _h;
        private final int _radius;
        private final int _round;
        private final int[] _src;
        private final int _totalCores;
        private final int _w;

        public BlurTask(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
            this._src = iArr;
            this._w = i;
            this._h = i2;
            this._radius = i3;
            this._totalCores = i4;
            this._coreIndex = i5;
            this._round = i6;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            JavaBlurProcess.blurIteration(this._src, this._w, this._h, this._radius, this._totalCores, this._coreIndex, this._round);
            return null;
        }
    }
}
