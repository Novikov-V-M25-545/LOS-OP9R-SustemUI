package com.android.systemui.statusbar;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Lazy f$2;
    public /* synthetic */ Lazy f$3;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Lazy lazy = this.f$2;
        Lazy lazy2 = this.f$3;
        StateFlowImpl stateFlowImpl = ((KeyguardInteractor) lazy.get()).isKeyguardDismissible;
        NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2();
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2.f$0 = notificationLockscreenUserManagerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, coroutineScope.getCoroutineContext(), stateFlowImpl, notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2);
        StateFlow wifiNetwork = ((WifiRepository) lazy2.get()).getWifiNetwork();
        NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3();
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3.f$0 = notificationLockscreenUserManagerImpl;
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3.f$1 = lazy2;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, coroutineScope.getCoroutineContext(), wifiNetwork, notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3);
    }
}
