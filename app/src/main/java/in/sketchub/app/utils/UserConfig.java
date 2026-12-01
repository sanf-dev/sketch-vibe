package in.sketchub.app.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.os.EnvironmentCompat;
import com.google.ads.mediation.facebook.FacebookAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.chip.Chip;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import in.sketchub.app.MyApplication;
import in.sketchub.app.R;
import in.sketchub.app.net.SketchubNet;
import in.sketchub.app.ui.AboutBadgesBottomdialogFragment;
import in.sketchub.app.ui.actionbar.Theme;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ApplySharedPref"})
public class UserConfig {
    private static volatile UserConfig Instance = null;
    public static final String TAG = "UserConfig";

    public static UserConfig getInstance() {
        if (Instance == null) {
            synchronized (UserConfig.class) {
                Instance = new UserConfig();
            }
        }
        return Instance;
    }

    public String getProfileUrl() {
        return getPreferences().getString("profileUrl", "");
    }

    public void setProfileUrl(String str) {
        getPreferences().edit().putString("profileUrl", str).commit();
    }

    public String getName() {
        return getPreferences().getString(AppMeasurementSdk.ConditionalUserProperty.NAME, EnvironmentCompat.MEDIA_UNKNOWN);
    }

    public void setName(String str) {
        getPreferences().edit().putString(AppMeasurementSdk.ConditionalUserProperty.NAME, str).commit();
    }

    public int getBadge() {
        return getPreferences().getInt("badge", 0);
    }

    public void setBadge(int i) {
        getPreferences().edit().putInt("badge", i).commit();
    }

    public boolean isLoggedIn() {
        return getPreferences().getBoolean("loggedIn", false);
    }

    public String getPlainEmail() {
        return getPreferences().getString("email_plain", EnvironmentCompat.MEDIA_UNKNOWN);
    }

    public void saveLoginDetails(String str, String str2, int i) {
        SharedPreferences.Editor editorEdit = getPreferences().edit();
        editorEdit.putBoolean("loggedIn", true);
        editorEdit.putString("email", Utilities.encrypt(str));
        editorEdit.putString("email_plain", str);
        editorEdit.putString("password", Utilities.encrypt(str2));
        editorEdit.putInt(FacebookAdapter.KEY_ID, i);
        editorEdit.commit();
    }

    public void logout() {
        SharedPreferences.Editor editorEdit = getPreferences().edit();
        editorEdit.putBoolean("loggedIn", false);
        editorEdit.putString("email", null);
        editorEdit.putString("email_plain", null);
        editorEdit.putString("password", null);
        editorEdit.putString("profileurl", null);
        editorEdit.putInt(FacebookAdapter.KEY_ID, 0);
        editorEdit.commit();
    }

    public String getEmail() {
        return getPreferences().getString("email", "");
    }

    public String getPassword() {
        return getPreferences().getString("password", "");
    }

    public int getId() {
        return getPreferences().getInt(FacebookAdapter.KEY_ID, 0);
    }

    private SharedPreferences getPreferences() {
        return MyApplication.applicationContext.getSharedPreferences("userconfig", 0);
    }

    public String getCountry() {
        return getPreferences().getString("country", "");
    }

    public void setCountry(String str) {
        getPreferences().edit().putString("country", str).commit();
    }

    public String getCountryCode() {
        return getPreferences().getString("country_code", "");
    }

    public void setCountryCode(String str) {
        getPreferences().edit().putString("country_code", str).commit();
    }

