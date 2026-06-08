package com.android.compose.animation.scene;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransitionBuilderImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionBuilderImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TweenSpec tweenSpec = this.f$0.spec;
        if (tweenSpec != null) {
            return Integer.valueOf(tweenSpec.vectorize(VectorConvertersKt.FloatToVector).getDurationMillis());
        }
        throw new IllegalStateException("timestampRange {} can only be used with a DurationBasedAnimationSpec");
    }
}
