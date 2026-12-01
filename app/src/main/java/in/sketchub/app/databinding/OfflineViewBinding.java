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
import com.google.android.material.button.MaterialButton;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class OfflineViewBinding implements ViewBinding {

    @NonNull
    public final ImageView imageview1;

    @NonNull
    public final LinearLayout linear2;

    @NonNull
    public final FontTextView offlineDesc;

    @NonNull
    public final FontTextView offlineTitle;

    @NonNull
    public final MaterialButton reconnectButton;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MaterialButton swmanagerButton;

    private OfflineViewBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull FontTextView fontTextView, @NonNull FontTextView fontTextView2, @NonNull MaterialButton materialButton, @NonNull MaterialButton materialButton2) {
        this.rootView = linearLayout;
        this.imageview1 = imageView;
        this.linear2 = linearLayout2;
        this.offlineDesc = fontTextView;
        this.offlineTitle = fontTextView2;
        this.reconnectButton = materialButton;
        this.swmanagerButton = materialButton2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static OfflineViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OfflineViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.offline_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static OfflineViewBinding bind(@NonNull View view) {
        int i = R.id.imageview1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageview1);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.offline_desc;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.offline_desc);
            if (fontTextView != null) {
                i = R.id.offline_title;
                FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.offline_title);
                if (fontTextView2 != null) {
                    i = R.id.reconnect_button;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, R.id.reconnect_button);
                    if (materialButton != null) {
                        i = R.id.swmanager_button;
                        MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view, R.id.swmanager_button);
                        if (materialButton2 != null) {
                            return new OfflineViewBinding(linearLayout, imageView, linearLayout, fontTextView, fontTextView2, materialButton, materialButton2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
