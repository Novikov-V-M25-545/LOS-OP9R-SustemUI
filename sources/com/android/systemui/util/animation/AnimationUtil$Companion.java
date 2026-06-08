package com.android.systemui.util.animation;

import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AnimationUtil$Companion {
    public static long getFrames(int i) {
        if (i >= 0) {
            return MathKt.roundToLong((i * 1000.0f) / 60.0f);
        }
        throw new IllegalArgumentException("numFrames must be >= 0");
    }
}
