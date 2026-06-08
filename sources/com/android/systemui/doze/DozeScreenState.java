package com.android.systemui.doze;

import android.os.Handler;
import android.util.Log;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.power.shared.model.DozeScreenStateModel;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.wakelock.SettableWakeLock;
import javax.inject.Provider;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeScreenState implements DozeMachine.Part {
    public static final boolean DEBUG = DozeService.DEBUG;
    public DozeScreenState$$ExternalSyntheticLambda1 mApplyPendingScreenState;
    public AuthController mAuthController;
    public AnonymousClass1 mAuthControllerCallback;
    public DozeServiceHost mDozeHost;
    public DozeInteractor mDozeInteractor;
    public DozeLog mDozeLog;
    public DozeScreenBrightness mDozeScreenBrightness;
    public DozeMachine.Service mDozeService;
    public Handler mHandler;
    public DozeParameters mParameters;
    public int mPendingScreenState;
    public SelectedUserInteractor mSelectedUserInteractor;
    public UdfpsController mUdfpsController;
    public Provider mUdfpsControllerProvider;
    public SettableWakeLock mWakeLock;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeScreenState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements AuthController.Callback {
        public /* synthetic */ DozeScreenState this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onAllAuthenticatorsRegistered(int i) {
            if (i == 2) {
                this.this$0.updateUdfpsController();
            }
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onEnrollmentsChanged(int i) {
            if (i == 2) {
                this.this$0.updateUdfpsController();
            }
        }
    }

    public final void applyScreenState(int i) {
        DozeScreenStateModel dozeScreenStateModel;
        if (i != 0) {
            if (DEBUG) {
                Log.d("DozeScreenState", "setDozeScreenState(" + i + ")");
            }
            this.mDozeService.setDozeScreenState(i);
            StateFlowImpl stateFlowImpl = this.mDozeInteractor.powerRepository.dozeScreenState;
            switch (i) {
                case 0:
                    dozeScreenStateModel = DozeScreenStateModel.UNKNOWN;
                    break;
                case 1:
                    dozeScreenStateModel = DozeScreenStateModel.OFF;
                    break;
                case 2:
                    dozeScreenStateModel = DozeScreenStateModel.ON;
                    break;
                case 3:
                    dozeScreenStateModel = DozeScreenStateModel.DOZE;
                    break;
                case 4:
                    dozeScreenStateModel = DozeScreenStateModel.DOZE_SUSPEND;
                    break;
                case 5:
                    dozeScreenStateModel = DozeScreenStateModel.VR;
                    break;
                case 6:
                    dozeScreenStateModel = DozeScreenStateModel.ON_SUSPEND;
                    break;
                default:
                    throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid DozeScreenState: "));
            }
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, dozeScreenStateModel);
            if (i == 3) {
                this.mDozeScreenBrightness.updateBrightnessAndReady(false);
            }
            this.mPendingScreenState = 0;
            this.mWakeLock.setAcquired(false);
        }
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void destroy() {
        this.mAuthController.removeCallback(this.mAuthControllerCallback);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.android.systemui.doze.DozeMachine.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r19, com.android.systemui.doze.DozeMachine.State r20) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeScreenState.transitionTo(com.android.systemui.doze.DozeMachine$State, com.android.systemui.doze.DozeMachine$State):void");
    }

    public final void updateUdfpsController() {
        if (this.mAuthController.isUdfpsEnrolled(this.mSelectedUserInteractor.getSelectedUserId())) {
            this.mUdfpsController = (UdfpsController) this.mUdfpsControllerProvider.get();
        } else {
            this.mUdfpsController = null;
        }
    }
}
