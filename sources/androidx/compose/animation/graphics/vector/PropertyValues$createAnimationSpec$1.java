package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PropertyValues$createAnimationSpec$1 implements Function3 {
    public /* synthetic */ int $overallDuration;
    public /* synthetic */ PropertyValues this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.animation.core.DurationBasedAnimationSpec] */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.animation.core.RepeatableSpec] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyframesSpec keyframesSpecKeyframes;
        Transition.Segment segment = (Transition.Segment) obj;
        Composer composer = (Composer) obj2;
        if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer, 431650961)) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.PropertyValues.createAnimationSpec.<anonymous> (Animator.kt:154)");
        }
        ArrayList arrayList = (ArrayList) this.this$0.timestamps;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Timestamp timestamp = (Timestamp) arrayList.get(i);
            Integer numValueOf = Integer.valueOf(timestamp.timeMillis);
            int i2 = timestamp.durationMillis;
            PropertyValuesHolder1D propertyValuesHolder1D = timestamp.holder;
            if (propertyValuesHolder1D instanceof PropertyValuesHolderFloat) {
                PropertyValuesHolderFloat$$ExternalSyntheticLambda0 propertyValuesHolderFloat$$ExternalSyntheticLambda0 = new PropertyValuesHolderFloat$$ExternalSyntheticLambda0();
                propertyValuesHolderFloat$$ExternalSyntheticLambda0.f$0 = i2;
                propertyValuesHolderFloat$$ExternalSyntheticLambda0.f$1 = (PropertyValuesHolderFloat) propertyValuesHolder1D;
                VarHandle.storeStoreFence();
                keyframesSpecKeyframes = AnimationSpecKt.keyframes(propertyValuesHolderFloat$$ExternalSyntheticLambda0);
            } else {
                if (!(propertyValuesHolder1D instanceof PropertyValuesHolderColor)) {
                    throw new RuntimeException("Unexpected value type: " + propertyValuesHolder1D);
                }
                PropertyValuesHolderColor$$ExternalSyntheticLambda0 propertyValuesHolderColor$$ExternalSyntheticLambda0 = new PropertyValuesHolderColor$$ExternalSyntheticLambda0();
                propertyValuesHolderColor$$ExternalSyntheticLambda0.f$0 = i2;
                propertyValuesHolderColor$$ExternalSyntheticLambda0.f$1 = (PropertyValuesHolderColor) propertyValuesHolder1D;
                VarHandle.storeStoreFence();
                keyframesSpecKeyframes = AnimationSpecKt.keyframes(propertyValuesHolderColor$$ExternalSyntheticLambda0);
            }
            Object objM14repeatable91I0pcU$default = keyframesSpecKeyframes;
            int i3 = timestamp.repeatCount;
            if (i3 != 0) {
                objM14repeatable91I0pcU$default = AnimationSpecKt.m14repeatable91I0pcU$default(i3 == -1 ? Integer.MAX_VALUE : i3 + 1, objM14repeatable91I0pcU$default, timestamp.repeatMode, 0L, 8);
            }
            arrayList2.add(new Pair(numValueOf, objM14repeatable91I0pcU$default));
        }
        CombinedSpec combinedSpec = new CombinedSpec();
        combinedSpec.specs = arrayList2;
        VarHandle.storeStoreFence();
        Object obj4 = combinedSpec;
        if (!((Boolean) segment.getTargetState()).booleanValue()) {
            int i4 = this.$overallDuration;
            ReversedSpec reversedSpec = new ReversedSpec();
            reversedSpec.spec = combinedSpec;
            reversedSpec.durationMillis = i4;
            VarHandle.storeStoreFence();
            obj4 = reversedSpec;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return obj4;
    }
}
