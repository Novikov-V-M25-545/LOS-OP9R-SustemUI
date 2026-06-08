package androidx.compose.animation.core;

import androidx.collection.IntObjectMapKt;
import androidx.compose.animation.core.KeyframesSpec;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationSpecKt {
    /* JADX INFO: renamed from: infiniteRepeatable-9IiC70o$default, reason: not valid java name */
    public static InfiniteRepeatableSpec m13infiniteRepeatable9IiC70o$default(DurationBasedAnimationSpec durationBasedAnimationSpec, RepeatMode repeatMode, long j, int i) {
        if ((i & 2) != 0) {
            repeatMode = RepeatMode.Restart;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        InfiniteRepeatableSpec infiniteRepeatableSpec = new InfiniteRepeatableSpec();
        infiniteRepeatableSpec.animation = durationBasedAnimationSpec;
        infiniteRepeatableSpec.repeatMode = repeatMode;
        infiniteRepeatableSpec.initialStartOffset = j;
        VarHandle.storeStoreFence();
        return infiniteRepeatableSpec;
    }

    public static final KeyframesSpec keyframes(Function1 function1) {
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = new KeyframesSpec.KeyframesSpecConfig();
        keyframesSpecConfig.durationMillis = 300;
        keyframesSpecConfig.keyframes = IntObjectMapKt.mutableIntObjectMapOf();
        function1.invoke(keyframesSpecConfig);
        KeyframesSpec keyframesSpec = new KeyframesSpec();
        keyframesSpec.config = keyframesSpecConfig;
        VarHandle.storeStoreFence();
        return keyframesSpec;
    }

    /* JADX INFO: renamed from: repeatable-91I0pcU$default, reason: not valid java name */
    public static RepeatableSpec m14repeatable91I0pcU$default(int i, DurationBasedAnimationSpec durationBasedAnimationSpec, RepeatMode repeatMode, long j, int i2) {
        if ((i2 & 4) != 0) {
            repeatMode = RepeatMode.Restart;
        }
        if ((i2 & 8) != 0) {
            j = 0;
        }
        RepeatableSpec repeatableSpec = new RepeatableSpec();
        repeatableSpec.iterations = i;
        repeatableSpec.animation = durationBasedAnimationSpec;
        repeatableSpec.repeatMode = repeatMode;
        repeatableSpec.initialStartOffset = j;
        VarHandle.storeStoreFence();
        return repeatableSpec;
    }

    public static SnapSpec snap$default() {
        return new SnapSpec(0);
    }

    public static SpringSpec spring$default(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new SpringSpec(f, f2, obj);
    }

    public static TweenSpec tween$default(int i, int i2, Easing easing, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            easing = EasingKt.FastOutSlowInEasing;
        }
        return new TweenSpec(i, i2, easing);
    }
}
