package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridState$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LazyGridState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyGridMeasureResult lazyGridMeasureResult;
        LazyGridState lazyGridState = this.f$0;
        float f = -((Float) obj).floatValue();
        if ((f >= 0.0f || lazyGridState.getCanScrollForward()) && (f <= 0.0f || lazyGridState.getCanScrollBackward())) {
            if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                InlineClassHelperKt.throwIllegalStateException("entered drag with non-zero pending scroll");
            }
            float f2 = lazyGridState.scrollToBeConsumed + f;
            lazyGridState.scrollToBeConsumed = f2;
            if (Math.abs(f2) > 0.5f) {
                float f3 = lazyGridState.scrollToBeConsumed;
                int iRoundToInt = MathKt.roundToInt(f3);
                LazyGridMeasureResult lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure = ((LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue()).copyWithScrollDeltaWithoutRemeasure(iRoundToInt, !lazyGridState.hasLookaheadOccurred);
                if (lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure != null && (lazyGridMeasureResult = lazyGridState.approachLayoutInfo) != null) {
                    LazyGridMeasureResult lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure2 = lazyGridMeasureResult.copyWithScrollDeltaWithoutRemeasure(iRoundToInt, true);
                    if (lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure2 != null) {
                        lazyGridState.approachLayoutInfo = lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure2;
                    } else {
                        lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure = null;
                    }
                }
                if (lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure != null) {
                    lazyGridState.applyMeasureResult$foundation(lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure, lazyGridState.hasLookaheadOccurred, true);
                    ObservableScopeInvalidator.m169invalidateScopeimpl(lazyGridState.placementScopeInvalidator);
                    lazyGridState.notifyPrefetchOnScroll(f3 - lazyGridState.scrollToBeConsumed, lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure);
                } else {
                    LayoutNode layoutNode = lazyGridState.remeasurement;
                    if (layoutNode != null) {
                        layoutNode.forceRemeasure();
                    }
                    lazyGridState.notifyPrefetchOnScroll(f3 - lazyGridState.scrollToBeConsumed, lazyGridState.getLayoutInfo());
                }
            }
            if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                f -= lazyGridState.scrollToBeConsumed;
                lazyGridState.scrollToBeConsumed = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        return Float.valueOf(-f);
    }
}
