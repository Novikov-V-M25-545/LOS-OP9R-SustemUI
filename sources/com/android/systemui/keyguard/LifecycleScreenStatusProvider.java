package com.android.systemui.keyguard;

import android.os.Trace;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0;
import com.android.systemui.unfold.updates.screen.ScreenStatusProvider;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LifecycleScreenStatusProvider implements ScreenStatusProvider, ScreenLifecycle.Observer {
    public List listeners;

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void addCallback(Object obj) {
        ((CopyOnWriteArrayList) this.listeners).add((DeviceFoldStateProvider.ScreenStatusListener) obj);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "LifecycleScreenStatusProvider#onScreenTurnedOn");
        }
        try {
            for (DeviceFoldStateProvider.ScreenStatusListener screenStatusListener : this.listeners) {
                DeviceFoldStateProvider deviceFoldStateProvider = screenStatusListener.this$0;
                DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 = new DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(0);
                deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0.f$0 = deviceFoldStateProvider;
                VarHandle.storeStoreFence();
                screenStatusListener.executeInProgressThread(deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0);
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "LifecycleScreenStatusProvider#onScreenTurningOff");
        }
        try {
            for (DeviceFoldStateProvider.ScreenStatusListener screenStatusListener : this.listeners) {
                DeviceFoldStateProvider deviceFoldStateProvider = screenStatusListener.this$0;
                DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 = new DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(1);
                deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0.f$0 = deviceFoldStateProvider;
                VarHandle.storeStoreFence();
                screenStatusListener.executeInProgressThread(deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0);
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "LifecycleScreenStatusProvider#onScreenTurningOn");
        }
        try {
            for (DeviceFoldStateProvider.ScreenStatusListener screenStatusListener : this.listeners) {
                DeviceFoldStateProvider deviceFoldStateProvider = screenStatusListener.this$0;
                DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 = new DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(2);
                deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0.f$0 = deviceFoldStateProvider;
                VarHandle.storeStoreFence();
                screenStatusListener.executeInProgressThread(deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0);
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
