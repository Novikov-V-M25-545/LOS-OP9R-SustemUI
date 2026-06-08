package com.android.compose.animation.scene;

import androidx.compose.ui.input.pointer.PointerInputChange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PassthroughSwipeDetector implements SwipeDetector {
    @Override // com.android.compose.animation.scene.SwipeDetector
    public final boolean detectSwipe(PointerInputChange pointerInputChange) {
        return true;
    }
}
