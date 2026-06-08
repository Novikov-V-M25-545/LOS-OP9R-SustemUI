package com.android.systemui.inputdevice.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputDeviceRepository$deviceChange$1$listener$1 implements InputManager.InputDeviceListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $connectedDevices;
    public /* synthetic */ InputDeviceRepository this$0;

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        Ref$ObjectRef ref$ObjectRef = this.$connectedDevices;
        ref$ObjectRef.element = SetsKt.plus((Set) ref$ObjectRef.element, Integer.valueOf(i));
        InputDeviceRepository inputDeviceRepository = this.this$0;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object obj = this.$connectedDevices.element;
        InputDeviceRepository.DeviceAdded deviceAdded = new InputDeviceRepository.DeviceAdded();
        deviceAdded.deviceId = i;
        VarHandle.storeStoreFence();
        InputDeviceRepository.access$sendWithLogging(inputDeviceRepository, producerScope, new Pair(obj, deviceAdded));
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        Ref$ObjectRef ref$ObjectRef = this.$connectedDevices;
        ref$ObjectRef.element = SetsKt.minus((Set) ref$ObjectRef.element, Integer.valueOf(i));
        InputDeviceRepository inputDeviceRepository = this.this$0;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object obj = this.$connectedDevices.element;
        InputDeviceRepository.DeviceRemoved deviceRemoved = new InputDeviceRepository.DeviceRemoved();
        deviceRemoved.deviceId = i;
        VarHandle.storeStoreFence();
        InputDeviceRepository.access$sendWithLogging(inputDeviceRepository, producerScope, new Pair(obj, deviceRemoved));
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
    }
}
