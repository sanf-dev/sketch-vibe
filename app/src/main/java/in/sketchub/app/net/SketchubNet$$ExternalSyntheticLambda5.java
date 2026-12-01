package in.sketchub.app.net;

import com.android.volley.Response;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SketchubNet$$ExternalSyntheticLambda5 implements Response.Listener {
    public final /* synthetic */ SketchubNet.RequestListener f$0;

    public /* synthetic */ SketchubNet$$ExternalSyntheticLambda5(SketchubNet.RequestListener requestListener) {
        this.f$0 = requestListener;
    }

    @Override // com.android.volley.Response.Listener
    public final void onResponse(Object obj) {
        this.f$0.onResponse((String) obj);
    }
}
