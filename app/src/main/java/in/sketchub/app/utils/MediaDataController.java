package in.sketchub.app.utils;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import in.sketchub.app.tgnet.TLRPC;
import in.sketchub.app.ui.components.TextStyleSpan;
import in.sketchub.app.ui.components.URLSpanReplacement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public class MediaDataController {
    private static final Comparator<TLRPC.MessageEntity> entityComparator = new Comparator() { // from class: in.sketchub.app.utils.MediaDataController$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return MediaDataController.lambda$static$0((TLRPC.MessageEntity) obj, (TLRPC.MessageEntity) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(TLRPC.MessageEntity messageEntity, TLRPC.MessageEntity messageEntity2) {
        int i = messageEntity.offset;
        int i2 = messageEntity2.offset;
        if (i > i2) {
            return 1;
        }
        return i < i2 ? -1 : 0;
    }

    public static void sortEntities(ArrayList<TLRPC.MessageEntity> arrayList) {
        if (arrayList == null) {
            return;
        }
        Collections.sort(arrayList, entityComparator);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX WARN: Code duplicated, block: B:21:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0029 A[SYNTHETIC] */
    private static boolean checkInclusion(int i, ArrayList<TLRPC.MessageEntity> arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.MessageEntity messageEntity = arrayList.get(i2);
                int i3 = messageEntity.offset;
                if (z) {
                    if (i3 >= i) {
                        continue;
                    } else if (messageEntity.offset + messageEntity.length > i) {
                        return true;
                    }
                } else if (i3 > i) {
                    continue;
                } else if (messageEntity.offset + messageEntity.length > i) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean checkIntersection(int i, int i2, ArrayList<TLRPC.MessageEntity> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.MessageEntity messageEntity = arrayList.get(i3);
                int i4 = messageEntity.offset;
                if (i4 > i && i4 + messageEntity.length <= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void removeOffsetAfter(int i, int i2, ArrayList<TLRPC.MessageEntity> arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.MessageEntity messageEntity = arrayList.get(i3);
            int i4 = messageEntity.offset;
            if (i4 > i) {
                messageEntity.offset = i4 - i2;
            }
        }
    }

    public static CharSequence substring(CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof SpannableStringBuilder) {
            return charSequence.subSequence(i, i2);
        }
        if (charSequence instanceof SpannedString) {
            return charSequence.subSequence(i, i2);
        }
        return TextUtils.substring(charSequence, i, i2);
    }

    public static ArrayList<TextStyleSpan.TextStyleRun> getTextStyleRuns(ArrayList<TLRPC.MessageEntity> arrayList, CharSequence charSequence) {
        int i;
        ArrayList<TextStyleSpan.TextStyleRun> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList(arrayList);
        Collections.sort(arrayList3, new Comparator() { // from class: in.sketchub.app.utils.MediaDataController$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaDataController.lambda$getTextStyleRuns$1((TLRPC.MessageEntity) obj, (TLRPC.MessageEntity) obj2);
            }
        });
        int size = arrayList3.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList3.get(i2);
            if (messageEntity.length > 0 && (i = messageEntity.offset) >= 0 && i < charSequence.length()) {
                if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                    messageEntity.length = charSequence.length() - messageEntity.offset;
                }
                TextStyleSpan.TextStyleRun textStyleRun = new TextStyleSpan.TextStyleRun();
                int i3 = messageEntity.offset;
                textStyleRun.start = i3;
                textStyleRun.end = i3 + messageEntity.length;
                if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                    textStyleRun.flags = 8;
                } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                    textStyleRun.flags = 16;
                } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                    textStyleRun.flags = 32;
                } else if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                    textStyleRun.flags = 1;
                } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                    textStyleRun.flags = 2;
                } else if ((messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                    textStyleRun.flags = 4;
                } else {
                    textStyleRun.flags = 128;
                    textStyleRun.urlEntity = messageEntity;
                }
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    TextStyleSpan.TextStyleRun textStyleRun2 = arrayList2.get(i4);
                    int i5 = textStyleRun.start;
                    int i6 = textStyleRun2.start;
                    if (i5 > i6) {
                        int i7 = textStyleRun2.end;
                        if (i5 < i7) {
                            int i8 = textStyleRun.end;
                            if (i8 < i7) {
                                TextStyleSpan.TextStyleRun textStyleRun3 = new TextStyleSpan.TextStyleRun(textStyleRun);
                                textStyleRun3.merge(textStyleRun2);
                                int i9 = i4 + 1;
                                arrayList2.add(i9, textStyleRun3);
                                TextStyleSpan.TextStyleRun textStyleRun4 = new TextStyleSpan.TextStyleRun(textStyleRun2);
                                textStyleRun4.start = textStyleRun.end;
                                i4 = i9 + 1;
                                size2 = size2 + 1 + 1;
                                arrayList2.add(i4, textStyleRun4);
                            } else if (i8 >= i7) {
                                TextStyleSpan.TextStyleRun textStyleRun5 = new TextStyleSpan.TextStyleRun(textStyleRun);
                                textStyleRun5.merge(textStyleRun2);
                                textStyleRun5.end = textStyleRun2.end;
                                i4++;
                                size2++;
                                arrayList2.add(i4, textStyleRun5);
                            }
                            int i10 = textStyleRun.start;
                            textStyleRun.start = textStyleRun2.end;
                            textStyleRun2.end = i10;
                        }
                    } else {
                        int i11 = textStyleRun.end;
                        if (i6 < i11) {
                            int i12 = textStyleRun2.end;
                            if (i11 == i12) {
                                textStyleRun2.merge(textStyleRun);
                            } else if (i11 < i12) {
                                TextStyleSpan.TextStyleRun textStyleRun6 = new TextStyleSpan.TextStyleRun(textStyleRun2);
                                textStyleRun6.merge(textStyleRun);
                                textStyleRun6.end = textStyleRun.end;
                                i4++;
                                size2++;
                                arrayList2.add(i4, textStyleRun6);
                                textStyleRun2.start = textStyleRun.end;
                            } else {
                                TextStyleSpan.TextStyleRun textStyleRun7 = new TextStyleSpan.TextStyleRun(textStyleRun);
                                textStyleRun7.start = textStyleRun2.end;
                                i4++;
                                size2++;
                                arrayList2.add(i4, textStyleRun7);
                                textStyleRun2.merge(textStyleRun);
                            }
                            textStyleRun.end = i6;
                        }
                    }
                    i4++;
                }
                if (textStyleRun.start < textStyleRun.end) {
                    arrayList2.add(textStyleRun);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getTextStyleRuns$1(TLRPC.MessageEntity messageEntity, TLRPC.MessageEntity messageEntity2) {
        int i = messageEntity.offset;
        int i2 = messageEntity2.offset;
        if (i > i2) {
            return 1;
        }
        return i < i2 ? -1 : 0;
    }

    public static ArrayList<TLRPC.MessageEntity> getEntities(CharSequence[] charSequenceArr, boolean z) {
        int i;
        int iIndexOf;
        char c;
        char c2;
        int i2;
        CharSequence charSequence;
        int i3;
        char c3;
        int i4;
        TLRPC.MessageEntity tL_messageEntityStrike;
        ArrayList<TLRPC.MessageEntity> arrayList = null;
        if (charSequenceArr != null && charSequenceArr[0] != null) {
            int i5 = -1;
            boolean z2 = false;
            int i6 = 0;
            loop0: while (true) {
                i = -1;
                while (true) {
                    iIndexOf = TextUtils.indexOf(charSequenceArr[0], !z2 ? "`" : "```", i6);
                    c = '\n';
                    c2 = ' ';
                    i2 = 3;
                    if (iIndexOf == i5) {
                        break loop0;
                    }
                    if (i == i5) {
                        z2 = charSequenceArr[0].length() - iIndexOf > 2 && charSequenceArr[0].charAt(iIndexOf + 1) == '`' && charSequenceArr[0].charAt(iIndexOf + 2) == '`';
                        if (!z2) {
                            i2 = 1;
                        }
                        i = iIndexOf;
                        i6 = iIndexOf + i2;
                    } else {
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                for (int i7 = (z2 ? 3 : 1) + iIndexOf; i7 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i7) == '`'; i7++) {
                    iIndexOf++;
                }
                int i8 = (z2 ? 3 : 1) + iIndexOf;
                if (z2) {
                    char cCharAt = i > 0 ? charSequenceArr[0].charAt(i - 1) : (char) 0;
                    int i9 = (cCharAt == ' ' || cCharAt == '\n') ? 1 : 0;
                    CharSequence charSequenceSubstring = substring(charSequenceArr[0], 0, i - i9);
                    CharSequence charSequenceSubstring2 = substring(charSequenceArr[0], i + 3, iIndexOf);
                    int i10 = iIndexOf + 3;
                    char cCharAt2 = i10 < charSequenceArr[0].length() ? charSequenceArr[0].charAt(i10) : (char) 0;
                    CharSequence charSequenceSubstring3 = substring(charSequenceArr[0], i10 + ((cCharAt2 == ' ' || cCharAt2 == '\n') ? 1 : 0), charSequenceArr[0].length());
                    if (charSequenceSubstring.length() != 0) {
                        charSequenceSubstring = AndroidUtilities.concat(charSequenceSubstring, "\n");
                    } else {
                        i9 = 1;
                    }
                    if (charSequenceSubstring3.length() != 0) {
                        charSequenceSubstring3 = AndroidUtilities.concat("\n", charSequenceSubstring3);
                    }
                    if (!TextUtils.isEmpty(charSequenceSubstring2)) {
                        charSequenceArr[0] = AndroidUtilities.concat(charSequenceSubstring, charSequenceSubstring2, charSequenceSubstring3);
                        TLRPC.TL_messageEntityPre tL_messageEntityPre = new TLRPC.TL_messageEntityPre();
                        tL_messageEntityPre.offset = (i9 ^ 1) + i;
                        tL_messageEntityPre.length = ((iIndexOf - i) - 3) + (i9 ^ 1);
                        tL_messageEntityPre.language = "";
                        arrayList.add(tL_messageEntityPre);
                        i8 -= 6;
                    }
                } else {
                    int i11 = i + 1;
                    if (i11 != iIndexOf) {
                        charSequenceArr[0] = AndroidUtilities.concat(substring(charSequenceArr[0], 0, i), substring(charSequenceArr[0], i11, iIndexOf), substring(charSequenceArr[0], iIndexOf + 1, charSequenceArr[0].length()));
                        TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
                        tL_messageEntityCode.offset = i;
                        tL_messageEntityCode.length = (iIndexOf - i) - 1;
                        arrayList.add(tL_messageEntityCode);
                        i8 -= 2;
                    }
                }
                i6 = i8;
                i5 = -1;
                z2 = false;
            }
            if (i != i5 && z2) {
                charSequenceArr[0] = AndroidUtilities.concat(substring(charSequenceArr[0], 0, i), substring(charSequenceArr[0], i + 2, charSequenceArr[0].length()));
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                TLRPC.TL_messageEntityCode tL_messageEntityCode2 = new TLRPC.TL_messageEntityCode();
                tL_messageEntityCode2.offset = i;
                tL_messageEntityCode2.length = 1;
                arrayList.add(tL_messageEntityCode2);
            }
            if (charSequenceArr[0] instanceof Spanned) {
                Spanned spanned = (Spanned) charSequenceArr[0];
                TextStyleSpan[] textStyleSpanArr = (TextStyleSpan[]) spanned.getSpans(0, charSequenceArr[0].length(), TextStyleSpan.class);
                if (textStyleSpanArr != null && textStyleSpanArr.length > 0) {
                    for (TextStyleSpan textStyleSpan : textStyleSpanArr) {
                        int spanStart = spanned.getSpanStart(textStyleSpan);
                        int spanEnd = spanned.getSpanEnd(textStyleSpan);
                        if (!checkInclusion(spanStart, arrayList, false) && !checkInclusion(spanEnd, arrayList, true) && !checkIntersection(spanStart, spanEnd, arrayList)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                            }
                            int styleFlags = textStyleSpan.getStyleFlags();
                            if ((styleFlags & 1) != 0) {
                                TLRPC.TL_messageEntityBold tL_messageEntityBold = new TLRPC.TL_messageEntityBold();
                                tL_messageEntityBold.offset = spanStart;
                                tL_messageEntityBold.length = spanEnd - spanStart;
                                arrayList.add(tL_messageEntityBold);
                            }
                            if ((styleFlags & 2) != 0) {
                                TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
                                tL_messageEntityItalic.offset = spanStart;
                                tL_messageEntityItalic.length = spanEnd - spanStart;
                                arrayList.add(tL_messageEntityItalic);
                            }
                            if ((styleFlags & 4) != 0) {
                                TLRPC.TL_messageEntityCode tL_messageEntityCode3 = new TLRPC.TL_messageEntityCode();
                                tL_messageEntityCode3.offset = spanStart;
                                tL_messageEntityCode3.length = spanEnd - spanStart;
                                arrayList.add(tL_messageEntityCode3);
                            }
                            if ((styleFlags & 8) != 0) {
                                TLRPC.TL_messageEntityStrike tL_messageEntityStrike2 = new TLRPC.TL_messageEntityStrike();
                                tL_messageEntityStrike2.offset = spanStart;
                                tL_messageEntityStrike2.length = spanEnd - spanStart;
                                arrayList.add(tL_messageEntityStrike2);
                            }
                            if ((styleFlags & 16) != 0) {
                                TLRPC.TL_messageEntityUnderline tL_messageEntityUnderline = new TLRPC.TL_messageEntityUnderline();
                                tL_messageEntityUnderline.offset = spanStart;
                                tL_messageEntityUnderline.length = spanEnd - spanStart;
                                arrayList.add(tL_messageEntityUnderline);
                            }
                            if ((styleFlags & 32) != 0) {
                                TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                                tL_messageEntityBlockquote.offset = spanStart;
                                tL_messageEntityBlockquote.length = spanEnd - spanStart;
                                arrayList.add(tL_messageEntityBlockquote);
                            }
                        }
                    }
                }
                URLSpanReplacement[] uRLSpanReplacementArr = (URLSpanReplacement[]) spanned.getSpans(0, charSequenceArr[0].length(), URLSpanReplacement.class);
                if (uRLSpanReplacementArr != null && uRLSpanReplacementArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    for (URLSpanReplacement uRLSpanReplacement : uRLSpanReplacementArr) {
                        TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                        tL_messageEntityTextUrl.offset = spanned.getSpanStart(uRLSpanReplacement);
                        tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(uRLSpanReplacement), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                        tL_messageEntityTextUrl.url = uRLSpanReplacement.getURL();
                        arrayList.add(tL_messageEntityTextUrl);
                    }
                }
            }
            int i12 = z ? 4 : 3;
            int i13 = 0;
            while (i13 < i12) {
                if (i13 == 0) {
                    charSequence = "**";
                    i3 = -1;
                    c3 = '*';
                } else if (i13 == 1) {
                    charSequence = "&&";
                    i3 = -1;
                    c3 = Typography.amp;
                } else if (i13 != 2) {
                    charSequence = "~~";
                    i3 = -1;
                    c3 = '~';
                } else {
                    charSequence = "__";
                    i3 = -1;
                    c3 = '_';
                }
                int i14 = 0;
                while (true) {
                    int iIndexOf2 = TextUtils.indexOf(charSequenceArr[0], charSequence, i14);
                    if (iIndexOf2 != -1) {
                        if (i3 == -1) {
                            char cCharAt3 = iIndexOf2 == 0 ? ' ' : charSequenceArr[0].charAt(iIndexOf2 - 1);
                            if (!checkInclusion(iIndexOf2, arrayList, false) && (cCharAt3 == c2 || cCharAt3 == c)) {
                                i3 = iIndexOf2;
                            }
                            i14 = iIndexOf2 + 2;
                        } else {
                            for (int i15 = iIndexOf2 + 2; i15 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i15) == c3; i15++) {
                                iIndexOf2++;
                            }
                            int i16 = iIndexOf2 + 2;
                            if (!checkInclusion(iIndexOf2, arrayList, false) && !checkIntersection(i3, iIndexOf2, arrayList) && (i4 = i3 + 2) != iIndexOf2) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList<>();
                                }
                                try {
                                    CharSequence[] charSequenceArr2 = new CharSequence[i2];
                                    charSequenceArr2[0] = substring(charSequenceArr[0], 0, i3);
                                    charSequenceArr2[1] = substring(charSequenceArr[0], i4, iIndexOf2);
                                    charSequenceArr2[2] = substring(charSequenceArr[0], i16, charSequenceArr[0].length());
                                    charSequenceArr[0] = AndroidUtilities.concat(charSequenceArr2);
                                } catch (Exception unused) {
                                    charSequenceArr[0] = substring(charSequenceArr[0], 0, i3).toString() + substring(charSequenceArr[0], i4, iIndexOf2).toString() + substring(charSequenceArr[0], i16, charSequenceArr[0].length()).toString();
                                }
                                if (i13 == 0) {
                                    tL_messageEntityStrike = new TLRPC.TL_messageEntityBold();
                                } else if (i13 == 1) {
                                    tL_messageEntityStrike = new TLRPC.TL_messageEntityItalic();
                                } else if (i13 == 2) {
                                    tL_messageEntityStrike = new TLRPC.TL_messageEntityUnderline();
                                } else {
                                    tL_messageEntityStrike = new TLRPC.TL_messageEntityStrike();
                                }
                                tL_messageEntityStrike.offset = i3;
                                int i17 = (iIndexOf2 - i3) - 2;
                                tL_messageEntityStrike.length = i17;
                                removeOffsetAfter(i3 + i17, 4, arrayList);
                                arrayList.add(tL_messageEntityStrike);
                                i16 -= 4;
                            }
                            i14 = i16;
                            i3 = -1;
                            c = '\n';
                            c2 = ' ';
                            i2 = 3;
                        }
                    } else {
                        break;
                    }
                }
                i13++;
                c = '\n';
                c2 = ' ';
                i2 = 3;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    public static void addStyleToText(TextStyleSpan textStyleSpan, int i, int i2, Spannable spannable, boolean z) {
        TextStyleSpan.TextStyleRun textStyleRun;
        int i3;
        try {
            int i4 = i;
            int i5 = i2;
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(i4, i5, CharacterStyle.class);
            if (characterStyleArr != null && characterStyleArr.length > 0) {
                for (CharacterStyle characterStyle : characterStyleArr) {
                    TextStyleSpan.TextStyleRun textStyleRun2 = textStyleSpan != null ? textStyleSpan.getTextStyleRun() : new TextStyleSpan.TextStyleRun();
                    if (characterStyle instanceof TextStyleSpan) {
                        textStyleRun = ((TextStyleSpan) characterStyle).getTextStyleRun();
                    } else {
                        if (characterStyle instanceof URLSpanReplacement) {
                            textStyleRun = ((URLSpanReplacement) characterStyle).getTextStyleRun();
                            if (textStyleRun == null) {
                                textStyleRun = new TextStyleSpan.TextStyleRun();
                            }
                        } else {
                            continue;
                        }
                    }
                    if (textStyleRun != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i4 || i5 <= spanEnd) {
                            if (spanStart > i4) {
                                i3 = i4;
                            } else {
                                if (spanStart != i4) {
                                    spannable.setSpan(createNewSpan(characterStyle, textStyleRun, null, z), spanStart, i4, 33);
                                }
                                if (spanEnd > i4) {
                                    if (textStyleSpan != null) {
                                        spannable.setSpan(createNewSpan(characterStyle, textStyleRun, textStyleRun2, z), i4, Math.min(spanEnd, i5), 33);
                                    }
                                    i3 = spanEnd;
                                } else {
                                    i3 = i4;
                                }
                            }
                            if (spanEnd >= i5) {
                                if (spanEnd != i5) {
                                    spannable.setSpan(createNewSpan(characterStyle, textStyleRun, null, z), i5, spanEnd, 33);
                                }
                                if (i5 > spanStart && spanEnd <= i4) {
                                    if (textStyleSpan != null) {
                                        spannable.setSpan(createNewSpan(characterStyle, textStyleRun, textStyleRun2, z), spanStart, Math.min(spanEnd, i5), 33);
                                    }
                                    i5 = spanStart;
                                }
                            }
                            i4 = i3;
                        } else {
                            spannable.setSpan(createNewSpan(characterStyle, textStyleRun, textStyleRun2, z), spanStart, spanEnd, 33);
                            if (textStyleSpan != null) {
                                spannable.setSpan(new TextStyleSpan(new TextStyleSpan.TextStyleRun(textStyleRun2)), spanEnd, i5, 33);
                            }
                            i5 = spanStart;
                        }
                    }
                }
            }
            if (textStyleSpan == null || i4 >= i5) {
                return;
            }
            spannable.setSpan(textStyleSpan, i4, i5, 33);
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    private static CharacterStyle createNewSpan(CharacterStyle characterStyle, TextStyleSpan.TextStyleRun textStyleRun, TextStyleSpan.TextStyleRun textStyleRun2, boolean z) {
        TextStyleSpan.TextStyleRun textStyleRun3 = new TextStyleSpan.TextStyleRun(textStyleRun);
        if (textStyleRun2 != null) {
            if (z) {
                textStyleRun3.merge(textStyleRun2);
            } else {
                textStyleRun3.replace(textStyleRun2);
            }
        }
        if (characterStyle instanceof TextStyleSpan) {
            return new TextStyleSpan(textStyleRun3);
        }
        if (characterStyle instanceof URLSpanReplacement) {
            return new URLSpanReplacement(((URLSpanReplacement) characterStyle).getURL(), textStyleRun3);
        }
        return null;
    }
}
