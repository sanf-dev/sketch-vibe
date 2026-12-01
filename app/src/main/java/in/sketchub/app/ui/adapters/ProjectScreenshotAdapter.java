package in.sketchub.app.ui.adapters;

import androidx.recyclerview.widget.RecyclerView;
import android.view.ViewGroup;
import in.sketchub.app.ui.cells.ProjectScreenshotCell;
import in.sketchub.app.ui.components.RecyclerListView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ProjectScreenshotAdapter extends RecyclerListView.SelectionAdapter {
    private final ArrayList<String> data;

    @Override // in.sketchub.app.ui.components.RecyclerListView.SelectionAdapter
    public boolean isEnabled(RecyclerView.ViewHolder viewHolder) {
        return false;
    }

    public ProjectScreenshotAdapter(ArrayList<String> arrayList) {
        this.data = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new RecyclerListView.Holder(new ProjectScreenshotCell(viewGroup.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((ProjectScreenshotCell) viewHolder.itemView).setImage(this.data.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
