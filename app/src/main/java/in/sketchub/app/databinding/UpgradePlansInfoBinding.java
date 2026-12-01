package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class UpgradePlansInfoBinding implements ViewBinding {

    @NonNull
    public final MaterialButton removeAdsButton;

    @NonNull
    public final CardView removeAdsCardview;

    @NonNull
    public final FontTextView removeAdsPrice;

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final CardView vipCardview;

    @NonNull
    public final FontTextView vipPrice;

    @NonNull
    public final MaterialButton vipSubscribeButton;

    private UpgradePlansInfoBinding(@NonNull ScrollView scrollView, @NonNull MaterialButton materialButton, @NonNull CardView cardView, @NonNull FontTextView fontTextView, @NonNull CardView cardView2, @NonNull FontTextView fontTextView2, @NonNull MaterialButton materialButton2) {
        this.rootView = scrollView;
        this.removeAdsButton = materialButton;
        this.removeAdsCardview = cardView;
        this.removeAdsPrice = fontTextView;
        this.vipCardview = cardView2;
        this.vipPrice = fontTextView2;
        this.vipSubscribeButton = materialButton2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }

    @NonNull
    public static UpgradePlansInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UpgradePlansInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.upgrade_plans_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static UpgradePlansInfoBinding bind(@NonNull View view) {
        int i = R.id.remove_ads_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, R.id.remove_ads_button);
        if (materialButton != null) {
            i = R.id.remove_ads_cardview;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.remove_ads_cardview);
            if (cardView != null) {
                i = R.id.remove_ads_price;
                FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.remove_ads_price);
                if (fontTextView != null) {
                    i = R.id.vip_cardview;
                    CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, R.id.vip_cardview);
                    if (cardView2 != null) {
                        i = R.id.vip_price;
                        FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.vip_price);
                        if (fontTextView2 != null) {
                            i = R.id.vip_subscribe_button;
                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view, R.id.vip_subscribe_button);
                            if (materialButton2 != null) {
                                return new UpgradePlansInfoBinding((ScrollView) view, materialButton, cardView, fontTextView, cardView2, fontTextView2, materialButton2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
