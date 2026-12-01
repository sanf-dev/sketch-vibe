package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class SearchBinding implements ViewBinding {

    @NonNull
    public final CardView cardviewSearch;

    @NonNull
    public final ChipGroup chipFilters;

    @NonNull
    public final Chip chipProjects;

    @NonNull
    public final EditText edittextSearch;

    @NonNull
    public final ImageView imgBack;

    @NonNull
    public final ImageView imgFilter;

    @NonNull
    public final ImageView imgSearch;

    @NonNull
    public final LinearLayout linearChips;

    @NonNull
    public final FrameLayout linearMain;

    @NonNull
    public final LinearLayout linearsearch;

    @NonNull
    private final LinearLayout rootView;

    private SearchBinding(@NonNull LinearLayout linearLayout, @NonNull CardView cardView, @NonNull ChipGroup chipGroup, @NonNull Chip chip, @NonNull EditText editText, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout2, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.cardviewSearch = cardView;
        this.chipFilters = chipGroup;
        this.chipProjects = chip;
        this.edittextSearch = editText;
        this.imgBack = imageView;
        this.imgFilter = imageView2;
        this.imgSearch = imageView3;
        this.linearChips = linearLayout2;
        this.linearMain = frameLayout;
        this.linearsearch = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static SearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.search, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static SearchBinding bind(@NonNull View view) {
        int i = R.id.cardview_search;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.cardview_search);
        if (cardView != null) {
            i = R.id.chip_filters;
            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, R.id.chip_filters);
            if (chipGroup != null) {
                i = R.id.chip_projects;
                Chip chip = (Chip) ViewBindings.findChildViewById(view, R.id.chip_projects);
                if (chip != null) {
                    i = R.id.edittext_search;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.edittext_search);
                    if (editText != null) {
                        i = R.id.img_back;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.img_back);
                        if (imageView != null) {
                            i = R.id.img_filter;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_filter);
                            if (imageView2 != null) {
                                i = R.id.img_search;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_search);
                                if (imageView3 != null) {
                                    i = R.id.linear_chips;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_chips);
                                    if (linearLayout != null) {
                                        i = R.id.linear_main;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.linear_main);
                                        if (frameLayout != null) {
                                            i = R.id.linearsearch;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearsearch);
                                            if (linearLayout2 != null) {
                                                return new SearchBinding((LinearLayout) view, cardView, chipGroup, chip, editText, imageView, imageView2, imageView3, linearLayout, frameLayout, linearLayout2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
