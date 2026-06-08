package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SystemStatusAnimationCallback {
    default Animator onSystemEventAnimationBegin() {
        return null;
    }

    default Animator onSystemEventAnimationFinish(boolean z) {
        return null;
    }

    default void onHidePersistentDot() {
    }

    default void onSystemStatusAnimationTransitionToPersistentDot(String str) {
    }
}
