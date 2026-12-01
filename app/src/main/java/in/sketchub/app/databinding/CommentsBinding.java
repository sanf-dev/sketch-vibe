package in.sketchub.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public final class CommentsBinding implements ViewBinding {

    @NonNull
    public final EditText edittextComment;

    @NonNull
    public final ImageView imageviewCommands;

    @NonNull
    public final ImageView imageviewSend;

    @NonNull
    public final LinearLayout linearCommands;

    @NonNull
    public final LinearLayout linearComment;

    @NonNull
    public final LinearLayout linearContent;

    @NonNull
    public final LinearLayout linearShadow;

    @NonNull
    private final LinearLayout rootView;

    private CommentsBinding(@NonNull LinearLayout linearLayout, @NonNull EditText editText, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5) {
        this.rootView = linearLayout;
        this.edittextComment = editText;
        this.imageviewCommands = imageView;
        this.imageviewSend = imageView2;
        this.linearCommands = linearLayout2;
        this.linearComment = linearLayout3;
        this.linearContent = linearLayout4;
        this.linearShadow = linearLayout5;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static CommentsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CommentsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.comments, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static CommentsBinding bind(@NonNull View view) {
        int i = R.id.edittext_comment;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.edittext_comment);
        if (editText != null) {
            i = R.id.imageview_commands;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageview_commands);
            if (imageView != null) {
                i = R.id.imageview_send;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.imageview_send);
                if (imageView2 != null) {
                    i = R.id.linear_commands;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_commands);
                    if (linearLayout != null) {
                        i = R.id.linear_comment;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_comment);
                        if (linearLayout2 != null) {
                            i = R.id.linear_content;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_content);
                            if (linearLayout3 != null) {
                                i = R.id.linear_shadow;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear_shadow);
                                if (linearLayout4 != null) {
                                    return new CommentsBinding((LinearLayout) view, editText, imageView, imageView2, linearLayout, linearLayout2, linearLayout3, linearLayout4);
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
