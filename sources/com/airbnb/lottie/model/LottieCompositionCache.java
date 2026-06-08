package com.airbnb.lottie.model;

import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieCompositionCache {
    public static final LottieCompositionCache INSTANCE;
    public LruCache cache;

    static {
        LottieCompositionCache lottieCompositionCache = new LottieCompositionCache();
        lottieCompositionCache.cache = new LruCache(20);
        VarHandle.storeStoreFence();
        INSTANCE = lottieCompositionCache;
    }

    public final LottieComposition get(String str) {
        if (str == null) {
            return null;
        }
        return (LottieComposition) this.cache.get(str);
    }
}
