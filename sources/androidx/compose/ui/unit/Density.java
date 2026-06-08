package androidx.compose.ui.unit;

import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Density {
    float getDensity();

    float getFontScale();

    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo589roundToPxR2X_6o(long j) {
        return Math.round(mo57toPxR2X_6o(j));
    }

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo52roundToPx0680j_4(float f) {
        float fMo58toPx0680j_4 = mo58toPx0680j_4(f);
        if (Float.isInfinite(fMo58toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo58toPx0680j_4);
    }

    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo53toDpGaN1DYA(long j) {
        if (!TextUnitType.m773equalsimpl0(TextUnit.m767getTypeUIouoOA(j), 4294967296L)) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = FontScaleConverterFactory.CommonFontSizes;
        if (getFontScale() < 1.03f) {
            return Dp.m739constructorimpl(getFontScale() * TextUnit.m768getValueimpl(j));
        }
        FontScaleConverter fontScaleConverterForScale = FontScaleConverterFactory.forScale(getFontScale());
        if (fontScaleConverterForScale != null) {
            return Dp.m739constructorimpl(fontScaleConverterForScale.convertSpToDp(TextUnit.m768getValueimpl(j)));
        }
        return Dp.m739constructorimpl(getFontScale() * TextUnit.m768getValueimpl(j));
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo55toDpu2uoSUM(int i) {
        return Dp.m739constructorimpl(i / getDensity());
    }

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo56toDpSizekrfVVM(long j) {
        if (j != 9205357640488583168L) {
            return DpKt.m742DpSizeYgX7TsA(mo54toDpu2uoSUM(Float.intBitsToFloat((int) (j >> 32))), mo54toDpu2uoSUM(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo57toPxR2X_6o(long j) {
        if (!TextUnitType.m773equalsimpl0(TextUnit.m767getTypeUIouoOA(j), 4294967296L)) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        return mo58toPx0680j_4(mo53toDpGaN1DYA(j));
    }

    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo58toPx0680j_4(float f) {
        return getDensity() * f;
    }

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo59toSizeXkaWNTQ(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fMo58toPx0680j_4 = mo58toPx0680j_4(DpSize.m746getWidthD9Ej5fM(j));
        float fMo58toPx0680j_42 = mo58toPx0680j_4(DpSize.m745getHeightD9Ej5fM(j));
        return (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) & 4294967295L);
    }

    /* JADX INFO: renamed from: toSp-0xMU5do */
    default long mo60toSp0xMU5do(float f) {
        float[] fArr = FontScaleConverterFactory.CommonFontSizes;
        if (getFontScale() < 1.03f) {
            return TextUnitKt.pack(f / getFontScale(), 4294967296L);
        }
        FontScaleConverter fontScaleConverterForScale = FontScaleConverterFactory.forScale(getFontScale());
        return TextUnitKt.pack(fontScaleConverterForScale != null ? fontScaleConverterForScale.convertDpToSp(f) : f / getFontScale(), 4294967296L);
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo61toSpkPz2Gy4(float f) {
        return mo60toSp0xMU5do(mo54toDpu2uoSUM(f));
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo54toDpu2uoSUM(float f) {
        return Dp.m739constructorimpl(f / getDensity());
    }
}
