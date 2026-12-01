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
import in.sketchub.app.ui.components.SpanTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class UserNotifcellBinding implements ViewBinding {

    @NonNull
    public final SpanTextView content;

    @NonNull
    public final ShapeableImageView icon;

    @NonNull
    public final LinearLayout linear1;

    @NonNull
    public final LinearLayout linear2;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FontTextView title;

    private UserNotifcellBinding(@NonNull LinearLayout linearLayout, @NonNull SpanTextView spanTextView, @NonNull ShapeableImageView shapeableImageView, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull FontTextView fontTextView) {
        this.rootView = linearLayout;
        this.content = spanTextView;
        this.icon = shapeableImageView;
        this.linear1 = linearLayout2;
        this.linear2 = linearLayout3;
        this.title = fontTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static UserNotifcellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UserNotifcellBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.user_notifcell, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static UserNotifcellBinding bind(@NonNull View view) {
        int i = R.id.content;
        SpanTextView spanTextView = (SpanTextView) ViewBindings.findChildViewById(view, R.id.content);
        if (spanTextView != null) {
            i = R.id.icon;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, R.id.icon);
            if (shapeableImageView != null) {
                i = R.id.linear1;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear1);
                if (linearLayout != null) {
                    i = R.id.linear2;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear2);
                    if (linearLayout2 != null) {
                        i = R.id.title;
                        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.title);
                        if (fontTextView != null) {
                            return new UserNotifcellBinding((LinearLayout) view, spanTextView, shapeableImageView, linearLayout, linearLayout2, fontTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
