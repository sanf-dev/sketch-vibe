package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class SkProjectBinding implements ViewBinding {

    @NonNull
    public final CardView cardviewRoot;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final ImageView imgDown;

    @NonNull
    public final ImageView imgUp;

    @NonNull
    public final LinearLayout linear1;

    @NonNull
    public final LinearLayout linearHead;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView txtTitle;

    private SkProjectBinding(@NonNull LinearLayout linearLayout, @NonNull CardView cardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.cardviewRoot = cardView;
        this.icon = imageView;
        this.imgDown = imageView2;
        this.imgUp = imageView3;
        this.linear1 = linearLayout2;
        this.linearHead = linearLayout3;
        this.txtTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static SkProjectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SkProjectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.sk_project, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static SkProjectBinding bind(@NonNull View view) {
        int i = R.id.cardview_root;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.cardview_root);
        if (cardView != null) {
            i = R.id.icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.icon);
            if (imageView != null) {
                i = R.id.img_down;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_down);
                if (imageView2 != null) {
                    i = R.id.img_up;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_up);
                    if (imageView3 != null) {
                        i = R.id.linear1;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear1);
                        if (linearLayout != null) {
                            i = R.id.linear_head;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_head);
                            if (linearLayout2 != null) {
                                i = R.id.txt_title;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txt_title);
                                if (textView != null) {
                                    return new SkProjectBinding((LinearLayout) view, cardView, imageView, imageView2, imageView3, linearLayout, linearLayout2, textView);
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
