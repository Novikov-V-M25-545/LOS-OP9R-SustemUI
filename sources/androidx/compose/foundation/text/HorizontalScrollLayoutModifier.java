package androidx.compose.foundation.text;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HorizontalScrollLayoutModifier implements LayoutModifier {
    public int cursorOffset;
    public TextFieldScrollerPosition scrollerPosition;
    public Function0 textLayoutResultProvider;
    public TransformedText transformedText;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HorizontalScrollLayoutModifier)) {
            return false;
        }
        HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) obj;
        return Intrinsics.areEqual(this.scrollerPosition, horizontalScrollLayoutModifier.scrollerPosition) && this.cursorOffset == horizontalScrollLayoutModifier.cursorOffset && Intrinsics.areEqual(this.transformedText, horizontalScrollLayoutModifier.transformedText) && Intrinsics.areEqual(this.textLayoutResultProvider, horizontalScrollLayoutModifier.textLayoutResultProvider);
    }

    public final int hashCode() {
        return this.textLayoutResultProvider.hashCode() + ((this.transformedText.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.cursorOffset, this.scrollerPosition.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo108measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long j2;
        if (measurable.maxIntrinsicWidth(Constraints.m725getMaxHeightimpl(j)) < Constraints.m726getMaxWidthimpl(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = Constraints.m719copyZbe2FdA$default(j2, 0, Integer.MAX_VALUE, 0, 0, 13, null);
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        int iMin = Math.min(placeableMo549measureBRTryo0.width, Constraints.m726getMaxWidthimpl(j2));
        int i = placeableMo549measureBRTryo0.height;
        HorizontalScrollLayoutModifier$$ExternalSyntheticLambda0 horizontalScrollLayoutModifier$$ExternalSyntheticLambda0 = new HorizontalScrollLayoutModifier$$ExternalSyntheticLambda0();
        horizontalScrollLayoutModifier$$ExternalSyntheticLambda0.f$0 = this;
        horizontalScrollLayoutModifier$$ExternalSyntheticLambda0.f$1 = measureScope;
        horizontalScrollLayoutModifier$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
        horizontalScrollLayoutModifier$$ExternalSyntheticLambda0.f$3 = iMin;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMin, i, null, horizontalScrollLayoutModifier$$ExternalSyntheticLambda0, 4, null);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
