package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputLayout;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ExposedDropdownWorkaroundBinding implements ViewBinding {

    @NonNull
    private final TextInputLayout rootView;

    @NonNull
    public final AutoCompleteTextView workaroundEdittext;

    private ExposedDropdownWorkaroundBinding(@NonNull TextInputLayout textInputLayout, @NonNull AutoCompleteTextView autoCompleteTextView) {
        this.rootView = textInputLayout;
        this.workaroundEdittext = autoCompleteTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TextInputLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static ExposedDropdownWorkaroundBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ExposedDropdownWorkaroundBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.exposed_dropdown_workaround, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static ExposedDropdownWorkaroundBinding bind(@NonNull View view) {
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) ViewBindings.findChildViewById(view, R.id.workaround_edittext);
        if (autoCompleteTextView != null) {
            return new ExposedDropdownWorkaroundBinding((TextInputLayout) view, autoCompleteTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.workaround_edittext)));
    }
}
