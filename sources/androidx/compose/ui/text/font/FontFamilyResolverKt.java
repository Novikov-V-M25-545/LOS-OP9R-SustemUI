package androidx.compose.ui.text.font;

import androidx.collection.LruCache;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.ui.text.platform.SynchronizedObject;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FontFamilyResolverKt {
    public static final AsyncTypefaceCache GlobalAsyncTypefaceCache;
    public static final TypefaceRequestCache GlobalTypefaceRequestCache;

    static {
        TypefaceRequestCache typefaceRequestCache = new TypefaceRequestCache();
        typefaceRequestCache.lock = new SynchronizedObject();
        typefaceRequestCache.resultCache = new LruCache(16);
        VarHandle.storeStoreFence();
        GlobalTypefaceRequestCache = typefaceRequestCache;
        AsyncTypefaceCache asyncTypefaceCache = new AsyncTypefaceCache();
        asyncTypefaceCache.resultCache = new LruCache(16);
        long[] jArr = ScatterMapKt.EmptyGroup;
        asyncTypefaceCache.permanentCache = new MutableScatterMap();
        asyncTypefaceCache.cacheLock = new SynchronizedObject();
        VarHandle.storeStoreFence();
        GlobalAsyncTypefaceCache = asyncTypefaceCache;
    }
}
