package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper$$ExternalSyntheticLambda0;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipSurfaceTransactionHelperFactory implements Provider {
    public static PipSurfaceTransactionHelper providePipSurfaceTransactionHelper(Context context, ShellInit shellInit, PipDisplayLayoutState pipDisplayLayoutState) {
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = new PipSurfaceTransactionHelper();
        pipSurfaceTransactionHelper.mTmpTransform = new Matrix();
        pipSurfaceTransactionHelper.mTmpFloat9 = new float[9];
        pipSurfaceTransactionHelper.mTmpDestinationRect = new Rect();
        pipSurfaceTransactionHelper.mContext = context;
        pipSurfaceTransactionHelper.mPipDisplayLayoutState = pipDisplayLayoutState;
        PipSurfaceTransactionHelper$$ExternalSyntheticLambda0 pipSurfaceTransactionHelper$$ExternalSyntheticLambda0 = new PipSurfaceTransactionHelper$$ExternalSyntheticLambda0();
        pipSurfaceTransactionHelper$$ExternalSyntheticLambda0.f$0 = pipSurfaceTransactionHelper;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipSurfaceTransactionHelper$$ExternalSyntheticLambda0, pipSurfaceTransactionHelper);
        VarHandle.storeStoreFence();
        return pipSurfaceTransactionHelper;
    }
}
