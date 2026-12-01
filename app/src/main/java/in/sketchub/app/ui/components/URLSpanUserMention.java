package in.sketchub.app.ui.components;

import android.text.TextPaint;
import android.view.View;
import in.sketchub.app.ui.actionbar.Theme;

/* JADX INFO: loaded from: classes2.dex */
public class URLSpanUserMention extends URLSpanNoUnderline {
    private final int currentType;
    private final TextStyleSpan.TextStyleRun style;

    public URLSpanUserMention(String str, int i) {
        this(str, i, null);
    }

    public URLSpanUserMention(String str, int i, TextStyleSpan.TextStyleRun textStyleRun) {
        super(str);
        this.currentType = i;
        this.style = textStyleRun;
    }

    @Override // in.sketchub.app.ui.components.URLSpanNoUnderline, android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // in.sketchub.app.ui.components.URLSpanNoUnderline, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.currentType;
        if (i == 3) {
            textPaint.setColor(Theme.getColor(Theme.key_windowBackgroundWhiteLinkText));
        } else if (i == 2) {
            textPaint.setColor(-1);
        }
        TextStyleSpan.TextStyleRun textStyleRun = this.style;
        if (textStyleRun != null) {
            textStyleRun.applyStyle(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
