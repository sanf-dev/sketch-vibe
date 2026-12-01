package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import de.hdodenhof.circleimageview.CircleImageView;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class HomeBinding implements ViewBinding {

    @NonNull
    public final CardView cardviewSearch;

    @NonNull
    public final NestedScrollView homeNsv;

    @NonNull
    public final CircleImageView imgAccount;

    @NonNull
    public final ImageView imgDrawer;

    @NonNull
    public final FrameLayout linearBottomTabs;

    @NonNull
    public final FrameLayout linearNav;

    @NonNull
    public final LinearLayout linearTitle;

    @NonNull
    public final LinearLayout linearsearch;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView textview1;

    @NonNull
    public final TextView txtTitle;

    private HomeBinding(@NonNull RelativeLayout relativeLayout, @NonNull CardView cardView, @NonNull NestedScrollView nestedScrollView, @NonNull CircleImageView circleImageView, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = relativeLayout;
        this.cardviewSearch = cardView;
        this.homeNsv = nestedScrollView;
        this.imgAccount = circleImageView;
        this.imgDrawer = imageView;
        this.linearBottomTabs = frameLayout;
        this.linearNav = frameLayout2;
        this.linearTitle = linearLayout;
        this.linearsearch = linearLayout2;
        this.textview1 = textView;
        this.txtTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static HomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.home, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static HomeBinding bind(@NonNull View view) {
        int i = R.id.cardview_search;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.cardview_search);
        if (cardView != null) {
            i = R.id.home_nsv;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, R.id.home_nsv);
            if (nestedScrollView != null) {
                i = R.id.img_account;
                CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R.id.img_account);
                if (circleImageView != null) {
                    i = R.id.img_drawer;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.img_drawer);
                    if (imageView != null) {
                        i = R.id.linear_bottom_tabs;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.linear_bottom_tabs);
                        if (frameLayout != null) {
                            i = R.id.linear_nav;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.linear_nav);
                            if (frameLayout2 != null) {
                                i = R.id.linear_title;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_title);
                                if (linearLayout != null) {
                                    i = R.id.linearsearch;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearsearch);
                                    if (linearLayout2 != null) {
                                        i = R.id.textview1;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textview1);
                                        if (textView != null) {
                                            i = R.id.txt_title;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_title);
                                            if (textView2 != null) {
                                                return new HomeBinding((RelativeLayout) view, cardView, nestedScrollView, circleImageView, imageView, frameLayout, frameLayout2, linearLayout, linearLayout2, textView, textView2);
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
