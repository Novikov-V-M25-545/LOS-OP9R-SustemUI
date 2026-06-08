package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip1SharedModule_ProvidePipAnimationControllerFactory implements Provider {
    public static PipAnimationController providePipAnimationController(PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        PipAnimationController pipAnimationController = new PipAnimationController();
        pipAnimationController.mOneShotAnimationType = 0;
        pipAnimationController.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        VarHandle.storeStoreFence();
        return pipAnimationController;
    }
}
