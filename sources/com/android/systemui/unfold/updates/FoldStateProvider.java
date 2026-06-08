package com.android.systemui.unfold.updates;

import com.android.systemui.unfold.util.CallbackController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FoldStateProvider extends CallbackController {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface FoldUpdatesListener {
        default void onUnfoldedScreenAvailable() {
        }

        default void onFoldUpdate(int i) {
        }

        default void onHingeAngleUpdate(float f) {
        }
    }
}
