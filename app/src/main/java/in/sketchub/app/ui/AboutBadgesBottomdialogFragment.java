package in.sketchub.app.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import in.sketchub.app.R;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.utils.UIMethods;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class AboutBadgesBottomdialogFragment extends BottomSheetDialogFragment {
    private LinearLayout background;
    private LinearLayout slider;

    public void LOGIC_BACKEND() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.CustomBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.about_badges_bottomdialog_fragment, viewGroup, false);
        initialize(viewInflate);
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.getWindow().setSoftInputMode(16);
        initializeLogic();
        return viewInflate;
    }

    private void initialize(View view) {
        this.slider = (LinearLayout) view.findViewById(R.id.slider);
        this.background = (LinearLayout) view.findViewById(R.id.linear_background);
    }

    private void initializeLogic() {
        LOGIC_FRONTEND();
        LOGIC_BACKEND();
    }

    public void LOGIC_FRONTEND() {
        UIMethods.setViewRadius(this.slider, 90.0d, "#BDBDBD");
        this.background.setBackgroundColor(Theme.getColor(Theme.key_dialogBackground));
    }
}
