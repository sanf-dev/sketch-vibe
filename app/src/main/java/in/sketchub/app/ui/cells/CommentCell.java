package in.sketchub.app.ui.cells;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.google.android.material.chip.Chip;
import in.sketchub.app.R;
import in.sketchub.app.ui.CommentsActivity;
import in.sketchub.app.ui.ProfileFragment;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.ui.components.SpanTextView;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.SharedConfig;
import in.sketchub.app.utils.UserConfig;
import in.sketchub.app.utils.Utilities;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class CommentCell extends FrameLayout {
    private static final String TAG = "CommentCell";
    private final ImageView badge;
    private final Chip chip_role;
    private final CommentsActivity commentsActivity;
    private final ImageView imageview_profile;
    private boolean showError;
    private final SpanTextView textview_comment;
    private final TextView textview_error;
    private final TextView textview_name;
    private final TextView textview_time;
    private final ImageView user_badge;

    public CommentCell(Context context, CommentsActivity commentsActivity) {
        super(context);
        this.commentsActivity = commentsActivity;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.comments_items, this);
        viewInflate.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ((ViewGroup) viewInflate).getChildAt(0).setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.textview_name = (TextView) viewInflate.findViewById(R.id.textview_name);
        this.textview_time = (TextView) viewInflate.findViewById(R.id.textview_time);
        SpanTextView spanTextView = (SpanTextView) viewInflate.findViewById(R.id.textview_comment);
        this.textview_comment = spanTextView;
        this.textview_error = (TextView) viewInflate.findViewById(R.id.textview_error);
        this.imageview_profile = (ImageView) viewInflate.findViewById(R.id.imageview_profile);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.comment_user_badge);
        this.badge = imageView;
        this.user_badge = (ImageView) viewInflate.findViewById(R.id.imageview_user_badge);
        Chip chip = (Chip) viewInflate.findViewById(R.id.chip_role);
        this.chip_role = chip;
        chip.setVisibility(0);
        setBackground(Theme.getSelectorDrawable(Theme.currentTheme.isDark));
        chip.setChipBackgroundColor(ColorStateList.valueOf(Theme.getColor(Theme.key_windowBackgroundWhite)));
        spanTextView.setPadding(spanTextView.getPaddingLeft(), spanTextView.getPaddingTop(), spanTextView.getPaddingRight(), AndroidUtilities.dp(8.0f));
        imageView.setBackground(Theme.createSimpleSelectorCircleDrawable(AndroidUtilities.dp(24.0f), Theme.getColor(Theme.key_badge_background), -1));
        init();
    }

    private void init() {
        setWillNotDraw(false);
        this.textview_name.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        this.textview_time.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2));
        this.textview_comment.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
    }

    public void setErrorEnabled(boolean z) {
        this.showError = z;
        this.textview_error.setVisibility(z ? 0 : 8);
    }

    public void setInfoText(String str) {
        this.textview_error.setVisibility(0);
        this.textview_error.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2));
        this.textview_error.setText(str);
    }

    public void setData(final HashMap<String, String> map) {
        if (map.containsKey("error_message")) {
            this.textview_error.setText(map.get("error_message"));
        }
        this.textview_comment.setSpanText(map.get("message"));
        this.textview_comment.setMovementMethod(LinkMovementMethod.getInstance());
        int iIntValue = Utilities.parseInt(map.get("badge")).intValue();
        this.textview_name.setText(map.get("username"));
        this.textview_name.setTextColor(UserConfig.User.getColor(iIntValue));
        TextView textView = this.textview_time;
        String str = map.get("timestamp");
        Objects.requireNonNull(str);
        textView.setText(DateUtils.getRelativeTimeSpanString(Long.parseLong(str)));
        UserConfig.User.updateCommentsBadge(iIntValue, this.chip_role, this.user_badge, this.commentsActivity.getParentActivity());
        DrawableCrossFadeFactory drawableCrossFadeFactoryBuild = new DrawableCrossFadeFactory.Builder().setCrossFadeEnabled(true).build();
        if (UserConfig.getInstance().getProfileUrl().equals(map.get("profilepic"))) {
            Glide.with(this).load(map.get("profilepic")).transition(DrawableTransitionOptions.withCrossFade(drawableCrossFadeFactoryBuild)).signature(new ObjectKey(SharedConfig.profileSignature)).placeholder(new ColorDrawable(Theme.getColor(Theme.key_windowBackgroundWhitePlacholder))).into(this.imageview_profile);
        } else {
            Glide.with(this).load(map.get("profilepic")).transition(DrawableTransitionOptions.withCrossFade(drawableCrossFadeFactoryBuild)).placeholder(new ColorDrawable(Theme.getColor(Theme.key_windowBackgroundWhitePlacholder))).into(this.imageview_profile);
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: in.sketchub.app.ui.cells.CommentCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setData$0(map, view);
            }
        };
        this.imageview_profile.setOnClickListener(onClickListener);
        this.textview_name.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setData$0(HashMap map, View view) {
        this.commentsActivity.presentFragment(ProfileFragment.newInstance(Utilities.parseInt((CharSequence) map.get("uid")).intValue()));
    }
}
