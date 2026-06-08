package com.android.mechanics.view;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewMotionValue implements DisposableHandle {
    public ImperativeComputations impl;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        ImperativeComputations imperativeComputations = this.impl;
        if (!imperativeComputations.isActive) {
            throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ViewMotionValue[", imperativeComputations.label, "] is already disposed").toString());
        }
        if (imperativeComputations.animationFrameDriver.isRunning()) {
            imperativeComputations.animationFrameDriver.pause();
        }
        imperativeComputations.animationFrameDriver.end();
        imperativeComputations.isActive = false;
        imperativeComputations.listeners.clear();
    }
}
