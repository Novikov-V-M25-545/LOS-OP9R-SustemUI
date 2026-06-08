package com.android.wm.shell.shared;

import android.window.RemoteTransition;
import android.window.TransitionFilter;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ShellTransitions {
    default void unregisterRemote(RemoteTransition remoteTransition) {
    }

    default void unsetFocusTransitionListener(FocusTransitionListener focusTransitionListener) {
    }

    default void registerRemote(TransitionFilter transitionFilter, RemoteTransition remoteTransition) {
    }

    default void registerRemoteForTakeover(TransitionFilter transitionFilter, RemoteTransition remoteTransition) {
    }

    default void setFocusTransitionListener(FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1 focusedDisplayRepositoryImpl$focusTransitionData$1$listener$1, Executor executor) {
    }
}
