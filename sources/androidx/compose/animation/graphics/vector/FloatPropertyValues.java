package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FloatPropertyValues extends PropertyValues {
    @Override // androidx.compose.animation.graphics.vector.PropertyValues
    public final State createState(Transition transition, String str, int i, Composer composer, int i2) {
        Object currentState;
        composer.startReplaceGroup(2006928772);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.FloatPropertyValues.createState (Animator.kt:172)");
        }
        PropertyValues$createAnimationSpec$1 propertyValues$createAnimationSpec$1 = new PropertyValues$createAnimationSpec$1();
        propertyValues$createAnimationSpec$1.this$0 = this;
        propertyValues$createAnimationSpec$1.$overallDuration = i;
        VarHandle.storeStoreFence();
        int i3 = (i2 & 14) | ((i2 << 3) & 896);
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        int i4 = ((i3 << 3) & 7168) | (i3 & 14);
        if (transition.isSeeking()) {
            composer.startReplaceGroup(1666853325);
            composer.endReplaceGroup();
            currentState = transition.getCurrentState();
        } else {
            composer.startReplaceGroup(1666599280);
            boolean z = (((i4 & 14) ^ 6) > 4 && composer.changed(transition)) || (i4 & 6) == 4;
            currentState = composer.rememberedValue();
            if (z || currentState == Composer.Companion.getEmpty()) {
                Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    Object currentState2 = transition.getCurrentState();
                    Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    composer.updateRememberedValue(currentState2);
                    currentState = currentState2;
                } catch (Throwable th) {
                    Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            composer.endReplaceGroup();
        }
        boolean zBooleanValue = ((Boolean) currentState).booleanValue();
        composer.startReplaceGroup(-1743438372);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.FloatPropertyValues.createState.<anonymous> (Animator.kt:177)");
        }
        float fFloatValue = zBooleanValue ? ((Number) ((Keyframe) CollectionsKt.last(((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt.last(this.timestamps)).holder).animatorKeyframes)).value).floatValue() : ((Number) ((Keyframe) CollectionsKt.first(((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt.first(this.timestamps)).holder).animatorKeyframes)).value).floatValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf = Float.valueOf(fFloatValue);
        int i5 = i4 & 14;
        int i6 = i5 ^ 6;
        boolean z2 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            FloatPropertyValues$createState$$inlined$animateFloat$1 floatPropertyValues$createState$$inlined$animateFloat$1 = new FloatPropertyValues$createState$$inlined$animateFloat$1(0);
            floatPropertyValues$createState$$inlined$animateFloat$1.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue = SnapshotStateKt.derivedStateOf(floatPropertyValues$createState$$inlined$animateFloat$1);
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue2 = ((Boolean) ((State) objRememberedValue).getValue()).booleanValue();
        composer.startReplaceGroup(-1743438372);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.FloatPropertyValues.createState.<anonymous> (Animator.kt:177)");
        }
        float fFloatValue2 = zBooleanValue2 ? ((Number) ((Keyframe) CollectionsKt.last(((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt.last(this.timestamps)).holder).animatorKeyframes)).value).floatValue() : ((Number) ((Keyframe) CollectionsKt.first(((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt.first(this.timestamps)).holder).animatorKeyframes)).value).floatValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf2 = Float.valueOf(fFloatValue2);
        boolean z3 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            FloatPropertyValues$createState$$inlined$animateFloat$1 floatPropertyValues$createState$$inlined$animateFloat$12 = new FloatPropertyValues$createState$$inlined$animateFloat$1(1);
            floatPropertyValues$createState$$inlined$animateFloat$12.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(floatPropertyValues$createState$$inlined$animateFloat$12);
            composer.updateRememberedValue(objRememberedValue2);
        }
        Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transition, fValueOf, fValueOf2, (FiniteAnimationSpec) propertyValues$createAnimationSpec$1.invoke(((State) objRememberedValue2).getValue(), composer, 0), twoWayConverterImpl, composer, i5 | (458752 & (i4 << 6)));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return transitionAnimationStateCreateTransitionAnimation;
    }
}
