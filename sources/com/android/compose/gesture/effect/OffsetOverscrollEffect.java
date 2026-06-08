package com.android.compose.gesture.effect;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OffsetOverscrollEffect extends BaseContentOverscrollEffect {
    public static final float MaxDistance = Dp.m739constructorimpl(400);
    public final OffsetOverscrollEffect$node$1 node;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static int computeOffset(Density density, float f) {
            float fMo58toPx0680j_4 = density.mo58toPx0680j_4(OffsetOverscrollEffect.MaxDistance);
            ProgressConverter.Companion.getClass();
            return MathKt.roundToInt(0.2f * ((float) Math.tanh((f / fMo58toPx0680j_4) / 0.6f)) * fMo58toPx0680j_4);
        }
    }

    public OffsetOverscrollEffect(CoroutineScope coroutineScope, FiniteAnimationSpec finiteAnimationSpec) {
        this.animationScope = coroutineScope;
        this.animationSpec = finiteAnimationSpec;
        this.animatable = AnimatableKt.Animatable(0.0f, 0.01f);
        this.node = new OffsetOverscrollEffect$node$1(this);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final DelegatableNode getNode() {
        return this.node;
    }
}
