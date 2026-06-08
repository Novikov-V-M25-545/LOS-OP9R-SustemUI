package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.collection.IntObjectMapKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BounceableTileViewModel {
    public final Animatable animatableContainerBounce = new Animatable(Dp.m738boximpl(Dp.m739constructorimpl(0)), VectorConvertersKt.DpToVector, null, null, 12);
    public final Animatable animatableIconBounceScale = AnimatableKt.Animatable(1.0f, 0.01f);
    public final Animatable animatableTextBounceScale = AnimatableKt.Animatable(1.0f, 0.01f);
    public static final float BounceSize = Dp.m739constructorimpl(8);
    public static final CubicBezierEasing BounceStartEasing = new CubicBezierEasing(0.05f, 0.0f, 0.0f, 1.0f);
    public static final CubicBezierEasing BounceEndEasing = new CubicBezierEasing(1.0f, 0.0f, 0.95f, 1.0f);
    public static final float ContainerBounceAtRest = Dp.m739constructorimpl(0);

    public static Object animateBounce(Animatable animatable, Object obj, Object obj2, Continuation continuation) {
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = new KeyframesSpec.KeyframesSpecConfig();
        keyframesSpecConfig.durationMillis = 300;
        keyframesSpecConfig.keyframes = IntObjectMapKt.mutableIntObjectMapOf();
        keyframesSpecConfig.durationMillis = 334;
        keyframesSpecConfig.at(167, obj2).easing = BounceStartEasing;
        keyframesSpecConfig.at(334, obj).easing = BounceEndEasing;
        KeyframesSpec keyframesSpec = new KeyframesSpec();
        keyframesSpec.config = keyframesSpecConfig;
        VarHandle.storeStoreFence();
        Object objAnimateTo$default = Animatable.animateTo$default(animatable, obj, keyframesSpec, null, null, continuation, 12);
        return objAnimateTo$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objAnimateTo$default : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getBounce-D9Ej5fM, reason: not valid java name */
    public final float m2533getBounceD9Ej5fM() {
        return ((Dp) this.animatableContainerBounce.internalState.value$delegate.getValue()).value;
    }
}
