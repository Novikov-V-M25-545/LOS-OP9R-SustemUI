package androidx.compose.foundation.lazy;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyListState$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LazyListState$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyListMeasureResult lazyListMeasureResult;
        switch (this.$r8$classId) {
            case 0:
                LazyListState lazyListState = (LazyListState) this.f$0;
                float f = -((Float) obj).floatValue();
                if ((f >= 0.0f || lazyListState.getCanScrollForward()) && (f <= 0.0f || lazyListState.getCanScrollBackward())) {
                    if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                        InlineClassHelperKt.throwIllegalStateException("entered drag with non-zero pending scroll");
                    }
                    lazyListState.executeRequestsInHighPriorityMode = true;
                    float f2 = lazyListState.scrollToBeConsumed + f;
                    lazyListState.scrollToBeConsumed = f2;
                    if (Math.abs(f2) > 0.5f) {
                        float f3 = lazyListState.scrollToBeConsumed;
                        int iRound = Math.round(f3);
                        LazyListMeasureResult lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure = ((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).copyWithScrollDeltaWithoutRemeasure(iRound, !lazyListState.hasLookaheadOccurred);
                        if (lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure != null && (lazyListMeasureResult = lazyListState.approachLayoutInfo) != null) {
                            LazyListMeasureResult lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure2 = lazyListMeasureResult.copyWithScrollDeltaWithoutRemeasure(iRound, true);
                            if (lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure2 != null) {
                                lazyListState.approachLayoutInfo = lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure2;
                            } else {
                                lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure = null;
                            }
                        }
                        if (lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure != null) {
                            lazyListState.applyMeasureResult$foundation(lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure, lazyListState.hasLookaheadOccurred, true);
                            ObservableScopeInvalidator.m169invalidateScopeimpl(lazyListState.placementScopeInvalidator);
                            lazyListState.notifyPrefetchOnScroll(f3 - lazyListState.scrollToBeConsumed, lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure);
                        } else {
                            LayoutNode layoutNode = lazyListState.remeasurement;
                            if (layoutNode != null) {
                                layoutNode.forceRemeasure();
                            }
                            lazyListState.notifyPrefetchOnScroll(f3 - lazyListState.scrollToBeConsumed, lazyListState.getLayoutInfo());
                        }
                    }
                    if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                        f -= lazyListState.scrollToBeConsumed;
                        lazyListState.scrollToBeConsumed = 0.0f;
                    }
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(-f);
            default:
                return Unit.INSTANCE;
        }
    }
}
