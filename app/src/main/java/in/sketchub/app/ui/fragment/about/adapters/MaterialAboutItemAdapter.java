package in.sketchub.app.ui.fragment.about.adapters;

import android.content.Context;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import in.sketchub.app.ui.fragment.about.holders.MaterialAboutItemViewHolder;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutItem;
import in.sketchub.app.ui.fragment.about.util.DefaultViewTypeManager;
import in.sketchub.app.ui.fragment.about.util.ViewTypeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialAboutItemAdapter extends RecyclerView.Adapter<MaterialAboutItemViewHolder> {
    public static final DiffUtil.ItemCallback<MaterialAboutItem> DIFF_CALLBACK = new DiffUtil.ItemCallback<MaterialAboutItem>() { // from class: in.sketchub.app.ui.fragment.about.adapters.MaterialAboutItemAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(MaterialAboutItem materialAboutItem, MaterialAboutItem materialAboutItem2) {
            return materialAboutItem.getId().equals(materialAboutItem2.getId());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(MaterialAboutItem materialAboutItem, MaterialAboutItem materialAboutItem2) {
            return materialAboutItem.getDetailString().equals(materialAboutItem2.getDetailString());
        }
    };
    private Context context;
    private final AsyncListDiffer<MaterialAboutItem> differ = new AsyncListDiffer<>(this, DIFF_CALLBACK);
    private final ViewTypeManager viewTypeManager;

    MaterialAboutItemAdapter() {
        setHasStableIds(true);
        this.viewTypeManager = new DefaultViewTypeManager();
    }

    MaterialAboutItemAdapter(ViewTypeManager viewTypeManager) {
        setHasStableIds(true);
        this.viewTypeManager = viewTypeManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public MaterialAboutItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.context = viewGroup.getContext();
        if (!(viewGroup instanceof RecyclerView)) {
            throw new RuntimeException("Not bound to RecyclerView");
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.viewTypeManager.getLayout(i), viewGroup, false);
        viewInflate.setFocusable(true);
        return this.viewTypeManager.getViewHolder(i, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(MaterialAboutItemViewHolder materialAboutItemViewHolder, int i) {
        this.viewTypeManager.setupItem(getItemViewType(i), materialAboutItemViewHolder, this.differ.getCurrentList().get(i), this.context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return UUID.fromString(this.differ.getCurrentList().get(i).getId()).getMostSignificantBits() & Long.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.differ.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.differ.getCurrentList().get(i).getType();
    }

    public List<MaterialAboutItem> getData() {
        return this.differ.getCurrentList();
    }

    public void setData(ArrayList<MaterialAboutItem> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<MaterialAboutItem> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().clone());
        }
        this.differ.submitList(arrayList2);
    }
}
