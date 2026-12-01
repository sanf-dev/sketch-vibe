package in.sketchub.app.ui.fragment.about.adapters;

import android.content.Context;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import in.sketchub.app.R;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.ui.fragment.about.model.MaterialAboutCard;
import in.sketchub.app.ui.fragment.about.util.DefaultViewTypeManager;
import in.sketchub.app.ui.fragment.about.util.ViewTypeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialAboutListAdapter extends RecyclerView.Adapter<MaterialAboutListAdapter.MaterialAboutListViewHolder> {
    public static final DiffUtil.ItemCallback<MaterialAboutCard> DIFF_CALLBACK = new DiffUtil.ItemCallback<MaterialAboutCard>() { // from class: in.sketchub.app.ui.fragment.about.adapters.MaterialAboutListAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(MaterialAboutCard materialAboutCard, MaterialAboutCard materialAboutCard2) {
            return materialAboutCard.getId().equals(materialAboutCard2.getId());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(MaterialAboutCard materialAboutCard, MaterialAboutCard materialAboutCard2) {
            boolean zEquals = materialAboutCard.toString().equals(materialAboutCard2.toString());
            if (materialAboutCard.getItems().size() != materialAboutCard2.getItems().size()) {
                return false;
            }
            for (int i = 0; i < materialAboutCard.getItems().size(); i++) {
                if (!materialAboutCard.getItems().get(i).getDetailString().equals(materialAboutCard2.getItems().get(i).getDetailString())) {
                    return false;
                }
            }
            return zEquals;
        }
    };
    private Context context;
    private final AsyncListDiffer<MaterialAboutCard> differ = new AsyncListDiffer<>(this, DIFF_CALLBACK);
    private final RecyclerView.RecycledViewPool viewPool;
    private final ViewTypeManager viewTypeManager;

    public MaterialAboutListAdapter() {
        setHasStableIds(true);
        this.viewTypeManager = new DefaultViewTypeManager();
        this.viewPool = new RecyclerView.RecycledViewPool();
    }

    public MaterialAboutListAdapter(ViewTypeManager viewTypeManager) {
        setHasStableIds(true);
        this.viewTypeManager = viewTypeManager;
        this.viewPool = new RecyclerView.RecycledViewPool();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MaterialAboutListViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.context = viewGroup.getContext();
        if (viewGroup instanceof RecyclerView) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mal_material_about_list_card, viewGroup, false);
            viewInflate.setFocusable(true);
            return new MaterialAboutListViewHolder(viewInflate, this.viewPool);
        }
        throw new RuntimeException("Not bound to RecyclerView");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(MaterialAboutListViewHolder materialAboutListViewHolder, int i) {
        MaterialAboutCard materialAboutCard = this.differ.getCurrentList().get(i);
        View view = materialAboutListViewHolder.cardView;
        if (view instanceof CardView) {
            CardView cardView = (CardView) view;
            int cardColor = materialAboutCard.getCardColor();
            if (cardColor != 0) {
                cardView.setCardBackgroundColor(cardColor);
            } else {
                cardView.setCardBackgroundColor(cardView.getCardBackgroundColor().getDefaultColor());
            }
        }
        CharSequence title = materialAboutCard.getTitle();
        int titleRes = materialAboutCard.getTitleRes();
        materialAboutListViewHolder.title.setVisibility(0);
        if (title != null) {
            materialAboutListViewHolder.title.setText(title);
        } else if (titleRes != 0) {
            materialAboutListViewHolder.title.setText(titleRes);
        } else {
            materialAboutListViewHolder.title.setVisibility(8);
        }
        int titleColor = materialAboutCard.getTitleColor();
        if (materialAboutListViewHolder.title.getVisibility() == 0) {
            if (titleColor != 0) {
                materialAboutListViewHolder.title.setTextColor(titleColor);
            } else {
                TextView textView = materialAboutListViewHolder.title;
                textView.setTextColor(textView.getTextColors().getDefaultColor());
            }
        }
        View view2 = materialAboutListViewHolder.cardView;
        if (view2 instanceof MaterialCardView) {
            MaterialCardView materialCardView = (MaterialCardView) view2;
            if (materialAboutCard.isOutline()) {
                materialCardView.setStrokeWidth((int) this.context.getResources().getDimension(R.dimen.mal_stroke_width));
                materialCardView.setCardElevation(0.0f);
                materialCardView.setStrokeColor(Theme.getColor("outlineColor"));
            } else {
                materialCardView.setStrokeWidth(0);
                materialCardView.setCardElevation(this.context.getResources().getDimension(R.dimen.mal_card_elevation));
            }
        }
        if (materialAboutCard.getCustomAdapter() != null) {
            materialAboutListViewHolder.useCustomAdapter(materialAboutCard.getCustomAdapter());
        } else {
            materialAboutListViewHolder.useMaterialAboutItemAdapter();
            ((MaterialAboutItemAdapter) materialAboutListViewHolder.adapter).setData(materialAboutCard.getItems());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return UUID.fromString(this.differ.getCurrentList().get(i).getId()).getMostSignificantBits() & Long.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.differ.getCurrentList().size();
    }

    List<MaterialAboutCard> getData() {
        return this.differ.getCurrentList();
    }

    public void setData(ArrayList<MaterialAboutCard> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<MaterialAboutCard> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().m162clone());
        }
        this.differ.submitList(arrayList2);
    }

    class MaterialAboutListViewHolder extends RecyclerView.ViewHolder {
        RecyclerView.Adapter adapter;
        final View cardView;
        final RecyclerView recyclerView;
        final TextView title;
        final RecyclerView.RecycledViewPool viewPool;

        MaterialAboutListViewHolder(View view, RecyclerView.RecycledViewPool recycledViewPool) {
            super(view);
            this.viewPool = recycledViewPool;
            this.cardView = view.findViewById(R.id.mal_list_card);
            this.title = (TextView) view.findViewById(R.id.mal_list_card_title);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.mal_card_recyclerview);
            this.recyclerView = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(MaterialAboutListAdapter.this.context));
            recyclerView.setNestedScrollingEnabled(false);
        }

        public void useMaterialAboutItemAdapter() {
            if (this.adapter instanceof MaterialAboutItemAdapter) {
                return;
            }
            this.adapter = new MaterialAboutItemAdapter(MaterialAboutListAdapter.this.viewTypeManager);
            this.recyclerView.setLayoutManager(new LinearLayoutManager(MaterialAboutListAdapter.this.context));
            this.recyclerView.setRecycledViewPool(this.viewPool);
            this.recyclerView.setAdapter(this.adapter);
        }

        public void useCustomAdapter(RecyclerView.Adapter adapter) {
            RecyclerView.Adapter adapter2 = this.adapter;
            if (adapter2 == null || !adapter2.getClass().isInstance(adapter)) {
                this.recyclerView.setLayoutManager(new LinearLayoutManager(MaterialAboutListAdapter.this.context));
                this.recyclerView.setRecycledViewPool(null);
                this.recyclerView.setAdapter(adapter);
            }
        }
    }
}
