package com.android.systemui.plugins.keyguard.ui.clocks;

import android.util.Log;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ClockControllerProtector implements ClockController, PluginWrapper {
    private static final String CLASS = "ClockController";
    private static final String TAG = "ClockControllerProtector";
    private boolean mHasError = false;
    private ClockController mInstance;
    private ProtectedPluginListener mListener;

    private ClockControllerProtector(ClockController clockController, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = clockController;
        this.mListener = protectedPluginListener;
    }

    public static ClockControllerProtector protect(ClockController clockController, ProtectedPluginListener protectedPluginListener) {
        return clockController instanceof ClockControllerProtector ? (ClockControllerProtector) clockController : new ClockControllerProtector(clockController, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void dump(PrintWriter printWriter) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.dump(printWriter);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: dump", e);
            this.mHasError = this.mListener.onFail(CLASS, "dump", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: dump", e2);
            this.mHasError = this.mListener.onFail(CLASS, "dump", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockConfig getConfig() throws Exception {
        try {
            return this.mInstance.getConfig();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getConfig", e);
            this.mHasError = this.mListener.onFail(CLASS, "getConfig", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getConfig", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getConfig", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockEventListeners getEventListeners() throws Exception {
        try {
            return this.mInstance.getEventListeners();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getEventListeners", e);
            this.mHasError = this.mListener.onFail(CLASS, "getEventListeners", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getEventListeners", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getEventListeners", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockEvents getEvents() throws Exception {
        try {
            return ClockEventsProtector.protect(this.mInstance.getEvents(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getEvents", e);
            this.mHasError = this.mListener.onFail(CLASS, "getEvents", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getEvents", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getEvents", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockFaceController getLargeClock() throws Exception {
        try {
            return ClockFaceControllerProtector.protect(this.mInstance.getLargeClock(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getLargeClock", e);
            this.mHasError = this.mListener.onFail(CLASS, "getLargeClock", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getLargeClock", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getLargeClock", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockFaceController getSmallClock() throws Exception {
        try {
            return ClockFaceControllerProtector.protect(this.mInstance.getSmallClock(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getSmallClock", e);
            this.mHasError = this.mListener.onFail(CLASS, "getSmallClock", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getSmallClock", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getSmallClock", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void initialize(boolean z, float f, float f2) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.initialize(z, f, f2);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: initialize", e);
            this.mHasError = this.mListener.onFail(CLASS, "initialize", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: initialize", e2);
            this.mHasError = this.mListener.onFail(CLASS, "initialize", e2);
        }
    }

    public String toString() {
        return String.format("ClockControllerProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    @Override // com.android.systemui.plugins.PluginWrapper
    public ClockController getPlugin() {
        return this.mInstance;
    }
}
