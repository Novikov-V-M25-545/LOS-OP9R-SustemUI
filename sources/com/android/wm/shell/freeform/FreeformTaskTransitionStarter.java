package com.android.wm.shell.freeform;

import android.os.IBinder;
import android.window.WindowContainerTransaction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FreeformTaskTransitionStarter {
    IBinder startMinimizedModeTransition(WindowContainerTransaction windowContainerTransaction, int i, boolean z);

    IBinder startPipTransition(WindowContainerTransaction windowContainerTransaction);

    IBinder startRemoveTransition(WindowContainerTransaction windowContainerTransaction);

    void startWindowingModeTransition(int i, WindowContainerTransaction windowContainerTransaction);
}
