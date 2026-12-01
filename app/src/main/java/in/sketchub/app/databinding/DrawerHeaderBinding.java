package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import de.hdodenhof.circleimageview.CircleImageView;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class DrawerHeaderBinding implements ViewBinding {

    @NonNull
    public final CircleImageView imgProfile;

    @NonNull
    public final LinearLayout linearProfile;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FontTextView txtEmail;

    @NonNull
    public final FontTextView txtName;

    private DrawerHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull CircleImageView circleImageView, @NonNull LinearLayout linearLayout2, @NonNull FontTextView fontTextView, @NonNull FontTextView fontTextView2) {
        this.rootView = linearLayout;
        this.imgProfile = circleImageView;
        this.linearProfile = linearLayout2;
        this.txtEmail = fontTextView;
        this.txtName = fontTextView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static DrawerHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DrawerHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.drawer_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static DrawerHeaderBinding bind(@NonNull View view) {
        int i = R.id.img_profile;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R.id.img_profile);
        if (circleImageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.txt_email;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.txt_email);
            if (fontTextView != null) {
                i = R.id.txt_name;
                FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.txt_name);
                if (fontTextView2 != null) {
                    return new DrawerHeaderBinding(linearLayout, circleImageView, linearLayout, fontTextView, fontTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
