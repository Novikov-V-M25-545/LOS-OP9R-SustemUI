package com.android.systemui.statusbar.gesture;

import android.os.Looper;
import android.view.Choreographer;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GenericGestureDetector {
    public final Map callbacks = new LinkedHashMap();
    public InputMonitorCompat inputMonitor;
    public InputChannelCompat$InputEventReceiver inputReceiver;
    public final String tag;

    public GenericGestureDetector(String str) {
        this.tag = str;
    }

    public final void addOnGestureDetectedCallback(String str, Function1 function1) {
        synchronized (this.callbacks) {
            boolean zIsEmpty = this.callbacks.isEmpty();
            this.callbacks.put(str, function1);
            if (zIsEmpty) {
                startGestureListening$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
            }
        }
    }

    public final void onGestureDetected$frameworks__base__packages__SystemUI__android_common__SystemUI_core(MotionEvent motionEvent) {
        ArrayList arrayList;
        synchronized (this.callbacks) {
            arrayList = new ArrayList(this.callbacks.values());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Function1) obj).invoke(motionEvent);
        }
    }

    public abstract void onInputEvent(InputEvent inputEvent);

    public final void removeOnGestureDetectedCallback(String str) {
        synchronized (this.callbacks) {
            this.callbacks.remove(str);
            if (this.callbacks.isEmpty()) {
                stopGestureListening$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
            }
        }
    }

    public void startGestureListening$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        stopGestureListening$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
        InputMonitorCompat inputMonitorCompat = new InputMonitorCompat(this.tag, 0);
        Looper mainLooper = Looper.getMainLooper();
        Choreographer choreographer = Choreographer.getInstance();
        GenericGestureDetector$startGestureListening$1$1 genericGestureDetector$startGestureListening$1$1 = new GenericGestureDetector$startGestureListening$1$1();
        genericGestureDetector$startGestureListening$1$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        this.inputReceiver = inputMonitorCompat.getInputReceiver(mainLooper, choreographer, genericGestureDetector$startGestureListening$1$1);
        this.inputMonitor = inputMonitorCompat;
    }

    public void stopGestureListening$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        InputMonitorCompat inputMonitorCompat = this.inputMonitor;
        if (inputMonitorCompat != null) {
            this.inputMonitor = null;
            inputMonitorCompat.dispose();
        }
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = this.inputReceiver;
        if (inputChannelCompat$InputEventReceiver != null) {
            this.inputReceiver = null;
            inputChannelCompat$InputEventReceiver.dispose();
        }
    }
}
