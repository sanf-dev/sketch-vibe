package in.sketchub.app.ui.components;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import in.sketchub.app.tgnet.TLObject;

/* JADX INFO: loaded from: classes2.dex */
public class URLSpanNoUnderline extends URLSpan {
    private TLObject object;
    private final TextStyleSpan.TextStyleRun style;

    public URLSpanNoUnderline(String str) {
        this(str, null);
    }

    public URLSpanNoUnderline(String str, TextStyleSpan.TextStyleRun textStyleRun) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.style = textStyleRun;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (url.startsWith("@")) {
            Uri.parse("https://t.me/" + url.substring(1));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        TextStyleSpan.TextStyleRun textStyleRun = this.style;
        if (textStyleRun != null) {
            textStyleRun.applyStyle(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public TLObject getObject() {
        return this.object;
    }

    public void setObject(TLObject tLObject) {
        this.object = tLObject;
    }
}
