package com.android.wm.shell.pip;

import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.systemui.wmshell.WMShell;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface Pip {
    void addOnIsInPipStateChangedListener(Consumer consumer);

    void addPipExclusionBoundsChangeListener(Consumer consumer);

    void onSystemUiStateChanged(long j, boolean z);

    void removeOnIsInPipStateChangedListener(EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2);

    void removePipExclusionBoundsChangeListener(Consumer consumer);

    void showPictureInPictureMenu();

    default void registerPipTransitionCallback(WMShell.AnonymousClass7 anonymousClass7, Executor executor) {
    }
}
