package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.MovableElementKey;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MovableLockscreenElement extends BaseLockscreenElement {
    void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i);

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    MovableElementKey getKey();
}
