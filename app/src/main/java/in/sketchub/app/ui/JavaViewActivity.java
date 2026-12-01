package in.sketchub.app.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import in.sketchub.app.R;
import in.sketchub.app.ui.actionbar.ActionBar;
import in.sketchub.app.ui.actionbar.BackDrawable;
import in.sketchub.app.ui.actionbar.BaseFragment;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.ui.components.LayoutHelper;
import in.sketchub.app.ui.components.SpanTextView;
import in.sketchub.app.ui.models.JavaCode;

/* JADX INFO: loaded from: classes2.dex */
public class JavaViewActivity extends BaseFragment {
    private JavaCode javaCode;

    public JavaViewActivity(Bundle bundle) {
        super(bundle);
    }

    public static JavaViewActivity newInstance(JavaCode javaCode) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("code", javaCode);
        return new JavaViewActivity(bundle);
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    public boolean onFragmentCreate() {
        this.javaCode = (JavaCode) getArguments().getParcelable("code");
        return true;
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    protected ActionBar createActionBar(Context context) {
        ActionBar actionBar = new ActionBar(context);
        actionBar.setBackgroundColor(Theme.getColor(Theme.key_actionBarDefault));
        actionBar.setItemsColor(Theme.getColor(Theme.key_actionBarDefaultIcon), false);
        actionBar.setBackButtonDrawable(new BackDrawable(false));
        actionBar.setCastShadows(true);
        actionBar.setOccupyStatusBar(true);
        actionBar.setTitle("Java codes");
        return actionBar;
    }

    @Override // in.sketchub.app.ui.actionbar.BaseFragment
    public View createView(Context context) {
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: in.sketchub.app.ui.JavaViewActivity.1
            @Override // in.sketchub.app.ui.actionbar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i) {
                if (i != -1) {
                    return;
                }
                JavaViewActivity.this.finishFragment();
            }
        });
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setOrientation(1);
        ((ViewGroup) this.fragmentView).addView(this.actionBar);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_code, (ViewGroup) this.fragmentView, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.about_content);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.about_textview);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.linear_separator);
        linearLayout2.setBackgroundColor(Theme.getColor(Theme.key_divider));
        ((LinearLayout) viewInflate.findViewById(R.id.linear_separator2)).setBackgroundColor(Theme.getColor(Theme.key_divider));
        if (TextUtils.isEmpty(this.javaCode.about)) {
            textView2.setVisibility(8);
            textView.setVisibility(8);
            linearLayout2.setVisibility(8);
        } else {
            textView.setText(this.javaCode.about);
        }
        SpanTextView spanTextView = (SpanTextView) viewInflate.findViewById(R.id.textview_code_content);
        spanTextView.setSpanText("```\n" + this.javaCode.code + "\n```");
        spanTextView.setTextIsSelectable(true);
        spanTextView.setDisableWorkaround(true);
        ((TextView) viewInflate.findViewById(R.id.textview_category_content)).setText(this.javaCode.category);
        ((TextView) viewInflate.findViewById(R.id.textview_androidx_content)).setText(this.javaCode.androidx_supported.equals("1") ? "true" : "false");
        ((TextView) viewInflate.findViewById(R.id.textview_support_content)).setText(this.javaCode.androidv4_supported.equals("1") ? "true" : "false");
        ((TextView) viewInflate.findViewById(R.id.textview_uploaded_content)).setText(this.javaCode.username);
        ((LinearLayout) this.fragmentView).addView(viewInflate, LayoutHelper.createFrame(-1, -1.0f));
        return this.fragmentView;
    }
}
