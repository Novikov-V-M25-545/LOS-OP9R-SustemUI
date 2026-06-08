package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerState$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultPagerState f$0;

    public /* synthetic */ PagerState$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Long] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PagerMeasureResult pagerMeasureResult;
        int i = this.$r8$classId;
        DefaultPagerState defaultPagerState = this.f$0;
        switch (i) {
            case 0:
                ?? ValueOf = (Float) obj;
                float fFloatValue = ValueOf.floatValue();
                long jCurrentAbsoluteScrollOffset = PagerScrollPositionKt.currentAbsoluteScrollOffset(defaultPagerState);
                float f = defaultPagerState.accumulator + fFloatValue;
                long jRoundToLong = MathKt.roundToLong(f);
                defaultPagerState.accumulator = f - jRoundToLong;
                if (Math.abs(fFloatValue) >= 1.0E-4f) {
                    long j = jCurrentAbsoluteScrollOffset + jRoundToLong;
                    long jCoerceIn = RangesKt.coerceIn(j, defaultPagerState.minScrollOffset, defaultPagerState.maxScrollOffset);
                    boolean z = j != jCoerceIn;
                    long j2 = jCoerceIn - jCurrentAbsoluteScrollOffset;
                    float f2 = j2;
                    defaultPagerState.previousPassDelta = f2;
                    if (Math.abs(j2) != 0) {
                        defaultPagerState.isLastScrollForwardState.setValue(Boolean.valueOf(f2 > 0.0f));
                        defaultPagerState.isLastScrollBackwardState.setValue(Boolean.valueOf(f2 < 0.0f));
                    }
                    int i2 = (int) j2;
                    int i3 = -i2;
                    PagerMeasureResult pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure = ((PagerMeasureResult) defaultPagerState.pagerLayoutInfoState.getValue()).copyWithScrollDeltaWithoutRemeasure(i3);
                    if (pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure != null && (pagerMeasureResult = defaultPagerState.approachLayoutInfo) != null) {
                        PagerMeasureResult pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure2 = pagerMeasureResult.copyWithScrollDeltaWithoutRemeasure(i3);
                        if (pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure2 != null) {
                            defaultPagerState.approachLayoutInfo = pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure2;
                        } else {
                            pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure = null;
                        }
                    }
                    if (pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure != null) {
                        defaultPagerState.applyMeasureResult$foundation(pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure, defaultPagerState.hasLookaheadOccurred, true);
                        ObservableScopeInvalidator.m169invalidateScopeimpl(defaultPagerState.placementScopeInvalidator);
                    } else {
                        PagerScrollPosition pagerScrollPosition = defaultPagerState.scrollPosition;
                        DefaultPagerState defaultPagerState2 = pagerScrollPosition.state;
                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = pagerScrollPosition.currentPageOffsetFraction$delegate;
                        parcelableSnapshotMutableFloatState.setFloatValue(parcelableSnapshotMutableFloatState.getFloatValue() + (defaultPagerState2.getPageSizeWithSpacing$foundation() != 0 ? i2 / defaultPagerState2.getPageSizeWithSpacing$foundation() : 0.0f));
                        LayoutNode layoutNode = (LayoutNode) defaultPagerState.remeasurement$delegate.getValue();
                        if (layoutNode != null) {
                            layoutNode.forceRemeasure();
                        }
                    }
                    if (z) {
                        ValueOf = Long.valueOf(j2);
                    }
                    fFloatValue = ValueOf.floatValue();
                }
                return Float.valueOf(fFloatValue);
            default:
                LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl = (LazyLayoutPrefetchState.NestedPrefetchScopeImpl) obj;
                Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    nestedPrefetchScopeImpl.schedulePrecomposition(defaultPagerState.firstVisiblePage);
                    Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
        }
    }
}
