package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopModeDragAndDropTransitionHandlerFactory implements Provider {
    public static DesktopModeDragAndDropTransitionHandler provideDesktopModeDragAndDropTransitionHandler(Transitions transitions, DesktopModeDragAndDropAnimatorHelper desktopModeDragAndDropAnimatorHelper) {
        DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler = new DesktopModeDragAndDropTransitionHandler();
        desktopModeDragAndDropTransitionHandler.transitions = transitions;
        desktopModeDragAndDropTransitionHandler.animatorHelper = desktopModeDragAndDropAnimatorHelper;
        desktopModeDragAndDropTransitionHandler.pendingTransitionTokens = new ArrayList();
        VarHandle.storeStoreFence();
        return desktopModeDragAndDropTransitionHandler;
    }
}
