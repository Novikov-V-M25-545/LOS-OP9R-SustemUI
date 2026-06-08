package com.android.systemui.dreams.homecontrols.system;

import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.LifecycleService;
import com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsRemoteService extends LifecycleService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Lazy binder$delegate;

    public HomeControlsRemoteService(HomeControlsRemoteServiceBinder.Factory factory) {
        HomeControlsRemoteService$$ExternalSyntheticLambda0 homeControlsRemoteService$$ExternalSyntheticLambda0 = new HomeControlsRemoteService$$ExternalSyntheticLambda0();
        homeControlsRemoteService$$ExternalSyntheticLambda0.f$0 = factory;
        homeControlsRemoteService$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.binder$delegate = LazyKt__LazyJVMKt.lazy(homeControlsRemoteService$$ExternalSyntheticLambda0);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final IBinder onBind(Intent intent) {
        super.onBind(intent);
        return (HomeControlsRemoteServiceBinder) this.binder$delegate.getValue();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        HomeControlsRemoteServiceBinder homeControlsRemoteServiceBinder = (HomeControlsRemoteServiceBinder) this.binder$delegate.getValue();
        Logger.d$default(homeControlsRemoteServiceBinder.logger, "Service destroyed", null, 2, null);
        homeControlsRemoteServiceBinder.callbacks.kill();
        homeControlsRemoteServiceBinder.callbackCount.set(0);
        StandaloneCoroutine standaloneCoroutine = homeControlsRemoteServiceBinder.collectionJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        homeControlsRemoteServiceBinder.collectionJob = null;
    }
}
