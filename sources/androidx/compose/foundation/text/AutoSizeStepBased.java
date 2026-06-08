package androidx.compose.foundation.text;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AutoSizeStepBased {
    public long maxFontSize;
    public long minFontSize;
    public long stepSize;

    public static boolean didOverflow(TextLayoutResult textLayoutResult) {
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        long j = textLayoutResult.size;
        TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
        int i = textLayoutInput.overflow;
        if (i == 1 || i == 3) {
            return ((float) ((int) (j >> 32))) < multiParagraph.width || multiParagraph.didExceedMaxLines || ((float) ((int) (j & 4294967295L))) < multiParagraph.height;
        }
        if (i != 4 && i != 5 && i != 2) {
            throw new IllegalArgumentException("TextOverflow type " + ((Object) TextOverflow.m716toStringimpl(textLayoutInput.overflow)) + " is not supported.");
        }
        int i2 = multiParagraph.lineCount;
        if (i2 != 0) {
            if (i2 == 1) {
                return textLayoutResult.isLineEllipsized(0);
            }
            if (i == 4 || i == 5) {
                return ((float) ((int) (j >> 32))) < multiParagraph.width || multiParagraph.didExceedMaxLines || ((float) ((int) (j & 4294967295L))) < multiParagraph.height;
            }
            if (i == 2) {
                return textLayoutResult.isLineEllipsized(i2 - 1);
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof AutoSizeStepBased)) {
            return false;
        }
        AutoSizeStepBased autoSizeStepBased = (AutoSizeStepBased) obj;
        return TextUnit.m766equalsimpl0(autoSizeStepBased.minFontSize, this.minFontSize) && TextUnit.m766equalsimpl0(autoSizeStepBased.maxFontSize, this.maxFontSize) && TextUnit.m766equalsimpl0(autoSizeStepBased.stepSize, this.stepSize);
    }

    public final int hashCode() {
        long j = this.minFontSize;
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        return Long.hashCode(this.stepSize) + Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.maxFontSize);
    }
}
