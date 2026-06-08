package com.android.systemui.inputdevice.data.repository;

import android.hardware.input.InputManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerDeviceRepositoryImpl {
    public final InputManager inputManager;
    public final Flow isAnyPointerDeviceConnected;

    public PointerDeviceRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputManager inputManager, InputDeviceRepository inputDeviceRepository) {
        this.inputManager = inputManager;
        ReadonlySharedFlow readonlySharedFlow = inputDeviceRepository.deviceChange;
        PointerDeviceRepositoryImpl$special$$inlined$map$1 pointerDeviceRepositoryImpl$special$$inlined$map$1 = new PointerDeviceRepositoryImpl$special$$inlined$map$1();
        pointerDeviceRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        pointerDeviceRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAnyPointerDeviceConnected = FlowKt.flowOn(FlowKt.distinctUntilChanged(pointerDeviceRepositoryImpl$special$$inlined$map$1), coroutineDispatcher);
    }
}
