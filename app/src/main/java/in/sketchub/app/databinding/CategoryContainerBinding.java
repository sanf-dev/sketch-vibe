package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class CategoryContainerBinding implements ViewBinding {

    @NonNull
    public final MaterialCardView cardviewBox;

    @NonNull
    public final LinearLayout categoryContent;

    @NonNull
    public final ImageView categoryImg;

    @NonNull
    public final TextView categoryMore;

    @NonNull
    public final FontTextView categoryName;

    @NonNull
    public final LinearLayout linear15;

    @NonNull
    public final LinearLayout linear21;

    @NonNull
    private final LinearLayout rootView;

    private CategoryContainerBinding(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull FontTextView fontTextView, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4) {
        this.rootView = linearLayout;
        this.cardviewBox = materialCardView;
        this.categoryContent = linearLayout2;
        this.categoryImg = imageView;
        this.categoryMore = textView;
        this.categoryName = fontTextView;
        this.linear15 = linearLayout3;
        this.linear21 = linearLayout4;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static CategoryContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CategoryContainerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.category_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static CategoryContainerBinding bind(@NonNull View view) {
        int i = R.id.cardview_box;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, R.id.cardview_box);
        if (materialCardView != null) {
            i = R.id.category_content;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.category_content);
            if (linearLayout != null) {
                i = R.id.category_img;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.category_img);
                if (imageView != null) {
                    i = R.id.category_more;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.category_more);
                    if (textView != null) {
                        i = R.id.category_name;
                        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.category_name);
                        if (fontTextView != null) {
                            i = R.id.linear15;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear15);
                            if (linearLayout2 != null) {
                                i = R.id.linear21;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear21);
                                if (linearLayout3 != null) {
                                    return new CategoryContainerBinding((LinearLayout) view, materialCardView, linearLayout, imageView, textView, fontTextView, linearLayout2, linearLayout3);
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
