package in.sketchub.app.ui.cells;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.google.android.material.card.MaterialCardView;
import com.stfalcon.imageviewer.StfalconImageViewer;
import com.stfalcon.imageviewer.loader.ImageLoader;
import in.sketchub.app.R;
import in.sketchub.app.ui.actionbar.Theme;
import in.sketchub.app.ui.components.SpanTextView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationCell extends FrameLayout {
    MaterialCardView card;
    ImageView image;
    SpanTextView message;
    View separator;
    TextView time;
    TextView title;
    private final View view;

    public NotificationCell(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.notificationcell, this);
        this.view = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        this.title = textView;
        textView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        SpanTextView spanTextView = (SpanTextView) viewInflate.findViewById(R.id.message);
        this.message = spanTextView;
        spanTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.time);
        this.time = textView2;
        textView2.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2));
        this.image = (ImageView) viewInflate.findViewById(R.id.image);
        View viewFindViewById = viewInflate.findViewById(R.id.linear_separator);
        this.separator = viewFindViewById;
        viewFindViewById.setBackgroundColor(Theme.getColor(Theme.key_divider));
        this.card = (MaterialCardView) viewInflate.findViewById(R.id.cardview1);
    }

    public void bind(final HashMap<String, String> map) {
        this.title.setText(map.get("title"));
        this.title.setLinkTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteLinkText));
        this.message.setSpanText(map.get("message"));
        this.message.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView = this.time;
        String str = map.get("timestamp");
        Objects.requireNonNull(str);
        textView.setText(DateUtils.getRelativeTimeSpanString(Long.parseLong(str)));
        if (TextUtils.isEmpty(map.get("image_url"))) {
            this.card.setVisibility(8);
            return;
        }
        this.card.setVisibility(0);
        Glide.with(this.image).load(map.get("image_url")).transition(DrawableTransitionOptions.withCrossFade()).placeholder(new ColorDrawable(Theme.getColor(Theme.key_windowBackgroundWhitePlacholder))).centerCrop().into(this.image);
        this.image.setOnClickListener(new View.OnClickListener() { // from class: in.sketchub.app.ui.cells.NotificationCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bind$1(map, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bind$1(HashMap map, View view) {
        new StfalconImageViewer.Builder(getContext(), Arrays.asList((String) map.get("image_url")), new ImageLoader() { // from class: in.sketchub.app.ui.cells.NotificationCell$$ExternalSyntheticLambda1
            @Override // com.stfalcon.imageviewer.loader.ImageLoader
            public final void loadImage(ImageView imageView, Object obj) {
                NotificationCell.lambda$bind$0(imageView, (String) obj);
            }
        }).allowZooming(true).allowSwipeToDismiss(true).withTransitionFrom(this.image).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bind$0(ImageView imageView, String str) {
        Glide.with(imageView).load(str).into(imageView);
    }
}
