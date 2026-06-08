package com.android.systemui.ambient.statusbar.ui;

import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda8 implements StatusBarWindowStateListener {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.window.StatusBarWindowStateListener
    public final void onStatusBarWindowStateChanged(int i) {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        if (ambientStatusBarViewController.mIsAttached && ambientStatusBarViewController.mEntryAnimationsFinished) {
            Executor executor = ambientStatusBarViewController.mMainExecutor;
            AmbientStatusBarViewController$$ExternalSyntheticLambda11 ambientStatusBarViewController$$ExternalSyntheticLambda11 = new AmbientStatusBarViewController$$ExternalSyntheticLambda11();
            ambientStatusBarViewController$$ExternalSyntheticLambda11.f$0 = ambientStatusBarViewController;
            VarHandle.storeStoreFence();
            executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda11);
        }
    }
}
