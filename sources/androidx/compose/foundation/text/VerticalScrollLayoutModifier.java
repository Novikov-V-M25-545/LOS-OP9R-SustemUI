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
public final class VerticalScrollLayoutModifier implements LayoutModifier {
    public int cursorOffset;
    public TextFieldScrollerPosition scrollerPosition;
    public Function0 textLayoutResultProvider;
    public TransformedText transformedText;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerticalScrollLayoutModifier)) {
            return false;
        }
        VerticalScrollLayoutModifier verticalScrollLayoutModifier = (VerticalScrollLayoutModifier) obj;
        return Intrinsics.areEqual(this.scrollerPosition, verticalScrollLayoutModifier.scrollerPosition) && this.cursorOffset == verticalScrollLayoutModifier.cursorOffset && Intrinsics.areEqual(this.transformedText, verticalScrollLayoutModifier.transformedText) && Intrinsics.areEqual(this.textLayoutResultProvider, verticalScrollLayoutModifier.textLayoutResultProvider);
    }

    public final int hashCode() {
        return this.textLayoutResultProvider.hashCode() + ((this.transformedText.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.cursorOffset, this.scrollerPosition.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo108measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        int iMin = Math.min(placeableMo549measureBRTryo0.height, Constraints.m725getMaxHeightimpl(j));
        int i = placeableMo549measureBRTryo0.width;
        VerticalScrollLayoutModifier$$ExternalSyntheticLambda0 verticalScrollLayoutModifier$$ExternalSyntheticLambda0 = new VerticalScrollLayoutModifier$$ExternalSyntheticLambda0();
        verticalScrollLayoutModifier$$ExternalSyntheticLambda0.f$0 = this;
        verticalScrollLayoutModifier$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
        verticalScrollLayoutModifier$$ExternalSyntheticLambda0.f$2 = iMin;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, iMin, null, verticalScrollLayoutModifier$$ExternalSyntheticLambda0, 4, null);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
