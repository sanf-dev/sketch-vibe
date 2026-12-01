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
import in.sketchub.app.R;
import in.sketchub.app.ui.components.BadgeImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class BottomnavBinding implements ViewBinding {

    @NonNull
    public final ImageView imgAll;

    @NonNull
    public final BadgeImageView imgAnnouncement;

    @NonNull
    public final ImageView imgCategories;

    @NonNull
    public final ImageView imgDot;

    @NonNull
    public final ImageView imgHome;

    @NonNull
    public final LinearLayout linearAll;

    @NonNull
    public final LinearLayout linearAnnouncement;

    @NonNull
    public final LinearLayout linearCategories;

    @NonNull
    public final LinearLayout linearHome;

    @NonNull
    public final LinearLayout linearRoot;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView txtBtAll;

    @NonNull
    public final TextView txtBtCategories;

    @NonNull
    public final TextView txtBtHome;

    @NonNull
    public final TextView txtBtNews;

    private BottomnavBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull BadgeImageView badgeImageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull LinearLayout linearLayout6, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.rootView = linearLayout;
        this.imgAll = imageView;
        this.imgAnnouncement = badgeImageView;
        this.imgCategories = imageView2;
        this.imgDot = imageView3;
        this.imgHome = imageView4;
        this.linearAll = linearLayout2;
        this.linearAnnouncement = linearLayout3;
        this.linearCategories = linearLayout4;
        this.linearHome = linearLayout5;
        this.linearRoot = linearLayout6;
        this.txtBtAll = textView;
        this.txtBtCategories = textView2;
        this.txtBtHome = textView3;
        this.txtBtNews = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static BottomnavBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BottomnavBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.bottomnav, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static BottomnavBinding bind(@NonNull View view) {
        int i = R.id.img_all;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.img_all);
        if (imageView != null) {
            i = R.id.img_announcement;
            BadgeImageView badgeImageView = (BadgeImageView) ViewBindings.findChildViewById(view, R.id.img_announcement);
            if (badgeImageView != null) {
                i = R.id.img_categories;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_categories);
                if (imageView2 != null) {
                    i = R.id.img_dot;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_dot);
                    if (imageView3 != null) {
                        i = R.id.img_home;
                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R.id.img_home);
                        if (imageView4 != null) {
                            i = R.id.linear_all;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_all);
                            if (linearLayout != null) {
                                i = R.id.linear_announcement;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_announcement);
                                if (linearLayout2 != null) {
                                    i = R.id.linear_categories;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_categories);
                                    if (linearLayout3 != null) {
                                        i = R.id.linear_home;
                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_home);
                                        if (linearLayout4 != null) {
                                            i = R.id.linear_root;
                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_root);
                                            if (linearLayout5 != null) {
                                                i = R.id.txt_bt_all;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txt_bt_all);
                                                if (textView != null) {
                                                    i = R.id.txt_bt_categories;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_bt_categories);
                                                    if (textView2 != null) {
                                                        i = R.id.txt_bt_home;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_bt_home);
                                                        if (textView3 != null) {
                                                            i = R.id.txt_bt_news;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_bt_news);
                                                            if (textView4 != null) {
                                                                return new BottomnavBinding((LinearLayout) view, imageView, badgeImageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, textView, textView2, textView3, textView4);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
