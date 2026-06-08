package com.android.systemui.controls.ui;

import android.R;
import android.app.AlertDialog;
import android.service.controls.actions.ControlAction;
import android.util.Log;
import android.view.Window;
import com.android.systemui.controls.ui.ChallengeDialogs;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$onActionResponse$1 implements Runnable {
    public /* synthetic */ ControlKey $key;
    public /* synthetic */ int $response;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ControlViewHolder controlViewHolder = (ControlViewHolder) this.this$0.controlViewsById.get(this.$key);
        if (controlViewHolder != null) {
            int i = this.$response;
            ControlViewHolder$$ExternalSyntheticLambda0 controlViewHolder$$ExternalSyntheticLambda0 = controlViewHolder.onDialogCancel;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = controlViewHolder.controlActionCoordinator;
            ControlWithState controlWithState = controlViewHolder.cws;
            AlertDialog alertDialogCreate = null;
            if (controlWithState == null) {
                controlWithState = null;
            }
            controlActionCoordinatorImpl.actionsInProgress.remove(controlWithState.ci.controlId);
            int i2 = 1;
            boolean z = controlViewHolder.lastChallengeDialog != null;
            if (i == 0) {
                controlViewHolder.lastChallengeDialog = null;
                controlViewHolder.setErrorStatus();
                return;
            }
            if (i == 1) {
                controlViewHolder.lastChallengeDialog = null;
                return;
            }
            if (i == 2) {
                controlViewHolder.lastChallengeDialog = null;
                controlViewHolder.setErrorStatus();
                return;
            }
            if (i != 3) {
                if (i == 4) {
                    ChallengeDialogs.AnonymousClass1 anonymousClass1CreatePinDialog = ChallengeDialogs.createPinDialog(controlViewHolder, false, z, controlViewHolder$$ExternalSyntheticLambda0);
                    controlViewHolder.lastChallengeDialog = anonymousClass1CreatePinDialog;
                    if (anonymousClass1CreatePinDialog != null) {
                        anonymousClass1CreatePinDialog.show();
                        return;
                    }
                    return;
                }
                if (i != 5) {
                    return;
                }
                ChallengeDialogs.AnonymousClass1 anonymousClass1CreatePinDialog2 = ChallengeDialogs.createPinDialog(controlViewHolder, true, z, controlViewHolder$$ExternalSyntheticLambda0);
                controlViewHolder.lastChallengeDialog = anonymousClass1CreatePinDialog2;
                if (anonymousClass1CreatePinDialog2 != null) {
                    anonymousClass1CreatePinDialog2.show();
                    return;
                }
                return;
            }
            ControlAction controlAction = controlViewHolder.lastAction;
            if (controlAction == null) {
                Log.e("ControlsUiController", "Confirmation Dialog attempted but no last action is set. Will not show");
            } else {
                AlertDialog.Builder builder = new AlertDialog.Builder(controlViewHolder.context, R.style.Theme.DeviceDefault.Dialog.Alert);
                builder.setTitle(controlViewHolder.context.getResources().getString(com.android.wm.shell.R.string.controls_confirmation_message, controlViewHolder.title.getText()));
                ChallengeDialogs$createPinDialog$2$1 challengeDialogs$createPinDialog$2$1 = new ChallengeDialogs$createPinDialog$2$1(i2);
                challengeDialogs$createPinDialog$2$1.$cvh = controlViewHolder;
                challengeDialogs$createPinDialog$2$1.$lastAction = controlAction;
                VarHandle.storeStoreFence();
                builder.setPositiveButton(R.string.ok, challengeDialogs$createPinDialog$2$1);
                ChallengeDialogs$createPinDialog$2$2 challengeDialogs$createPinDialog$2$2 = new ChallengeDialogs$createPinDialog$2$2(1);
                challengeDialogs$createPinDialog$2$2.$onCancel = controlViewHolder$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                builder.setNegativeButton(R.string.cancel, challengeDialogs$createPinDialog$2$2);
                alertDialogCreate = builder.create();
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.setType(2020);
                }
            }
            controlViewHolder.lastChallengeDialog = alertDialogCreate;
            if (alertDialogCreate != null) {
                alertDialogCreate.show();
            }
        }
    }
}
