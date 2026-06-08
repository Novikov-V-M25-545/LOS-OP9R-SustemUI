package com.android.wm.shell.dagger;

import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.DefaultMixedHandler$$ExternalSyntheticLambda3;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideMixedTransitionHandlerFactory implements Provider {
    public static DefaultMixedHandler provideMixedTransitionHandler(ShellInit shellInit, Optional optional, PipTransitionController pipTransitionController, Optional optional2, KeyguardTransitionHandler keyguardTransitionHandler, Optional optional3, Optional optional4, Optional optional5, BubbleTransitions bubbleTransitions, Transitions transitions) {
        DefaultMixedHandler defaultMixedHandler = new DefaultMixedHandler();
        defaultMixedHandler.mActiveTransitions = new ArrayList();
        defaultMixedHandler.mPlayer = transitions;
        defaultMixedHandler.mKeyguardHandler = keyguardTransitionHandler;
        if (pipTransitionController == null || !optional.isPresent()) {
            VarHandle.storeStoreFence();
            return defaultMixedHandler;
        }
        DefaultMixedHandler$$ExternalSyntheticLambda3 defaultMixedHandler$$ExternalSyntheticLambda3 = new DefaultMixedHandler$$ExternalSyntheticLambda3();
        defaultMixedHandler$$ExternalSyntheticLambda3.f$0 = defaultMixedHandler;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$1 = pipTransitionController;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$2 = optional;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$3 = optional2;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$4 = optional3;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$5 = optional4;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$6 = optional5;
        defaultMixedHandler$$ExternalSyntheticLambda3.f$7 = bubbleTransitions;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(defaultMixedHandler$$ExternalSyntheticLambda3, defaultMixedHandler);
        VarHandle.storeStoreFence();
        return defaultMixedHandler;
    }
}
