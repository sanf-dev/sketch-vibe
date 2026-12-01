package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ProfileDetailsBinding implements ViewBinding {

    @NonNull
    public final LinearLayout content;

    @NonNull
    public final TextInputEditText edittextBio;

    @NonNull
    public final TextInputEditText edittextName;

    @NonNull
    public final CircleImageView profile;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextInputLayout tilBio;

    @NonNull
    public final TextInputLayout tilName;

    private ProfileDetailsBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextInputEditText textInputEditText, @NonNull TextInputEditText textInputEditText2, @NonNull CircleImageView circleImageView, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        this.rootView = linearLayout;
        this.content = linearLayout2;
        this.edittextBio = textInputEditText;
        this.edittextName = textInputEditText2;
        this.profile = circleImageView;
        this.tilBio = textInputLayout;
        this.tilName = textInputLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static ProfileDetailsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ProfileDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.profile_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static ProfileDetailsBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.edittext_bio;
        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, R.id.edittext_bio);
        if (textInputEditText != null) {
            i = R.id.edittext_name;
            TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view, R.id.edittext_name);
            if (textInputEditText2 != null) {
                i = R.id.profile;
                CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R.id.profile);
                if (circleImageView != null) {
                    i = R.id.til_bio;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, R.id.til_bio);
                    if (textInputLayout != null) {
                        i = R.id.til_name;
                        TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view, R.id.til_name);
                        if (textInputLayout2 != null) {
                            return new ProfileDetailsBinding(linearLayout, linearLayout, textInputEditText, textInputEditText2, circleImageView, textInputLayout, textInputLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
