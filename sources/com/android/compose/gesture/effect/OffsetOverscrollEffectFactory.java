package com.android.compose.gesture.effect;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OffsetOverscrollEffectFactory implements OverscrollFactory {
    public CoroutineScope animationScope;
    public FiniteAnimationSpec animationSpec;

    @Override // androidx.compose.foundation.OverscrollFactory
    public final OverscrollEffect createOverscrollEffect() {
        return new OffsetOverscrollEffect(this.animationScope, this.animationSpec);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffsetOverscrollEffectFactory)) {
            return false;
        }
        OffsetOverscrollEffectFactory offsetOverscrollEffectFactory = (OffsetOverscrollEffectFactory) obj;
        return Intrinsics.areEqual(this.animationScope, offsetOverscrollEffectFactory.animationScope) && Intrinsics.areEqual(this.animationSpec, offsetOverscrollEffectFactory.animationSpec);
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + (this.animationScope.hashCode() * 31);
    }

    public final String toString() {
        return "OffsetOverscrollEffectFactory(animationScope=" + this.animationScope + ", animationSpec=" + this.animationSpec + ")";
    }
}
