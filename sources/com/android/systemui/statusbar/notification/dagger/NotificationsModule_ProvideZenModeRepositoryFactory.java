package com.android.systemui.statusbar.notification.dagger;

import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl;
import com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl$$ExternalSyntheticLambda0;
import com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl$special$$inlined$map$1;
import com.android.settingslib.notification.modes.ZenModesBackend;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsModule_ProvideZenModeRepositoryFactory implements Provider {
    public static ZenModeRepositoryImpl provideZenModeRepository(Context context, NotificationManager notificationManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Handler handler) {
        if (ZenModesBackend.sInstance == null) {
            Context applicationContext = context.getApplicationContext();
            ZenModesBackend zenModesBackend = new ZenModesBackend();
            zenModesBackend.mContext = applicationContext;
            zenModesBackend.mNotificationManager = (NotificationManager) applicationContext.getSystemService(NotificationManager.class);
            VarHandle.storeStoreFence();
            ZenModesBackend.sInstance = zenModesBackend;
        }
        ZenModesBackend zenModesBackend2 = ZenModesBackend.sInstance;
        ContentResolver contentResolver = context.getContentResolver();
        ZenModeRepositoryImpl zenModeRepositoryImpl = new ZenModeRepositoryImpl();
        zenModeRepositoryImpl.context = context;
        zenModeRepositoryImpl.notificationManager = notificationManager;
        zenModeRepositoryImpl.backend = zenModesBackend2;
        zenModeRepositoryImpl.contentResolver = contentResolver;
        zenModeRepositoryImpl.applicationScope = coroutineScope;
        zenModeRepositoryImpl.backgroundCoroutineContext = coroutineContext;
        zenModeRepositoryImpl.backgroundHandler = handler;
        int i = 0;
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda0 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(i);
        zenModeRepositoryImpl$$ExternalSyntheticLambda0.f$0 = zenModeRepositoryImpl;
        VarHandle.storeStoreFence();
        zenModeRepositoryImpl.notificationBroadcasts$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda0);
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda02 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(2);
        zenModeRepositoryImpl$$ExternalSyntheticLambda02.f$0 = zenModeRepositoryImpl;
        VarHandle.storeStoreFence();
        zenModeRepositoryImpl.consolidatedNotificationPolicy$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda02);
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda03 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(3);
        zenModeRepositoryImpl$$ExternalSyntheticLambda03.f$0 = zenModeRepositoryImpl;
        VarHandle.storeStoreFence();
        zenModeRepositoryImpl.globalZenMode$delegate = LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda03);
        ZenModeRepositoryImpl$$ExternalSyntheticLambda0 zenModeRepositoryImpl$$ExternalSyntheticLambda04 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda0(1);
        zenModeRepositoryImpl$$ExternalSyntheticLambda04.f$0 = zenModeRepositoryImpl;
        VarHandle.storeStoreFence();
        Flow flow = (Flow) LazyKt__LazyJVMKt.lazy(zenModeRepositoryImpl$$ExternalSyntheticLambda04).getValue();
        ZenModeRepositoryImpl$special$$inlined$map$1 zenModeRepositoryImpl$special$$inlined$map$1 = new ZenModeRepositoryImpl$special$$inlined$map$1(i);
        zenModeRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        zenModeRepositoryImpl$special$$inlined$map$1.this$0 = zenModeRepositoryImpl;
        VarHandle.storeStoreFence();
        zenModeRepositoryImpl.modes = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(zenModeRepositoryImpl$special$$inlined$map$1), coroutineContext), coroutineScope, SharingStarted.Companion.Eagerly, zenModesBackend2.getModes());
        VarHandle.storeStoreFence();
        return zenModeRepositoryImpl;
    }
}
