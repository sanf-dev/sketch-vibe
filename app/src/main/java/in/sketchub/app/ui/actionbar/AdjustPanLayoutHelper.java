package in.sketchub.app.ui.actionbar;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import in.sketchub.app.ui.components.CubicBezierInterpolator;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.NotificationCenter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AdjustPanLayoutHelper {
    public static final long keyboardDuration = 250;
    public static final Interpolator keyboardInterpolator = CubicBezierInterpolator.DEFAULT;
    private boolean animationInProgress;
    ValueAnimator animator;
    boolean checkHierarchyHeight;
    private ViewGroup contentView;
    protected float keyboardSize;
    int notificationsIndex;
    private final View parent;
    View parentForListener;
    private View resizableView;
    private View resizableViewToSet;
    int previousHeight = -1;
    int previousContentHeight = -1;
    int previousStartOffset = -1;
    ArrayList<View> viewsToHeightSet = new ArrayList<>();
    ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: in.sketchub.app.ui.actionbar.AdjustPanLayoutHelper.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int height = AdjustPanLayoutHelper.this.parent.getHeight();
            int iStartOffset = height - AdjustPanLayoutHelper.this.startOffset();
            AdjustPanLayoutHelper adjustPanLayoutHelper = AdjustPanLayoutHelper.this;
            int i = adjustPanLayoutHelper.previousHeight;
            if (iStartOffset == i - adjustPanLayoutHelper.previousStartOffset || height == i || adjustPanLayoutHelper.animator != null) {
                if (adjustPanLayoutHelper.animator == null) {
                    adjustPanLayoutHelper.previousHeight = height;
                    adjustPanLayoutHelper.previousContentHeight = adjustPanLayoutHelper.contentView.getHeight();
                    AdjustPanLayoutHelper adjustPanLayoutHelper2 = AdjustPanLayoutHelper.this;
                    adjustPanLayoutHelper2.previousStartOffset = adjustPanLayoutHelper2.startOffset();
                }
                return true;
            }
            if (!adjustPanLayoutHelper.heightAnimationEnabled() || Math.abs(AdjustPanLayoutHelper.this.previousHeight - height) < AndroidUtilities.dp(20.0f)) {
                AdjustPanLayoutHelper adjustPanLayoutHelper3 = AdjustPanLayoutHelper.this;
                adjustPanLayoutHelper3.previousHeight = height;
                adjustPanLayoutHelper3.previousContentHeight = adjustPanLayoutHelper3.contentView.getHeight();
                AdjustPanLayoutHelper adjustPanLayoutHelper4 = AdjustPanLayoutHelper.this;
                adjustPanLayoutHelper4.previousStartOffset = adjustPanLayoutHelper4.startOffset();
                return true;
            }
            AdjustPanLayoutHelper adjustPanLayoutHelper5 = AdjustPanLayoutHelper.this;
            if (adjustPanLayoutHelper5.previousHeight != -1 && adjustPanLayoutHelper5.previousContentHeight == adjustPanLayoutHelper5.contentView.getHeight()) {
                boolean z = height < AdjustPanLayoutHelper.this.contentView.getBottom();
                AdjustPanLayoutHelper adjustPanLayoutHelper6 = AdjustPanLayoutHelper.this;
                adjustPanLayoutHelper6.animateHeight(adjustPanLayoutHelper6.previousHeight, height, z);
                AdjustPanLayoutHelper adjustPanLayoutHelper7 = AdjustPanLayoutHelper.this;
                adjustPanLayoutHelper7.previousHeight = height;
                adjustPanLayoutHelper7.previousContentHeight = adjustPanLayoutHelper7.contentView.getHeight();
                AdjustPanLayoutHelper adjustPanLayoutHelper8 = AdjustPanLayoutHelper.this;
                adjustPanLayoutHelper8.previousStartOffset = adjustPanLayoutHelper8.startOffset();
                return false;
            }
            AdjustPanLayoutHelper adjustPanLayoutHelper9 = AdjustPanLayoutHelper.this;
            adjustPanLayoutHelper9.previousHeight = height;
            adjustPanLayoutHelper9.previousContentHeight = adjustPanLayoutHelper9.contentView.getHeight();
            AdjustPanLayoutHelper adjustPanLayoutHelper10 = AdjustPanLayoutHelper.this;
            adjustPanLayoutHelper10.previousStartOffset = adjustPanLayoutHelper10.startOffset();
            return false;
        }
    };

    protected boolean heightAnimationEnabled() {
        return true;
    }

    protected void onPanTranslationUpdate(float f, float f2, boolean z) {
    }

    protected void onTransitionEnd() {
    }

    protected void onTransitionStart(boolean z, int i) {
    }

    protected int startOffset() {
        return 0;
    }

    public AdjustPanLayoutHelper(View view) {
        this.parent = view;
        onAttach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateHeight(int i, int i2, final boolean z) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int iStartOffset = startOffset();
        getViewsToSetHeight(this.parent);
        int height = 0;
        if (this.checkHierarchyHeight) {
            Object parent = this.parent.getParent();
            if (parent instanceof View) {
                height = ((View) parent).getHeight() - i2;
            }
        }
        setViewHeight(Math.max(i, height + i2));
        this.resizableView.requestLayout();
        onTransitionStart(z, i2);
        float f = i2 - i;
        this.keyboardSize = Math.abs(f);
        float f2 = 0.0f;
        if (i2 > i) {
            float f3 = f - iStartOffset;
            float f4 = -f3;
            this.parent.setTranslationY(f4);
            onPanTranslationUpdate(f3, 1.0f, z);
            this.animator = ValueAnimator.ofFloat(1.0f, 0.0f);
            f = f4;
        } else {
            this.parent.setTranslationY(this.previousStartOffset);
            onPanTranslationUpdate(-this.previousStartOffset, 0.0f, z);
            f2 = -this.previousStartOffset;
            this.animator = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        final float fFinal = f;
        final float f2Final = f2;
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.sketchub.app.ui.actionbar.AdjustPanLayoutHelper$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                lambda$animateHeight$0(fFinal, f2Final, z, valueAnimator2);
            }
        });
        this.animationInProgress = true;
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: in.sketchub.app.ui.actionbar.AdjustPanLayoutHelper.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AdjustPanLayoutHelper.this.animationInProgress = false;
                NotificationCenter.getInstance().onAnimationFinish(AdjustPanLayoutHelper.this.notificationsIndex);
                AdjustPanLayoutHelper adjustPanLayoutHelper = AdjustPanLayoutHelper.this;
                adjustPanLayoutHelper.animator = null;
                adjustPanLayoutHelper.setViewHeight(-1);
                AdjustPanLayoutHelper.this.viewsToHeightSet.clear();
                AdjustPanLayoutHelper.this.resizableView.requestLayout();
                AdjustPanLayoutHelper adjustPanLayoutHelper2 = AdjustPanLayoutHelper.this;
                boolean z2 = z;
                adjustPanLayoutHelper2.onPanTranslationUpdate(0.0f, z2 ? 1.0f : 0.0f, z2);
                AdjustPanLayoutHelper.this.parent.setTranslationY(0.0f);
                AdjustPanLayoutHelper.this.onTransitionEnd();
            }
        });
        this.animator.setDuration(220L);
        this.animator.setInterpolator(CubicBezierInterpolator.DEFAULT);
        this.notificationsIndex = NotificationCenter.getInstance().setAnimationInProgress(this.notificationsIndex, null);
        this.animator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateHeight$0(float f, float f2, boolean z, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f3 = (int) ((f * fFloatValue) + (f2 * (1.0f - fFloatValue)));
        this.parent.setTranslationY(f3);
        onPanTranslationUpdate(-f3, fFloatValue, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setViewHeight(int i) {
        for (int i2 = 0; i2 < this.viewsToHeightSet.size(); i2++) {
            this.viewsToHeightSet.get(i2).getLayoutParams().height = i;
            this.viewsToHeightSet.get(i2).requestLayout();
        }
    }

    private void getViewsToSetHeight(View view) {
        this.viewsToHeightSet.clear();
        while (view != null) {
            this.viewsToHeightSet.add(view);
            if (view == this.resizableView) {
                return;
            } else {
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
        }
    }

    public void onAttach() {
        onDetach();
        Activity activity = getActivity(this.parent.getContext());
        if (activity != null) {
            this.contentView = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView()).findViewById(R.id.content);
        }
        View viewFindResizableView = findResizableView(this.parent);
        this.resizableView = viewFindResizableView;
        if (viewFindResizableView != null) {
            this.parentForListener = viewFindResizableView;
            viewFindResizableView.getViewTreeObserver().addOnPreDrawListener(this.onPreDrawListener);
        }
    }

    private Activity getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return getActivity(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    private View findResizableView(View view) {
        View view2 = this.resizableViewToSet;
        if (view2 != null) {
            return view2;
        }
        while (view != null) {
            if (!(view.getParent() instanceof DrawerLayoutContainer)) {
                if (!(view.getParent() instanceof View)) {
                    break;
                }
                view = (View) view.getParent();
            } else {
                return view;
            }
        }
        return null;
    }

    public void onDetach() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View view = this.parentForListener;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.onPreDrawListener);
            this.parentForListener = null;
        }
    }

    public void setResizableView(FrameLayout frameLayout) {
        this.resizableViewToSet = frameLayout;
    }

    public boolean animationInProgress() {
        return this.animationInProgress;
    }

    public void setCheckHierarchyHeight(boolean z) {
        this.checkHierarchyHeight = z;
    }
}
