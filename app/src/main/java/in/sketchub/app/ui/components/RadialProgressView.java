package in.sketchub.app.ui.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Keep;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.utils.AndroidUtilities;

/* JADX INFO: loaded from: classes2.dex */
public class RadialProgressView extends View {
    private static final float risingTime = 500.0f;
    private static final float rotationTime = 2000.0f;
    private final AccelerateInterpolator accelerateInterpolator;
    private float animatedProgress;
    private final RectF cicleRect;
    private float currentCircleLength;
    private float currentProgress;
    private float currentProgressTime;
    private final DecelerateInterpolator decelerateInterpolator;
    private long lastUpdateTime;
    private boolean noProgress;
    private float progressAnimationStart;
    private int progressColor;
    private final Paint progressPaint;
    private int progressTime;
    private float radOffset;
    private boolean risingCircleLength;
    private int size;
    private boolean useSelfAlpha;

    public RadialProgressView(Context context) {
        super(context);
        this.cicleRect = new RectF();
        this.noProgress = true;
        this.size = AndroidUtilities.dp(40.0f);
        this.progressColor = Theme.getColor(Theme.key_progressCircle);
        this.decelerateInterpolator = new DecelerateInterpolator();
        this.accelerateInterpolator = new AccelerateInterpolator();
        Paint paint = new Paint(1);
        this.progressPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(AndroidUtilities.dp(3.0f));
        paint.setColor(this.progressColor);
    }

    public void setUseSelfAlpha(boolean z) {
        this.useSelfAlpha = z;
    }

    @Override // android.view.View
    @Keep
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (this.useSelfAlpha) {
            Drawable background = getBackground();
            int i = (int) (f * 255.0f);
            if (background != null) {
                background.setAlpha(i);
            }
            this.progressPaint.setAlpha(i);
        }
    }

    public void setNoProgress(boolean z) {
        this.noProgress = z;
    }

    public void setProgress(float f) {
        this.currentProgress = f;
        if (this.animatedProgress > f) {
            this.animatedProgress = f;
        }
        this.progressAnimationStart = this.animatedProgress;
        this.currentProgress = f;
        this.progressTime = 0;
    }

    private void updateAnimation() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.lastUpdateTime;
        if (j > 17) {
            j = 17;
        }
        this.lastUpdateTime = jCurrentTimeMillis;
        float f = this.radOffset + ((360 * j) / rotationTime);
        this.radOffset = f;
        this.radOffset = f - (((int) (f / 360.0f)) * 360);
        if (this.noProgress) {
            float f2 = this.currentProgressTime + j;
            this.currentProgressTime = f2;
            if (f2 >= risingTime) {
                this.currentProgressTime = risingTime;
            }
            if (this.risingCircleLength) {
                this.currentCircleLength = (this.accelerateInterpolator.getInterpolation(this.currentProgressTime / risingTime) * 266.0f) + 4.0f;
            } else {
                this.currentCircleLength = 4.0f - ((1.0f - this.decelerateInterpolator.getInterpolation(this.currentProgressTime / risingTime)) * 270.0f);
            }
            if (this.currentProgressTime == risingTime) {
                boolean z = this.risingCircleLength;
                if (z) {
                    this.radOffset += 270.0f;
                    this.currentCircleLength = -266.0f;
                }
                this.risingCircleLength = !z;
                this.currentProgressTime = 0.0f;
            }
        } else {
            float f3 = this.currentProgress;
            float f4 = this.progressAnimationStart;
            float f5 = f3 - f4;
            if (f5 > 0.0f) {
                int i = (int) (((long) this.progressTime) + j);
                this.progressTime = i;
                if (i >= 200.0f) {
                    this.progressAnimationStart = f3;
                    this.animatedProgress = f3;
                    this.progressTime = 0;
                } else {
                    this.animatedProgress = f4 + (f5 * AndroidUtilities.decelerateInterpolator.getInterpolation(i / 200.0f));
                }
            }
            this.currentCircleLength = Math.max(4.0f, this.animatedProgress * 360.0f);
        }
        invalidate();
    }

    public void setSize(int i) {
        this.size = i;
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.progressPaint.setStrokeWidth(AndroidUtilities.dp(f));
    }

    public void setProgressColor(int i) {
        this.progressColor = i;
        this.progressPaint.setColor(i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int measuredWidth = (getMeasuredWidth() - this.size) / 2;
        int measuredHeight = getMeasuredHeight();
        int i = this.size;
        int i2 = (measuredHeight - i) / 2;
        this.cicleRect.set(measuredWidth, i2, measuredWidth + i, i2 + i);
        canvas.drawArc(this.cicleRect, this.radOffset, this.currentCircleLength, false, this.progressPaint);
        updateAnimation();
    }
}
