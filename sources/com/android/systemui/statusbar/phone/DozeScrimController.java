package com.android.systemui.statusbar.phone;

import android.os.Handler;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda0;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeUi;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DozeScrimController implements StatusBarStateController.StateListener {
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public boolean mDozing;
    public final Handler mHandler = new Handler();
    public DozeServiceHost.AnonymousClass1 mPulseCallback;
    public final AnonymousClass2 mPulseOut;
    public final AnonymousClass2 mPulseOutExtended;
    public int mPulseReason;
    public final AnonymousClass1 mScrimCallback;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.DozeScrimController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ScrimController.Callback {
        public /* synthetic */ DozeScrimController this$0;

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onCancelled() {
            this.this$0.pulseFinished();
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onDisplayBlanked() {
            DozeScrimController dozeScrimController = this.this$0;
            DozeLog dozeLog = dozeScrimController.mDozeLog;
            if (!dozeScrimController.mDozing) {
                dozeLog.tracePulseDropped("onDisplayBlanked - not dozing");
                return;
            }
            if (dozeScrimController.mPulseCallback != null) {
                int i = dozeScrimController.mPulseReason;
                LogBuffer logBuffer = dozeLog.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(5), null);
                ((LogMessageImpl) logMessageObtain).int1 = i;
                logBuffer.commit(logMessageObtain);
                dozeLog.mPulsing = true;
                DozeServiceHost.AnonymousClass1 anonymousClass1 = dozeScrimController.mPulseCallback;
                DozeUi.AnonymousClass2 anonymousClass2 = anonymousClass1.val$callback;
                anonymousClass2.getClass();
                try {
                    DozeMachine.State state = DozeMachine.State.DOZE_PULSING;
                    if (anonymousClass2.val$reason == 8) {
                        state = DozeMachine.State.DOZE_PULSING_BRIGHT;
                    }
                    anonymousClass2.this$0.mMachine.requestState(state);
                } catch (IllegalStateException unused) {
                }
                anonymousClass1.this$0.mCentralSurfaces.updateNotificationPanelTouchState();
                anonymousClass1.setPulsing(true);
            }
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onFinished() {
            int i;
            DozeScrimController dozeScrimController = this.this$0;
            DozeParameters dozeParameters = dozeScrimController.mDozeParameters;
            Handler handler = dozeScrimController.mHandler;
            dozeScrimController.mDozeLog.tracePulseEvent(dozeScrimController.mPulseReason, "scrimCallback-onFinished", dozeScrimController.mDozing);
            if (!dozeScrimController.mDozing || (i = dozeScrimController.mPulseReason) == 1 || i == 6) {
                return;
            }
            handler.postDelayed(dozeScrimController.mPulseOut, dozeParameters.getInt(R.integer.doze_pulse_duration_visible, "doze.pulse.duration.visible"));
            handler.postDelayed(dozeScrimController.mPulseOutExtended, dozeParameters.getInt(R.integer.doze_pulse_duration_visible, "doze.pulse.duration.visible") * 2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.DozeScrimController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DozeScrimController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    DozeScrimController dozeScrimController = this.this$0;
                    dozeScrimController.mHandler.removeCallbacks(dozeScrimController.mPulseOut);
                    this.this$0.mPulseOut.run();
                    break;
                default:
                    DozeScrimController dozeScrimController2 = this.this$0;
                    dozeScrimController2.mHandler.removeCallbacks(dozeScrimController2.mPulseOut);
                    DozeScrimController dozeScrimController3 = this.this$0;
                    dozeScrimController3.mHandler.removeCallbacks(dozeScrimController3.mPulseOutExtended);
                    DozeScrimController dozeScrimController4 = this.this$0;
                    dozeScrimController4.mDozeLog.tracePulseEvent(dozeScrimController4.mPulseReason, "out", dozeScrimController4.mDozing);
                    DozeScrimController dozeScrimController5 = this.this$0;
                    if (dozeScrimController5.mDozing) {
                        dozeScrimController5.pulseFinished();
                        break;
                    }
                    break;
            }
        }
    }

    public DozeScrimController(DozeParameters dozeParameters, DozeLog dozeLog, StatusBarStateController statusBarStateController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScrimCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPulseOutExtended = anonymousClass2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPulseOut = anonymousClass22;
        this.mDozeParameters = dozeParameters;
        statusBarStateController.addCallback(this);
        this.mDozeLog = dozeLog;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        if (this.mDozing != z) {
            LogBuffer logBuffer = this.mDozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(22), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
        }
        setDozing(z);
    }

    public final void pulseFinished() {
        if (this.mPulseCallback != null) {
            DozeLog dozeLog = this.mDozeLog;
            LogBuffer logBuffer = dozeLog.mLogger.buffer;
            logBuffer.commit(logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(11), null));
            dozeLog.mPulsing = false;
            this.mPulseCallback.onPulseFinished();
            this.mPulseCallback = null;
        }
    }

    public void setDozing(boolean z) {
        if (this.mDozing == z) {
            return;
        }
        this.mDozing = z;
        if (z || this.mPulseCallback == null) {
            return;
        }
        this.mDozeLog.tracePulseEvent(this.mPulseReason, "cancel", z);
        AnonymousClass2 anonymousClass2 = this.mPulseOut;
        Handler handler = this.mHandler;
        handler.removeCallbacks(anonymousClass2);
        handler.removeCallbacks(this.mPulseOutExtended);
        pulseFinished();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
    }
}
