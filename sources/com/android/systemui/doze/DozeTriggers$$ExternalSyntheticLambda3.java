package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTriggers;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DozeTriggers f$0;

    public /* synthetic */ DozeTriggers$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        DozeTriggers dozeTriggers = this.f$0;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                DozeLog dozeLog = dozeTriggers.mDozeLog;
                if (!dozeTriggers.mMachine.mQueuedRequests.isEmpty()) {
                    dozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "onProximityFar called during transition. Ignoring sensor response.", null);
                    break;
                } else {
                    boolean z = !zBooleanValue;
                    DozeMachine.State state = dozeTriggers.mMachine.getState();
                    boolean z2 = state == DozeMachine.State.DOZE_AOD_PAUSED;
                    DozeMachine.State state2 = DozeMachine.State.DOZE_AOD_PAUSING;
                    boolean z3 = state == state2;
                    DozeMachine.State state3 = DozeMachine.State.DOZE_AOD;
                    boolean z4 = state == state3;
                    if (state == DozeMachine.State.DOZE_PULSING || state == DozeMachine.State.DOZE_PULSING_BRIGHT || state == DozeMachine.State.DOZE_PULSING_WITHOUT_UI || state == DozeMachine.State.DOZE_PULSING_AUTH_UI) {
                        LogBuffer logBuffer = dozeLog.mLogger.buffer;
                        LogLevel logLevel = LogLevel.DEBUG;
                        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, new DozeLogger$$ExternalSyntheticLambda0(3), null);
                        ((LogMessageImpl) logMessageObtain).bool1 = z;
                        logBuffer.commit(logMessageObtain);
                        DozeServiceHost dozeServiceHost = dozeTriggers.mDozeHost;
                        if (z != dozeServiceHost.mIgnoreTouchWhilePulsing) {
                            LogBuffer logBuffer2 = dozeServiceHost.mDozeLog.mLogger.buffer;
                            LogMessage logMessageObtain2 = logBuffer2.obtain("DozeLog", logLevel, new DozeLogger$$ExternalSyntheticLambda0(4), null);
                            ((LogMessageImpl) logMessageObtain2).bool1 = z;
                            logBuffer2.commit(logMessageObtain2);
                        }
                        dozeServiceHost.mIgnoreTouchWhilePulsing = z;
                        if (dozeServiceHost.mStatusBarStateController.mIsDozing && !zBooleanValue) {
                            dozeServiceHost.mNotificationShadeWindowViewController.cancelCurrentTouch();
                        }
                    }
                    if (!zBooleanValue || (!z2 && !z3)) {
                        if (!zBooleanValue && z4) {
                            dozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "Prox NEAR, starting pausing AOD countdown", null);
                            dozeTriggers.mMachine.requestState(state2);
                            break;
                        }
                    } else {
                        dozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "Prox FAR, unpausing AOD", null);
                        dozeTriggers.mMachine.requestState(state3);
                        break;
                    }
                }
                break;
            case 1:
                dozeTriggers.mUiEventLogger.log((DozeTriggers.DozingUpdateUiEvent) obj, dozeTriggers.mSessionTracker.getSessionId(1));
                break;
            case 2:
                dozeTriggers.mUiEventLogger.log((DozeTriggers.DozingUpdateUiEvent) obj, dozeTriggers.mSessionTracker.getSessionId(1));
                break;
            default:
                dozeTriggers.mUiEventLogger.log((DozeTriggers.DozingUpdateUiEvent) obj, dozeTriggers.mSessionTracker.getSessionId(1));
                break;
        }
    }
}
