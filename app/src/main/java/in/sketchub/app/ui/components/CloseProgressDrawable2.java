package in.sketchub.app.ui.components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import in.sketchub.app.utils.AndroidUtilities;

/* JADX INFO: loaded from: classes2.dex */
public class CloseProgressDrawable2 extends Drawable {
    private float angle;
    private boolean animating;
    private final DecelerateInterpolator interpolator;
    private long lastFrameTime;
    private final Paint paint;
    private final RectF rect;
    private int side;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public CloseProgressDrawable2() {
        Paint paint = new Paint(1);
        this.paint = paint;
        this.interpolator = new DecelerateInterpolator();
        this.rect = new RectF();
        paint.setColor(-1);
        paint.setStrokeWidth(AndroidUtilities.dp(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        this.side = AndroidUtilities.dp(8.0f);
    }

    public void startAnimation() {
        this.animating = true;
        this.lastFrameTime = System.currentTimeMillis();
        invalidateSelf();
    }

    public void stopAnimation() {
        this.animating = false;
    }

    public boolean isAnimating() {
        return this.animating;
    }

    public void setColor(int i) {
        this.paint.setColor(i);
    }

    public void setSide(int i) {
        this.side = i;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:76:0x0165  */
    /* JADX WARN: Code duplicated, block: B:79:0x016f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.lastFrameTime;
        if (j != 0) {
            long j2 = jCurrentTimeMillis - j;
            boolean z = this.animating;
            if (z || this.angle != 0.0f) {
                float f8 = this.angle + ((j2 * 360) / 500.0f);
                this.angle = f8;
                if (!z && f8 >= 720.0f) {
                    this.angle = 0.0f;
                } else {
                    this.angle = f8 - (((int) (f8 / 720.0f)) * 720);
                }
                invalidateSelf();
            }
        }
        canvas.save();
        canvas.translate(getIntrinsicWidth() / 2, getIntrinsicHeight() / 2);
        canvas.rotate(-45.0f);
        float f9 = this.angle;
        if (f9 < 0.0f || f9 >= 90.0f) {
            if (f9 < 90.0f || f9 >= 180.0f) {
                if (f9 < 180.0f || f9 >= 270.0f) {
                    if (f9 >= 270.0f && f9 < 360.0f) {
                        f4 = (f9 - 270.0f) / 90.0f;
                    } else if (f9 < 360.0f || f9 >= 450.0f) {
                        if (f9 >= 450.0f && f9 < 540.0f) {
                            f = (f9 - 450.0f) / 90.0f;
                            f3 = 0.0f;
                        } else if (f9 >= 540.0f && f9 < 630.0f) {
                            f3 = (f9 - 540.0f) / 90.0f;
                            f = 1.0f;
                        } else if (f9 < 630.0f || f9 >= 720.0f) {
                            f = 1.0f;
                        } else {
                            f2 = (f9 - 630.0f) / 90.0f;
                            f = 1.0f;
                            f3 = 1.0f;
                        }
                        f2 = 0.0f;
                    } else {
                        f4 = 1.0f - ((f9 - 360.0f) / 90.0f);
                    }
                    f5 = f4;
                    f = 0.0f;
                    f3 = 0.0f;
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f - ((f9 - 180.0f) / 90.0f);
                    f = 0.0f;
                    f3 = 0.0f;
                }
                f5 = 0.0f;
            } else {
                f3 = 1.0f - ((f9 - 90.0f) / 90.0f);
                f = 0.0f;
                f2 = 1.0f;
                f5 = 0.0f;
            }
            if (f != 0.0f) {
                canvas.drawLine(0.0f, 0.0f, 0.0f, this.side * f, this.paint);
            }
            if (f3 != 0.0f) {
                canvas.drawLine((-this.side) * f3, 0.0f, 0.0f, 0.0f, this.paint);
            }
            if (f2 != 0.0f) {
                canvas.drawLine(0.0f, (-this.side) * f2, 0.0f, 0.0f, this.paint);
            }
            if (f5 != 1.0f) {
                int i = this.side;
                canvas.drawLine(i * f5, 0.0f, i, 0.0f, this.paint);
            }
            canvas.restore();
            int iCenterX = getBounds().centerX();
            int iCenterY = getBounds().centerY();
            RectF rectF = this.rect;
            int i2 = this.side;
            rectF.set(iCenterX - i2, iCenterY - i2, iCenterX + i2, iCenterY + i2);
            RectF rectF2 = this.rect;
            f6 = this.angle;
            float f10 = (f6 >= 360.0f ? f6 - 360.0f : 0.0f) - 45.0f;
            if (f6 < 360.0f) {
                f7 = f6;
            } else {
                f7 = 720.0f - f6;
            }
            canvas.drawArc(rectF2, f10, f7, false, this.paint);
            this.lastFrameTime = jCurrentTimeMillis;
        }
        f = 1.0f - (f9 / 90.0f);
        f3 = 1.0f;
        f2 = 1.0f;
        f5 = 0.0f;
        if (f != 0.0f) {
            canvas.drawLine(0.0f, 0.0f, 0.0f, this.side * f, this.paint);
        }
        if (f3 != 0.0f) {
            canvas.drawLine((-this.side) * f3, 0.0f, 0.0f, 0.0f, this.paint);
        }
        if (f2 != 0.0f) {
            canvas.drawLine(0.0f, (-this.side) * f2, 0.0f, 0.0f, this.paint);
        }
        if (f5 != 1.0f) {
            int i3 = this.side;
            canvas.drawLine(i3 * f5, 0.0f, i3, 0.0f, this.paint);
        }
        canvas.restore();
        int iCenterX2 = getBounds().centerX();
        int iCenterY2 = getBounds().centerY();
        RectF rectF3 = this.rect;
        int i4 = this.side;
        rectF3.set(iCenterX2 - i4, iCenterY2 - i4, iCenterX2 + i4, iCenterY2 + i4);
        RectF rectF4 = this.rect;
        f6 = this.angle;
        float f11 = (f6 >= 360.0f ? f6 - 360.0f : 0.0f) - 45.0f;
        if (f6 < 360.0f) {
            f7 = f6;
        } else {
            f7 = 720.0f - f6;
        }
        canvas.drawArc(rectF4, f11, f7, false, this.paint);
        this.lastFrameTime = jCurrentTimeMillis;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return AndroidUtilities.dp(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return AndroidUtilities.dp(24.0f);
    }
}
