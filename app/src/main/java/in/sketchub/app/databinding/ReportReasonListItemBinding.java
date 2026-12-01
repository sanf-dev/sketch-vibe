package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ReportReasonListItemBinding implements ViewBinding {

    @NonNull
    private final FontTextView rootView;

    private ReportReasonListItemBinding(@NonNull FontTextView fontTextView) {
        this.rootView = fontTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FontTextView getRoot() {
        return this.rootView;
    }

    @NonNull
    public static ReportReasonListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ReportReasonListItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.report_reason_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static ReportReasonListItemBinding bind(@NonNull View view) {
        Objects.requireNonNull(view, "rootView");
        return new ReportReasonListItemBinding((FontTextView) view);
    }
}
