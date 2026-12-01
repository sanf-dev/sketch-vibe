package in.sketchub.app.ui.fragment.about;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.net.MailTo;
import com.bumptech.glide.load.Key;
import in.sketchub.app.R;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutActionItem;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction;
import in.sketchub.app.ui.fragment.about.items.MaterialAboutTitleItem;
import in.sketchub.app.ui.fragment.about.model.MaterialAboutCard;
import in.sketchub.app.ui.fragment.about.util.OpenSourceLicense;

/* JADX INFO: loaded from: classes2.dex */
public class ConvenienceBuilder {
    public static MaterialAboutTitleItem createAppTitleItem(String str, Drawable drawable) {
        return new MaterialAboutTitleItem(str, (CharSequence) null, drawable);
    }

    public static MaterialAboutTitleItem createAppTitleItem(Context context) {
        Context applicationContext = context.getApplicationContext();
        PackageManager packageManager = applicationContext.getPackageManager();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
        return createAppTitleItem(applicationLabel == null ? "" : applicationLabel.toString(), packageManager.getApplicationIcon(applicationInfo));
    }

    public static MaterialAboutActionItem createVersionActionItem(Context context, Drawable drawable, CharSequence charSequence, boolean z) {
        String str;
        String str2 = "";
        int i = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            str = packageInfo.versionName;
            try {
                i = packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            str = "";
        }
        MaterialAboutActionItem.Builder builderText = new MaterialAboutActionItem.Builder().text(charSequence);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (z) {
            str2 = " (" + i + ")";
        }
        sb.append(str2);
        return builderText.subText(sb.toString()).icon(drawable).build();
    }

    public static MaterialAboutItemOnClickAction createWebViewDialogOnClickAction(Context context, CharSequence charSequence, String str, boolean z, boolean z2) {
        return createWebViewDialogOnClickAction(context, charSequence, context.getString(R.string.mal_close), str, z, z2);
    }

