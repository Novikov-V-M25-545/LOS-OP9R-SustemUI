package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.BringIntoViewSpec;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PagerBringIntoViewSpec implements BringIntoViewSpec {
    public BringIntoViewSpec defaultBringIntoViewSpec;
    public PagerState pagerState;

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    public final float calculateScrollDistance(float f, float f2, float f3) {
        PagerState pagerState = this.pagerState;
        float fCalculateScrollDistance = this.defaultBringIntoViewSpec.calculateScrollDistance(f, f2, f3);
        boolean z = false;
        if (f <= 0.0f ? f + f2 <= 0.0f : f + f2 > f3) {
            z = true;
        }
        if (Math.abs(fCalculateScrollDistance) == 0.0f || !z) {
            if (Math.abs(pagerState.firstVisiblePageOffset) < 1.0E-6d) {
                return 0.0f;
            }
            float pageSizeWithSpacing$foundation = pagerState.firstVisiblePageOffset * (-1.0f);
            if (((Boolean) pagerState.isLastScrollForwardState.getValue()).booleanValue()) {
                pageSizeWithSpacing$foundation += pagerState.getPageSizeWithSpacing$foundation();
            }
            return RangesKt.coerceIn(pageSizeWithSpacing$foundation, -f3, f3);
        }
        float pageSizeWithSpacing$foundation2 = pagerState.firstVisiblePageOffset * (-1);
        while (fCalculateScrollDistance > 0.0f && pageSizeWithSpacing$foundation2 < fCalculateScrollDistance) {
            pageSizeWithSpacing$foundation2 += pagerState.getPageSizeWithSpacing$foundation();
        }
        while (fCalculateScrollDistance < 0.0f && pageSizeWithSpacing$foundation2 > fCalculateScrollDistance) {
            pageSizeWithSpacing$foundation2 -= pagerState.getPageSizeWithSpacing$foundation();
        }
        return pageSizeWithSpacing$foundation2;
    }
}
