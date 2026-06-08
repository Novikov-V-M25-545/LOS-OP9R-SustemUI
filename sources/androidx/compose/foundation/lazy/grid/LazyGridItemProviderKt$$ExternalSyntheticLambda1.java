package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.DerivedSnapshotState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridItemProviderKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DerivedSnapshotState f$0;
    public /* synthetic */ LazyGridState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DerivedSnapshotState derivedSnapshotState = this.f$0;
        LazyGridState lazyGridState = this.f$1;
        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) derivedSnapshotState.getValue();
        NearestRangeKeyIndexMap nearestRangeKeyIndexMap = new NearestRangeKeyIndexMap((IntRange) lazyGridState.scrollPosition.nearestRangeState.getValue(), lazyGridIntervalContent);
        LazyGridItemProviderImpl lazyGridItemProviderImpl = new LazyGridItemProviderImpl();
        lazyGridItemProviderImpl.state = lazyGridState;
        lazyGridItemProviderImpl.intervalContent = lazyGridIntervalContent;
        lazyGridItemProviderImpl.keyIndexMap = nearestRangeKeyIndexMap;
        VarHandle.storeStoreFence();
        return lazyGridItemProviderImpl;
    }
}
