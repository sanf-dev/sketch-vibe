package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.ads.nativead.AdChoicesView;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.material.button.MaterialButton;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class HomeNativeAdBinding implements ViewBinding {

    @NonNull
    public final MaterialButton adActionButton;

    @NonNull
    public final FontTextView adAdvertiser;

    @NonNull
    public final FontTextView adBody;

    @NonNull
    public final AdChoicesView adChoices;

    @NonNull
    public final ImageView adChoicesImage;

    @NonNull
    public final ImageView adIcon;

    @NonNull
    public final MediaView adMedia;

    @NonNull
    public final FontTextView adName;

    @NonNull
    public final FontTextView adPrice;

    @NonNull
    private final NativeAdView rootView;

    private HomeNativeAdBinding(@NonNull NativeAdView nativeAdView, @NonNull MaterialButton materialButton, @NonNull FontTextView fontTextView, @NonNull FontTextView fontTextView2, @NonNull AdChoicesView adChoicesView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull MediaView mediaView, @NonNull FontTextView fontTextView3, @NonNull FontTextView fontTextView4) {
        this.rootView = nativeAdView;
        this.adActionButton = materialButton;
        this.adAdvertiser = fontTextView;
        this.adBody = fontTextView2;
        this.adChoices = adChoicesView;
        this.adChoicesImage = imageView;
        this.adIcon = imageView2;
        this.adMedia = mediaView;
        this.adName = fontTextView3;
        this.adPrice = fontTextView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public NativeAdView getRoot() {
        return this.rootView;
    }

    @NonNull
    public static HomeNativeAdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HomeNativeAdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.home_native_ad, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static HomeNativeAdBinding bind(@NonNull View view) {
        int i = R.id.ad_action_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, R.id.ad_action_button);
        if (materialButton != null) {
            i = R.id.ad_advertiser;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.ad_advertiser);
            if (fontTextView != null) {
                i = R.id.ad_body;
                FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.ad_body);
                if (fontTextView2 != null) {
                    i = R.id.ad_choices;
                    AdChoicesView adChoicesView = (AdChoicesView) ViewBindings.findChildViewById(view, R.id.ad_choices);
                    if (adChoicesView != null) {
                        i = R.id.ad_choices_image;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.ad_choices_image);
                        if (imageView != null) {
                            i = R.id.ad_icon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.ad_icon);
                            if (imageView2 != null) {
                                i = R.id.ad_media;
                                MediaView mediaView = (MediaView) ViewBindings.findChildViewById(view, R.id.ad_media);
                                if (mediaView != null) {
                                    i = R.id.ad_name;
                                    FontTextView fontTextView3 = (FontTextView) ViewBindings.findChildViewById(view, R.id.ad_name);
                                    if (fontTextView3 != null) {
                                        i = R.id.ad_price;
                                        FontTextView fontTextView4 = (FontTextView) ViewBindings.findChildViewById(view, R.id.ad_price);
                                        if (fontTextView4 != null) {
                                            return new HomeNativeAdBinding((NativeAdView) view, materialButton, fontTextView, fontTextView2, adChoicesView, imageView, imageView2, mediaView, fontTextView3, fontTextView4);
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
