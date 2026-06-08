package com.android.mechanics.spring;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MaterialSpringParametersKt {
    public static final long SpringParameters(FiniteAnimationSpec finiteAnimationSpec) {
        if (finiteAnimationSpec instanceof SpringSpec) {
            SpringSpec springSpec = (SpringSpec) finiteAnimationSpec;
            return SpringParametersKt.SpringParameters(springSpec.stiffness, springSpec.dampingRatio);
        }
        throw new IllegalStateException(("animationSpec is expected to be a SpringSpec, but is " + finiteAnimationSpec).toString());
    }
}
