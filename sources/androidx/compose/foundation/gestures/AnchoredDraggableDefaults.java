package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.TweenSpec;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnchoredDraggableDefaults {
    public static final DecayAnimationSpecImpl DecayAnimationSpec = null;
    public static final TweenSpec SnapAnimationSpec = AnimationSpecKt.tween$default(0, 0, null, 7);
    public static final AnchoredDraggableDefaults$$ExternalSyntheticLambda0 PositionalThreshold = new AnchoredDraggableDefaults$$ExternalSyntheticLambda0();

    static {
        Math.max(1.0E-7f, Math.abs(0.1f));
        Math.max(1.0E-4f, 1.0f);
        VarHandle.storeStoreFence();
        VarHandle.storeStoreFence();
    }
}
