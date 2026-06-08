package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipScheduler$$ExternalSyntheticLambda1;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipSchedulerFactory implements Provider {
    public static PipScheduler providePipScheduler(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsState pipBoundsState, ShellExecutor shellExecutor, PipTransitionState pipTransitionState, Optional optional, Optional optional2, PipDesktopState pipDesktopState, PipDisplayLayoutState pipDisplayLayoutState) {
        PipScheduler pipScheduler = new PipScheduler();
        pipScheduler.mContext = context;
        pipScheduler.mPipBoundsState = pipBoundsState;
        pipScheduler.mMainExecutor = shellExecutor;
        pipScheduler.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(pipScheduler);
        pipScheduler.mPipDesktopState = pipDesktopState;
        pipScheduler.mDesktopPipTransitionController = optional2;
        pipScheduler.mSplitScreenControllerOptional = optional;
        pipScheduler.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipScheduler.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        pipScheduler.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        pipScheduler.mPipAlphaAnimatorSupplier = new PipScheduler$$ExternalSyntheticLambda1();
        pipScheduler.mLastFocusedDisplayId = pipDisplayLayoutState.mDisplayId;
        VarHandle.storeStoreFence();
        return pipScheduler;
    }
}
