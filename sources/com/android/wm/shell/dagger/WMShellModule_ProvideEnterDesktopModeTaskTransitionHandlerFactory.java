package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideEnterDesktopModeTaskTransitionHandlerFactory implements Provider {
    public static EnterDesktopTaskTransitionHandler provideEnterDesktopModeTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker) {
        EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0();
        EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler = new EnterDesktopTaskTransitionHandler();
        enterDesktopTaskTransitionHandler.mPendingTransitionTokens = new ArrayList();
        enterDesktopTaskTransitionHandler.mContext = context;
        enterDesktopTaskTransitionHandler.mTransitions = transitions;
        enterDesktopTaskTransitionHandler.mInteractionJankMonitor = interactionJankMonitor;
        enterDesktopTaskTransitionHandler.mLatencyTracker = latencyTracker;
        enterDesktopTaskTransitionHandler.mTransactionSupplier = enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
        context.getResources().getInteger(R.integer.to_desktop_animation_duration_ms);
        VarHandle.storeStoreFence();
        return enterDesktopTaskTransitionHandler;
    }
}
