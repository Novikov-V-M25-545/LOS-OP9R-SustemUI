package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.ui.unit.Constraints;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LayoutUtilsKt {
    /* JADX INFO: renamed from: finalConstraints-tfFHcEY, reason: not valid java name */
    public static final long m217finalConstraintstfFHcEY(long j, boolean z, int i, float f) {
        int iM726getMaxWidthimpl = ((z || i == 2 || i == 4 || i == 5) && Constraints.m722getHasBoundedWidthimpl(j)) ? Constraints.m726getMaxWidthimpl(j) : Integer.MAX_VALUE;
        if (Constraints.m728getMinWidthimpl(j) != iM726getMaxWidthimpl) {
            iM726getMaxWidthimpl = RangesKt.coerceIn(TextDelegateKt.ceilToIntPx(f), Constraints.m728getMinWidthimpl(j), iM726getMaxWidthimpl);
        }
        return Constraints.Companion.m731fitPrioritizingWidthZbe2FdA(0, iM726getMaxWidthimpl, 0, Constraints.m725getMaxHeightimpl(j));
    }
}
