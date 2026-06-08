package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationSpecs {
    public static final TweenSpec IconAppearSpec = AnimationSpecKt.tween$default(100, 33, null, 4);
    public static final TweenSpec IconDisappearSpec = AnimationSpecKt.tween$default(50, 0, null, 6);
}
