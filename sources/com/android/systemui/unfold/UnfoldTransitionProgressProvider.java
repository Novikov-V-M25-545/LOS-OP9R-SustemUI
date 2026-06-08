package com.android.systemui.unfold;

import com.android.systemui.unfold.util.CallbackController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface UnfoldTransitionProgressProvider extends CallbackController {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransitionProgressListener {
        void onTransitionFinished();

        default void onTransitionFinishing() {
        }

        default void onTransitionStarted() {
        }

        default void onTransitionProgress(float f) {
        }
    }
}
