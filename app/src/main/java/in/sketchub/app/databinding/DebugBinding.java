package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class DebugBinding implements ViewBinding {

    @NonNull
    public final MaterialButton buttonSubmit;

    @NonNull
    public final EditText edittextReponse;

    @NonNull
    public final LinearLayout lErrorBox;

    @NonNull
    public final LinearLayout linear1;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView textview1;

    @NonNull
    public final TextView textview2;

    @NonNull
    public final TextView txtError;

    @NonNull
    public final TextView txtLimit;

    @NonNull
    public final TextView txtPrivacy;

    @NonNull
    public final MaterialButton txtRestart;

    private DebugBinding(@NonNull LinearLayout linearLayout, @NonNull MaterialButton materialButton, @NonNull EditText editText, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull MaterialButton materialButton2) {
        this.rootView = linearLayout;
        this.buttonSubmit = materialButton;
        this.edittextReponse = editText;
        this.lErrorBox = linearLayout2;
        this.linear1 = linearLayout3;
        this.textview1 = textView;
        this.textview2 = textView2;
        this.txtError = textView3;
        this.txtLimit = textView4;
        this.txtPrivacy = textView5;
        this.txtRestart = materialButton2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static DebugBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DebugBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.debug, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static DebugBinding bind(@NonNull View view) {
        int i = R.id.button_submit;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, R.id.button_submit);
        if (materialButton != null) {
            i = R.id.edittext_reponse;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.edittext_reponse);
            if (editText != null) {
                i = R.id.l_error_box;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.l_error_box);
                if (linearLayout != null) {
                    i = R.id.linear1;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear1);
                    if (linearLayout2 != null) {
                        i = R.id.textview1;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textview1);
                        if (textView != null) {
                            i = R.id.textview2;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.textview2);
                            if (textView2 != null) {
                                i = R.id.txt_error;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_error);
                                if (textView3 != null) {
                                    i = R.id.txt_limit;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_limit);
                                    if (textView4 != null) {
                                        i = R.id.txt_privacy;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.txt_privacy);
                                        if (textView5 != null) {
                                            i = R.id.txt_restart;
                                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view, R.id.txt_restart);
                                            if (materialButton2 != null) {
                                                return new DebugBinding((LinearLayout) view, materialButton, editText, linearLayout, linearLayout2, textView, textView2, textView3, textView4, textView5, materialButton2);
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
