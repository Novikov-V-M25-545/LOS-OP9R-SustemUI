package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifCollectionCache$dump$1$1 implements Function {
    public static final NotifCollectionCache$dump$1$1 INSTANCE = new NotifCollectionCache$dump$1$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((NotifCollectionCache.CacheEntry) obj).toString();
    }
}
