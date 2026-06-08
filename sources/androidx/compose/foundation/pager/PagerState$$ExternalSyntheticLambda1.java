package androidx.compose.foundation.pager;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerState$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultPagerState f$0;

    public /* synthetic */ PagerState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DefaultPagerState defaultPagerState = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(defaultPagerState.scrollableState.isScrollInProgress() ? defaultPagerState.settledPageState$delegate.getIntValue() : defaultPagerState.getCurrentPage());
            default:
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = defaultPagerState.programmaticScrollTargetPage$delegate;
                return Integer.valueOf(defaultPagerState.coerceInPageRange(!defaultPagerState.scrollableState.isScrollInProgress() ? defaultPagerState.getCurrentPage() : parcelableSnapshotMutableIntState.getIntValue() != -1 ? parcelableSnapshotMutableIntState.getIntValue() : Math.abs(defaultPagerState.getCurrentPageOffsetFraction()) >= Math.abs(Math.min(defaultPagerState.density.mo58toPx0680j_4(PagerStateKt.DefaultPositionThreshold), ((float) defaultPagerState.getPageSize$foundation()) / 2.0f) / ((float) defaultPagerState.getPageSize$foundation())) ? ((Boolean) defaultPagerState.isLastScrollForwardState.getValue()).booleanValue() ? defaultPagerState.firstVisiblePage + 1 : defaultPagerState.firstVisiblePage : defaultPagerState.getCurrentPage()));
        }
    }
}
