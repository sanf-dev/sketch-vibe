package android.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManagerFixed extends GridLayoutManager {
    private ArrayList<View> additionalViews;
    private boolean canScrollVertically;

    protected boolean hasSiblingChild(int i) {
        return false;
    }

    public boolean shouldLayoutChildFromOpositeSide(View view) {
        return false;
    }

    public GridLayoutManagerFixed(Context context, int i) {
        super(context, i);
        this.additionalViews = new ArrayList<>(4);
        this.canScrollVertically = true;
    }

    public GridLayoutManagerFixed(Context context, int i, int i2, boolean z) {
        super(context, i, i2, z);
        this.additionalViews = new ArrayList<>(4);
        this.canScrollVertically = true;
    }

    public void setCanScrollVertically(boolean z) {
        this.canScrollVertically = z;
    }

    @Override // android.recyclerview.widget.LinearLayoutManager, android.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.canScrollVertically;
    }

    @Override // android.recyclerview.widget.LinearLayoutManager
    protected void recycleViewsFromStart(RecyclerView.Recycler recycler, int i, int i2) {
        if (i < 0) {
            return;
        }
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (this.mOrientationHelper.getDecoratedEnd(childAt) > i || this.mOrientationHelper.getTransformedEndWithDecoration(childAt) > i) {
                    recycleChildren(recycler, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = childCount - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            if (childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt2.getLayoutParams())).bottomMargin > i || childAt2.getTop() + childAt2.getHeight() > i) {
                recycleChildren(recycler, i4, i5);
                return;
            }
        }
    }

    @Override // android.recyclerview.widget.GridLayoutManager
    protected int[] calculateItemBorders(int[] iArr, int i, int i2) {
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        iArr[0] = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            iArr[i3] = (int) Math.ceil((i3 / i) * i2);
        }
        return iArr;
    }

    @Override // android.recyclerview.widget.GridLayoutManager
    protected void measureChild(View view, int i, boolean z) {
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.mDecorInsets;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        measureChildWithDecorationsAndMargin(view, RecyclerView.LayoutManager.getChildMeasureSpec(this.mCachedBorders[layoutParams.mSpanSize], i, rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getHeightMode(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x018f A[PHI: r2
  0x018f: PHI (r2v15 int) = (r2v1 int), (r2v26 int) binds: [B:81:0x018d, B:76:0x0184] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0193  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    @Override // android.recyclerview.widget.GridLayoutManager, android.recyclerview.widget.LinearLayoutManager
    void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
        int i;
        int i2;
        int i3;
        int i4;
        int width;
        int width2;
        int i5;
        int i6;
        int i7;
        GridLayoutManager.LayoutParams layoutParams;
        int decoratedMeasurementInOther;
        int i8;
        int i9;
        View next;
        RecyclerView.Recycler recycler2 = recycler;
        int modeInOther = this.mOrientationHelper.getModeInOther();
        ?? r12 = 0;
        ?? r13 = 1;
        boolean z = layoutState.mItemDirection == 1;
        layoutChunkResult.mConsumed = 0;
        int i10 = layoutState.mCurrentPosition;
        int i11 = -1;
        if (layoutState.mLayoutDirection != -1 && hasSiblingChild(i10) && findViewByPosition(layoutState.mCurrentPosition + 1) == null) {
            if (hasSiblingChild(layoutState.mCurrentPosition + 1)) {
                layoutState.mCurrentPosition += 3;
            } else {
                layoutState.mCurrentPosition += 2;
            }
            int i12 = layoutState.mCurrentPosition;
            for (int i13 = i12; i13 > i10; i13--) {
                View next2 = layoutState.next(recycler2);
                this.additionalViews.add(next2);
                if (i13 != i12) {
                    calculateItemDecorationsForChild(next2, this.mDecorInsets);
                    measureChild(next2, modeInOther, false);
                    int decoratedMeasurement = this.mOrientationHelper.getDecoratedMeasurement(next2);
                    layoutState.mOffset -= decoratedMeasurement;
                    layoutState.mAvailable += decoratedMeasurement;
                }
            }
            layoutState.mCurrentPosition = i12;
        }
        int i14 = 1;
        while (i14 != 0) {
            int spanSize = this.mSpanCount;
            int i15 = (this.additionalViews.isEmpty() ? 1 : 0) ^ r13;
            int i16 = 0;
            while (i16 < this.mSpanCount && layoutState.hasMore(state) && spanSize > 0) {
                int i17 = layoutState.mCurrentPosition;
                spanSize -= getSpanSize(recycler2, state, i17);
                if (spanSize < 0) {
                    break;
                }
                if (!this.additionalViews.isEmpty()) {
                    next = this.additionalViews.get(r12);
                    this.additionalViews.remove((int) r12);
                    layoutState.mCurrentPosition -= r13;
                } else {
                    next = layoutState.next(recycler2);
                }
                if (next == null) {
                    break;
                }
                this.mSet[i16] = next;
                i16++;
                if (layoutState.mLayoutDirection == i11 && spanSize <= 0 && hasSiblingChild(i17)) {
                    i15 = 1;
                }
            }
            if (i16 == 0) {
                layoutChunkResult.mFinished = r13;
                return;
            }
            float f = 0.0f;
            assignSpans(recycler2, state, i16, z);
            int i18 = 0;
            for (int i19 = 0; i19 < i16; i19++) {
                View view = this.mSet[i19];
                if (layoutState.mScrapList == null) {
                    if (z) {
                        addView(view);
                    } else {
                        addView(view, r12);
                    }
                } else if (z) {
                    addDisappearingView(view);
                } else {
                    addDisappearingView(view, r12);
                }
                calculateItemDecorationsForChild(view, this.mDecorInsets);
                measureChild(view, modeInOther, (boolean) r12);
                int decoratedMeasurement2 = this.mOrientationHelper.getDecoratedMeasurement(view);
                if (decoratedMeasurement2 > i18) {
                    i18 = decoratedMeasurement2;
                }
                float decoratedMeasurementInOther2 = (this.mOrientationHelper.getDecoratedMeasurementInOther(view) * 1.0f) / ((GridLayoutManager.LayoutParams) view.getLayoutParams()).mSpanSize;
                if (decoratedMeasurementInOther2 > f) {
                    f = decoratedMeasurementInOther2;
                }
            }
            for (int i20 = 0; i20 < i16; i20++) {
                View view2 = this.mSet[i20];
                if (this.mOrientationHelper.getDecoratedMeasurement(view2) != i18) {
                    GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) view2.getLayoutParams();
                    Rect rect = layoutParams2.mDecorInsets;
                    measureChildWithDecorationsAndMargin(view2, RecyclerView.LayoutManager.getChildMeasureSpec(this.mCachedBorders[layoutParams2.mSpanSize], BasicMeasure.EXACTLY, rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).width, false), View.MeasureSpec.makeMeasureSpec(i18 - (((rect.top + rect.bottom) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin), BasicMeasure.EXACTLY), true);
                }
            }
            boolean zShouldLayoutChildFromOpositeSide = shouldLayoutChildFromOpositeSide(this.mSet[0]);
            if (zShouldLayoutChildFromOpositeSide) {
                i = -1;
                if (layoutState.mLayoutDirection == -1) {
                    if (layoutState.mLayoutDirection == i) {
                        int i21 = layoutState.mOffset - layoutChunkResult.mConsumed;
                        i5 = i21;
                        i6 = i21 - i18;
                        width2 = 0;
                    } else {
                        int i22 = layoutChunkResult.mConsumed + layoutState.mOffset;
                        width2 = getWidth();
                        i5 = i22 + i18;
                        i6 = i22;
                    }
                    i7 = i16 - 1;
                    while (i7 >= 0) {
                        View view3 = this.mSet[i7];
                        layoutParams = (GridLayoutManager.LayoutParams) view3.getLayoutParams();
                        decoratedMeasurementInOther = this.mOrientationHelper.getDecoratedMeasurementInOther(view3);
                        if (layoutState.mLayoutDirection == 1) {
                            width2 -= decoratedMeasurementInOther;
                        }
                        i8 = width2;
                        i9 = i8 + decoratedMeasurementInOther;
                        int i23 = i18;
                        layoutDecoratedWithMargins(view3, i8, i6, i9, i5);
                        if (layoutState.mLayoutDirection == -1) {
                            width2 = i9;
                        } else {
                            width2 = i8;
                        }
                        if (!layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                            layoutChunkResult.mIgnoreConsumed = true;
                        }
                        layoutChunkResult.mFocusable |= view3.hasFocusable();
                        i7--;
                        i18 = i23;
                    }
                    i2 = i18;
                }
                layoutChunkResult.mConsumed += i2;
                Arrays.fill(this.mSet, (Object) null);
                recycler2 = recycler;
                i14 = i15;
                r12 = 0;
                r13 = 1;
                i11 = -1;
            } else {
                i = -1;
            }
            if (!zShouldLayoutChildFromOpositeSide && layoutState.mLayoutDirection == 1) {
                if (layoutState.mLayoutDirection == i) {
                    int i24 = layoutState.mOffset - layoutChunkResult.mConsumed;
                    i5 = i24;
                    i6 = i24 - i18;
                    width2 = 0;
                } else {
                    int i25 = layoutChunkResult.mConsumed + layoutState.mOffset;
                    width2 = getWidth();
                    i5 = i25 + i18;
                    i6 = i25;
                }
                i7 = i16 - 1;
                while (i7 >= 0) {
                    View view4 = this.mSet[i7];
                    layoutParams = (GridLayoutManager.LayoutParams) view4.getLayoutParams();
                    decoratedMeasurementInOther = this.mOrientationHelper.getDecoratedMeasurementInOther(view4);
                    if (layoutState.mLayoutDirection == 1) {
                        width2 -= decoratedMeasurementInOther;
                    }
                    i8 = width2;
                    i9 = i8 + decoratedMeasurementInOther;
                    int i26 = i18;
                    layoutDecoratedWithMargins(view4, i8, i6, i9, i5);
                    if (layoutState.mLayoutDirection == -1) {
                        width2 = i9;
                    } else {
                        width2 = i8;
                    }
                    if (!layoutParams.isItemRemoved()) {
                        layoutChunkResult.mIgnoreConsumed = true;
                    } else {
                        layoutChunkResult.mIgnoreConsumed = true;
                    }
                    layoutChunkResult.mFocusable |= view4.hasFocusable();
                    i7--;
                    i18 = i26;
                }
                i2 = i18;
            } else {
                i2 = i18;
                if (layoutState.mLayoutDirection == -1) {
                    int i27 = layoutState.mOffset - layoutChunkResult.mConsumed;
                    width = getWidth();
                    i3 = i27;
                    i4 = i27 - i2;
                } else {
                    int i28 = layoutChunkResult.mConsumed + layoutState.mOffset;
                    i3 = i28 + i2;
                    i4 = i28;
                    width = 0;
                }
                int i29 = 0;
                while (i29 < i16) {
                    View view5 = this.mSet[i29];
                    GridLayoutManager.LayoutParams layoutParams3 = (GridLayoutManager.LayoutParams) view5.getLayoutParams();
                    int decoratedMeasurementInOther3 = this.mOrientationHelper.getDecoratedMeasurementInOther(view5);
                    if (layoutState.mLayoutDirection == -1) {
                        width -= decoratedMeasurementInOther3;
                    }
                    int i30 = width;
                    int i31 = i30 + decoratedMeasurementInOther3;
                    int i32 = i16;
                    layoutDecoratedWithMargins(view5, i30, i4, i31, i3);
                    width = layoutState.mLayoutDirection != -1 ? i31 : i30;
                    if (layoutParams3.isItemRemoved() || layoutParams3.isItemChanged()) {
                        layoutChunkResult.mIgnoreConsumed = true;
                    }
                    layoutChunkResult.mFocusable |= view5.hasFocusable();
                    i29++;
                    i16 = i32;
                }
            }
            layoutChunkResult.mConsumed += i2;
            Arrays.fill(this.mSet, (Object) null);
            recycler2 = recycler;
            i14 = i15;
            r12 = 0;
            r13 = 1;
            i11 = -1;
        }
    }
}
