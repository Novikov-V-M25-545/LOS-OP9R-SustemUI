package com.android.systemui.touchpad.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchpadRepositoryImpl {
    public final InputManager inputManager;
    public final Flow isAnyTouchpadConnected;

    public TouchpadRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputManager inputManager, InputDeviceRepository inputDeviceRepository) {
        this.inputManager = inputManager;
        ReadonlySharedFlow readonlySharedFlow = inputDeviceRepository.deviceChange;
        TouchpadRepositoryImpl$special$$inlined$map$1 touchpadRepositoryImpl$special$$inlined$map$1 = new TouchpadRepositoryImpl$special$$inlined$map$1();
        touchpadRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        touchpadRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAnyTouchpadConnected = FlowKt.flowOn(FlowKt.distinctUntilChanged(touchpadRepositoryImpl$special$$inlined$map$1), coroutineDispatcher);
    }
}
