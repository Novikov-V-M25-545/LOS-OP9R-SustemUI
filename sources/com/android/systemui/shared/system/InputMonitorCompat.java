package com.android.systemui.shared.system;

import android.hardware.input.InputManagerGlobal;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputMonitor;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InputMonitorCompat {
    public final InputMonitor mInputMonitor;
    public final String mName;

    public InputMonitorCompat(String str, int i) {
        String str2 = str + "-disp" + i;
        this.mName = str2;
        this.mInputMonitor = InputManagerGlobal.getInstance().monitorGestureInput(str, i);
        Trace.instant(4L, "InputMonitorCompat-" + str2 + " created");
        BluetoothUtils$$ExternalSyntheticOutline0.m("Input monitor (", str2, ") created", "InputMonitorCompat");
    }

    public final void dispose() {
        this.mInputMonitor.dispose();
        StringBuilder sb = new StringBuilder("InputMonitorCompat-");
        String str = this.mName;
        sb.append(str);
        sb.append(" disposed");
        Trace.instant(4L, sb.toString());
        Log.d("InputMonitorCompat", "Input monitor (" + str + ") disposed");
    }

    public final InputChannelCompat$InputEventReceiver getInputReceiver(Looper looper, Choreographer choreographer, InputChannelCompat$InputEventListener inputChannelCompat$InputEventListener) {
        StringBuilder sb = new StringBuilder("InputMonitorCompat-");
        String str = this.mName;
        sb.append(str);
        sb.append(" receiver created");
        Trace.instant(4L, sb.toString());
        Log.d("InputMonitorCompat", "Input event receiver for monitor (" + str + ") created");
        InputChannel inputChannel = this.mInputMonitor.getInputChannel();
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = new InputChannelCompat$InputEventReceiver();
        inputChannelCompat$InputEventReceiver.mName = str;
        inputChannelCompat$InputEventReceiver.mReceiver = new BatchedInputEventReceiver(inputChannel, looper, choreographer) { // from class: com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver.1
            public final /* synthetic */ InputChannelCompat$InputEventListener val$listener;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InputChannel inputChannel2, Looper looper2, Choreographer choreographer2, InputChannelCompat$InputEventListener inputChannelCompat$InputEventListener2) {
                super(inputChannel2, looper2, choreographer2);
                inputChannelCompat$InputEventListener = inputChannelCompat$InputEventListener2;
            }

            public final void onInputEvent(InputEvent inputEvent) {
                inputChannelCompat$InputEventListener.onInputEvent(inputEvent);
                finishInputEvent(inputEvent, true);
            }
        };
        VarHandle.storeStoreFence();
        return inputChannelCompat$InputEventReceiver;
    }
}
