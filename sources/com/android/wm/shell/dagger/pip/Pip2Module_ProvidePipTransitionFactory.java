package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.util.ArrayMap;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTaskListener;
import com.android.wm.shell.pip2.phone.PipTransition;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.transition.ContentPipHandler;
import com.android.wm.shell.pip2.phone.transition.ContentPipHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.pip2.phone.transition.PipDisplayChangeObserver;
import com.android.wm.shell.pip2.phone.transition.PipExpandHandler;
import com.android.wm.shell.pip2.phone.transition.PipExpandHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipTransitionFactory implements Provider {
    public static PipTransition providePipTransition(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipTaskListener pipTaskListener, PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState, DisplayController displayController, Optional optional, PipDesktopState pipDesktopState, Optional optional2, PipInteractionHandler pipInteractionHandler) {
        PipTransition pipTransition = new PipTransition(shellInit, shellTaskOrganizer, transitions, pipBoundsState, null, pipBoundsAlgorithm);
        pipTransition.mBoundsChangeDuration = 0;
        pipTransition.mEnterAnimationType = 0;
        pipTransition.mContext = context;
        pipTransition.mPipTaskListener = pipTaskListener;
        pipTransition.mPipScheduler = pipScheduler;
        pipScheduler.mPipTransitionController = pipTransition;
        pipTransition.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(pipTransition);
        pipTransition.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(pipTransition);
        pipTransition.mDisplayController = displayController;
        pipTransition.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        pipTransition.mPipDesktopState = pipDesktopState;
        pipTransition.mDesktopPipTransitionController = optional2;
        pipTransition.mPipInteractionHandler = pipInteractionHandler;
        Context context2 = pipTransition.mContext;
        PipExpandHandler pipExpandHandler = new PipExpandHandler();
        pipExpandHandler.mContext = context2;
        pipExpandHandler.mPipBoundsState = pipBoundsState;
        pipExpandHandler.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        pipExpandHandler.mPipTransitionState = pipTransitionState;
        pipExpandHandler.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipExpandHandler.mPipDesktopState = pipDesktopState;
        pipExpandHandler.mPipInteractionHandler = pipInteractionHandler;
        pipExpandHandler.mPipScheduler = pipScheduler;
        pipExpandHandler.mSplitScreenControllerOptional = optional;
        pipExpandHandler.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        pipExpandHandler.mPipExpandAnimatorSupplier = new PipExpandHandler$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        pipTransition.mExpandHandler = pipExpandHandler;
        ContentPipHandler contentPipHandler = new ContentPipHandler();
        contentPipHandler.mContext = context2;
        contentPipHandler.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        contentPipHandler.mPipTransitionState = pipTransitionState;
        contentPipHandler.mPipResizeAnimatorSupplier = new ContentPipHandler$$ExternalSyntheticLambda0();
        contentPipHandler.mEnterAnimationDuration = context2.getResources().getInteger(R.integer.config_pipEnterAnimationDuration);
        VarHandle.storeStoreFence();
        pipTransition.mContentPipHandler = contentPipHandler;
        PipDisplayChangeObserver pipDisplayChangeObserver = new PipDisplayChangeObserver();
        pipDisplayChangeObserver.mDisplayChangeTransitions = new ArrayMap();
        pipDisplayChangeObserver.mPipTransitionState = pipTransitionState;
        pipDisplayChangeObserver.mPipBoundsState = pipBoundsState;
        VarHandle.storeStoreFence();
        pipTransition.mPipDisplayChangeObserver = pipDisplayChangeObserver;
        VarHandle.storeStoreFence();
        return pipTransition;
    }
}
