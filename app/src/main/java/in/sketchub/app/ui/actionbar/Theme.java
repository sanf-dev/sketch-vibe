package in.sketchub.app.ui.actionbar;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.util.StateSet;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import in.sketchub.app.MyApplication;
import in.sketchub.app.ui.components.CombinedDrawable;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.NotificationCenter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class Theme {
    private static Field BitmapDrawable_mColorFilter = null;
    private static Method StateListDrawable_getStateDrawableMethod = null;
    private static HashMap<String, Integer> animatingColors = null;
    public static Drawable chat_composeShadowDrawable = null;
    public static Paint checkboxSquare_backgroundPaint = null;
    public static Paint checkboxSquare_checkPaint = null;
    public static Paint checkboxSquare_eraserPaint = null;
    private static HashMap<String, Integer> currentColorsNoAccent = null;
    public static ThemeInfo currentTheme = null;
    private static final HashMap<String, Integer> defaultColors;
    private static final HashMap<String, Integer> defaultColorsDark;
    public static Paint dividerPaint = null;
    public static final String key_actionBarActionModeDefault = "actionBarActionModeDefault";
    public static final String key_actionBarActionModeDefaultIcon = "actionBarActionModeDefaultIcon";
    public static final String key_actionBarActionModeDefaultSelector = "actionBarActionModeDefaultSelector";
    public static final String key_actionBarActionModeDefaultTop = "actionBarActionModeDefaultTop";
    public static final String key_actionBarDefault = "actionBarDefault";
    public static final String key_actionBarDefaultIcon = "actionBarDefaultIcon";
    public static final String key_actionBarDefaultSearch = "actionBarDefaultSearch";
    public static final String key_actionBarDefaultSearchPlaceholder = "actionBarDefaultSearchPlaceholder";
    public static final String key_actionBarDefaultSelector = "actionBarDefaultSelector";
    public static final String key_actionBarDefaultSubmenuBackground = "actionBarDefaultSubmenuBackground";
    public static final String key_actionBarDefaultSubmenuItem = "actionBarDefaultSubmenuItem";
    public static final String key_actionBarDefaultSubmenuItemIcon = "actionBarDefaultSubmenuItemIcon";
    public static final String key_actionBarDefaultSubtitle = "actionBarDefaultSubtitle";
    public static final String key_actionBarDefaultTitle = "actionBarDefaultTitle";
    public static final String key_actionBarTipBackground = "actionBarTipBackground";
    public static final String key_actionBarWhiteSelector = "actionBarWhiteSelector";
    public static final String key_avatar_actionBarIconBlue = "avatar_actionBarIconBlue";
    public static final String key_avatar_backgroundBlue = "avatar_backgroundBlue";
    public static final String key_avatar_border = "avatar_border";
    public static final String key_badge_admin = "badge_admin";
    public static final String key_badge_background = "badge_background";
    public static final String key_badge_betaTester = "badge_betaTester";
    public static final String key_badge_developer = "badge_developer";
    public static final String key_badge_moderator = "badge_moderator";
    public static final String key_badge_premium = "badge_premium";
    public static final String key_badge_verified = "badge_verified";
    public static final String key_badge_vip = "badge_vip";
    public static final String key_chat_attachPhotoBackground = "chat_attachPhotoBackground";
    public static final String key_checkbox = "checkbox";
    public static final String key_checkboxCheck = "checkboxCheck";
    public static final String key_checkboxDisabled = "checkboxDisabled";
    public static final String key_chip_privateBackground = "chip_privateBackground";
    public static final String key_dialogBackground = "dialogBackground";
    public static final String key_dialogButton = "dialogButton";
    public static final String key_dialogButtonSelector = "dialogButtonSelector";
    public static final String key_dialogIcon = "dialogIcon";
    public static final String key_dialogLineProgress = "dialogLineProgress";
    public static final String key_dialogLineProgressBackground = "dialogLineProgressBackground";
    public static final String key_dialogProgressCircle = "dialogProgressCircle";
    public static final String key_dialogRadioBackground = "dialogRadioBackground";
    public static final String key_dialogRadioBackgroundChecked = "dialogRadioBackgroundChecked";
    public static final String key_dialogScrollGlow = "dialogScrollGlow";
    public static final String key_dialogTextBlack = "dialogTextBlack";
    public static final String key_dialogTextBlue = "dialogTextBlue";
    public static final String key_dialogTextGray2 = "dialogTextGray2";
    public static final String key_dialogTextGray3 = "dialogTextGray3";
    public static final String key_dialogTextGray4 = "dialogTextGray4";
    public static final String key_dialogTextLink = "dialogTextLink";
    public static final String key_dialog_inlineProgress = "dialog_inlineProgress";
    public static final String key_dialog_inlineProgressBackground = "dialog_inlineProgressBackground";
    public static final String key_divider = "divider";
    public static final String key_emptyListPlaceholder = "emptyListPlaceholder";
    public static final String key_fabColor = "fabColor";
    public static final String key_fab_actionPressedBackground = "profile_actionPressedBackground";
    public static final String key_fastScrollActive = "fastScrollActive";
    public static final String key_fastScrollInactive = "fastScrollInactive";
    public static final String key_fastScrollText = "fastScrollText";
    public static final String key_groupcreate_spanBackground = "groupcreate_spanBackground";
    public static final String key_highlightJavaAnnotation = "highlightJavaAnnotation";
    public static final String key_highlightJavaComment = "highlightJavaComment";
    public static final String key_highlightJavaCommon = "highlightJavaCommon";
    public static final String key_highlightJavaKeyword = "highlightJavaKeyword";
    public static final String key_imageColorOnSurface = "imageColorSurface";
    public static final String key_listSelector = "listSelectorSDK21";
    public static final String key_profile_actionBackground = "profile_actionBackground";
    public static final String key_profile_actionIcon = "profile_actionIcon";
    public static final String key_profile_title = "profile_title";
    public static final String key_progressCircle = "progressCircle";
    public static final String key_radioBackground = "radioBackground";
    public static final String key_radioBackgroundChecked = "radioBackgroundChecked";
    public static final String key_switch2Track = "switch2Track";
    public static final String key_switch2TrackChecked = "switch2TrackChecked";
    public static final String key_switchTrack = "switchTrack";
    public static final String key_switchTrackBlue = "switchTrackBlue";
    public static final String key_switchTrackBlueChecked = "switchTrackBlueChecked";
    public static final String key_switchTrackBlueSelector = "switchTrackBlueSelector";
    public static final String key_switchTrackBlueSelectorChecked = "switchTrackBlueSelectorChecked";
    public static final String key_switchTrackBlueThumb = "switchTrackBlueThumb";
    public static final String key_switchTrackBlueThumbChecked = "switchTrackBlueThumbChecked";
    public static final String key_switchTrackChecked = "switchTrackChecked";
    public static final String key_tabSelectedBlueText = "tabSelectedBlueText";
    public static final String key_tabSelectedIndicator = "tabSelectedIndicator";
    public static final String key_textColorOnPrimarySurface = "textColorOnPrimarySurface";
    public static final String key_windowBackgroundGray = "windowBackgroundGray";
    public static final String key_windowBackgroundWhite = "windowBackgroundWhite";
    public static final String key_windowBackgroundWhiteBlack = "windowBackgroundBlack";
    public static final String key_windowBackgroundWhiteBlackText = "windowBackgroundWhiteBlackText";
    public static final String key_windowBackgroundWhiteBlueHeader = "windowBackgroundWhiteBlueHeader";
    public static final String key_windowBackgroundWhiteBlueLink = "windowBackgroundWhiteBlueLink";
    public static final String key_windowBackgroundWhiteBlueText = "windowBackgroundWhiteBlueText";
    public static final String key_windowBackgroundWhiteCursor = "windowBackgroundWhiteCursor";
    public static final String key_windowBackgroundWhiteGrayIcon = "windowBackgroundWhiteGrayIcon";
    public static final String key_windowBackgroundWhiteGrayText2 = "windowBackgroundWhiteGrayText2";
    public static final String key_windowBackgroundWhiteLinkText = "windowBackgroundWhiteLinkText";
    public static final String key_windowBackgroundWhitePlacholder = "windowBackgroundWhitePlaceholder";
    public static final String key_windowBackgroundWhiteRedText = "windowBackgroundWhiteRedText";
    public static final String key_windowBackgroundWhiteValueText = "windowBackgroundWhiteValueText";
    public static Drawable moveUpDrawable;
    public static ArrayList<ThemeInfo> themes;
    private static final HashMap<String, ThemeInfo> themesDict;
    private static final Paint maskPaint = new Paint(1);
    public static String key_windowBackgroundWhiteVerifiedText = "windowBackgroundWhiteVerifiedText";
    public static String key_windowBackgroundWhiteOrangeText = "windowBackgroundWhiteOrangeText";
    public static Paint chat_composeBackgroundPaint = new Paint();
    public static Paint dialogs_onlineCirclePaint = new Paint();
    public static Paint chat_statusPaint = new Paint(1);
    public static PorterDuffColorFilter colorFilter = new PorterDuffColorFilter(16671330, PorterDuff.Mode.MULTIPLY);
    private static final HashMap<String, Integer> currentColors = new HashMap<>();

    static {
        HashMap<String, Integer> map = new HashMap<>();
        defaultColors = map;
        HashMap<String, Integer> map2 = new HashMap<>();
        defaultColorsDark = map2;
        map.put(key_highlightJavaAnnotation, -14244198);
        map.put(key_highlightJavaKeyword, -1499549);
        map.put(key_highlightJavaCommon, -769226);
        map.put(key_highlightJavaComment, -6381922);
        map.put(key_dialogBackground, -1);
        map.put(key_dialogLineProgress, -11371101);
        map.put(key_dialogLineProgressBackground, -2368549);
        map.put(key_dialog_inlineProgressBackground, -151981323);
        map.put(key_dialog_inlineProgress, -9735304);
        map.put(key_dialogButton, -11955764);
        map.put(key_dialogButtonSelector, 251658240);
        map.put(key_dialogScrollGlow, -657673);
        map.put(key_dialogProgressCircle, -14115349);
        map.put(key_dialogTextBlue, -13660983);
        map.put(key_dialogIcon, -10395295);
        map.put(key_dialogTextBlack, -14540254);
        map.put(key_dialogTextLink, -15108398);
        map.put(key_checkbox, -10567099);
        map.put(key_checkboxCheck, -1);
        map.put(key_checkboxDisabled, -5195326);
        map.put(key_avatar_backgroundBlue, -11232035);
        map.put(key_groupcreate_spanBackground, -855310);
        map.put(key_avatar_actionBarIconBlue, -1);
        map.put(key_fab_actionPressedBackground, -855310);
        map.put(key_windowBackgroundWhiteBlack, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        map.put(key_windowBackgroundWhiteValueText, -10066330);
        map.put(key_windowBackgroundWhiteLinkText, -14575885);
        map.put(key_windowBackgroundWhite, -1);
        map.put(key_windowBackgroundWhiteBlackText, -14540254);
        map.put(key_windowBackgroundWhiteRedText, -3319206);
        map.put(key_windowBackgroundWhiteGrayText2, -10066330);
        map.put(key_windowBackgroundWhiteGrayIcon, -8288629);
        map.put(key_windowBackgroundGray, -986896);
        map.put(key_windowBackgroundWhiteBlueHeader, -14575885);
        map.put(key_windowBackgroundWhiteBlueText, -14575885);
        map.put(key_avatar_border, -14575885);
        map.put(key_windowBackgroundWhiteBlueLink, -14575885);
        map.put(key_actionBarDefault, -1);
        map.put(key_actionBarActionModeDefault, -1);
        map.put(key_actionBarActionModeDefaultTop, 268435456);
        map.put(key_actionBarDefaultTitle, -14606047);
        map.put(key_actionBarDefaultSubtitle, -10066330);
        map.put(key_actionBarDefaultSelector, -12554860);
        map.put(key_actionBarActionModeDefaultSelector, -12554860);
        map.put(key_actionBarWhiteSelector, 486539264);
        map.put(key_actionBarDefaultSearch, -14606047);
        map.put(key_actionBarDefaultSearchPlaceholder, -1996488705);
        map.put(key_actionBarDefaultSubmenuItem, -14540254);
        map.put(key_actionBarDefaultSubmenuItemIcon, -9999504);
        map.put(key_actionBarDefaultSubmenuBackground, -1);
        map.put(key_chip_privateBackground, -5552196);
        map.put(key_listSelector, 251658240);
        map.put(key_emptyListPlaceholder, -6974059);
        map.put(key_progressCircle, -14904349);
        map.put(key_switchTrack, -5196358);
        map.put(key_switchTrackChecked, -11358743);
        map.put(key_switchTrackBlue, -8221031);
        map.put(key_switchTrackBlueChecked, -12810041);
        map.put(key_switchTrackBlueThumb, -1);
        map.put(key_switchTrackBlueThumbChecked, -1);
        map.put(key_switchTrackBlueSelector, 390089299);
        map.put(key_switchTrackBlueSelectorChecked, 553797505);
        map.put(key_switch2Track, -688514);
        map.put(key_switch2TrackChecked, -11358743);
        map.put(key_actionBarDefaultIcon, -14606047);
        map.put(key_actionBarActionModeDefaultIcon, -9999761);
        map.put(key_fastScrollActive, -11361317);
        map.put(key_fastScrollInactive, -3551791);
        map.put(key_fastScrollText, -1);
        map.put("colorPrimaryTextWhite", -14606047);
        map.put("colorPrimaryTextBlack", -1);
        map.put("surfaceBackground", -1);
        map.put(key_divider, -2500135);
        map.put("drawerBackground", -1);
        map.put("colorPrimaryTextSurface", -1);
        map.put("drawerHeaderBackground", -15108398);
        map.put("drawerHeaderStroke", -15108398);
        map.put("drawerImageColor", -15108398);
        map.put("drawerTextColor", -13750738);
        map.put("imageColorDisabled", -11243910);
        map.put("imageColorPrimary", -14575885);
        map.put("imageColor", -10395295);
        map.put("seekbarColor", -15108398);
        map.put("seekbarBackground", -1315344);
        map.put("buttonPrimary", -14575885);
        map.put("buttonTextColor", -1);
        map.put("outlineColor", -9079435);
        map.put("navigationBarColor", -1);
        map.put(key_fabColor, -15108398);
        map.put(key_imageColorOnSurface, -1);
        map.put(key_tabSelectedBlueText, -14575885);
        map.put(key_tabSelectedIndicator, -14575885);
        map.put(key_windowBackgroundWhiteVerifiedText, -11751600);
        map.put(key_windowBackgroundWhiteOrangeText, -765666);
        map.put(key_badge_background, -1);
        map.put(key_badge_verified, -15557400);
        map.put(key_badge_betaTester, -15557400);
        map.put(key_badge_premium, -15557400);
        map.put(key_badge_vip, -15557400);
        map.put(key_badge_moderator, -15557400);
        map.put(key_badge_admin, -15557400);
        map.put(key_badge_developer, -15557400);
        map.put(key_windowBackgroundWhitePlacholder, -2039584);
        map.put(key_windowBackgroundWhiteCursor, -14575885);
        themes = new ArrayList<>();
        HashMap<String, ThemeInfo> map3 = new HashMap<>();
        themesDict = map3;
        ThemeInfo themeInfo = new ThemeInfo();
        themeInfo.name = "Sketchub Light";
        themeInfo.uuid = "light";
        themeInfo.isDark = false;
        themeInfo.isDefault = true;
        themeInfo.previewColor = -6381922;
        HashMap<String, Integer> map4 = new HashMap<>();
        themeInfo.colors = map4;
        map4.putAll(map);
        ArrayList<ThemeInfo> arrayList = themes;
        currentTheme = themeInfo;
        arrayList.add(themeInfo);
        map3.put(themeInfo.uuid, themeInfo);
        map2.put(key_highlightJavaAnnotation, -14244198);
        map2.put(key_highlightJavaKeyword, -1499549);
        map2.put(key_highlightJavaCommon, -769226);
        map2.put(key_highlightJavaComment, -6381922);
        map2.put(key_dialogBackground, -14277082);
        map2.put(key_dialogLineProgress, -11371101);
        map2.put(key_dialogLineProgressBackground, -2368549);
        map2.put(key_dialog_inlineProgressBackground, -151981323);
        map2.put(key_dialog_inlineProgress, -9735304);
        map2.put(key_dialogIcon, -2171170);
        map2.put(key_dialogButton, -11955764);
        map2.put(key_dialogButtonSelector, 268435455);
        map2.put(key_dialogScrollGlow, -657673);
        map2.put(key_dialogProgressCircle, -14115349);
        map2.put(key_dialogTextBlue, -13660983);
        map2.put(key_dialogTextBlack, -2171170);
        map2.put(key_dialogTextLink, -15108398);
        map2.put(key_checkbox, -10567099);
        map2.put(key_checkboxCheck, -15108398);
        map2.put(key_checkboxDisabled, -5195326);
        map2.put(key_windowBackgroundWhiteBlack, -2171170);
        map2.put(key_windowBackgroundWhiteValueText, -6710887);
        map2.put(key_windowBackgroundWhiteLinkText, -14575885);
        map2.put(key_windowBackgroundWhite, -14671579);
        map2.put(key_windowBackgroundWhiteBlackText, -2171170);
        map2.put(key_windowBackgroundWhiteRedText, -3319206);
        map2.put(key_windowBackgroundWhiteGrayText2, -6841697);
        map2.put(key_windowBackgroundWhiteGrayIcon, -6578266);
        map2.put(key_windowBackgroundGray, -986896);
        map2.put(key_windowBackgroundWhiteBlueHeader, -15108398);
        map2.put(key_windowBackgroundWhiteBlueText, -15108398);
        map2.put(key_avatar_border, -14575885);
        map2.put(key_textColorOnPrimarySurface, -1);
        map2.put(key_chat_attachPhotoBackground, 201326592);
        map2.put(key_fab_actionPressedBackground, 486539264);
        map2.put(key_actionBarDefault, -14671579);
        map2.put(key_actionBarActionModeDefault, -1);
        map2.put(key_actionBarActionModeDefaultTop, 268435456);
        map2.put(key_actionBarDefaultTitle, -2171170);
        map2.put(key_actionBarDefaultSubtitle, -6710887);
        map2.put(key_actionBarDefaultSelector, -12554860);
        map2.put(key_actionBarActionModeDefaultSelector, -12554860);
        map2.put(key_actionBarWhiteSelector, 486539264);
        map2.put(key_actionBarDefaultSearch, -2171170);
        map2.put(key_actionBarDefaultSubmenuItem, -2171170);
        map2.put(key_actionBarDefaultSubmenuItemIcon, -2171170);
        map2.put(key_actionBarDefaultSubmenuBackground, -14277082);
        map2.put(key_chip_privateBackground, -5552196);
        map2.put(key_listSelector, 268435455);
        map2.put(key_emptyListPlaceholder, -6974059);
        map2.put(key_progressCircle, -14904349);
        map2.put(key_switchTrack, -5196358);
        map2.put(key_switchTrackChecked, -11358743);
        map2.put(key_switchTrackBlue, -8221031);
        map2.put(key_switchTrackBlueChecked, -12810041);
        map2.put(key_switchTrackBlueThumb, -2171170);
        map2.put(key_switchTrackBlueThumbChecked, -1);
        map2.put(key_switchTrackBlueSelector, 390089299);
        map2.put(key_switchTrackBlueSelectorChecked, 553797505);
        map2.put(key_switch2Track, -688514);
        map2.put(key_switch2TrackChecked, -11358743);
        map2.put(key_actionBarDefaultIcon, -2171170);
        map2.put(key_actionBarActionModeDefaultIcon, -9999761);
        map2.put(key_fastScrollActive, -11361317);
        map2.put(key_fastScrollInactive, -3551791);
        map2.put(key_fastScrollText, -1);
        map2.put("colorPrimaryTextWhite", -2171170);
        map.put("colorPrimaryTextBlack", -14606047);
        map2.put("surfaceBackground", -14671579);
        map2.put(key_divider, -11842480);
        map2.put("drawerBackground", -14671579);
        map2.put("colorPrimaryTextSurface", -2171170);
        map2.put("drawerHeaderBackground", -15108398);
        map2.put("drawerHeaderStroke", -15108398);
        map2.put("drawerImageColor", -15108398);
        map2.put("drawerTextColor", -2171170);
        map2.put("imageColorDisabled", -7236454);
        map2.put("imageColorPrimary", -14575885);
        map2.put("imageColor", -6578266);
        map2.put("seekbarColor", -15108398);
        map2.put("seekbarBackground", -1315344);
        map2.put("buttonPrimary", -15108398);
        map2.put("buttonTextColor", -1);
        map2.put("outlineColor", -9408400);
        map2.put("navigationBarColor", -14671579);
        map2.put(key_fabColor, -15108398);
        map2.put(key_imageColorOnSurface, -1);
        map2.put(key_tabSelectedBlueText, -14575885);
        map2.put(key_tabSelectedIndicator, -14575885);
        map2.put(key_windowBackgroundWhiteVerifiedText, -11751600);
        map2.put(key_windowBackgroundWhiteOrangeText, -765666);
        map2.put(key_badge_background, -14606047);
        map2.put(key_badge_verified, -15557400);
        map2.put(key_badge_betaTester, -15557400);
        map2.put(key_badge_premium, -15557400);
        map2.put(key_badge_vip, -15557400);
        map2.put(key_badge_moderator, -15557400);
        map2.put(key_badge_admin, -15557400);
        map2.put(key_badge_developer, -15557400);
        map2.put(key_windowBackgroundWhitePlacholder, -12895169);
        map2.put(key_windowBackgroundWhiteCursor, -14575885);
        ThemeInfo themeInfo2 = new ThemeInfo();
        themeInfo2.name = "Dark mode";
        themeInfo2.uuid = "dark";
        boolean z = true;
        themeInfo2.isDark = true;
        themeInfo2.isDefault = true;
        themeInfo2.previewColor = -15592942;
        HashMap<String, Integer> map5 = new HashMap<>();
        themeInfo2.colors = map5;
        map5.putAll(map2);
        ArrayList<ThemeInfo> arrayList2 = themes;
        currentTheme = themeInfo2;
        arrayList2.add(themeInfo2);
        map3.put(themeInfo2.uuid, themeInfo2);
        SharedPreferences sharedPreferences = MyApplication.applicationContext.getSharedPreferences("mainconfig", 0);
        String string = sharedPreferences.getString("theme", null);
        String string2 = sharedPreferences.getString("themes", null);
        if (string2 != null) {
            try {
                ArrayList<ThemeInfo> arrayList3 = new ArrayList();
                arrayList3.addAll((Collection) new Gson().fromJson(string2, new TypeToken<ArrayList<ThemeInfo>>() { // from class: in.sketchub.app.ui.actionbar.Theme.1
                }.getType()));
                for (ThemeInfo themeInfo3 : arrayList3) {
                    if (!themeInfo3.uuid.equals("light") && !themeInfo3.uuid.equals("dark")) {
                        themes.add(themeInfo3);
                    }
                }
            } catch (Exception e) {
                AndroidUtilities.showToast(e.toString());
            }
        } else {
            sharedPreferences.edit().putString("themes", new Gson().toJson(themes)).commit();
        }
        if (string != null) {
            Iterator<ThemeInfo> it = themes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                ThemeInfo next = it.next();
                if (next.uuid.equals(string)) {
                    applyTheme(next);
                    break;
                }
            }
            if (z) {
                return;
            }
            applyTheme(themes.get(0));
            return;
        }
        applyTheme(themes.get(0));
    }

    public static Drawable createBarSelectorDrawable(int i) {
        return createBarSelectorDrawable(i, true);
    }

    public static void setDrawableColor(Drawable drawable, int i) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static HashMap<String, Integer> getDefaultMap(boolean z) {
        if (z) {
            return defaultColorsDark;
        }
        return defaultColors;
    }

    public static Drawable getRoundRectSelectorDrawable(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i & ViewCompat.MEASURED_SIZE_MASK) | 419430400}), null, createRoundRectDrawable(AndroidUtilities.dp(3.0f), -1));
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {R.attr.state_pressed};
        int iDp = AndroidUtilities.dp(3.0f);
        int i2 = (i & ViewCompat.MEASURED_SIZE_MASK) | 419430400;
        stateListDrawable.addState(iArr, createRoundRectDrawable(iDp, i2));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, createRoundRectDrawable(AndroidUtilities.dp(3.0f), i2));
        stateListDrawable.addState(StateSet.WILD_CARD, new ColorDrawable(0));
        return stateListDrawable;
    }

    public static void createDialogDrawable(Context context) {
        Drawable drawable = context.getResources().getDrawable(in.sketchub.app.R.drawable.preview_open);
        moveUpDrawable = drawable;
        setDrawableColor(drawable, getColor("imageColor"));
    }

    public static Drawable createBarSelectorDrawable(int i, boolean z) {
        Drawable drawable;
        if (Build.VERSION.SDK_INT >= 21) {
            if (z) {
                maskPaint.setColor(-1);
                drawable = new Drawable() { // from class: in.sketchub.app.ui.actionbar.Theme.2
                    @Override // android.graphics.drawable.Drawable
                    public int getOpacity() {
                        return 0;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void setAlpha(int i2) {
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void setColorFilter(ColorFilter colorFilter2) {
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void draw(Canvas canvas) {
                        Rect bounds = getBounds();
                        canvas.drawCircle(bounds.centerX(), bounds.centerY(), AndroidUtilities.dp(18.0f), Theme.maskPaint);
                    }
                };
            } else {
                drawable = null;
            }
            return new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{i}), null, drawable);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(i));
        stateListDrawable.addState(new int[]{R.attr.state_focused}, new ColorDrawable(i));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, new ColorDrawable(i));
        stateListDrawable.addState(new int[]{R.attr.state_activated}, new ColorDrawable(i));
        stateListDrawable.addState(new int[0], new ColorDrawable(0));
        return stateListDrawable;
    }

    public static void saveCurrentTheme(ThemeInfo themeInfo, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList;
        boolean z4 = false;
        SharedPreferences sharedPreferences = MyApplication.applicationContext.getSharedPreferences("mainconfig", 0);
        String string = sharedPreferences.getString("themes", null);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (string == null) {
            arrayList = new ArrayList();
            arrayList.add(themeInfo);
        } else {
            ArrayList<ThemeInfo> arrayList2 = (ArrayList) new Gson().fromJson(string, new TypeToken<ArrayList<ThemeInfo>>() { // from class: in.sketchub.app.ui.actionbar.Theme.3
            }.getType());
            for (ThemeInfo themeInfo2 : arrayList2) {
                if (themeInfo2.equals(themeInfo)) {
                    themeInfo2.colors.putAll(z3 ? currentColors : themeInfo.colors);
                    z4 = true;
                    break;
                }
            }
            if (!z4) {
                arrayList2.add(themeInfo);
            }
            arrayList = arrayList2;
        }
        editorEdit.putString("themes", new Gson().toJson(arrayList)).commit();
        editorEdit.putString("theme", themeInfo.uuid).commit();
    }

    @SuppressLint({"ApplySharedPref"})
    public static void importTheme(ThemeInfo themeInfo) {
        SharedPreferences sharedPreferences = MyApplication.applicationContext.getSharedPreferences("mainconfig", 0);
        String string = sharedPreferences.getString("themes", null);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ArrayList arrayList = (ArrayList) new Gson().fromJson(string, new TypeToken<ArrayList<ThemeInfo>>() { // from class: in.sketchub.app.ui.actionbar.Theme.4
        }.getType());
        if (!arrayList.contains(themeInfo)) {
            arrayList.add(themeInfo);
        } else {
            arrayList.set(arrayList.indexOf(themeInfo), themeInfo);
        }
        editorEdit.putString("themes", new Gson().toJson(arrayList)).commit();
        NotificationCenter.getInstance().postNotificationName(NotificationCenter.didUpdateTheme, Integer.valueOf(arrayList.size()));
    }

    public static ThemeInfo getCurrentTheme() {
        return currentTheme;
    }

    public static void applyTheme(ThemeInfo themeInfo) {
        currentTheme = themeInfo;
        refreshThemeColors();
    }

    public static int getColor(String str) {
        return getColor(str, null, false);
    }

    public static int getColor(String str, boolean[] zArr) {
        return getColor(str, zArr, false);
    }

    public static int getColor(String str, boolean[] zArr, boolean z) {
        Integer num;
        if (str.contains("#")) {
            return Color.parseColor(str);
        }
        HashMap<String, Integer> map = animatingColors;
        if (map != null && (num = map.get(str)) != null) {
            return num.intValue();
        }
        try {
            HashMap<String, Integer> map2 = currentColors;
            if (map2.get(str) != null) {
                return map2.get(str).intValue();
            }
            return defaultColors.get(str).intValue();
        } catch (Exception unused) {
            AndroidUtilities.showToast("Key doesn't exist: " + str);
            return 0;
        }
    }

    public static void setColor(String str, int i, boolean z) {
        if (z) {
            currentColors.put(str, Integer.valueOf(getDefaultColor(str)));
        } else {
            currentColors.put(str, Integer.valueOf(i));
        }
    }

    public static int getDefaultColor(String str) {
        Integer num = defaultColors.get(str);
        if (currentTheme.isDark) {
            num = defaultColorsDark.get(str);
        }
        return num == null ? SupportMenu.CATEGORY_MASK : num.intValue();
    }

    public static void refreshThemeColors() {
        HashMap<String, Integer> map = currentColors;
        map.clear();
        map.putAll(currentTheme.colors);
    }

    public static Drawable getSelectorDrawable(boolean z) {
        return getSelectorDrawable(getColor(key_listSelector), z);
    }

    public static Drawable getSelectorDrawable(int i, boolean z) {
        if (z) {
            return getSelectorDrawable(i, key_windowBackgroundWhite);
        }
        return createSelectorDrawable(i, 2);
    }

    public static Drawable getSelectorDrawable(int i, String str) {
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i}), new ColorDrawable(getColor(str)), new ColorDrawable(-1));
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(i));
            stateListDrawable.addState(new int[]{R.attr.state_selected}, new ColorDrawable(i));
            stateListDrawable.addState(StateSet.WILD_CARD, new ColorDrawable(getColor(str)));
            return stateListDrawable;
        }
        return createSelectorDrawable(i, 2);
    }

    public static Drawable getSelectorDrawable2(int i, int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i}), new ColorDrawable(i2), new ColorDrawable(-1));
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(i));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, new ColorDrawable(i));
        stateListDrawable.addState(StateSet.WILD_CARD, new ColorDrawable(i2));
        return stateListDrawable;
    }

    public static void setMaskDrawableRad(Drawable drawable, int i, int i2) {
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            int numberOfLayers = rippleDrawable.getNumberOfLayers();
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                if (rippleDrawable.getDrawable(i3) instanceof RippleRadMaskDrawable) {
                    rippleDrawable.setDrawableByLayerId(R.id.mask, new RippleRadMaskDrawable(i, i2));
                    return;
                }
            }
        }
    }

    public static Drawable createSelectorDrawable(int i) {
        return createSelectorDrawable(i, 1, -1);
    }

    public static Drawable createSelectorDrawable(int i, int i2) {
        return createSelectorDrawable(i, i2, -1);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    public static Drawable createSelectorDrawable(int i, final int i2, int i3) {
        Drawable colorDrawable;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 21) {
            if ((i2 == 1 || i2 == 5) && i4 >= 23) {
                colorDrawable = null;
            } else if (i2 == 1 || i2 == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                maskPaint.setColor(-1);
                colorDrawable = new Drawable() { // from class: in.sketchub.app.ui.actionbar.Theme.5
                    RectF rect;

                    @Override // android.graphics.drawable.Drawable
                    public int getOpacity() {
                        return 0;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void setAlpha(int i5) {
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void setColorFilter(ColorFilter colorFilter2) {
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void draw(Canvas canvas) {
                        int iDp;
                        Rect bounds = getBounds();
                        int i5 = i2;
                        if (i5 != 7) {
                            if (i5 == 1 || i5 == 6) {
                                iDp = AndroidUtilities.dp(20.0f);
                            } else if (i5 == 3) {
                                iDp = Math.max(bounds.width(), bounds.height()) / 2;
                            } else {
                                iDp = (int) Math.ceil(Math.sqrt(((bounds.left - bounds.centerX()) * (bounds.left - bounds.centerX())) + ((bounds.top - bounds.centerY()) * (bounds.top - bounds.centerY()))));
                            }
                            canvas.drawCircle(bounds.centerX(), bounds.centerY(), iDp, Theme.maskPaint);
                            return;
                        }
                        if (this.rect == null) {
                            this.rect = new RectF();
                        }
                        this.rect.set(bounds);
                        canvas.drawRoundRect(this.rect, AndroidUtilities.dp(6.0f), AndroidUtilities.dp(6.0f), Theme.maskPaint);
                    }
                };
            } else if (i2 == 2) {
                colorDrawable = new ColorDrawable(-1);
            } else {
                colorDrawable = null;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i}), null, colorDrawable);
            if (i4 >= 23) {
                if (i2 == 1) {
                    if (i3 <= 0) {
                        i3 = AndroidUtilities.dp(20.0f);
                    }
                    rippleDrawable.setRadius(i3);
                } else if (i2 == 5) {
                    rippleDrawable.setRadius(-1);
                }
            }
            return rippleDrawable;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(i));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, new ColorDrawable(i));
        stateListDrawable.addState(StateSet.WILD_CARD, new ColorDrawable(0));
        return stateListDrawable;
    }

    public static void setCombinedDrawableColor(Drawable drawable, int i, boolean z) {
        Drawable background;
        if (drawable instanceof CombinedDrawable) {
            if (z) {
                background = ((CombinedDrawable) drawable).getIcon();
            } else {
                background = ((CombinedDrawable) drawable).getBackground();
            }
            if (background instanceof ColorDrawable) {
                ((ColorDrawable) background).setColor(i);
            } else {
                background.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public static Drawable createRoundRectDrawable(int i, int i2) {
        float f = i;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i2);
        return shapeDrawable;
    }

    public static Drawable createRadSelectorDrawable(int i, final int i2, final int i3) {
        if (Build.VERSION.SDK_INT >= 21) {
            maskPaint.setColor(-1);
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i}), null, new Drawable() { // from class: in.sketchub.app.ui.actionbar.Theme.6
                private final Path path = new Path();
                private final RectF rect = new RectF();
                private final float[] radii = new float[8];

                @Override // android.graphics.drawable.Drawable
                public int getOpacity() {
                    return 0;
                }

                @Override // android.graphics.drawable.Drawable
                public void setAlpha(int i4) {
                }

                @Override // android.graphics.drawable.Drawable
                public void setColorFilter(ColorFilter colorFilter2) {
                }

                @Override // android.graphics.drawable.Drawable
                public void draw(Canvas canvas) {
                    float[] fArr = this.radii;
                    float fDp = AndroidUtilities.dp(i2);
                    fArr[3] = fDp;
                    fArr[2] = fDp;
                    fArr[1] = fDp;
                    fArr[0] = fDp;
                    float[] fArr2 = this.radii;
                    float fDp2 = AndroidUtilities.dp(i3);
                    fArr2[7] = fDp2;
                    fArr2[6] = fDp2;
                    fArr2[5] = fDp2;
                    fArr2[4] = fDp2;
                    this.rect.set(getBounds());
                    this.path.addRoundRect(this.rect, this.radii, Path.Direction.CW);
                    canvas.drawPath(this.path, Theme.maskPaint);
                }
            });
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(i));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, new ColorDrawable(i));
        stateListDrawable.addState(StateSet.WILD_CARD, new ColorDrawable(0));
        return stateListDrawable;
    }

    public static Drawable createSimpleSelectorDrawable(Context context, int i, int i2, int i3) {
        Resources resources = context.getResources();
        Drawable drawableMutate = resources.getDrawable(i).mutate();
        if (i2 != 0) {
            drawableMutate.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        }
        Drawable drawableMutate2 = resources.getDrawable(i).mutate();
        if (i3 != 0) {
            drawableMutate2.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
        }
        StateListDrawable stateListDrawable = new StateListDrawable() { // from class: in.sketchub.app.ui.actionbar.Theme.7
            @Override // android.graphics.drawable.DrawableContainer
            public boolean selectDrawable(int i4) {
                if (Build.VERSION.SDK_INT < 21) {
                    Drawable stateDrawable = Theme.getStateDrawable(this, i4);
                    ColorFilter colorFilter2 = null;
                    if (stateDrawable instanceof BitmapDrawable) {
                        colorFilter2 = ((BitmapDrawable) stateDrawable).getPaint().getColorFilter();
                    } else if (stateDrawable instanceof NinePatchDrawable) {
                        colorFilter2 = ((NinePatchDrawable) stateDrawable).getPaint().getColorFilter();
                    }
                    boolean zSelectDrawable = super.selectDrawable(i4);
                    if (colorFilter2 != null) {
                        stateDrawable.setColorFilter(colorFilter2);
                    }
                    return zSelectDrawable;
                }
                return super.selectDrawable(i4);
            }
        };
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableMutate2);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawableMutate2);
        stateListDrawable.addState(StateSet.WILD_CARD, drawableMutate);
        return stateListDrawable;
    }

    public static Drawable createSimpleSelectorDrawable(Context context, Drawable drawable, int i, int i2) {
        context.getResources();
        if (i != 0) {
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        }
        if (i2 != 0) {
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        }
        StateListDrawable stateListDrawable = new StateListDrawable() { // from class: in.sketchub.app.ui.actionbar.Theme.8
            @Override // android.graphics.drawable.DrawableContainer
            public boolean selectDrawable(int i3) {
                if (Build.VERSION.SDK_INT < 21) {
                    Drawable stateDrawable = Theme.getStateDrawable(this, i3);
                    ColorFilter colorFilter2 = null;
                    if (stateDrawable instanceof BitmapDrawable) {
                        colorFilter2 = ((BitmapDrawable) stateDrawable).getPaint().getColorFilter();
                    } else if (stateDrawable instanceof NinePatchDrawable) {
                        colorFilter2 = ((NinePatchDrawable) stateDrawable).getPaint().getColorFilter();
                    }
                    boolean zSelectDrawable = super.selectDrawable(i3);
                    if (colorFilter2 != null) {
                        stateDrawable.setColorFilter(colorFilter2);
                    }
                    return zSelectDrawable;
                }
                return super.selectDrawable(i3);
            }
        };
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PrivateApi"})
    public static Drawable getStateDrawable(Drawable drawable, int i) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return null;
        }
        if (StateListDrawable_getStateDrawableMethod == null) {
            try {
                StateListDrawable_getStateDrawableMethod = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = StateListDrawable_getStateDrawableMethod;
        if (method == null) {
            return null;
        }
        try {
            return (Drawable) method.invoke(drawable, Integer.valueOf(i));
        } catch (Exception unused2) {
            return null;
        }
    }

    public static void setSelectorDrawableColor(Drawable drawable, int i, boolean z) {
        Drawable stateDrawable;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z) {
                    Drawable stateDrawable2 = getStateDrawable(drawable, 0);
                    if (stateDrawable2 instanceof ShapeDrawable) {
                        ((ShapeDrawable) stateDrawable2).getPaint().setColor(i);
                    } else {
                        stateDrawable2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                    stateDrawable = getStateDrawable(drawable, 1);
                } else {
                    stateDrawable = getStateDrawable(drawable, 2);
                }
                if (stateDrawable instanceof ShapeDrawable) {
                    ((ShapeDrawable) stateDrawable).getPaint().setColor(i);
                    return;
                } else {
                    stateDrawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (Build.VERSION.SDK_INT < 21 || !(drawable instanceof RippleDrawable)) {
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
        if (z) {
            rippleDrawable.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i}));
            return;
        }
        if (rippleDrawable.getNumberOfLayers() > 0) {
            Drawable drawable2 = rippleDrawable.getDrawable(0);
            if (drawable2 instanceof ShapeDrawable) {
                ((ShapeDrawable) drawable2).getPaint().setColor(i);
            } else {
                drawable2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public static Drawable createSimpleSelectorRoundRectDrawable(int i, int i2) {
        return createSimpleSelectorRoundRectDrawable(i, i2, Color.rgb(Math.round((Color.red(-1) * 0.12f) + (Color.red(i2) * 0.88f)), Math.round((Color.green(-1) * 0.12f) + (Color.green(i2) * 0.88f)), Math.round((Color.blue(-1) * 0.12f) + (0.88f * Color.blue(i2)))));
    }

    public static Drawable createSimpleSelectorRoundRectDrawable(int i, int i2, int i3) {
        return createSimpleSelectorRoundRectDrawable(i, i2, i3, i3);
    }

    public static Drawable createSimpleSelectorRoundRectDrawable(int i, int i2, int i3, int i4) {
        float f = i;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i2);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable2.getPaint().setColor(i4);
        if (Build.VERSION.SDK_INT >= 21) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i3}), shapeDrawable, shapeDrawable2);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, shapeDrawable2);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, shapeDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, shapeDrawable);
        return stateListDrawable;
    }

    public static Drawable createSimpleSelectorCircleDrawable(int i, int i2, int i3) {
        OvalShape ovalShape = new OvalShape();
        float f = i;
        ovalShape.resize(f, f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i2);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        if (Build.VERSION.SDK_INT >= 21) {
            shapeDrawable2.getPaint().setColor(-1);
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i3}), shapeDrawable, shapeDrawable2);
        }
        shapeDrawable2.getPaint().setColor(i3);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, shapeDrawable2);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, shapeDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, shapeDrawable);
        return stateListDrawable;
    }

    public static void createCommonResources(Context context) {
        if (dividerPaint == null) {
            Paint paint = new Paint();
            dividerPaint = paint;
            paint.setStrokeWidth(1.0f);
        }
        Paint paint2 = new Paint(1);
        checkboxSquare_checkPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        checkboxSquare_checkPaint.setStrokeWidth(AndroidUtilities.dp(2.0f));
        checkboxSquare_checkPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        checkboxSquare_eraserPaint = paint3;
        paint3.setColor(0);
        checkboxSquare_eraserPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        checkboxSquare_backgroundPaint = new Paint(1);
    }

    public static void applyCommonTheme() {
        Paint paint = dividerPaint;
        if (paint == null) {
            return;
        }
        paint.setColor(getColor(key_divider));
    }

    public static boolean isAnimatingColor() {
        return animatingColors != null;
    }

    public static void setAnimatingColor(boolean z) {
        animatingColors = z ? new HashMap<>() : null;
    }

    public static void setAnimatedColor(String str, int i) {
        HashMap<String, Integer> map = animatingColors;
        if (map == null) {
            return;
        }
        map.put(str, Integer.valueOf(i));
    }

    public static class ThemeInfo {
        public HashMap<String, Integer> colors;
        public boolean isDark;
        public boolean isDefault;
        public String name;
        public int previewColor;
        public String uuid;

        public boolean equals(Object obj) {
            ThemeInfo themeInfo;
            return (obj instanceof ThemeInfo) && (themeInfo = (ThemeInfo) obj) != null && this.uuid.equals(themeInfo.uuid);
        }

        public int hashCode() {
            return this.uuid.concat(this.name).hashCode();
        }

        public String getJsonString() {
            return new Gson().toJson(this);
        }

        public String getKey() {
            return this.uuid;
        }
    }

    public static class RippleRadMaskDrawable extends Drawable {
        private int bottomRad;
        private int topRad;
        private final Path path = new Path();
        private final RectF rect = new RectF();
        private final float[] radii = new float[8];

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public RippleRadMaskDrawable(int i, int i2) {
            this.topRad = i;
            this.bottomRad = i2;
        }

        public void setRadius(int i, int i2) {
            this.topRad = i;
            this.bottomRad = i2;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float[] fArr = this.radii;
            float fDp = AndroidUtilities.dp(this.topRad);
            fArr[3] = fDp;
            fArr[2] = fDp;
            fArr[1] = fDp;
            fArr[0] = fDp;
            float[] fArr2 = this.radii;
            float fDp2 = AndroidUtilities.dp(this.bottomRad);
            fArr2[7] = fDp2;
            fArr2[6] = fDp2;
            fArr2[5] = fDp2;
            fArr2[4] = fDp2;
            this.rect.set(getBounds());
            this.path.addRoundRect(this.rect, this.radii, Path.Direction.CW);
            canvas.drawPath(this.path, Theme.maskPaint);
        }
    }
}
