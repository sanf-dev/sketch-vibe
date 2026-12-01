package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class MentionsItemBinding implements ViewBinding {

    @NonNull
    public final ShapeableImageView imgProfile;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FontTextView textviewName;

    private MentionsItemBinding(@NonNull LinearLayout linearLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull FontTextView fontTextView) {
        this.rootView = linearLayout;
        this.imgProfile = shapeableImageView;
        this.textviewName = fontTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static MentionsItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MentionsItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mentions_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static MentionsItemBinding bind(@NonNull View view) {
        int i = R.id.img_profile;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, R.id.img_profile);
        if (shapeableImageView != null) {
            i = R.id.textview_name;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_name);
            if (fontTextView != null) {
                return new MentionsItemBinding((LinearLayout) view, shapeableImageView, fontTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
