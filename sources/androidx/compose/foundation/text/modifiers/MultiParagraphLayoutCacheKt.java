package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MultiParagraphLayoutCacheKt {
    public static final long DefaultFontSize = TextUnitKt.getSp(14);

    /* JADX INFO: renamed from: access$times-NB67dxo, reason: not valid java name */
    public static final long m224access$timesNB67dxo(long j, long j2) {
        if (!TextUnit.m769isEmimpl(j2)) {
            throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) TextUnit.m770toStringimpl(j2)) + '.');
        }
        if (TextUnit.m769isEmimpl(j)) {
            throw new IllegalStateException("Cannot convert Em to Px when style.fontSize is Em (" + ((Object) TextUnit.m770toStringimpl(j2)) + "). Please declare the style.fontSize with Sp units instead.");
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float fM768getValueimpl = TextUnit.m768getValueimpl(j2);
            TextUnitKt.m771checkArithmeticR2X_6o(j);
            return TextUnitKt.pack(TextUnit.m768getValueimpl(j) * fM768getValueimpl, j3);
        }
        float fM768getValueimpl2 = TextUnit.m768getValueimpl(j2);
        long j4 = DefaultFontSize;
        TextUnitKt.m771checkArithmeticR2X_6o(j4);
        return TextUnitKt.pack(TextUnit.m768getValueimpl(j4) * fM768getValueimpl2, 1095216660480L & j4);
    }
}
