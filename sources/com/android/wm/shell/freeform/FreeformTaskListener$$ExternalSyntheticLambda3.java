package com.android.wm.shell.freeform;

import com.android.wm.shell.ShellTaskOrganizer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskListener$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ FreeformTaskListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FreeformTaskListener freeformTaskListener = this.f$0;
        ShellTaskOrganizer shellTaskOrganizer = freeformTaskListener.mShellTaskOrganizer;
        shellTaskOrganizer.addListenerForType(freeformTaskListener, -5);
        if (freeformTaskListener.mDesktopState.canEnterDesktopMode()) {
            shellTaskOrganizer.addFocusListener(freeformTaskListener);
        }
    }
}
