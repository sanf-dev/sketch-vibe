package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class IncludeViewTopBinding implements ViewBinding {

    @NonNull
    public final CardView cardviewHolder;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final LinearLayout linear1;

    @NonNull
    public final LinearLayout linearChips;

    @NonNull
    public final LinearLayout linearDownload;

    @NonNull
    public final LinearLayout linearTopContainer;

    @NonNull
    private final LinearLayout rootView;

    private IncludeViewTopBinding(@NonNull LinearLayout linearLayout, @NonNull CardView cardView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5) {
        this.rootView = linearLayout;
        this.cardviewHolder = cardView;
        this.icon = imageView;
        this.linear1 = linearLayout2;
        this.linearChips = linearLayout3;
        this.linearDownload = linearLayout4;
        this.linearTopContainer = linearLayout5;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static IncludeViewTopBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IncludeViewTopBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_view_top, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static IncludeViewTopBinding bind(@NonNull View view) {
        int i = R.id.cardview_holder;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.cardview_holder);
        if (cardView != null) {
            i = R.id.icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.icon);
            if (imageView != null) {
                i = R.id.linear1;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear1);
                if (linearLayout != null) {
                    i = R.id.linear_chips;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_chips);
                    if (linearLayout2 != null) {
                        i = R.id.linear_download;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_download);
                        if (linearLayout3 != null) {
                            i = R.id.linear_top_container;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_top_container);
                            if (linearLayout4 != null) {
                                return new IncludeViewTopBinding((LinearLayout) view, cardView, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
