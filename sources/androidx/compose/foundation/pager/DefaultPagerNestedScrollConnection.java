package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultPagerNestedScrollConnection implements NestedScrollConnection {
    public PagerState state;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public final Object mo80onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        Orientation orientation = Orientation.Vertical;
        Orientation orientation2 = Orientation.Vertical;
        return Velocity.m775boximpl(Velocity.m776copyOhffZ5M$default(0.0f, 0.0f, 1, j2));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public final long mo81onPostScrollDzOQY0M(int i, long j, long j2) {
        if (i != 2) {
            return 0L;
        }
        Orientation orientation = Orientation.Vertical;
        if (Float.intBitsToFloat((int) (j2 >> 32)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public final long mo171onPreScrollOzD1aCk(int i, long j) {
        Orientation orientation = Orientation.Vertical;
        PagerState pagerState = this.state;
        if (i != 1 || Math.abs(pagerState.getCurrentPageOffsetFraction()) <= 1.0E-6d) {
            return 0L;
        }
        float currentPageOffsetFraction = pagerState.getCurrentPageOffsetFraction() * pagerState.getPageSize$foundation();
        float f = ((pagerState.getLayoutInfo().pageSize + pagerState.getLayoutInfo().pageSpacing) * (-Math.signum(pagerState.getCurrentPageOffsetFraction()))) + currentPageOffsetFraction;
        if (pagerState.getCurrentPageOffsetFraction() > 0.0f) {
            f = currentPageOffsetFraction;
            currentPageOffsetFraction = f;
        }
        float f2 = -pagerState.scrollableState.dispatchRawDelta(-RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)), currentPageOffsetFraction, f));
        Orientation orientation2 = Orientation.Vertical;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }
}
