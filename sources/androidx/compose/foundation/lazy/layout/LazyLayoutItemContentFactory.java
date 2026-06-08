package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemContentFactory {
    public LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda0 itemProvider;
    public MutableScatterMap lambdasCache;
    public SaveableStateHolder saveableStateHolder;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CachedItemContent {
        public ComposableLambda _content;
        public Object contentType;
        public int index;
        public Object key;
        public /* synthetic */ LazyLayoutItemContentFactory this$0;
    }

    public final Function2 getContent(int i, Object obj, Object obj2) {
        MutableScatterMap mutableScatterMap = this.lambdasCache;
        CachedItemContent cachedItemContent = (CachedItemContent) mutableScatterMap.get(obj);
        if (cachedItemContent != null && cachedItemContent.index == i && Intrinsics.areEqual(cachedItemContent.contentType, obj2)) {
            ComposableLambda composableLambda = cachedItemContent._content;
            if (composableLambda != null) {
                return composableLambda;
            }
            LazyLayoutItemContentFactory lazyLayoutItemContentFactory = cachedItemContent.this$0;
            LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1 lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1 = new LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1();
            lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.this$0 = lazyLayoutItemContentFactory;
            lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.this$1 = cachedItemContent;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(818252804, true, lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1);
            cachedItemContent._content = composableLambdaComposableLambdaInstance;
            return composableLambdaComposableLambdaInstance;
        }
        CachedItemContent cachedItemContent2 = new CachedItemContent();
        cachedItemContent2.this$0 = this;
        cachedItemContent2.key = obj;
        cachedItemContent2.contentType = obj2;
        cachedItemContent2.index = i;
        VarHandle.storeStoreFence();
        mutableScatterMap.set(obj, cachedItemContent2);
        ComposableLambda composableLambda2 = cachedItemContent2._content;
        if (composableLambda2 != null) {
            return composableLambda2;
        }
        LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1 lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$12 = new LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1();
        lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$12.this$0 = this;
        lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$12.this$1 = cachedItemContent2;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaComposableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(818252804, true, lazyLayoutItemContentFactory$CachedItemContent$createContentLambda$12);
        cachedItemContent2._content = composableLambdaComposableLambdaInstance2;
        return composableLambdaComposableLambdaInstance2;
    }

    public final Object getContentType(Object obj) {
        if (obj == null) {
            return null;
        }
        CachedItemContent cachedItemContent = (CachedItemContent) this.lambdasCache.get(obj);
        if (cachedItemContent != null) {
            return cachedItemContent.contentType;
        }
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) this.itemProvider.invoke();
        int index = lazyLayoutItemProvider.getIndex(obj);
        if (index != -1) {
            return lazyLayoutItemProvider.getContentType(index);
        }
        return null;
    }
}
