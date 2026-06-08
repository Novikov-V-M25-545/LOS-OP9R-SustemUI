package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.RemoteTransition;
import com.android.wm.shell.shared.IFocusTransitionListener$Stub$Proxy;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Transitions) obj).mRemoteTransitionHandler.removeFiltered((RemoteTransition) obj2);
                break;
            case 1:
                ((SurfaceControl[]) obj2)[0] = ((Transitions) obj).mOrganizer.mHomeTaskOverlayContainer;
                break;
            default:
                IFocusTransitionListener$Stub$Proxy iFocusTransitionListener$Stub$Proxy = (IFocusTransitionListener$Stub$Proxy) obj2;
                FocusTransitionObserver focusTransitionObserver = ((Transitions) obj).mFocusTransitionObserver;
                focusTransitionObserver.getClass();
                if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
                    focusTransitionObserver.mRemoteListener = iFocusTransitionListener$Stub$Proxy;
                    focusTransitionObserver.notifyFocusedDisplayChangedToRemote();
                    break;
                }
                break;
        }
    }
}
