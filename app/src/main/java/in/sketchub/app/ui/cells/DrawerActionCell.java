package in.sketchub.app.ui.cells;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.content.res.ResourcesCompat;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.ui.components.LayoutHelper;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.FileLog;

/* JADX INFO: loaded from: classes2.dex */
public class DrawerActionCell extends FrameLayout {
    private final RectF rect;
    private final TextView textView;

    public DrawerActionCell(Context context) {
        super(context);
        this.rect = new RectF();
        TextView textView = new TextView(context);
        this.textView = textView;
        textView.setTextColor(Theme.getColor("drawerTextColor"));
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(AndroidUtilities.getTypeface("fonts/opensans_regular.ttf"));
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setCompoundDrawablePadding(AndroidUtilities.dp(29.0f));
        addView(textView, LayoutHelper.createFrame(-1, -1.0f, 51, 19.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(48.0f), BasicMeasure.EXACTLY));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.textView.setTextColor(Theme.getColor("drawerTextColor"));
    }

    public void setTextAndIcon(String str, int i) {
        try {
            this.textView.setText(str);
            Drawable drawableMutate = ResourcesCompat.getDrawable(getResources(), i, null).mutate();
            drawableMutate.setBounds(0, 0, AndroidUtilities.dp(24.0f), AndroidUtilities.dp(24.0f));
            drawableMutate.setColorFilter(new PorterDuffColorFilter(Theme.getColor("drawerImageColor"), PorterDuff.Mode.SRC_ATOP));
            this.textView.setCompoundDrawables(drawableMutate, null, null, null);
        } catch (Throwable th) {
            FileLog.e(th);
        }
    }
}
