package in.sketchub.app.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import in.sketchub.app.R;
import in.sketchub.app.net.SketchubNet;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.FileLog;
import in.sketchub.app.utils.UIMethods;
import in.sketchub.app.utils.UserConfig;
import in.sketchub.app.utils.Utilities;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class TogglePrivateBottomdialogFragment extends BottomSheetDialogFragment {
    private TextInputLayout additional_information;
    private LinearLayout background;
    private MaterialButton btn_continue;
    private Object dialog;
    private TextInputEditText editText;
    private TextInputEditText edittext_additional_info;
    private OnFinishListener mListener;
    private LinearLayout slider;
    private AutoCompleteTextView toggle_reason_dropdown;
    private TextInputLayout toggle_reason_layout;
    private String PROJECT_ID = "";
    private TextWatcher textWatcher = new TextWatcher() { // from class: in.sketchub.app.ui.TogglePrivateBottomdialogFragment.2
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            String.valueOf(TogglePrivateBottomdialogFragment.this.toggle_reason_dropdown.getText()).equals("Other");
        }
    };

    public interface OnFinishListener {
        void onFinish();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.CustomBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.toggle_private_bottomdialog_fragment, viewGroup, false);
        initialize(viewInflate);
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.getWindow().setSoftInputMode(32);
        initializeLogic();
        return viewInflate;
    }

    private void initialize(View view) {
        this.slider = (LinearLayout) view.findViewById(R.id.slider);
        this.btn_continue = (MaterialButton) view.findViewById(R.id.btn_continue);
        this.toggle_reason_dropdown = (AutoCompleteTextView) view.findViewById(R.id.toggle_reason_dropdown);
        this.edittext_additional_info = (TextInputEditText) view.findViewById(R.id.edittext_additional_info);
        this.toggle_reason_layout = (TextInputLayout) view.findViewById(R.id.toggle_reason_layout);
        this.additional_information = (TextInputLayout) view.findViewById(R.id.additional_information);
        this.background = (LinearLayout) view.findViewById(R.id.linear1);
        final FragmentActivity fragmentActivityRequireActivity = requireActivity();
        requireActivity();
        this.btn_continue.setOnClickListener(new View.OnClickListener() { // from class: in.sketchub.app.ui.TogglePrivateBottomdialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$initialize$0(fragmentActivityRequireActivity, view2);
            }
        });
        AndroidUtilities.setUpperHintColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlueHeader), this.toggle_reason_layout, this.additional_information);
        AndroidUtilities.setDefaultOutlineColor(this.toggle_reason_layout, this.additional_information);
        AndroidUtilities.setDefaultHintTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2), this.toggle_reason_layout, this.additional_information);
        this.toggle_reason_dropdown.setTextColor(Theme.getColor(Theme.key_actionBarDefaultTitle));
        this.edittext_additional_info.setTextColor(Theme.getColor(Theme.key_actionBarDefaultTitle));
        if (Build.VERSION.SDK_INT >= 29) {
            this.edittext_additional_info.getTextCursorDrawable().setTintBlendMode(BlendMode.SCREEN);
        }
        this.toggle_reason_layout.setEndIconTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_actionBarDefaultTitle)));
        this.additional_information.setCounterTextColor(ColorStateList.valueOf(Theme.getColor(Theme.key_actionBarDefaultTitle)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initialize$0(Context context, View view) {
        UserConfig userConfig = UserConfig.getInstance();
        HashMap<String, String> map = new HashMap<>();
        map.put("email", userConfig.getEmail());
        map.put("password", userConfig.getPassword());
        map.put("sha256", Utilities.sha256());
        map.put("project_id", "" + this.PROJECT_ID);
        map.put("uid", "" + userConfig.getId());
        if (String.valueOf(this.toggle_reason_dropdown.getText()).equals("Other")) {
            map.put("reason", String.valueOf(this.edittext_additional_info.getText()));
        } else {
            map.put("reason", String.valueOf(this.toggle_reason_dropdown.getText()).concat(";\n").concat(String.valueOf(this.edittext_additional_info.getText())));
        }
        SketchubNet.getInstance(context).post("https://sketchub.in/api/v2/admin/make_it_privateproject.php", map, new SketchubNet.RequestListener() { // from class: in.sketchub.app.ui.TogglePrivateBottomdialogFragment.1
            @Override // in.sketchub.app.net.SketchubNet.RequestListener
            public /* synthetic */ void onErrorResponse(String str) {
                SketchubNet.RequestListener.CC.$default$onErrorResponse(this, str);
            }

            @Override // in.sketchub.app.net.SketchubNet.RequestListener
            public /* synthetic */ void onResponse(byte[] bArr) {
                SketchubNet.RequestListener.CC.$default$onResponse((SketchubNet.RequestListener) this, bArr);
            }

            @Override // in.sketchub.app.net.SketchubNet.RequestListener
            public void onResponse(Object obj) {
                try {
                    HashMap map2 = (HashMap) new Gson().fromJson((String) obj, new TypeToken<HashMap<String, String>>() { // from class: in.sketchub.app.ui.TogglePrivateBottomdialogFragment.1.1
                    }.getType());
                    TogglePrivateBottomdialogFragment.this.dismiss();
                    String str = (String) map2.get(NotificationCompat.CATEGORY_STATUS);
                    Objects.requireNonNull(str);
                    if (str.equals(FirebaseAnalytics.Param.SUCCESS)) {
                        TogglePrivateBottomdialogFragment.this.dismiss();
                        TogglePrivateBottomdialogFragment.this.mListener.onFinish();
                    }
                } catch (Exception e) {
                    FileLog.e("Error privating the project: " + e);
                }
            }
        }, ViewActivity.TAG);
        AndroidUtilities.hideKeyboard(this.editText);
        dismiss();
    }

    private void initializeLogic() {
        LOGIC_FRONTEND();
        LOGIC_BACKEND();
    }

    public void LOGIC_BACKEND() {
        setStyle(0, R.style.CustomBottomSheet);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.PROJECT_ID = arguments.getString("issued_ID");
        }
    }

    public void LOGIC_FRONTEND() {
        UIMethods.setViewRadius(this.slider, 90.0d, "#BDBDBD");
        this.toggle_reason_dropdown.addTextChangedListener(this.textWatcher);
        this.toggle_reason_dropdown.setAdapter(new ArrayAdapter(requireContext(), R.layout.report_reason_list_item, new ArrayList<String>() { // from class: in.sketchub.app.ui.TogglePrivateBottomdialogFragment.3
            {
                add("Copyright content");
                add("Game hacks");
                add("Inappropriate content");
                add("Incorrect category");
                add("Invalid icon");
                add("Invalid title");
                add("Invalid screenshots");
                add("Invalid description");
                add("Malware or other dangerous content");
                add("Misleading Content");
                add("Project has more than 10 compile errors");
                add("Stolen project");
                add("Other");
            }
        }));
        this.toggle_reason_dropdown.setDropDownBackgroundDrawable(new ColorDrawable(Theme.getColor(Theme.key_windowBackgroundWhite)));
        setStyle(0, R.style.CustomBottomSheet);
        this.btn_continue.setBackgroundTintList(ColorStateList.valueOf(Theme.getColor("buttonPrimary")));
        this.background.setBackgroundColor(Theme.getColor(Theme.key_dialogBackground));
    }

    public void setOnFinishListener(OnFinishListener onFinishListener) {
        this.mListener = onFinishListener;
    }
}
