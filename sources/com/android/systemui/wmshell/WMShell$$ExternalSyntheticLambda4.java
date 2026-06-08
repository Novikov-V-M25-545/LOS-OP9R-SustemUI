package com.android.systemui.wmshell;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ WMShell f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WMShell wMShell = this.f$0;
        if (this.f$1.booleanValue()) {
            return;
        }
        Log.d("WMShell", "Reset disable_gesture_pip_animating on pip exit");
        wMShell.mSysUiState.setFlag(17179869184L, false).commitUpdate();
    }
}
