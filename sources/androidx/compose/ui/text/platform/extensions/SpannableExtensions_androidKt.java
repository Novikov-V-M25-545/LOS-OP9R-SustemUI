package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpannableExtensions_androidKt {
    /* JADX INFO: renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    public static final float m704resolveLineHeightInPxo2QH7mI(long j, float f, Density density) {
        float fM768getValueimpl;
        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(j);
        if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 4294967296L)) {
            if (density.getFontScale() <= 1.05d) {
                return density.mo57toPxR2X_6o(j);
            }
            fM768getValueimpl = TextUnit.m768getValueimpl(j) / TextUnit.m768getValueimpl(density.mo61toSpkPz2Gy4(f));
        } else {
            if (!TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 8589934592L)) {
                return Float.NaN;
            }
            fM768getValueimpl = TextUnit.m768getValueimpl(j);
        }
        return fM768getValueimpl * f;
    }

    /* JADX INFO: renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m705setColorRPmYEkk(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(ColorKt.m445toArgb8_81llA(j)), i, i2, 33);
        }
    }

    /* JADX INFO: renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m706setFontSizeKmRG4DE(Spannable spannable, long j, Density density, int i, int i2) {
        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(j);
        if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(MathKt.roundToInt(density.mo57toPxR2X_6o(j)), false), i, i2, 33);
        } else if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(TextUnit.m768getValueimpl(j)), i, i2, 33);
        }
    }

    public static final void setLocaleList(Spannable spannable, LocaleList localeList, int i, int i2) {
        if (localeList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localeList, 10));
            Iterator it = localeList.localeList.iterator();
            while (it.hasNext()) {
                arrayList.add(((Locale) it.next()).platformLocale);
            }
            java.util.Locale[] localeArr = (java.util.Locale[]) arrayList.toArray(new java.util.Locale[0]);
            spannable.setSpan(new LocaleSpan(new android.os.LocaleList((java.util.Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }
}
