package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.pager.MeasuredPage;
import androidx.compose.foundation.pager.PagerDefaults$$ExternalSyntheticLambda0;
import androidx.compose.foundation.pager.PagerMeasureResult;
import androidx.compose.foundation.pager.PagerSnapDistanceMaxPages;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.List;
import kotlin.Pair;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 implements SnapLayoutInfoProvider {
    public /* synthetic */ PagerDefaults$$ExternalSyntheticLambda0 $calculateFinalSnappingBound;
    public /* synthetic */ PagerSnapDistanceMaxPages $pagerSnapDistance;
    public /* synthetic */ PagerState $pagerState;

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float calculateApproachOffset(float f, float f2) {
        PagerState pagerState = this.$pagerState;
        int pageSize$foundation = pagerState.getPageSize$foundation();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = pagerState.pagerLayoutInfoState;
        int i = ((PagerMeasureResult) parcelableSnapshotMutableState.getValue()).pageSpacing + pageSize$foundation;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = f < 0.0f ? pagerState.firstVisiblePage + 1 : pagerState.firstVisiblePage;
        int iCoerceIn = RangesKt.coerceIn(((int) (f2 / i)) + i2, 0, pagerState.getPageCount());
        pagerState.getPageSize$foundation();
        int i3 = ((PagerMeasureResult) parcelableSnapshotMutableState.getValue()).pageSpacing;
        long j = i2;
        long j2 = 1;
        long j3 = j - j2;
        if (j3 < 0) {
            j3 = 0;
        }
        int i4 = (int) j3;
        long j4 = j + j2;
        if (j4 > 2147483647L) {
            j4 = 2147483647L;
        }
        int iAbs = Math.abs((RangesKt.coerceIn(RangesKt.coerceIn(iCoerceIn, i4, (int) j4), 0, pagerState.getPageCount()) - i2) * i) - i;
        int i5 = iAbs >= 0 ? iAbs : 0;
        if (i5 == 0) {
            return i5;
        }
        return Math.signum(f) * i5;
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float calculateSnapOffset(float f) {
        PagerState pagerState = this.$pagerState;
        SnapPosition$Start snapPosition$Start = pagerState.getLayoutInfo().snapPosition;
        List list = pagerState.getLayoutInfo().visiblePagesInfo;
        int size = list.size();
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            MeasuredPage measuredPage = (MeasuredPage) list.get(i);
            PagerMeasureResult layoutInfo = pagerState.getLayoutInfo();
            int iM175getViewportSizeYbymL2g = (int) (layoutInfo.orientation == Orientation.Vertical ? layoutInfo.m175getViewportSizeYbymL2g() & 4294967295L : layoutInfo.m175getViewportSizeYbymL2g() >> 32);
            int i2 = -pagerState.getLayoutInfo().viewportStartOffset;
            int i3 = pagerState.getLayoutInfo().afterContentPadding;
            int i4 = pagerState.getLayoutInfo().pageSize;
            int i5 = measuredPage.offset;
            pagerState.getPageCount();
            float fPosition = i5 - snapPosition$Start.position(iM175getViewportSizeYbymL2g, i4, i2, i3);
            if (fPosition <= 0.0f && fPosition > f3) {
                f3 = fPosition;
            }
            if (fPosition >= 0.0f && fPosition < f2) {
                f2 = fPosition;
            }
        }
        if (f3 == Float.NEGATIVE_INFINITY) {
            f3 = f2;
        }
        if (f2 == Float.POSITIVE_INFINITY) {
            f2 = f3;
        }
        if (!pagerState.getCanScrollForward()) {
            if (PagerSnapLayoutInfoProviderKt.isScrollingForward(pagerState, f)) {
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
            }
        }
        if (!pagerState.getCanScrollBackward()) {
            f3 = 0.0f;
            if (!PagerSnapLayoutInfoProviderKt.isScrollingForward(pagerState, f)) {
                f2 = 0.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f3), Float.valueOf(f2));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        float fFloatValue3 = ((Number) this.$calculateFinalSnappingBound.invoke(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
            InlineClassHelperKt.throwIllegalStateException("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue3;
    }
}
