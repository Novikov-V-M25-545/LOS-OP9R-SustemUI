package com.android.systemui.shade;

import android.graphics.Point;
import android.hardware.display.AmbientDisplayConfiguration;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.tuner.TunerService;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PulsingGestureListener extends GestureDetector.SimpleOnGestureListener implements Dumpable {
    public final AmbientDisplayConfiguration ambientDisplayConfiguration;
    public final DockManager dockManager;
    public boolean doubleTapEnabled;
    public boolean doubleTapEnabledNative;
    public final DozeInteractor dozeInteractor;
    public final FalsingManager falsingManager;
    public final PowerInteractor powerInteractor;
    public final ShadeLogger shadeLogger;
    public boolean singleTapEnabled;
    public final StatusBarStateController statusBarStateController;

    public PulsingGestureListener(FalsingManager falsingManager, DockManager dockManager, PowerInteractor powerInteractor, AmbientDisplayConfiguration ambientDisplayConfiguration, StatusBarStateController statusBarStateController, ShadeLogger shadeLogger, DozeInteractor dozeInteractor, UserTracker userTracker, TunerService tunerService, DumpManager dumpManager) {
        this.falsingManager = falsingManager;
        this.dockManager = dockManager;
        this.powerInteractor = powerInteractor;
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.statusBarStateController = statusBarStateController;
        this.shadeLogger = shadeLogger;
        this.dozeInteractor = dozeInteractor;
        PulsingGestureListener$tunable$1 pulsingGestureListener$tunable$1 = new PulsingGestureListener$tunable$1();
        pulsingGestureListener$tunable$1.this$0 = this;
        pulsingGestureListener$tunable$1.$userTracker = userTracker;
        VarHandle.storeStoreFence();
        tunerService.addTunable(pulsingGestureListener$tunable$1, "double_tap_to_wake", "doze_pulse_on_double_tap", "doze_tap_gesture");
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "singleTapEnabled=", this.singleTapEnabled);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "doubleTapEnabled=", this.doubleTapEnabled);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "doubleTapEnabledNative=", this.doubleTapEnabledNative);
        this.dockManager.getClass();
        printWriter.println("isDocked=false");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "isProxCovered=", this.falsingManager.isProximityNear());
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 1 || !this.statusBarStateController.isDozing() || ((!this.doubleTapEnabled && !this.singleTapEnabled && !this.doubleTapEnabledNative) || this.falsingManager.isProximityNear() || this.falsingManager.isFalseDoubleTap())) {
            return false;
        }
        this.powerInteractor.wakeUpIfDozing(15, "PULSING_DOUBLE_TAP");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.dockManager.getClass();
        ShadeLogger shadeLogger = this.shadeLogger;
        boolean zIsDozing = this.statusBarStateController.isDozing();
        boolean z = this.singleTapEnabled;
        LogBuffer logBuffer = shadeLogger.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", logLevel, new ShadeLogger$$ExternalSyntheticLambda0(13), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = zIsDozing;
        logMessageImpl.bool2 = z;
        logMessageImpl.bool3 = true;
        logBuffer.commit(logMessageObtain);
        if (!this.statusBarStateController.isDozing() || !this.singleTapEnabled) {
            this.shadeLogger.d("onSingleTapUp event ignored");
            return false;
        }
        boolean zIsProximityNear = this.falsingManager.isProximityNear();
        boolean zIsFalseTap = this.falsingManager.isFalseTap(1);
        LogBuffer logBuffer2 = this.shadeLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("systemui.shade", logLevel, new ShadeLogger$$ExternalSyntheticLambda0(14), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.bool1 = !zIsProximityNear;
        logMessageImpl2.bool2 = !zIsFalseTap;
        logBuffer2.commit(logMessageObtain2);
        if (zIsProximityNear || zIsFalseTap) {
            return true;
        }
        this.shadeLogger.d("Single tap handled, requesting centralSurfaces.wakeUpIfDozing");
        DozeInteractor dozeInteractor = this.dozeInteractor;
        Point point = new Point((int) x, (int) y);
        StateFlowImpl stateFlowImpl = dozeInteractor.keyguardRepository._lastDozeTapToWakePosition;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, point);
        this.powerInteractor.wakeUpIfDozing(15, "PULSING_SINGLE_TAP");
        return true;
    }
}
