package com.android.systemui.doze;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ float[] f$8;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        boolean z3 = this.f$6;
        boolean z4 = this.f$7;
        float[] fArr = this.f$8;
        Boolean bool = (Boolean) obj;
        DozeServiceHost dozeServiceHost = dozeTriggers.mDozeHost;
        DozeLog dozeLog = dozeTriggers.mDozeLog;
        if (bool != null && bool.booleanValue()) {
            dozeLog.traceSensorEventDropped(i, "prox reporting near");
            return;
        }
        if (!z && !z2) {
            if (z3) {
                if (((KeyguardStateControllerImpl) dozeTriggers.mKeyguardStateController).mOccluded) {
                    dozeLog.traceSensorEventDropped(i, "keyguard occluded");
                    return;
                } else {
                    dozeTriggers.gentleWakeUp(i);
                    return;
                }
            }
            if (!z4) {
                dozeServiceHost.extendPulse(i);
                return;
            }
            if (DozeTriggers.canPulse(dozeTriggers.mMachine.getState(), true)) {
                dozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "updfsLongPress - setting aodInterruptRunnable to run when the display is on", null);
                DozeTriggers$$ExternalSyntheticLambda6 dozeTriggers$$ExternalSyntheticLambda6 = new DozeTriggers$$ExternalSyntheticLambda6();
                dozeTriggers$$ExternalSyntheticLambda6.f$0 = dozeTriggers;
                dozeTriggers$$ExternalSyntheticLambda6.f$1 = f;
                dozeTriggers$$ExternalSyntheticLambda6.f$2 = f2;
                dozeTriggers$$ExternalSyntheticLambda6.f$3 = fArr;
                VarHandle.storeStoreFence();
                dozeTriggers.mAodInterruptRunnable = dozeTriggers$$ExternalSyntheticLambda6;
            } else {
                dozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "udfpsLongPress - Not sending aodInterrupt. Unsupported doze state.", null);
            }
            dozeTriggers.requestPulse(10, true, null);
            return;
        }
        dozeServiceHost.getClass();
        if (f >= 0.0f && f2 >= 0.0f) {
            View view = dozeServiceHost.mAmbientIndicationContainer;
            if (view != null && view.getVisibility() == 0) {
                dozeServiceHost.mAmbientIndicationContainer.getLocationOnScreen(new int[2]);
                float f3 = f - r2[0];
                float f4 = f2 - r2[1];
                if (0.0f <= f3 && f3 <= dozeServiceHost.mAmbientIndicationContainer.getWidth() && 0.0f <= f4 && f4 <= dozeServiceHost.mAmbientIndicationContainer.getHeight()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jElapsedRealtime, jElapsedRealtime, 0, f, f2, 0);
                    dozeServiceHost.mAmbientIndicationContainer.dispatchTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jElapsedRealtime, jElapsedRealtime, 1, f, f2, 0);
                    dozeServiceHost.mAmbientIndicationContainer.dispatchTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                }
            }
            DozeInteractor dozeInteractor = dozeServiceHost.mDozeInteractor;
            Point point = new Point((int) f, (int) f2);
            StateFlowImpl stateFlowImpl = dozeInteractor.keyguardRepository._lastDozeTapToWakePosition;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, point);
        }
        dozeTriggers.gentleWakeUp(i);
    }
}
