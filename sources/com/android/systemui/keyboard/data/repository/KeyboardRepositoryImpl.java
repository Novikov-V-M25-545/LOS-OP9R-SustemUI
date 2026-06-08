package com.android.systemui.keyboard.data.repository;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardRepositoryImpl {
    public final Flow backlight;
    public final InputManager inputManager;
    public final Flow isAnyKeyboardConnected;

    public KeyboardRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputManager inputManager, InputDeviceRepository inputDeviceRepository) {
        this.inputManager = inputManager;
        FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1FlatMapConcat = FlowKt.flatMapConcat(inputDeviceRepository.deviceChange, new KeyboardRepositoryImpl$newlyConnectedKeyboard$1(this, null));
        KeyboardRepositoryImpl$special$$inlined$map$2 keyboardRepositoryImpl$special$$inlined$map$2 = new KeyboardRepositoryImpl$special$$inlined$map$2(2);
        keyboardRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1FlatMapConcat;
        keyboardRepositoryImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.flowOn(keyboardRepositoryImpl$special$$inlined$map$2, coroutineDispatcher);
        ReadonlySharedFlow readonlySharedFlow = inputDeviceRepository.deviceChange;
        int i = 0;
        KeyboardRepositoryImpl$special$$inlined$map$1 keyboardRepositoryImpl$special$$inlined$map$1 = new KeyboardRepositoryImpl$special$$inlined$map$1(i);
        keyboardRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        VarHandle.storeStoreFence();
        KeyboardRepositoryImpl$special$$inlined$map$2 keyboardRepositoryImpl$special$$inlined$map$22 = new KeyboardRepositoryImpl$special$$inlined$map$2(i);
        keyboardRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = keyboardRepositoryImpl$special$$inlined$map$1;
        keyboardRepositoryImpl$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.distinctUntilChanged(keyboardRepositoryImpl$special$$inlined$map$22);
        int i2 = 1;
        KeyboardRepositoryImpl$special$$inlined$map$2 keyboardRepositoryImpl$special$$inlined$map$23 = new KeyboardRepositoryImpl$special$$inlined$map$2(i2);
        keyboardRepositoryImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = readonlySharedFlow;
        keyboardRepositoryImpl$special$$inlined$map$23.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAnyKeyboardConnected = FlowKt.flowOn(FlowKt.distinctUntilChanged(keyboardRepositoryImpl$special$$inlined$map$23), coroutineDispatcher);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyboardRepositoryImpl$backlightStateListener$1(this, null));
        KeyboardRepositoryImpl$special$$inlined$map$1 keyboardRepositoryImpl$special$$inlined$map$12 = new KeyboardRepositoryImpl$special$$inlined$map$1(i2);
        keyboardRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        VarHandle.storeStoreFence();
        this.backlight = FlowKt.flowOn(keyboardRepositoryImpl$special$$inlined$map$12, coroutineDispatcher);
    }

    public static final boolean access$isPhysicalFullKeyboard(KeyboardRepositoryImpl keyboardRepositoryImpl, int i) {
        InputDevice inputDevice = keyboardRepositoryImpl.inputManager.getInputDevice(i);
        return (inputDevice == null || inputDevice.isVirtual() || !inputDevice.isFullKeyboard()) ? false : true;
    }
}
