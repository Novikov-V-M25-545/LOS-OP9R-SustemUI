package com.android.wm.shell.dagger;

import android.animation.RectEvaluator;
import android.graphics.Rect;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideToggleResizeDesktopTaskTransitionHandlerFactory implements Provider {
    public static ToggleResizeDesktopTaskTransitionHandler provideToggleResizeDesktopTaskTransitionHandler(Transitions transitions, InteractionJankMonitor interactionJankMonitor) {
        ToggleResizeDesktopTaskTransitionHandler.AnonymousClass1 anonymousClass1 = ToggleResizeDesktopTaskTransitionHandler.AnonymousClass1.INSTANCE;
        ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler = new ToggleResizeDesktopTaskTransitionHandler();
        toggleResizeDesktopTaskTransitionHandler.transitions = transitions;
        toggleResizeDesktopTaskTransitionHandler.interactionJankMonitor = interactionJankMonitor;
        toggleResizeDesktopTaskTransitionHandler.rectEvaluator = new RectEvaluator(new Rect());
        VarHandle.storeStoreFence();
        return toggleResizeDesktopTaskTransitionHandler;
    }
}
