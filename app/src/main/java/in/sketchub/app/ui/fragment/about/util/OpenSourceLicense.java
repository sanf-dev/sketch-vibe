package in.sketchub.app.ui.fragment.about.util;

import in.sketchub.app.R;

/* JADX INFO: loaded from: classes2.dex */
public enum OpenSourceLicense {
    APACHE_2,
    MIT,
    GNU_GPL_3,
    BSD;

    /* JADX INFO: renamed from: in.sketchub.app.ui.fragment.about.util.OpenSourceLicense$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$in$sketchub$app$ui$fragment$about$util$OpenSourceLicense;

        static {
            int[] iArr = new int[OpenSourceLicense.values().length];
            $SwitchMap$in$sketchub$app$ui$fragment$about$util$OpenSourceLicense = iArr;
            try {
                iArr[OpenSourceLicense.APACHE_2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$in$sketchub$app$ui$fragment$about$util$OpenSourceLicense[OpenSourceLicense.MIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$in$sketchub$app$ui$fragment$about$util$OpenSourceLicense[OpenSourceLicense.GNU_GPL_3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$in$sketchub$app$ui$fragment$about$util$OpenSourceLicense[OpenSourceLicense.BSD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public int getResourceId() {
        int i = AnonymousClass1.$SwitchMap$in$sketchub$app$ui$fragment$about$util$OpenSourceLicense[ordinal()];
        if (i == 1) {
            return R.string.license_apache2;
        }
        if (i == 2) {
            return R.string.license_mit;
        }
        if (i == 3) {
            return R.string.license_gpl;
        }
        if (i != 4) {
            return -1;
        }
        return R.string.license_bsd;
    }
}
