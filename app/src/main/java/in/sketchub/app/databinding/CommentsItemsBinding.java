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
import com.google.android.material.chip.Chip;
import com.google.android.material.imageview.ShapeableImageView;
import in.sketchub.app.R;
import in.sketchub.app.ui.components.FontTextView;
import in.sketchub.app.ui.components.SpanTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class CommentsItemsBinding implements ViewBinding {

    @NonNull
    public final Chip chipRole;

    @NonNull
    public final ImageView commentUserBadge;

    @NonNull
    public final ShapeableImageView imageviewProfile;

    @NonNull
    public final ImageView imageviewUserBadge;

    @NonNull
    public final LinearLayout linear1;

    @NonNull
    public final LinearLayout linear2;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SpanTextView textviewComment;

    @NonNull
    public final FontTextView textviewError;

    @NonNull
    public final FontTextView textviewName;

    @NonNull
    public final FontTextView textviewTime;

    private CommentsItemsBinding(@NonNull LinearLayout linearLayout, @NonNull Chip chip, @NonNull ImageView imageView, @NonNull ShapeableImageView shapeableImageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull SpanTextView spanTextView, @NonNull FontTextView fontTextView, @NonNull FontTextView fontTextView2, @NonNull FontTextView fontTextView3) {
        this.rootView = linearLayout;
        this.chipRole = chip;
        this.commentUserBadge = imageView;
        this.imageviewProfile = shapeableImageView;
        this.imageviewUserBadge = imageView2;
        this.linear1 = linearLayout2;
        this.linear2 = linearLayout3;
        this.textviewComment = spanTextView;
        this.textviewError = fontTextView;
        this.textviewName = fontTextView2;
        this.textviewTime = fontTextView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }

    @NonNull
    public static CommentsItemsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CommentsItemsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.comments_items, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public static CommentsItemsBinding bind(@NonNull View view) {
        int i = R.id.chip_role;
        Chip chip = (Chip) ViewBindings.findChildViewById(view, R.id.chip_role);
        if (chip != null) {
            i = R.id.comment_user_badge;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.comment_user_badge);
            if (imageView != null) {
                i = R.id.imageview_profile;
                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, R.id.imageview_profile);
                if (shapeableImageView != null) {
                    i = R.id.imageview_user_badge;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.imageview_user_badge);
                    if (imageView2 != null) {
                        i = R.id.linear1;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear1);
                        if (linearLayout != null) {
                            i = R.id.linear2;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linear2);
                            if (linearLayout2 != null) {
                                i = R.id.textview_comment;
                                SpanTextView spanTextView = (SpanTextView) ViewBindings.findChildViewById(view, R.id.textview_comment);
                                if (spanTextView != null) {
                                    i = R.id.textview_error;
                                    FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_error);
                                    if (fontTextView != null) {
                                        i = R.id.textview_name;
                                        FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_name);
                                        if (fontTextView2 != null) {
                                            i = R.id.textview_time;
                                            FontTextView fontTextView3 = (FontTextView) ViewBindings.findChildViewById(view, R.id.textview_time);
                                            if (fontTextView3 != null) {
                                                return new CommentsItemsBinding((LinearLayout) view, chip, imageView, shapeableImageView, imageView2, linearLayout, linearLayout2, spanTextView, fontTextView, fontTextView2, fontTextView3);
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
