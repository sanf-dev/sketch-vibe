package in.sketchub.app.net;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.sketchub.app.utils.Utilities;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LoginRequest extends Request<String> {
    private final Response.Listener<String> mListener;
    private final Map<String, String> mParams;

    public LoginRequest(String str, String str2, String str3, Response.Listener<String> listener, Response.ErrorListener errorListener) {
        super(1, "http://192.168.43.231:8000/api/v2//login.php", errorListener);
        this.mListener = listener;
        HashMap map = new HashMap();
        this.mParams = map;
        map.put("email", str);
        map.put("password", str2);
        map.put("sha256", Utilities.sha256());
        map.put("hcaptcha_response", str3);
        map.put(FirebaseAnalytics.Event.LOGIN, "true");
    }

    @Override // com.android.volley.Request
    public Map<String, String> getParams() {
        return this.mParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    public void deliverResponse(String str) {
        this.mListener.onResponse(str);
    }

    @Override // com.android.volley.Request
    protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
        try {
            return Response.success(new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers)), HttpHeaderParser.parseCacheHeaders(networkResponse));
        } catch (Exception e) {
            return Response.error(new ParseError(e));
        }
    }
}
