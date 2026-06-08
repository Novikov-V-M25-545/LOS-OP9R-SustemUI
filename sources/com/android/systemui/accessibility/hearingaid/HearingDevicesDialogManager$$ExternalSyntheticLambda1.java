package com.android.systemui.accessibility.hearingaid;

import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ HearingDevicesDialogManager f$0;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Expandable f$3;

    @Override // java.lang.Runnable
    public final void run() {
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        HearingDevicesDialogManager hearingDevicesDialogManager = this.f$0;
        CallbackToFutureAdapter.SafeFuture safeFuture = this.f$1;
        int i = this.f$2;
        Expandable expandable = this.f$3;
        try {
            hearingDevicesDialogManager.mDialog = hearingDevicesDialogManager.mDialogFactory.create(!((Boolean) safeFuture.delegate.get()).booleanValue(), i).createDialog();
            if (expandable == null || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "hearing_devices_tile"))) == null) {
                hearingDevicesDialogManager.mDialog.show();
            } else {
                hearingDevicesDialogManager.mDialogTransitionAnimator.show(hearingDevicesDialogManager.mDialog, controllerDialogTransitionController, true);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("HearingDevicesDialogManager", "Exception occurs while running pairedHearingDeviceCheckTask", e);
        }
    }
}
