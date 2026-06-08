package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.PipUiStateChangeController;
import com.android.wm.shell.pip2.phone.PipUiStateChangeController$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipUiStateChangeControllerFactory implements Provider {
    public static PipUiStateChangeController providePipUiStateChangeController(PipTransitionState pipTransitionState) {
        PipUiStateChangeController pipUiStateChangeController = new PipUiStateChangeController();
        pipUiStateChangeController.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(pipUiStateChangeController);
        pipUiStateChangeController.mPictureInPictureUiStateConsumer = new PipUiStateChangeController$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        return pipUiStateChangeController;
    }
}
