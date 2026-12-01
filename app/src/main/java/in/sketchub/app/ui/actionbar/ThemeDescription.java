package in.sketchub.app.ui.actionbar;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import in.sketchub.app.ui.components.CombinedDrawable;
import in.sketchub.app.ui.components.EditTextBoldCursor;
import in.sketchub.app.ui.components.EmptyTextProgressView;
import in.sketchub.app.ui.components.LineProgressView;
import in.sketchub.app.ui.components.RadialProgressView;
import in.sketchub.app.ui.components.RecyclerListView;
import in.sketchub.app.ui.components.SeekBarView;
import in.sketchub.app.utils.AndroidUtilities;
import in.sketchub.app.utils.FileLog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ThemeDescription {
    public static int FLAG_AB_AM_BACKGROUND = 1048576;
    public static int FLAG_AB_AM_ITEMSCOLOR = 512;
    public static int FLAG_AB_AM_SELECTORCOLOR = 4194304;
    public static int FLAG_AB_AM_TOPBACKGROUND = 2097152;
    public static int FLAG_AB_ITEMSCOLOR = 64;
    public static int FLAG_AB_SEARCH = 134217728;
    public static int FLAG_AB_SEARCHPLACEHOLDER = 67108864;
    public static int FLAG_AB_SELECTORCOLOR = 256;
    public static int FLAG_AB_SUBMENUBACKGROUND = Integer.MIN_VALUE;
    public static int FLAG_AB_SUBMENUITEM = 1073741824;
    public static int FLAG_AB_SUBTITLECOLOR = 1024;
    public static int FLAG_AB_TITLECOLOR = 128;
    public static int FLAG_BACKGROUND = 1;
    public static int FLAG_BACKGROUNDFILTER = 32;
    public static int FLAG_CELLBACKGROUNDCOLOR = 16;
    public static int FLAG_CHECKBOX = 8192;
    public static int FLAG_CHECKBOXCHECK = 16384;
    public static int FLAG_CHECKTAG = 262144;
    public static int FLAG_CURSORCOLOR = 16777216;
    public static int FLAG_DRAWABLESELECTEDSTATE = 65536;
    public static int FLAG_ELEVATION = 68653764;
    public static int FLAG_FASTSCROLL = 33554432;
    public static int FLAG_HINTTEXTCOLOR = 8388608;
    public static int FLAG_IMAGECOLOR = 8;
    public static final int FLAG_IMAGEDISABLED = 102204;
    public static final int FLAG_IMAGEPRIMARY = 271364;
    public static int FLAG_LINKCOLOR = 2;
    public static int FLAG_LISTGLOWCOLOR = 32768;
    public static int FLAG_PROGRESSBAR = 2048;
    public static int FLAG_SECTIONS = 524288;
    public static int FLAG_SELECTOR = 4096;
    public static int FLAG_SELECTORWHITE = 268435456;
    public static int FLAG_SERVICEBACKGROUND = 536870912;
    public static int FLAG_TEXTCOLOR = 4;
    public static int FLAG_USEBACKGROUNDDRAWABLE = 131072;
    private static final float FORMULA_MULTIPLIER = 4.5f;
    private static final float FORMULA_OFFSET = 2.0f;
    private int alphaOverride;
    private HashMap<String, Field> cachedFields;
    private final int changeFlags;
    private int currentColor;
    private final String currentKey;
    private int defaultColor;
    private ThemeDescriptionDelegate delegate;
    private final Drawable[] drawablesToUpdate;
    private int elevation;
    private final Class[] listClasses;
    private String[] listClassesFieldName;
    private String lottieLayerName;
    private HashMap<String, Boolean> notFoundCachedFields;
    private Paint[] paintToUpdate;
    private int previousColor;
    private final boolean[] previousIsDefault;
    private final View viewToInvalidate;

    public interface ThemeDescriptionDelegate {
        void didSetColor();
    }

    public ThemeDescription(View view, int i, Class[] clsArr, Paint paint, Drawable[] drawableArr, ThemeDescriptionDelegate themeDescriptionDelegate, String str) {
        this.alphaOverride = -1;
        this.previousIsDefault = new boolean[1];
        this.elevation = 0;
        this.currentKey = str;
        if (paint != null) {
            this.paintToUpdate = new Paint[]{paint};
        }
        this.drawablesToUpdate = drawableArr;
        this.viewToInvalidate = view;
        this.changeFlags = i;
        this.listClasses = clsArr;
        this.delegate = themeDescriptionDelegate;
    }

    public ThemeDescription(View view, int i, int i2, Class[] clsArr, Paint paint, Drawable[] drawableArr, ThemeDescriptionDelegate themeDescriptionDelegate, String str) {
        this.alphaOverride = -1;
        this.previousIsDefault = new boolean[1];
        this.elevation = 0;
        this.currentKey = str;
        if (paint != null) {
            this.paintToUpdate = new Paint[]{paint};
        }
        this.drawablesToUpdate = drawableArr;
        this.viewToInvalidate = view;
        this.changeFlags = i;
        this.listClasses = clsArr;
        this.delegate = themeDescriptionDelegate;
        this.elevation = i2;
    }

    public ThemeDescription(View view, int i, Class[] clsArr, String[] strArr, Paint[] paintArr, Drawable[] drawableArr, ThemeDescriptionDelegate themeDescriptionDelegate, String str) {
        this(view, i, 0, clsArr, strArr, paintArr, drawableArr, -1, themeDescriptionDelegate, str);
    }

    public ThemeDescription(View view, int i, int i2, Class[] clsArr, String[] strArr, Paint[] paintArr, Drawable[] drawableArr, ThemeDescriptionDelegate themeDescriptionDelegate, String str) {
        this(view, i, i2, clsArr, strArr, paintArr, drawableArr, -1, themeDescriptionDelegate, str);
    }

    public ThemeDescription(View view, int i, int i2, Class[] clsArr, String[] strArr, Paint[] paintArr, Drawable[] drawableArr, int i3, ThemeDescriptionDelegate themeDescriptionDelegate, String str) {
        this.alphaOverride = -1;
        this.previousIsDefault = new boolean[1];
        this.elevation = 0;
        this.currentKey = str;
        this.paintToUpdate = paintArr;
        this.drawablesToUpdate = drawableArr;
        this.viewToInvalidate = view;
        this.changeFlags = i;
        this.listClasses = clsArr;
        this.listClassesFieldName = strArr;
        this.alphaOverride = i3;
        this.delegate = themeDescriptionDelegate;
        this.cachedFields = new HashMap<>();
        this.notFoundCachedFields = new HashMap<>();
        this.elevation = i2;
    }

    public static void setElevation(View view, int i, int i2, String str) {
        if ((view instanceof TextView) || view == null) {
            return;
        }
        if (Theme.currentTheme.isDark) {
            int iDp = AndroidUtilities.dp(i);
            int color = Theme.getColor(str);
            if (i2 == Theme.getColor(Theme.key_windowBackgroundWhite)) {
                color = Theme.getColor("#FFFFFFFF");
            }
            float fCalculateOverlayAlphaFraction = calculateOverlayAlphaFraction(iDp);
            float f = 1.0f - fCalculateOverlayAlphaFraction;
            int iRgb = Color.rgb(Math.round((Color.red(color) * fCalculateOverlayAlphaFraction) + (Color.red(i2) * f)), Math.round((Color.green(color) * fCalculateOverlayAlphaFraction) + (Color.green(i2) * f)), Math.round((fCalculateOverlayAlphaFraction * Color.blue(color)) + (f * Color.blue(i2))));
            if (view instanceof CardView) {
                ((CardView) view).setCardBackgroundColor(iRgb);
                return;
            }
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(iRgb);
                return;
            } else if (background instanceof ShapeDrawable) {
                ((ShapeDrawable) background).getPaint().setColor(iRgb);
                return;
            } else {
                view.setBackgroundColor(iRgb);
                return;
            }
        }
        if (view.getBackground() instanceof GradientDrawable) {
            return;
        }
        view.setElevation(i);
    }

    public static float calculateOverlayAlphaFraction(float f) {
        float f2 = AndroidUtilities.density;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * FORMULA_MULTIPLIER) + 2.0f) / 100.0f, 1.0f);
    }

    public ThemeDescriptionDelegate setDelegateDisabled() {
        ThemeDescriptionDelegate themeDescriptionDelegate = this.delegate;
        this.delegate = null;
        return themeDescriptionDelegate;
    }

    public void setColor(int i, boolean z) {
        setColor(i, z, true);
    }

    public void setColor(int i, boolean z, boolean z2) {
        Class[] clsArr;
        Drawable[] compoundDrawables;
        Drawable background;
        if (z2) {
            Theme.setColor(this.currentKey, i, z);
        }
        this.currentColor = i;
        int i2 = this.alphaOverride;
        if (i2 > 0) {
            i = Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
        }
        if (this.paintToUpdate != null) {
            int i3 = 0;
            while (true) {
                Paint[] paintArr = this.paintToUpdate;
                if (i3 >= paintArr.length) {
                    break;
                }
                if ((this.changeFlags & FLAG_LINKCOLOR) != 0 && (paintArr[i3] instanceof TextPaint)) {
                    ((TextPaint) paintArr[i3]).linkColor = i;
                } else {
                    paintArr[i3].setColor(i);
                }
                i3++;
            }
        }
        if (this.drawablesToUpdate != null) {
            int i4 = 0;
            while (true) {
                Drawable[] drawableArr = this.drawablesToUpdate;
                if (i4 >= drawableArr.length) {
                    break;
                }
                if (drawableArr[i4] != null) {
                    if (drawableArr[i4] instanceof BackDrawable) {
                        ((BackDrawable) drawableArr[i4]).setColor(i);
                    } else if (drawableArr[i4] instanceof CombinedDrawable) {
                        if ((this.changeFlags & FLAG_BACKGROUNDFILTER) != 0) {
                            ((CombinedDrawable) drawableArr[i4]).getBackground().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        } else {
                            ((CombinedDrawable) drawableArr[i4]).getIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    } else {
                        drawableArr[i4].setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                i4++;
            }
        }
        View view = this.viewToInvalidate;
        if (view != null && this.listClasses == null && this.listClassesFieldName == null && ((this.changeFlags & FLAG_CHECKTAG) == 0 || checkTag(this.currentKey, view))) {
            if ((this.changeFlags & FLAG_BACKGROUND) != 0) {
                Drawable background2 = this.viewToInvalidate.getBackground();
                if (background2 instanceof GradientDrawable) {
                    ((GradientDrawable) background2).setColor(i);
                } else {
                    View view2 = this.viewToInvalidate;
                    if (!(view2 instanceof CardView)) {
                        view2.setBackgroundColor(i);
                    } else {
                        ((CardView) view2).setCardBackgroundColor(i);
                    }
                }
                int i5 = this.elevation;
                if (i5 >= 1) {
                    setElevation(this.viewToInvalidate, i5, i, this.currentKey);
                }
            }
            int i6 = this.changeFlags;
            if ((FLAG_BACKGROUNDFILTER & i6) != 0) {
                if ((i6 & FLAG_PROGRESSBAR) != 0) {
                    View view3 = this.viewToInvalidate;
                    if (view3 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) view3).setErrorLineColor(i);
                    }
                } else {
                    Drawable background3 = this.viewToInvalidate.getBackground();
                    if (background3 instanceof CombinedDrawable) {
                        if ((this.changeFlags & FLAG_DRAWABLESELECTEDSTATE) != 0) {
                            background3 = ((CombinedDrawable) background3).getBackground();
                        } else {
                            background3 = ((CombinedDrawable) background3).getIcon();
                        }
                    }
                    if (background3 != null) {
                        if ((background3 instanceof StateListDrawable) || (Build.VERSION.SDK_INT >= 21 && (background3 instanceof RippleDrawable))) {
                            Theme.setSelectorDrawableColor(background3, i, (this.changeFlags & FLAG_DRAWABLESELECTEDSTATE) != 0);
                        } else if (background3 instanceof ShapeDrawable) {
                            ((ShapeDrawable) background3).getPaint().setColor(i);
                        } else {
                            background3.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    }
                }
            }
        }
        View view4 = this.viewToInvalidate;
        if (view4 instanceof ActionBar) {
            if ((this.changeFlags & FLAG_AB_ITEMSCOLOR) != 0) {
                ((ActionBar) view4).setItemsColor(i, false);
            }
            if ((this.changeFlags & FLAG_AB_TITLECOLOR) != 0) {
                ((ActionBar) this.viewToInvalidate).setTitleColor(i);
            }
            if ((this.changeFlags & FLAG_AB_SELECTORCOLOR) != 0) {
                ((ActionBar) this.viewToInvalidate).setItemsBackgroundColor(i, false);
            }
            if ((this.changeFlags & FLAG_AB_AM_SELECTORCOLOR) != 0) {
                ((ActionBar) this.viewToInvalidate).setItemsBackgroundColor(i, true);
            }
            if ((this.changeFlags & FLAG_AB_AM_ITEMSCOLOR) != 0) {
                ((ActionBar) this.viewToInvalidate).setItemsColor(i, true);
            }
            if ((this.changeFlags & FLAG_AB_SUBTITLECOLOR) != 0) {
                ((ActionBar) this.viewToInvalidate).setSubtitleColor(i);
            }
            if ((this.changeFlags & FLAG_AB_AM_BACKGROUND) != 0) {
                ((ActionBar) this.viewToInvalidate).setActionModeColor(i);
            }
            if ((this.changeFlags & FLAG_AB_AM_TOPBACKGROUND) != 0) {
                ((ActionBar) this.viewToInvalidate).setActionModeTopColor(i);
            }
            if ((this.changeFlags & FLAG_AB_SEARCHPLACEHOLDER) != 0) {
                ((ActionBar) this.viewToInvalidate).setSearchTextColor(i, true);
            }
            if ((this.changeFlags & FLAG_AB_SEARCH) != 0) {
                ((ActionBar) this.viewToInvalidate).setSearchTextColor(i, false);
            }
            int i7 = this.changeFlags;
            if ((FLAG_AB_SUBMENUITEM & i7) != 0) {
                ((ActionBar) this.viewToInvalidate).setPopupItemsColor(i, (i7 & FLAG_IMAGECOLOR) != 0, false);
            }
            if ((this.changeFlags & FLAG_AB_SUBMENUBACKGROUND) != 0) {
                ((ActionBar) this.viewToInvalidate).setPopupBackgroundColor(i, false);
            }
        }
        View view5 = this.viewToInvalidate;
        if (view5 instanceof EmptyTextProgressView) {
            int i8 = this.changeFlags;
            if ((FLAG_TEXTCOLOR & i8) != 0) {
                ((EmptyTextProgressView) view5).setTextColor(i);
            } else if ((i8 & FLAG_PROGRESSBAR) != 0) {
                ((EmptyTextProgressView) view5).setProgressBarColor(i);
            }
        }
        View view6 = this.viewToInvalidate;
        if (view6 instanceof RadialProgressView) {
            ((RadialProgressView) view6).setProgressColor(i);
        }
        int i9 = this.changeFlags;
        if ((FLAG_TEXTCOLOR & i9) != 0 && ((i9 & FLAG_CHECKTAG) == 0 || checkTag(this.currentKey, this.viewToInvalidate))) {
            View view7 = this.viewToInvalidate;
            if (view7 instanceof TextView) {
                ((TextView) view7).setTextColor(i);
            } else if (view7 instanceof SimpleTextView) {
                ((SimpleTextView) view7).setTextColor(i);
            }
        }
        if ((this.changeFlags & FLAG_CURSORCOLOR) != 0) {
            View view8 = this.viewToInvalidate;
            if (view8 instanceof EditTextBoldCursor) {
                ((EditTextBoldCursor) view8).setCursorColor(i);
            }
        }
        int i10 = this.changeFlags;
        if ((FLAG_HINTTEXTCOLOR & i10) != 0) {
            View view9 = this.viewToInvalidate;
            if (view9 instanceof EditTextBoldCursor) {
                if ((i10 & FLAG_PROGRESSBAR) != 0) {
                    ((EditTextBoldCursor) view9).setHeaderHintColor(i);
                } else {
                    ((EditTextBoldCursor) view9).setHintColor(i);
                }
            } else if (view9 instanceof EditText) {
                ((EditText) view9).setHintTextColor(i);
            }
        }
        View view10 = this.viewToInvalidate;
        if (view10 != null && (this.changeFlags & FLAG_SERVICEBACKGROUND) != 0 && (background = view10.getBackground()) != null) {
            background.setColorFilter(Theme.colorFilter);
        }
        int i11 = this.changeFlags;
        if ((FLAG_IMAGECOLOR & i11) != 0 && ((i11 & FLAG_CHECKTAG) == 0 || checkTag(this.currentKey, this.viewToInvalidate))) {
            View view11 = this.viewToInvalidate;
            if (view11 instanceof ImageView) {
                if ((this.changeFlags & FLAG_USEBACKGROUNDDRAWABLE) != 0) {
                    Drawable drawable = ((ImageView) view11).getDrawable();
                    if ((drawable instanceof StateListDrawable) || (Build.VERSION.SDK_INT >= 21 && (drawable instanceof RippleDrawable))) {
                        Theme.setSelectorDrawableColor(drawable, i, (this.changeFlags & FLAG_DRAWABLESELECTEDSTATE) != 0);
                    }
                } else {
                    ((ImageView) view11).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                }
            } else if (view11 instanceof SimpleTextView) {
                ((SimpleTextView) view11).setSideDrawablesColor(i);
            } else if ((view11 instanceof TextView) && (compoundDrawables = ((TextView) view11).getCompoundDrawables()) != null) {
                for (int i12 = 0; i12 < compoundDrawables.length; i12++) {
                    if (compoundDrawables[i12] != null) {
                        compoundDrawables[i12].setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
            }
        }
        View view12 = this.viewToInvalidate;
        if ((view12 instanceof ScrollView) && (this.changeFlags & FLAG_LISTGLOWCOLOR) != 0) {
            AndroidUtilities.setScrollViewEdgeEffectColor((ScrollView) view12, i);
        }
        View view13 = this.viewToInvalidate;
        if (view13 instanceof RecyclerListView) {
            RecyclerListView recyclerListView = (RecyclerListView) view13;
            if ((this.changeFlags & FLAG_SELECTOR) != 0) {
                recyclerListView.setListSelectorColor(i);
            }
            if ((this.changeFlags & FLAG_FASTSCROLL) != 0) {
                recyclerListView.updateFastScrollColors();
            }
            if ((this.changeFlags & FLAG_LISTGLOWCOLOR) != 0) {
                recyclerListView.setGlowColor(i);
            }
            if ((this.changeFlags & FLAG_SECTIONS) != 0) {
                ArrayList<View> headers = recyclerListView.getHeaders();
                if (headers != null) {
                    for (int i13 = 0; i13 < headers.size(); i13++) {
                        processViewColor(headers.get(i13), i);
                    }
                }
                ArrayList<View> headersCache = recyclerListView.getHeadersCache();
                if (headersCache != null) {
                    for (int i14 = 0; i14 < headersCache.size(); i14++) {
                        processViewColor(headersCache.get(i14), i);
                    }
                }
                View pinnedHeader = recyclerListView.getPinnedHeader();
                if (pinnedHeader != null) {
                    processViewColor(pinnedHeader, i);
                }
            }
        } else if (view13 != null && ((clsArr = this.listClasses) == null || clsArr.length == 0)) {
            int i15 = this.changeFlags;
            if ((FLAG_SELECTOR & i15) != 0) {
                view13.setBackgroundDrawable(Theme.getSelectorDrawable(false));
            } else if ((i15 & FLAG_SELECTORWHITE) != 0) {
                view13.setBackgroundDrawable(Theme.getSelectorDrawable(true));
            }
        }
        if (this.listClasses != null) {
            View view14 = this.viewToInvalidate;
            if (view14 instanceof RecyclerListView) {
                ((RecyclerListView) view14).getRecycledViewPool().clear();
            }
            View view15 = this.viewToInvalidate;
            if (view15 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view15;
                int childCount = viewGroup.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    processViewColor(viewGroup.getChildAt(i16), i);
                }
            }
            processViewColor(this.viewToInvalidate, i);
        }
        ThemeDescriptionDelegate themeDescriptionDelegate = this.delegate;
        if (themeDescriptionDelegate != null) {
            themeDescriptionDelegate.didSetColor();
        }
        View view16 = this.viewToInvalidate;
        if (view16 != null) {
            view16.invalidate();
        }
    }

    private void processViewColor(View view, int i) {
        boolean z;
        Object background;
        int i2 = 0;
        while (true) {
            Class[] clsArr = this.listClasses;
            if (i2 >= clsArr.length) {
                return;
            }
            if (clsArr[i2].isInstance(view)) {
                view.invalidate();
                boolean z2 = true;
                if ((this.changeFlags & FLAG_CHECKTAG) == 0 || checkTag(this.currentKey, view)) {
                    view.invalidate();
                    if (this.listClassesFieldName == null && (this.changeFlags & FLAG_BACKGROUNDFILTER) != 0) {
                        Drawable background2 = view.getBackground();
                        if (background2 != null) {
                            int i3 = this.changeFlags;
                            if ((FLAG_CELLBACKGROUNDCOLOR & i3) != 0) {
                                if (background2 instanceof CombinedDrawable) {
                                    Drawable background3 = ((CombinedDrawable) background2).getBackground();
                                    if (background3 instanceof ColorDrawable) {
                                        ((ColorDrawable) background3).setColor(i);
                                    }
                                }
                            } else {
                                if (background2 instanceof CombinedDrawable) {
                                    background2 = ((CombinedDrawable) background2).getIcon();
                                } else if ((background2 instanceof StateListDrawable) || (Build.VERSION.SDK_INT >= 21 && (background2 instanceof RippleDrawable))) {
                                    Theme.setSelectorDrawableColor(background2, i, (i3 & FLAG_DRAWABLESELECTEDSTATE) != 0);
                                }
                                background2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            }
                        }
                    } else {
                        int i4 = this.changeFlags;
                        if ((FLAG_CELLBACKGROUNDCOLOR & i4) != 0) {
                            view.setBackgroundColor(i);
                        } else if ((FLAG_TEXTCOLOR & i4) != 0) {
                            if (view instanceof TextView) {
                                ((TextView) view).setTextColor(i);
                            }
                        } else if ((FLAG_SERVICEBACKGROUND & i4) != 0) {
                            Drawable background4 = view.getBackground();
                            if (background4 != null) {
                                background4.setColorFilter(Theme.colorFilter);
                            }
                        } else if ((FLAG_SELECTOR & i4) != 0) {
                            view.setBackgroundDrawable(Theme.getSelectorDrawable(false));
                        } else if ((i4 & FLAG_SELECTORWHITE) != 0) {
                            view.setBackgroundDrawable(Theme.getSelectorDrawable(true));
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (this.listClassesFieldName != null) {
                    String str = this.listClasses[i2] + "_" + this.listClassesFieldName[i2];
                    HashMap<String, Boolean> map = this.notFoundCachedFields;
                    if (map == null || !map.containsKey(str)) {
                        try {
                            Field declaredField = this.cachedFields.get(str);
                            if (declaredField == null && (declaredField = this.listClasses[i2].getDeclaredField(this.listClassesFieldName[i2])) != null) {
                                declaredField.setAccessible(true);
                                this.cachedFields.put(str, declaredField);
                            }
                            if (declaredField != null && (background = declaredField.get(view)) != null && (z || !(background instanceof View) || checkTag(this.currentKey, (View) background))) {
                                if (background instanceof View) {
                                    ((View) background).invalidate();
                                }
                                if ((this.changeFlags & FLAG_USEBACKGROUNDDRAWABLE) != 0 && (background instanceof View)) {
                                    background = ((View) background).getBackground();
                                }
                                int i5 = this.changeFlags;
                                if ((FLAG_BACKGROUND & i5) != 0 && (background instanceof View)) {
                                    View view2 = (View) background;
                                    view2.getBackground();
                                    if (view2 instanceof CardView) {
                                        ((CardView) view2).setCardBackgroundColor(i);
                                    } else {
                                        view2.setBackgroundColor(i);
                                    }
                                    int i6 = this.elevation;
                                    if (i6 > 0) {
                                        setElevation(view2, i6, i, str);
                                    }
                                } else if (background instanceof SimpleTextView) {
                                    if ((i5 & FLAG_LINKCOLOR) != 0) {
                                        ((SimpleTextView) background).setLinkTextColor(i);
                                    } else {
                                        ((SimpleTextView) background).setTextColor(i);
                                    }
                                } else if (background instanceof TextView) {
                                    TextView textView = (TextView) background;
                                    if ((FLAG_IMAGECOLOR & i5) != 0) {
                                        Drawable[] compoundDrawables = textView.getCompoundDrawables();
                                        if (compoundDrawables != null) {
                                            for (int i7 = 0; i7 < compoundDrawables.length; i7++) {
                                                if (compoundDrawables[i7] != null) {
                                                    compoundDrawables[i7].setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                                }
                                            }
                                        }
                                    } else if ((FLAG_LINKCOLOR & i5) != 0) {
                                        textView.getPaint().linkColor = i;
                                        textView.invalidate();
                                    } else if ((i5 & FLAG_FASTSCROLL) != 0) {
                                        textView.getText();
                                    } else {
                                        textView.setTextColor(i);
                                    }
                                } else if (background instanceof ImageView) {
                                    ImageView imageView = (ImageView) background;
                                    Drawable drawable = imageView.getDrawable();
                                    if (drawable instanceof CombinedDrawable) {
                                        if ((this.changeFlags & FLAG_BACKGROUNDFILTER) != 0) {
                                            ((CombinedDrawable) drawable).getBackground().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                        } else {
                                            ((CombinedDrawable) drawable).getIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                        }
                                    } else {
                                        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                    }
                                } else if (background instanceof Drawable) {
                                    if (background instanceof CombinedDrawable) {
                                        if ((i5 & FLAG_BACKGROUNDFILTER) != 0) {
                                            ((CombinedDrawable) background).getBackground().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                        } else {
                                            ((CombinedDrawable) background).getIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                        }
                                    } else if ((background instanceof StateListDrawable) || (Build.VERSION.SDK_INT >= 21 && (background instanceof RippleDrawable))) {
                                        Drawable drawable2 = (Drawable) background;
                                        if ((i5 & FLAG_DRAWABLESELECTEDSTATE) == 0) {
                                            z2 = false;
                                        }
                                        Theme.setSelectorDrawableColor(drawable2, i, z2);
                                    } else if (background instanceof GradientDrawable) {
                                        ((GradientDrawable) background).setColor(i);
                                    } else {
                                        ((Drawable) background).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                    }
                                } else if (background instanceof Integer) {
                                    declaredField.set(view, Integer.valueOf(i));
                                } else if (background instanceof TextPaint) {
                                    if ((i5 & FLAG_LINKCOLOR) != 0) {
                                        ((TextPaint) background).linkColor = i;
                                    } else {
                                        ((TextPaint) background).setColor(i);
                                    }
                                } else if (background instanceof LineProgressView) {
                                    if ((i5 & FLAG_PROGRESSBAR) != 0) {
                                        ((LineProgressView) background).setProgressColor(i);
                                    } else {
                                        ((LineProgressView) background).setBackColor(i);
                                    }
                                } else if (background instanceof RadialProgressView) {
                                    ((RadialProgressView) background).setProgressColor(i);
                                } else if (background instanceof Paint) {
                                    ((Paint) background).setColor(i);
                                    view.invalidate();
                                } else if (background instanceof SeekBarView) {
                                    if ((i5 & FLAG_PROGRESSBAR) != 0) {
                                        ((SeekBarView) background).setOuterColor(i);
                                    } else {
                                        ((SeekBarView) background).setInnerColor(i);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            FileLog.e(th);
                            this.notFoundCachedFields.put(str, Boolean.TRUE);
                        }
                    }
                }
            }
            i2++;
        }
    }

    private boolean checkTag(String str, View view) {
        if (str != null && view != null) {
            Object tag = view.getTag();
            if (tag instanceof String) {
                return ((String) tag).contains(str);
            }
        }
        return false;
    }

    public String getCurrentKey() {
        return this.currentKey;
    }

    public void startEditing() {
        int color = Theme.getColor(this.currentKey, this.previousIsDefault);
        this.previousColor = color;
        this.currentColor = color;
    }

    public void setDefaultColor() {
        setColor(Theme.getDefaultColor(this.currentKey), true);
    }

    public void setPreviousColor() {
        setColor(this.previousColor, this.previousIsDefault[0]);
    }

    public String getTitle() {
        return this.currentKey;
    }

    public int getCurrentColor() {
        return this.currentColor;
    }

    public int getSetColor() {
        return Theme.getColor(this.currentKey);
    }
}
