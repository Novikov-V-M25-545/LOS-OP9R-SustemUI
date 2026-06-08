package com.android.systemui.display.domain.interactor;

import android.companion.virtual.VirtualDeviceManager;
import com.android.app.displaylib.DisplayRepository;
import com.android.systemui.display.data.repository.DeviceStateRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayInteractorImpl {
    public final Flow concurrentDisplaysInProgress;
    public final ConnectedDisplayInteractorImpl$special$$inlined$map$2 connectedDisplayAddition;
    public final Flow connectedDisplayState;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 pendingDisplay;
    public final VirtualDeviceManager virtualDeviceManager;

    public ConnectedDisplayInteractorImpl(VirtualDeviceManager virtualDeviceManager, KeyguardRepositoryImpl keyguardRepositoryImpl, DisplayRepositoryImpl displayRepositoryImpl, DeviceStateRepositoryImpl deviceStateRepositoryImpl, CoroutineDispatcher coroutineDispatcher) {
        this.virtualDeviceManager = virtualDeviceManager;
        StateFlow displays = displayRepositoryImpl.displayRepositoryFromLib.getDisplays();
        int i = 0;
        ConnectedDisplayInteractorImpl$special$$inlined$map$1 connectedDisplayInteractorImpl$special$$inlined$map$1 = new ConnectedDisplayInteractorImpl$special$$inlined$map$1(i);
        connectedDisplayInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = displays;
        connectedDisplayInteractorImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectedDisplayState = FlowKt.distinctUntilChanged(FlowKt.flowOn(connectedDisplayInteractorImpl$special$$inlined$map$1, coroutineDispatcher));
        DisplayRepository displayRepository = displayRepositoryImpl.displayRepositoryFromLib;
        Flow displayAdditionEvent = displayRepository.getDisplayAdditionEvent();
        int i2 = 1;
        ConnectedDisplayInteractorImpl$special$$inlined$map$1 connectedDisplayInteractorImpl$special$$inlined$map$12 = new ConnectedDisplayInteractorImpl$special$$inlined$map$1(i2);
        connectedDisplayInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = displayAdditionEvent;
        connectedDisplayInteractorImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(connectedDisplayInteractorImpl$special$$inlined$map$12, coroutineDispatcher);
        ConnectedDisplayInteractorImpl$special$$inlined$map$2 connectedDisplayInteractorImpl$special$$inlined$map$2 = new ConnectedDisplayInteractorImpl$special$$inlined$map$2(i);
        connectedDisplayInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.connectedDisplayAddition = connectedDisplayInteractorImpl$special$$inlined$map$2;
        this.pendingDisplay = FlowKt.flowCombine(displayRepository.getPendingDisplay(), keyguardRepositoryImpl.isKeyguardShowing, new ConnectedDisplayInteractorImpl$pendingDisplay$1(this, null));
        ReadonlyStateFlow readonlyStateFlow = deviceStateRepositoryImpl.state;
        ConnectedDisplayInteractorImpl$special$$inlined$map$2 connectedDisplayInteractorImpl$special$$inlined$map$22 = new ConnectedDisplayInteractorImpl$special$$inlined$map$2(i2);
        connectedDisplayInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.concurrentDisplaysInProgress = FlowKt.flowOn(FlowKt.distinctUntilChanged(connectedDisplayInteractorImpl$special$$inlined$map$22), coroutineDispatcher);
    }
}
