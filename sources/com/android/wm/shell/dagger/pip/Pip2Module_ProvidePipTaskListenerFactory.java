package com.android.wm.shell.dagger.pip;

import android.app.PictureInPictureParams;
import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTaskListener;
import com.android.wm.shell.pip2.phone.PipTaskListener$$ExternalSyntheticLambda1;
import com.android.wm.shell.pip2.phone.PipTaskListener$$ExternalSyntheticLambda2;
import com.android.wm.shell.pip2.phone.PipTaskListener$$ExternalSyntheticLambda3;
import com.android.wm.shell.pip2.phone.PipTaskListener$$ExternalSyntheticLambda4;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.shared.pip.PipFlags;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipTaskListenerFactory implements Provider {
    public static PipTaskListener providePipTaskListener(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipScheduler pipScheduler, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, ShellExecutor shellExecutor) {
        PipTaskListener pipTaskListener = new PipTaskListener();
        pipTaskListener.mPictureInPictureParams = new PictureInPictureParams.Builder().build();
        int i = 0;
        pipTaskListener.mWaitingForAspectRatioChange = false;
        pipTaskListener.mPipParamsChangedListeners = new ArrayList();
        pipTaskListener.mContext = context;
        pipTaskListener.mPipTransitionState = pipTransitionState;
        pipTaskListener.mPipScheduler = pipScheduler;
        pipTaskListener.mPipBoundsState = pipBoundsState;
        pipTaskListener.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        pipTransitionState.addPipTransitionStateChangedListener(pipTaskListener);
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            PipTaskListener$$ExternalSyntheticLambda1 pipTaskListener$$ExternalSyntheticLambda1 = new PipTaskListener$$ExternalSyntheticLambda1(i);
            pipTaskListener$$ExternalSyntheticLambda1.f$0 = pipTaskListener;
            pipTaskListener$$ExternalSyntheticLambda1.f$1 = shellTaskOrganizer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipTaskListener$$ExternalSyntheticLambda1);
        }
        pipTaskListener.mPipResizeAnimatorSupplier = new PipTaskListener$$ExternalSyntheticLambda2();
        PipTaskListener$$ExternalSyntheticLambda3 pipTaskListener$$ExternalSyntheticLambda3 = new PipTaskListener$$ExternalSyntheticLambda3();
        pipTaskListener$$ExternalSyntheticLambda3.f$0 = pipTaskListener;
        VarHandle.storeStoreFence();
        pipScheduler.mPipParamsSupplier = pipTaskListener$$ExternalSyntheticLambda3;
        PipTaskListener$$ExternalSyntheticLambda4 pipTaskListener$$ExternalSyntheticLambda4 = new PipTaskListener$$ExternalSyntheticLambda4();
        pipTaskListener$$ExternalSyntheticLambda4.f$0 = pipTaskListener;
        VarHandle.storeStoreFence();
        if (!pipBoundsState.mOnPipComponentChangedListeners.contains(pipTaskListener$$ExternalSyntheticLambda4)) {
            pipBoundsState.mOnPipComponentChangedListeners.add(pipTaskListener$$ExternalSyntheticLambda4);
        }
        pipTaskListener.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        VarHandle.storeStoreFence();
        return pipTaskListener;
    }
}
