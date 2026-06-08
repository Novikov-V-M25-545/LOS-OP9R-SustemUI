package com.android.wm.shell.back;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.util.Log;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda9 implements InputManager.KeyGestureEventHandler {
    public /* synthetic */ BackAnimationController f$0;

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        BackAnimationController backAnimationController = this.f$0;
        backAnimationController.getClass();
        if (keyGestureEvent.getKeyGestureType() != 3) {
            Log.w("ShellBackPreview", "Unsupported gesture " + keyGestureEvent + " received!");
            return;
        }
        ShellExecutor shellExecutor = backAnimationController.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = new BackAnimationController$$ExternalSyntheticLambda3(3);
        backAnimationController$$ExternalSyntheticLambda3.f$0 = backAnimationController;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(backAnimationController$$ExternalSyntheticLambda3);
    }
}
