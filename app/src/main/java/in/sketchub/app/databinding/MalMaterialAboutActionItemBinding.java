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
public final class MalMaterialAboutActionItemBinding implements ViewBinding {

    @NonNull
    public final FontTextView malActionItemSubtext;

    @NonNull
    public final ImageView malItemImage;

    @NonNull
    public final FontTextView malItemText;

    @NonNull
    private final LinearLayout rootView;

    private MalMaterialAboutActionItemBinding(@NonNull LinearLayout linearLayout, @NonNull FontTextView fontTextView, @NonNull ImageView imageView, @NonNull FontTextView fontTextView2) {
        this.rootView = linearLayout;
        this.malActionItemSubtext = fontTextView;
        this.malItemImage = imageView;
        this.malItemText = fontTextView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static MalMaterialAboutActionItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MalMaterialAboutActionItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mal_material_about_action_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static MalMaterialAboutActionItemBinding bind(@NonNull View view) {
        int i = R.id.mal_action_item_subtext;
        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.mal_action_item_subtext);
        if (fontTextView != null) {
            i = R.id.mal_item_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.mal_item_image);
            if (imageView != null) {
                i = R.id.mal_item_text;
                FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.mal_item_text);
                if (fontTextView2 != null) {
                    return new MalMaterialAboutActionItemBinding((LinearLayout) view, fontTextView, imageView, fontTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
