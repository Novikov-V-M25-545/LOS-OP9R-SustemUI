package com.android.systemui.shared.rotation;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import android.util.Log;
import android.view.WindowManagerGlobal;
import com.android.systemui.shared.rotation.RotationButtonController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RotationButtonController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                RotationButtonController rotationButtonController = (RotationButtonController) obj;
                RotationButtonController.RotationWatcher rotationWatcher = rotationButtonController.mRotationWatcher;
                try {
                    rotationButtonController.mContext.unregisterReceiver(rotationButtonController.mDockedReceiver);
                } catch (IllegalArgumentException e) {
                    Log.e("RotationButtonController", "Docked receiver already unregistered", e);
                }
                if (rotationButtonController.mRotationWatcherRegistered) {
                    try {
                        WindowManagerGlobal.getWindowManagerService().removeRotationWatcher(rotationWatcher);
                        rotationWatcher.mHost = null;
                    } catch (RemoteException e2) {
                        Log.e("RotationButtonController", "UnregisterListeners caught a RemoteException", e2);
                        return;
                    }
                }
                break;
            case 1:
                ((RotationButtonController) obj).setRotateSuggestionButtonState(false, false);
                break;
            case 2:
                ((RotationButtonController) obj).mPendingRotationSuggestion = false;
                break;
            case 3:
                RotationButtonController rotationButtonController2 = (RotationButtonController) obj;
                rotationButtonController2.getClass();
                Intent intentRegisterReceiver = rotationButtonController2.mContext.registerReceiver(rotationButtonController2.mDockedReceiver, new IntentFilter("android.intent.action.DOCK_EVENT"));
                Executor mainExecutor = rotationButtonController2.mContext.getMainExecutor();
                RotationButtonController$$ExternalSyntheticLambda6 rotationButtonController$$ExternalSyntheticLambda6 = new RotationButtonController$$ExternalSyntheticLambda6();
                rotationButtonController$$ExternalSyntheticLambda6.f$0 = rotationButtonController2;
                rotationButtonController$$ExternalSyntheticLambda6.f$1 = intentRegisterReceiver;
                VarHandle.storeStoreFence();
                mainExecutor.execute(rotationButtonController$$ExternalSyntheticLambda6);
                break;
            default:
                ((RotationButtonController.TaskStackListenerImpl) obj).this$0.setRotateSuggestionButtonState(false, false);
                break;
        }
    }
}
