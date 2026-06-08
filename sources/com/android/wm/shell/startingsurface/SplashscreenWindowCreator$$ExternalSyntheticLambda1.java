package com.android.wm.shell.startingsurface;

import android.os.Bundle;
import android.os.RemoteCallback;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenWindowCreator$$ExternalSyntheticLambda1 implements RemoteCallback.OnResultListener {
    public /* synthetic */ SplashscreenWindowCreator f$0;
    public /* synthetic */ int f$1;

    public final void onResult(Bundle bundle) {
        SplashscreenWindowCreator splashscreenWindowCreator = this.f$0;
        int i = this.f$1;
        ShellExecutor shellExecutor = splashscreenWindowCreator.mSplashScreenExecutor;
        SplashscreenWindowCreator$$ExternalSyntheticLambda2 splashscreenWindowCreator$$ExternalSyntheticLambda2 = new SplashscreenWindowCreator$$ExternalSyntheticLambda2();
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$0 = splashscreenWindowCreator;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(splashscreenWindowCreator$$ExternalSyntheticLambda2);
    }
}
