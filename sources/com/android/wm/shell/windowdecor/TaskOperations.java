package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskOperations {
    public final Context mContext;
    public final FreeformTaskTransitionStarter mTransitionStarter;

    public TaskOperations(FreeformTaskTransitionStarter freeformTaskTransitionStarter, Context context) {
        this.mTransitionStarter = freeformTaskTransitionStarter;
        this.mContext = context;
    }

    public final void sendBackEvent(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 72, 257);
        keyEvent.setDisplayId(i2);
        if (((InputManager) this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0)) {
            return;
        }
        Log.e("TaskOperations", "Inject input event fail");
    }
}
