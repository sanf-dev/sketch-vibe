package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class CategoryListBinding implements ViewBinding {

    @NonNull
    public final ImageView imageview1;

    @NonNull
    public final LinearLayout linear1;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FontTextView textview1;

    private CategoryListBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull FontTextView fontTextView) {
        this.rootView = linearLayout;
        this.imageview1 = imageView;
        this.linear1 = linearLayout2;
        this.textview1 = fontTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static CategoryListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CategoryListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.category_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static CategoryListBinding bind(@NonNull View view) {
        int i = R.id.imageview1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageview1);
        if (imageView != null) {
            i = R.id.linear1;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear1);
            if (linearLayout != null) {
                i = R.id.textview1;
                FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview1);
                if (fontTextView != null) {
                    return new CategoryListBinding((LinearLayout) view, imageView, linearLayout, fontTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
