package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipTransition;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.shared.pip.PipFlags;
import dagger.internal.Provider;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PipModule_ProvidePipTransitionControllerFactory implements Provider {
    public static PipTransitionController providePipTransitionController(PipTransition pipTransition, com.android.wm.shell.pip2.phone.PipTransition pipTransition2) {
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        PipTransitionController pipTransitionController = pipTransition;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            pipTransitionController = pipTransition2;
        }
        pipTransitionController.getClass();
        return pipTransitionController;
    }
}
