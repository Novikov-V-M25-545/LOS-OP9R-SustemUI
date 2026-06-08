package com.android.wm.shell.dagger;

import android.os.Handler;
import android.util.ArrayMap;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideFreeformTaskTransitionHandlerFactory implements Provider {
    public static FreeformTaskTransitionHandler provideFreeformTaskTransitionHandler(Transitions transitions, DisplayController displayController, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler) {
        FreeformTaskTransitionHandler freeformTaskTransitionHandler = new FreeformTaskTransitionHandler();
        freeformTaskTransitionHandler.mPendingTransitionTokens = new ArrayList();
        freeformTaskTransitionHandler.mAnimations = new ArrayMap();
        freeformTaskTransitionHandler.mTransitions = transitions;
        freeformTaskTransitionHandler.mDisplayController = displayController;
        freeformTaskTransitionHandler.mMainExecutor = shellExecutor;
        freeformTaskTransitionHandler.mAnimExecutor = shellExecutor2;
        freeformTaskTransitionHandler.mAnimHandler = handler;
        VarHandle.storeStoreFence();
        return freeformTaskTransitionHandler;
    }
}
