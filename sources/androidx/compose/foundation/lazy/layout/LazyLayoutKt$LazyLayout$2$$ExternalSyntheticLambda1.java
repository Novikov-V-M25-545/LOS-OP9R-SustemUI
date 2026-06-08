package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LazyLayoutPrefetchState f$0;
    public /* synthetic */ LazyLayoutItemContentFactory f$1;
    public /* synthetic */ SubcomposeLayoutState f$2;
    public /* synthetic */ PrefetchScheduler f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyLayoutPrefetchState lazyLayoutPrefetchState = this.f$0;
        LazyLayoutItemContentFactory lazyLayoutItemContentFactory = this.f$1;
        SubcomposeLayoutState subcomposeLayoutState = this.f$2;
        PrefetchScheduler prefetchScheduler = this.f$3;
        PrefetchHandleProvider prefetchHandleProvider = new PrefetchHandleProvider();
        prefetchHandleProvider.itemContentFactory = lazyLayoutItemContentFactory;
        prefetchHandleProvider.subcomposeLayoutState = subcomposeLayoutState;
        prefetchHandleProvider.executor = prefetchScheduler;
        prefetchHandleProvider.isStateActive = true;
        VarHandle.storeStoreFence();
        lazyLayoutPrefetchState.prefetchHandleProvider = prefetchHandleProvider;
        LazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1 lazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1 = new LazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1();
        lazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1.$prefetchState$inlined = lazyLayoutPrefetchState;
        VarHandle.storeStoreFence();
        return lazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1;
    }
}
