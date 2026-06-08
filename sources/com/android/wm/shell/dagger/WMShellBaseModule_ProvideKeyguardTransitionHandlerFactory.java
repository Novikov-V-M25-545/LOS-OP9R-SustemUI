package com.android.wm.shell.dagger;

import android.util.ArrayMap;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideKeyguardTransitionHandlerFactory implements Provider {
    public static KeyguardTransitionHandler provideKeyguardTransitionHandler(ShellInit shellInit, ShellController shellController, Transitions transitions, TaskStackListenerImpl taskStackListenerImpl, ShellExecutor shellExecutor, FocusTransitionObserver focusTransitionObserver) {
        KeyguardTransitionHandler keyguardTransitionHandler = new KeyguardTransitionHandler();
        keyguardTransitionHandler.mStartedTransitions = new ArrayMap();
        keyguardTransitionHandler.mExitTransition = null;
        keyguardTransitionHandler.mAppearTransition = null;
        keyguardTransitionHandler.mOccludeTransition = null;
        keyguardTransitionHandler.mOccludeByDreamTransition = null;
        keyguardTransitionHandler.mUnoccludeTransition = null;
        keyguardTransitionHandler.mKeyguardShowing = true;
        keyguardTransitionHandler.mTransitions = transitions;
        keyguardTransitionHandler.mShellController = shellController;
        keyguardTransitionHandler.mMainExecutor = shellExecutor;
        keyguardTransitionHandler.mTaskStackListener = taskStackListenerImpl;
        KeyguardTransitionHandler$$ExternalSyntheticLambda0 keyguardTransitionHandler$$ExternalSyntheticLambda0 = new KeyguardTransitionHandler$$ExternalSyntheticLambda0();
        keyguardTransitionHandler$$ExternalSyntheticLambda0.f$0 = keyguardTransitionHandler;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(keyguardTransitionHandler$$ExternalSyntheticLambda0, keyguardTransitionHandler);
        keyguardTransitionHandler.mFocusTransitionObserver = focusTransitionObserver;
        VarHandle.storeStoreFence();
        return keyguardTransitionHandler;
    }
}