    public void fetchUserInfo() {
        HashMap<String, String> map = new HashMap<>();
        UserConfig userConfig = getInstance();
        map.put("email", userConfig.getEmail());
        map.put("password", userConfig.getPassword());
        map.put("sha256", Utilities.sha256());
        map.put("uid", "" + userConfig.getId());
        map.put("profile_uid", String.valueOf(userConfig.getId()));
        SketchubNet.getInstance(MyApplication.applicationContext).post("http://192.168.43.231:8000/api/v2/view_profile.php", map, new SketchubNet.RequestListener() { // from class: in.sketchub.app.utils.UserConfig.1
            @Override // in.sketchub.app.net.SketchubNet.RequestListener
            public /* synthetic */ void onErrorResponse(String str) {
                SketchubNet.RequestListener.CC.$default$onErrorResponse(this, str);
            }

            @Override // in.sketchub.app.net.SketchubNet.RequestListener
            public /* synthetic */ void onResponse(byte[] bArr) {
                SketchubNet.RequestListener.CC.$default$onResponse((SketchubNet.RequestListener) this, bArr);
            }

            @Override // in.sketchub.app.net.SketchubNet.RequestListener
            public void onResponse(Object obj) {
                try {
                    HashMap map2 = (HashMap) new Gson().fromJson((String) obj, new TypeToken<HashMap<String, String>>() { // from class: in.sketchub.app.utils.UserConfig.1.1
                    }.getType());
                    if (((String) map2.get(NotificationCompat.CATEGORY_STATUS)).equals(FirebaseAnalytics.Param.SUCCESS)) {
                        HashMap map3 = (HashMap) new Gson().fromJson((String) map2.get("user_details"), new TypeToken<HashMap<String, String>>() { // from class: in.sketchub.app.utils.UserConfig.1.2
                        }.getType());
                        UserConfig.this.setBadge(Integer.parseInt((String) map3.get("badge")));
                        UserConfig.this.setProfileUrl((String) map3.get("profilepic"));
                        UserConfig.this.setName((String) map3.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
                        UserConfig.this.setCountry((String) map3.get("country"));
                        UserConfig.this.setCountryCode((String) map3.get("countryCode"));
                        NotificationCenter.getInstance().postNotificationName(NotificationCenter.userInfoDidLoad, null);
                    }
                } catch (Exception unused) {
                }
            }
        }, TAG);
    }

    public static class User {
        public static final int ADMIN = 50;
        public static final int BETA_TESTER = 10;
        public static final int DEFAULT = 0;
        public static final int DEVELOPER = 60;
        public static final int MODERATOR = 40;
        public static final int PREMIUM = 15;
        public static final int VERIFIED = 5;
        public static final int VIP = 20;

        public static String getName(int i) {
            if (i == 0) {
                return "Normal user";
            }
            if (i == 5) {
                return "Verified";
            }
            if (i == 10) {
                return "Beta tester";
            }
            if (i == 15) {
                return "Premium";
            }
            if (i == 20) {
                return "VIP";
            }
            if (i == 40) {
                return "Moderator";
            }
            if (i != 50) {
                return i != 60 ? "Unknown" : "Developer";
            }
            return "Admin";
        }

        @ColorInt
        public static int getColor(int i) {
            if (i == 5) {
                return Theme.getColor(Theme.key_windowBackgroundWhiteVerifiedText);
            }
            if (i != 15 && i != 20 && i != 40 && i != 50 && i != 60) {
                return Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
            }
            return Theme.getColor(Theme.key_windowBackgroundWhiteBlueHeader);
        }

        public static void updateBadge(int i, ImageView imageView, Context context) {
            imageView.setVisibility(0);
            if (i == 5) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.check_decagram));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_verified)));
                return;
            }
            if (i == 10) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.test_tube));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_betaTester)));
                return;
            }
            if (i == 15) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.star_fill));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_premium)));
                return;
            }
            if (i == 20) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.diamond));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_vip)));
                return;
            }
            if (i == 40) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.shield_star_fill));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_moderator)));
            } else if (i == 50) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.crown));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_admin)));
            } else if (i == 60) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.box_curly_braces));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_developer)));
            } else {
                imageView.setVisibility(8);
            }
        }

        public static void updateCommentsBadge(int i, Chip chip, ImageView imageView, final Context context) {
            chip.setVisibility(8);
            imageView.setVisibility(0);
            chip.setOnClickListener(new View.OnClickListener() { // from class: in.sketchub.app.utils.UserConfig$User$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserConfig.User.lambda$updateCommentsBadge$0(context, view);
                }
            });
            imageView.setOnClickListener(new View.OnClickListener() { // from class: in.sketchub.app.utils.UserConfig$User$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserConfig.User.lambda$updateCommentsBadge$1(context, view);
                }
            });
            if (i == 5) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.check_decagram));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_verified)));
                return;
            }
            if (i == 10) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.test_tube));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_betaTester)));
                return;
            }
            if (i == 15) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.star_fill));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_premium)));
                return;
            }
            if (i == 20) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.diamond));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_vip)));
                return;
            }
            if (i == 40) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.shield_star_fill));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_moderator)));
            } else if (i == 50) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.crown));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_admin)));
            } else if (i == 60) {
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.box_curly_braces));
                imageView.setImageTintList(ColorStateList.valueOf(Theme.getColor(Theme.key_badge_developer)));
            } else {
                chip.setVisibility(8);
                imageView.setVisibility(8);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$updateCommentsBadge$0(Context context, View view) {
            new AboutBadgesBottomdialogFragment().show(((AppCompatActivity) context).getSupportFragmentManager(), "badges");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$updateCommentsBadge$1(Context context, View view) {
            new AboutBadgesBottomdialogFragment().show(((AppCompatActivity) context).getSupportFragmentManager(), "badges");
        }
    }
}
