package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.DerivedSnapshotState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyListItemProviderKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DerivedSnapshotState f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ LazyItemScopeImpl f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DerivedSnapshotState derivedSnapshotState = this.f$0;
        LazyListState lazyListState = this.f$1;
        LazyItemScopeImpl lazyItemScopeImpl = this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) derivedSnapshotState.getValue();
        NearestRangeKeyIndexMap nearestRangeKeyIndexMap = new NearestRangeKeyIndexMap((IntRange) lazyListState.scrollPosition.nearestRangeState.getValue(), lazyListIntervalContent);
        LazyListItemProviderImpl lazyListItemProviderImpl = new LazyListItemProviderImpl();
        lazyListItemProviderImpl.state = lazyListState;
        lazyListItemProviderImpl.intervalContent = lazyListIntervalContent;
        lazyListItemProviderImpl.itemScope = lazyItemScopeImpl;
        lazyListItemProviderImpl.keyIndexMap = nearestRangeKeyIndexMap;
        VarHandle.storeStoreFence();
        return lazyListItemProviderImpl;
    }
}
