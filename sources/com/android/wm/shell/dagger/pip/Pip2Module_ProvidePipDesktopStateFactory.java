package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipDesktopStateFactory implements Provider {
    public static PipDesktopState providePipDesktopState(PipDisplayLayoutState pipDisplayLayoutState, RecentsTransitionHandler recentsTransitionHandler, Optional optional, Optional optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        PipDesktopState pipDesktopState = new PipDesktopState();
        pipDesktopState.pipDisplayLayoutState = pipDisplayLayoutState;
        pipDesktopState.desktopUserRepositoriesOptional = optional;
        pipDesktopState.dragToDesktopTransitionHandlerOptional = optional2;
        pipDesktopState.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        pipDesktopState.recentsTransitionState = 1;
        PipDesktopState.AnonymousClass1 anonymousClass1 = new PipDesktopState.AnonymousClass1();
        anonymousClass1.this$0 = pipDesktopState;
        VarHandle.storeStoreFence();
        recentsTransitionHandler.mStateListeners.add(anonymousClass1);
        VarHandle.storeStoreFence();
        return pipDesktopState;
    }
}
