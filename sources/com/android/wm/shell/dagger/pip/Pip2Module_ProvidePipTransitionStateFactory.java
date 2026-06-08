package com.android.wm.shell.dagger.pip;

import android.graphics.Rect;
import android.os.Handler;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipTransitionStateFactory implements Provider {
    public static PipTransitionState providePipTransitionState(Handler handler, PipDesktopState pipDesktopState) {
        PipTransitionState pipTransitionState = new PipTransitionState();
        pipTransitionState.mSwipePipToHomeAppBounds = new Rect();
        pipTransitionState.mInFixedRotation = false;
        pipTransitionState.mIsDisplayChangeScheduled = false;
        pipTransitionState.mCallbacks = new ArrayList();
        pipTransitionState.mMainHandler = handler;
        pipTransitionState.mPipDesktopState = pipDesktopState;
        VarHandle.storeStoreFence();
        return pipTransitionState;
    }
}
