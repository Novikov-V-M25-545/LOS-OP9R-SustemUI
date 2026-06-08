package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.ExitDesktopTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideExitDesktopTaskTransitionHandlerFactory implements Provider {
    public static ExitDesktopTaskTransitionHandler provideExitDesktopTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, Handler handler, DisplayController displayController) {
        EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0();
        ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler = new ExitDesktopTaskTransitionHandler();
        exitDesktopTaskTransitionHandler.mPendingTransitionTokens = new ArrayList();
        exitDesktopTaskTransitionHandler.mTransitions = transitions;
        exitDesktopTaskTransitionHandler.mTransactionSupplier = enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
        exitDesktopTaskTransitionHandler.mContext = context;
        exitDesktopTaskTransitionHandler.mInteractionJankMonitor = interactionJankMonitor;
        exitDesktopTaskTransitionHandler.mLatencyTracker = LatencyTracker.getInstance(context);
        exitDesktopTaskTransitionHandler.mHandler = handler;
        exitDesktopTaskTransitionHandler.mDisplayController = displayController;
        VarHandle.storeStoreFence();
        return exitDesktopTaskTransitionHandler;
    }
}
