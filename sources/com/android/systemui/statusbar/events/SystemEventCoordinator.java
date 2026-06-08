package com.android.systemui.statusbar.events;

import android.content.Context;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$map$2;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventCoordinator {
    public final CoroutineScope appScope;
    public final AvControlsChipInteractor avControlsChipInteractor;
    public final BatteryController batteryController;
    public final BatteryInteractor batteryInteractor;
    public final SystemEventCoordinator$batteryStateListener$1 batteryStateListener;
    public Job connectedDisplayCollectionJob;
    public final Context context;
    public final String defaultCameraPackageName;
    public final LogBuffer logBuffer;
    public final ConnectedDisplayInteractorImpl$special$$inlined$map$2 onDisplayConnectedFlow;
    public final PrivacyItemController privacyController;
    public final SystemEventCoordinator$privacyStateListener$1 privacyStateListener;
    public SystemStatusAnimationSchedulerImpl scheduler;
    public final SystemClock systemClock;

    public SystemEventCoordinator(SystemClock systemClock, BatteryController batteryController, BatteryInteractor batteryInteractor, PrivacyItemController privacyItemController, AvControlsChipInteractor avControlsChipInteractor, Context context, CoroutineScope coroutineScope, ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl, LogBuffer logBuffer) {
        this.systemClock = systemClock;
        this.batteryController = batteryController;
        this.batteryInteractor = batteryInteractor;
        this.privacyController = privacyItemController;
        this.avControlsChipInteractor = avControlsChipInteractor;
        this.context = context;
        this.appScope = coroutineScope;
        this.logBuffer = logBuffer;
        this.onDisplayConnectedFlow = connectedDisplayInteractorImpl.connectedDisplayAddition;
        this.defaultCameraPackageName = context.getResources().getString(R.string.config_cameraGesturePackage);
        SystemEventCoordinator$batteryStateListener$1 systemEventCoordinator$batteryStateListener$1 = new SystemEventCoordinator$batteryStateListener$1();
        systemEventCoordinator$batteryStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.batteryStateListener = systemEventCoordinator$batteryStateListener$1;
        SystemEventCoordinator$privacyStateListener$1 systemEventCoordinator$privacyStateListener$1 = new SystemEventCoordinator$privacyStateListener$1();
        systemEventCoordinator$privacyStateListener$1.this$0 = this;
        EmptyList emptyList = EmptyList.INSTANCE;
        systemEventCoordinator$privacyStateListener$1.currentPrivacyItems = emptyList;
        systemEventCoordinator$privacyStateListener$1.previousPrivacyItems = emptyList;
        ((SystemClockImpl) systemClock).getClass();
        systemEventCoordinator$privacyStateListener$1.timeLastEmpty = android.os.SystemClock.elapsedRealtime();
        new LinkedHashMap();
        VarHandle.storeStoreFence();
        this.privacyStateListener = systemEventCoordinator$privacyStateListener$1;
    }

    public final PrivacyItemController.Callback getPrivacyStateListener() {
        return this.privacyStateListener;
    }
}
