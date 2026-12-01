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
import com.google.android.material.tabs.TabLayout;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class NotifBinding implements ViewBinding {

    @NonNull
    public final ImageView imgClear;

    @NonNull
    public final LinearLayout line;

    @NonNull
    public final LinearLayout linear2;

    @NonNull
    public final LinearLayout linearRoot;

    @NonNull
    public final LinearLayout pagerLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TabLayout tabLayout;

    @NonNull
    public final FontTextView textview1;

    private NotifBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull TabLayout tabLayout, @NonNull FontTextView fontTextView) {
        this.rootView = linearLayout;
        this.imgClear = imageView;
        this.line = linearLayout2;
        this.linear2 = linearLayout3;
        this.linearRoot = linearLayout4;
        this.pagerLayout = linearLayout5;
        this.tabLayout = tabLayout;
        this.textview1 = fontTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static NotifBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotifBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.notif, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static NotifBinding bind(@NonNull View view) {
        int i = R.id.img_clear;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.img_clear);
        if (imageView != null) {
            i = R.id.line;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.line);
            if (linearLayout != null) {
                i = R.id.linear2;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear2);
                if (linearLayout2 != null) {
                    i = R.id.linear_root;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_root);
                    if (linearLayout3 != null) {
                        i = R.id.pager_layout;
                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.pager_layout);
                        if (linearLayout4 != null) {
                            i = R.id.tabLayout;
                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, R.id.tabLayout);
                            if (tabLayout != null) {
                                i = R.id.textview1;
                                FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview1);
                                if (fontTextView != null) {
                                    return new NotifBinding((LinearLayout) view, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4, tabLayout, fontTextView);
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
