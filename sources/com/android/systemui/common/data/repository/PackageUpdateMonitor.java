package com.android.systemui.common.data.repository;

import android.content.Context;
import android.os.Handler;
import android.os.UserHandle;
import com.android.internal.content.PackageMonitor;
import com.android.systemui.common.shared.model.PackageChangeModel;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PackageUpdateMonitor extends PackageMonitor {
    public final SharedFlowImpl _packageChanged;
    public final Handler bgHandler;
    public final Context context;
    public boolean isActive;
    public final PackageUpdateLogger logger;
    public final SystemClock systemClock;
    public final UserHandle user;

    public PackageUpdateMonitor(UserHandle userHandle, CoroutineDispatcher coroutineDispatcher, Handler handler, Context context, CoroutineScope coroutineScope, PackageUpdateLogger packageUpdateLogger, SystemClock systemClock) {
        this.user = userHandle;
        this.bgHandler = handler;
        this.context = context;
        this.logger = packageUpdateLogger;
        this.systemClock = systemClock;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 100, null, 4);
        StateFlow subscriptionCount = sharedFlowImplMutableSharedFlow$default.getSubscriptionCount();
        PackageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1 packageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1 = new PackageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1();
        packageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(packageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1), new PackageUpdateMonitor$_packageChanged$1$2(this, null)), coroutineDispatcher), coroutineScope);
        this._packageChanged = sharedFlowImplMutableSharedFlow$default;
    }

    public final void onPackageAdded(String str, int i) {
        super.onPackageAdded(str, i);
        SharedFlowImpl sharedFlowImpl = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageChangeModel.Installed installed = new PackageChangeModel.Installed();
        installed.packageName = str;
        installed.packageUid = i;
        installed.timeMillis = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(installed);
    }

    public final boolean onPackageChanged(String str, int i, String[] strArr) {
        super.onPackageChanged(str, i, strArr);
        SharedFlowImpl sharedFlowImpl = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageChangeModel.Changed changed = new PackageChangeModel.Changed();
        changed.packageName = str;
        changed.packageUid = i;
        changed.timeMillis = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(changed);
        return false;
    }

    public final void onPackageRemoved(String str, int i) {
        super.onPackageRemoved(str, i);
        SharedFlowImpl sharedFlowImpl = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageChangeModel.Uninstalled uninstalled = new PackageChangeModel.Uninstalled();
        uninstalled.packageName = str;
        uninstalled.packageUid = i;
        uninstalled.timeMillis = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(uninstalled);
    }

    public final void onPackageUpdateFinished(String str, int i) {
        super.onPackageUpdateFinished(str, i);
        SharedFlowImpl sharedFlowImpl = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageChangeModel.UpdateFinished updateFinished = new PackageChangeModel.UpdateFinished();
        updateFinished.packageName = str;
        updateFinished.packageUid = i;
        updateFinished.timeMillis = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(updateFinished);
    }

    public final void onPackageUpdateStarted(String str, int i) {
        super.onPackageUpdateStarted(str, i);
        SharedFlowImpl sharedFlowImpl = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageChangeModel.UpdateStarted updateStarted = new PackageChangeModel.UpdateStarted();
        updateStarted.packageName = str;
        updateStarted.packageUid = i;
        updateStarted.timeMillis = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(updateStarted);
    }
}
