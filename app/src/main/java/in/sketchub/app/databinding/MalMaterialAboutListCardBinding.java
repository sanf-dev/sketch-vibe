package in.sketchub.app.databinding;

import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class MalMaterialAboutListCardBinding implements ViewBinding {

    @NonNull
    public final RecyclerView malCardRecyclerview;

    @NonNull
    public final MaterialCardView malListCard;

    @NonNull
    public final FontTextView malListCardTitle;

    @NonNull
    private final MaterialCardView rootView;

    private MalMaterialAboutListCardBinding(@NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull MaterialCardView materialCardView2, @NonNull FontTextView fontTextView) {
        this.rootView = materialCardView;
        this.malCardRecyclerview = recyclerView;
        this.malListCard = materialCardView2;
        this.malListCardTitle = fontTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    @NonNull
    public static MalMaterialAboutListCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MalMaterialAboutListCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mal_material_about_list_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static MalMaterialAboutListCardBinding bind(@NonNull View view) {
        int i = R.id.mal_card_recyclerview;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.mal_card_recyclerview);
        if (recyclerView != null) {
            MaterialCardView materialCardView = (MaterialCardView) view;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.mal_list_card_title);
            if (fontTextView != null) {
                return new MalMaterialAboutListCardBinding(materialCardView, recyclerView, materialCardView, fontTextView);
            }
            i = R.id.mal_list_card_title;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
