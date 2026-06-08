package com.android.systemui.settings;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MultiUserUtilsModule_ProvideDisplayTrackerFactory implements Provider {
    public static DisplayTrackerImpl provideDisplayTracker(DisplayManager displayManager, Handler handler) {
        DisplayTrackerImpl displayTrackerImpl = new DisplayTrackerImpl();
        displayTrackerImpl.displayManager = displayManager;
        displayTrackerImpl.backgroundHandler = handler;
        displayTrackerImpl.displayCallbacks = new ArrayList();
        displayTrackerImpl.brightnessCallbacks = new ArrayList();
        DisplayTrackerImpl$displayChangedListener$1 displayTrackerImpl$displayChangedListener$1 = new DisplayTrackerImpl$displayChangedListener$1(0);
        displayTrackerImpl$displayChangedListener$1.this$0 = displayTrackerImpl;
        VarHandle.storeStoreFence();
        displayTrackerImpl.displayChangedListener = displayTrackerImpl$displayChangedListener$1;
        DisplayTrackerImpl$displayChangedListener$1 displayTrackerImpl$displayChangedListener$12 = new DisplayTrackerImpl$displayChangedListener$1(1);
        displayTrackerImpl$displayChangedListener$12.this$0 = displayTrackerImpl;
        VarHandle.storeStoreFence();
        displayTrackerImpl.displayBrightnessChangedListener = displayTrackerImpl$displayChangedListener$12;
        VarHandle.storeStoreFence();
        return displayTrackerImpl;
    }
}