    public static MaterialAboutItemOnClickAction createWebViewDialogOnClickAction(final Context context, final CharSequence charSequence, final CharSequence charSequence2, final String str, final boolean z, final boolean z2) {
        return new MaterialAboutItemOnClickAction() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.1
            @Override // in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction
            public void onClick() {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(charSequence);
                final WebView webView = new WebView(context);
                webView.getSettings().setSupportZoom(z2);
                if (!z2) {
                    webView.getSettings().setLoadWithOverviewMode(true);
                    webView.getSettings().setUseWideViewPort(true);
                }
                if (z) {
                    webView.loadUrl(str);
                } else {
                    webView.loadData(str, "text/html; charset=utf-8", Key.STRING_CHARSET_NAME);
                }
                builder.setView(webView);
                builder.setNegativeButton(charSequence2, new DialogInterface.OnClickListener() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        webView.destroy();
                        dialogInterface.dismiss();
                    }
                });
                builder.create().show();
            }
        };
    }

    public static MaterialAboutActionItem createWebViewDialogItem(Context context, Drawable drawable, CharSequence charSequence, @Nullable CharSequence charSequence2, CharSequence charSequence3, String str, boolean z, boolean z2) {
        return createWebViewDialogItem(context, drawable, charSequence, charSequence2, charSequence3, context.getString(R.string.mal_close), str, z, z2);
    }

    public static MaterialAboutActionItem createWebViewDialogItem(Context context, Drawable drawable, CharSequence charSequence, @Nullable CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str, boolean z, boolean z2) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(charSequence2).icon(drawable).setOnClickAction(createWebViewDialogOnClickAction(context, charSequence3, charSequence4, str, z, z2)).build();
    }

    public static MaterialAboutActionItem createSimpleDimText(CharSequence charSequence) {
        return new MaterialAboutActionItem.Builder().subText(charSequence).build();
    }

    public static MaterialAboutItemOnClickAction createWebsiteOnClickAction(final Context context, final Uri uri) {
        return new MaterialAboutItemOnClickAction() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.2
            @Override // in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction
            public void onClick() {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                try {
                    context.startActivity(intent);
                } catch (Exception unused) {
                    Toast.makeText(context, R.string.mal_activity_exception, 0).show();
                }
            }
        };
    }

    public static MaterialAboutActionItem createWebsiteActionItem(Context context, Drawable drawable, CharSequence charSequence, boolean z, Uri uri) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(z ? uri.toString() : null).icon(drawable).setOnClickAction(createWebsiteOnClickAction(context, uri)).build();
    }

    public static MaterialAboutActionItem createWebsiteActionItem(Context context, String str, CharSequence charSequence, boolean z, Uri uri) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(z ? uri.toString() : null).iconUrl(str).setOnClickAction(createWebsiteOnClickAction(context, uri)).build();
    }

    public static MaterialAboutItemOnClickAction createRateOnClickAction(final Context context) {
        final Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + context.getPackageName()));
        if (Build.VERSION.SDK_INT >= 21) {
            intent.addFlags(1208483840);
        } else {
            intent.addFlags(1207959552);
        }
        return new MaterialAboutItemOnClickAction() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.3
            @Override // in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction
            public void onClick() {
                try {
                    context.startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + context.getPackageName())));
                }
            }
        };
    }

    public static MaterialAboutActionItem createRateActionItem(Context context, Drawable drawable, CharSequence charSequence, @Nullable CharSequence charSequence2) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(charSequence2).icon(drawable).setOnClickAction(createRateOnClickAction(context)).build();
    }

    public static MaterialAboutItemOnClickAction createEmailOnClickAction(Context context, String str, String str2) {
        return createEmailOnClickAction(context, str, str2, context.getString(R.string.mal_send_email));
    }

    public static MaterialAboutItemOnClickAction createEmailOnClickAction(final Context context, String str, String str2, final CharSequence charSequence) {
        final Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(MailTo.MAILTO_SCHEME + str));
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        return new MaterialAboutItemOnClickAction() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.4
            @Override // in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction
            public void onClick() {
                try {
                    context.startActivity(Intent.createChooser(intent, charSequence));
                } catch (Exception unused) {
                    Toast.makeText(context, R.string.mal_activity_exception, 0).show();
                }
            }
        };
    }

    public static MaterialAboutActionItem createEmailItem(Context context, Drawable drawable, CharSequence charSequence, boolean z, String str, String str2, CharSequence charSequence2) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(z ? str : null).icon(drawable).setOnClickAction(createEmailOnClickAction(context, str, str2, charSequence2)).build();
    }

    public static MaterialAboutActionItem createEmailItem(Context context, Drawable drawable, CharSequence charSequence, boolean z, String str, String str2) {
        return createEmailItem(context, drawable, charSequence, z, str, str2, context.getString(R.string.mal_send_email));
    }

    public static MaterialAboutItemOnClickAction createPhoneOnClickAction(final Context context, String str) {
        final Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:" + str));
        return new MaterialAboutItemOnClickAction() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.5
            @Override // in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction
            public void onClick() {
                try {
                    context.startActivity(intent);
                } catch (Exception unused) {
                    Toast.makeText(context, R.string.mal_activity_exception, 0).show();
                }
            }
        };
    }

    public static MaterialAboutActionItem createPhoneItem(Context context, Drawable drawable, CharSequence charSequence, boolean z, String str) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(z ? str : null).icon(drawable).setOnClickAction(createPhoneOnClickAction(context, str)).build();
    }

    public static MaterialAboutItemOnClickAction createMapOnClickAction(final Context context, String str) {
        final Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("geo:0,0").buildUpon().appendQueryParameter("q", str).build());
        return new MaterialAboutItemOnClickAction() { // from class: in.sketchub.app.ui.fragment.about.ConvenienceBuilder.6
            @Override // in.sketchub.app.ui.fragment.about.items.MaterialAboutItemOnClickAction
            public void onClick() {
                try {
                    context.startActivity(intent);
                } catch (Exception unused) {
                    Toast.makeText(context, R.string.mal_activity_exception, 0).show();
                }
            }
        };
    }

    public static MaterialAboutActionItem createMapItem(Context context, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, String str) {
        return new MaterialAboutActionItem.Builder().text(charSequence).subText(charSequence2).icon(drawable).setOnClickAction(createMapOnClickAction(context, str)).build();
    }

    public static MaterialAboutCard createLicenseCard(Context context, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, OpenSourceLicense openSourceLicense) {
        return new MaterialAboutCard.Builder().addItem(new MaterialAboutActionItem.Builder().icon(drawable).setIconGravity(0).text(charSequence).subText(String.format(context.getString(openSourceLicense.getResourceId()), charSequence2, charSequence3)).build()).build();
    }
}
