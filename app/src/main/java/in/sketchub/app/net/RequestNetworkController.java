package in.sketchub.app.net;

import android.app.Activity;
import com.google.gson.Gson;
import java.io.IOException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
public class RequestNetworkController {
    public static final String DELETE = "DELETE";
    public static final String GET = "GET";
    public static final String POST = "POST";
    public static final String PUT = "PUT";
    private static final int READ_TIMEOUT = 25000;
    public static final int REQUEST_BODY = 1;
    public static final int REQUEST_PARAM = 0;
    private static final int SOCKET_TIMEOUT = 15000;
    private static RequestNetworkController mInstance;
    protected OkHttpClient client;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getClient$0(String str, SSLSession sSLSession) {
        return true;
    }

    public static synchronized RequestNetworkController getInstance() {
        if (mInstance == null) {
            mInstance = new RequestNetworkController();
        }
        return mInstance;
    }

    private OkHttpClient getClient() {
        if (this.client == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            try {
                TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: in.sketchub.app.net.RequestNetworkController.1
                    @Override // javax.net.ssl.X509TrustManager
                    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }
                }};
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                builder.sslSocketFactory(sSLContext.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                builder.connectTimeout(15000L, timeUnit);
                builder.readTimeout(25000L, timeUnit);
                builder.writeTimeout(25000L, timeUnit);
                builder.hostnameVerifier(new HostnameVerifier() { // from class: in.sketchub.app.net.RequestNetworkController$$ExternalSyntheticLambda0
                    @Override // javax.net.ssl.HostnameVerifier
                    public final boolean verify(String str, SSLSession sSLSession) {
                        return RequestNetworkController.lambda$getClient$0(str, sSLSession);
                    }
                });
            } catch (Exception unused) {
            }
            this.client = builder.build();
        }
        return this.client;
    }

    public void execute(RequestNetwork requestNetwork, String str, String str2, String str3, RequestNetwork.RequestListener requestListener) {
        Request.Builder builder = new Request.Builder();
        Headers.Builder builder2 = new Headers.Builder();
        if (requestNetwork.getHeaders().size() > 0) {
            for (Map.Entry<String, Object> entry : requestNetwork.getHeaders().entrySet()) {
                builder2.add(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        try {
            if (requestNetwork.getRequestType() == 0) {
                if (str.equals(GET)) {
                    try {
                        HttpUrl httpUrl = HttpUrl.parse(str2);
                        Objects.requireNonNull(httpUrl);
                        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                        if (requestNetwork.getParams().size() > 0) {
                            for (Map.Entry<String, Object> entry2 : requestNetwork.getParams().entrySet()) {
                                builderNewBuilder.addQueryParameter(entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                        }
                        builder.url(builderNewBuilder.build()).headers(builder2.build()).get();
                    } catch (NullPointerException unused) {
                        throw new NullPointerException("unexpected url: " + str2);
                    }
                } else {
                    FormBody.Builder builder3 = new FormBody.Builder();
                    if (requestNetwork.getParams().size() > 0) {
                        for (Map.Entry<String, Object> entry3 : requestNetwork.getParams().entrySet()) {
                            builder3.add(entry3.getKey(), String.valueOf(entry3.getValue()));
                        }
                    }
                    builder.url(str2).headers(builder2.build()).method(str, builder3.build());
                }
            } else {
                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json"), new Gson().toJson(requestNetwork.getParams()));
                if (str.equals(GET)) {
                    builder.url(str2).headers(builder2.build()).get();
                } else {
                    builder.url(str2).headers(builder2.build()).method(str, requestBodyCreate);
                }
            }
            getClient().newCall(builder.build()).enqueue(new AnonymousClass2(requestNetwork, requestListener, str3));
        } catch (Exception e) {
            requestListener.onErrorResponse(str3, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: in.sketchub.app.net.RequestNetworkController$2, reason: invalid class name */
    class AnonymousClass2 implements Callback {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        final /* synthetic */ RequestNetwork.RequestListener val$requestListener;
        final /* synthetic */ RequestNetwork val$requestNetwork;
        final /* synthetic */ String val$tag;

        AnonymousClass2(RequestNetwork requestNetwork, RequestNetwork.RequestListener requestListener, String str) {
            this.val$requestNetwork = requestNetwork;
            this.val$requestListener = requestListener;
            this.val$tag = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onFailure$0(RequestNetwork.RequestListener requestListener, String str, IOException iOException) {
            requestListener.onErrorResponse(str, iOException.getMessage());
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, final IOException iOException) {
            Activity activity = this.val$requestNetwork.getActivity();
            final RequestNetwork.RequestListener requestListener = this.val$requestListener;
            final String str = this.val$tag;
            activity.runOnUiThread(new Runnable() { // from class: in.sketchub.app.net.RequestNetworkController$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RequestNetworkController.AnonymousClass2.lambda$onFailure$0(requestListener, str, iOException);
                }
            });
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, final Response response) throws IOException {
            ResponseBody responseBodyBody = response.body();
            Objects.requireNonNull(responseBodyBody);
            final String strTrim = responseBodyBody.string().trim();
            Activity activity = this.val$requestNetwork.getActivity();
            final RequestNetwork.RequestListener requestListener = this.val$requestListener;
            final String str = this.val$tag;
            activity.runOnUiThread(new Runnable() { // from class: in.sketchub.app.net.RequestNetworkController$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RequestNetworkController.AnonymousClass2.lambda$onResponse$1(response, requestListener, str, strTrim);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onResponse$1(Response response, RequestNetwork.RequestListener requestListener, String str, String str2) {
            Headers headers = response.headers();
            HashMap<String, Object> map = new HashMap<>();
            for (String str3 : headers.names()) {
                map.put(str3, headers.get(str3) != null ? headers.get(str3) : "null");
            }
            requestListener.onResponse(str, str2, map);
        }
    }
}
