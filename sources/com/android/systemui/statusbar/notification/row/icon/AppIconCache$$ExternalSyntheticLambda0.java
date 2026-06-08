package com.android.systemui.statusbar.notification.row.icon;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BitmapInfo;
import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppIconCache$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AppIconCache f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        AppIconCache appIconCache = this.f$0;
        String str = this.f$1;
        UserHandle userHandle = this.f$2;
        Function1 function1 = this.f$3;
        Function0 function0 = this.f$4;
        appIconCache.getClass();
        String strCreateKey = AppIconCache.createKey(userHandle, str, "SHARED");
        NotifCollectionCache notifCollectionCache = appIconCache.bitmapInfoCache;
        NotifCollectionCache.CacheEntry cacheEntry = (NotifCollectionCache.CacheEntry) notifCollectionCache.cache.get(strCreateKey);
        if (cacheEntry != null) {
            notifCollectionCache.hits.incrementAndGet();
            cacheEntry.resetLives();
            obj2 = cacheEntry.value;
        } else {
            notifCollectionCache.misses.incrementAndGet();
            obj2 = (BitmapInfo) function0.invoke();
            ConcurrentHashMap concurrentHashMap = notifCollectionCache.cache;
            NotifCollectionCache.CacheEntry cacheEntry2 = new NotifCollectionCache.CacheEntry();
            cacheEntry2.this$0 = notifCollectionCache;
            cacheEntry2.key = strCreateKey;
            cacheEntry2.value = obj2;
            cacheEntry2.lives = 2;
            cacheEntry2.lastValidPurge = -1000L;
            VarHandle.storeStoreFence();
            concurrentHashMap.put(strCreateKey, cacheEntry2);
        }
        return (Drawable) function1.invoke((BitmapInfo) obj2);
    }
}
