package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridItemProviderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = (Function1) this.f$0.getValue();
        LazyGridIntervalContent lazyGridIntervalContent = new LazyGridIntervalContent();
        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider = new LazyGridSpanLayoutProvider();
        lazyGridSpanLayoutProvider.gridContent = lazyGridIntervalContent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LazyGridSpanLayoutProvider.Bucket(0, 0));
        lazyGridSpanLayoutProvider.buckets = arrayList;
        lazyGridSpanLayoutProvider.cachedBucketIndex = -1;
        lazyGridSpanLayoutProvider.cachedBucket = new ArrayList();
        lazyGridSpanLayoutProvider.previousDefaultSpans = EmptyList.INSTANCE;
        VarHandle.storeStoreFence();
        lazyGridIntervalContent.spanLayoutProvider = lazyGridSpanLayoutProvider;
        lazyGridIntervalContent.intervals = new MutableIntervalList();
        function1.invoke(lazyGridIntervalContent);
        VarHandle.storeStoreFence();
        return lazyGridIntervalContent;
    }
}
