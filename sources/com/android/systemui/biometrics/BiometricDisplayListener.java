package com.android.systemui.biometrics;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.DisplayInfo;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricDisplayListener implements DisplayManager.DisplayListener {
    public final DisplayInfo cachedDisplayInfo = new DisplayInfo();
    public final Context context;
    public final DisplayManager displayManager;
    public final Handler handler;
    public final Function0 onChanged;
    public final SensorType sensorType;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class SensorType {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Generic extends SensorType {
            public static final Generic INSTANCE = new Generic();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Generic);
            }

            public final int hashCode() {
                return -12627015;
            }

            public final String toString() {
                return "Generic";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class UnderDisplayFingerprint extends SensorType {
            public static final UnderDisplayFingerprint INSTANCE = new UnderDisplayFingerprint();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof UnderDisplayFingerprint);
            }

            public final int hashCode() {
                return -949352036;
            }

            public final String toString() {
                return "UnderDisplayFingerprint";
            }
        }
    }

    public BiometricDisplayListener(Context context, DisplayManager displayManager, Handler handler, SensorType sensorType, Function0 function0) {
        this.context = context;
        this.displayManager = displayManager;
        this.handler = handler;
        this.sensorType = sensorType;
        this.onChanged = function0;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        String str;
        if (Trace.isTagEnabled(4096L)) {
            str = "BiometricDisplayListener(" + this.sensorType + ")#onDisplayChanged";
        } else {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            int i2 = this.cachedDisplayInfo.rotation;
            Display display = this.context.getDisplay();
            if (display != null) {
                display.getDisplayInfo(this.cachedDisplayInfo);
            }
            if (i2 != this.cachedDisplayInfo.rotation) {
                this.onChanged.invoke();
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
