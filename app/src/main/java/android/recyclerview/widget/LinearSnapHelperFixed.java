package android.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class LinearSnapHelperFixed extends LinearSnapHelper {
    @Override // android.recyclerview.widget.LinearSnapHelper, android.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof LinearLayoutManager) || needToDoSnap((LinearLayoutManager) layoutManager)) {
            return super.findSnapView(layoutManager);
        }
        return null;
    }

    public boolean needToDoSnap(LinearLayoutManager linearLayoutManager) {
        return (linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) ? false : true;
    }
}
