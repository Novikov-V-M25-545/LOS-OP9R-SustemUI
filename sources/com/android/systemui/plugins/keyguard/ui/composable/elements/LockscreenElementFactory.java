package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.Key;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface LockscreenElementFactory {
    void LockscreenElement(LockscreenScope lockscreenScope, Key key, Modifier modifier, Composer composer, int i);
}
