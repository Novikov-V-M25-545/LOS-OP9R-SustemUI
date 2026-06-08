package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.row.NotifRemoteViewCacheImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotifRemoteViewCacheImpl_Factory implements Provider {
    public static NotifRemoteViewCacheImpl newInstance(CommonNotifCollection commonNotifCollection) {
        NotifRemoteViewCacheImpl notifRemoteViewCacheImpl = new NotifRemoteViewCacheImpl();
        notifRemoteViewCacheImpl.mNotifCachedContentViews = new ArrayMap();
        NotifRemoteViewCacheImpl.AnonymousClass1 anonymousClass1 = new NotifRemoteViewCacheImpl.AnonymousClass1();
        anonymousClass1.this$0 = notifRemoteViewCacheImpl;
        VarHandle.storeStoreFence();
        notifRemoteViewCacheImpl.mCollectionListener = anonymousClass1;
        ((NotifPipeline) commonNotifCollection).addCollectionListener(anonymousClass1);
        VarHandle.storeStoreFence();
        return notifRemoteViewCacheImpl;
    }
}
