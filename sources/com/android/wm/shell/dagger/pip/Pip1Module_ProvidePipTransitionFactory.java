package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.graphics.Rect;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTransition;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip1Module_ProvidePipTransitionFactory implements Provider {
    public static PipTransition providePipTransition(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, PipAnimationController pipAnimationController, PipBoundsAlgorithm pipBoundsAlgorithm, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipTransitionState pipTransitionState, PhonePipMenuController phonePipMenuController, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, HomeTransitionObserver homeTransitionObserver, Optional optional) {
        PipTransition pipTransition = new PipTransition(shellInit, shellTaskOrganizer, transitions, pipBoundsState, phonePipMenuController, pipBoundsAlgorithm);
        pipTransition.mEnterAnimationType = 0;
        pipTransition.mExitDestinationBounds = new Rect();
        pipTransition.mFixedRotationState = 0;
        pipTransition.mTransactionConsumer = new PipTransition.AnonymousClass1();
        pipTransition.mContext = context;
        pipTransition.mPipTransitionState = pipTransitionState;
        pipTransition.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipTransition.mPipAnimationController = pipAnimationController;
        pipTransition.mEnterExitAnimationDuration = context.getResources().getInteger(R.integer.config_pipResizeAnimationDuration);
        pipTransition.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        pipTransition.mHomeTransitionObserver = homeTransitionObserver;
        pipTransition.mSplitScreenOptional = optional;
        VarHandle.storeStoreFence();
        return pipTransition;
    }
}
