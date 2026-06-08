package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ColorPropertyValues extends PropertyValues {
    @Override // androidx.compose.animation.graphics.vector.PropertyValues
    public final State createState(Transition transition, String str, int i, Composer composer, int i2) {
        Object currentState;
        composer.startReplaceGroup(-2133734837);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.ColorPropertyValues.createState (Animator.kt:200)");
        }
        PropertyValues$createAnimationSpec$1 propertyValues$createAnimationSpec$1 = new PropertyValues$createAnimationSpec$1();
        propertyValues$createAnimationSpec$1.this$0 = this;
        propertyValues$createAnimationSpec$1.$overallDuration = i;
        VarHandle.storeStoreFence();
        int i3 = (i2 & 14) | ((i2 << 3) & 896);
        boolean zBooleanValue = ((Boolean) transition.targetState$delegate.getValue()).booleanValue();
        composer.startReplaceGroup(1880460593);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.ColorPropertyValues.createState.<anonymous> (Animator.kt:205)");
        }
        long j = zBooleanValue ? ((Color) ((Keyframe) CollectionsKt.last(((PropertyValuesHolderColor) ((Timestamp) CollectionsKt.last(this.timestamps)).holder).animatorKeyframes)).value).value : ((Color) ((Keyframe) CollectionsKt.first(((PropertyValuesHolderColor) ((Timestamp) CollectionsKt.first(this.timestamps)).holder).animatorKeyframes)).value).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        ColorSpace colorSpaceM439getColorSpaceimpl = Color.m439getColorSpaceimpl(j);
        boolean zChanged = composer.changed(colorSpaceM439getColorSpaceimpl);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = (TwoWayConverterImpl) ColorVectorConverterKt.ColorToVector.invoke(colorSpaceM439getColorSpaceimpl);
            composer.updateRememberedValue(objRememberedValue);
        }
        TwoWayConverterImpl twoWayConverterImpl = (TwoWayConverterImpl) objRememberedValue;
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
        boolean zBooleanValue2 = ((Boolean) currentState).booleanValue();
        composer.startReplaceGroup(1880460593);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.ColorPropertyValues.createState.<anonymous> (Animator.kt:205)");
        }
        long j2 = zBooleanValue2 ? ((Color) ((Keyframe) CollectionsKt.last(((PropertyValuesHolderColor) ((Timestamp) CollectionsKt.last(this.timestamps)).holder).animatorKeyframes)).value).value : ((Color) ((Keyframe) CollectionsKt.first(((PropertyValuesHolderColor) ((Timestamp) CollectionsKt.first(this.timestamps)).holder).animatorKeyframes)).value).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Color colorM434boximpl = Color.m434boximpl(j2);
        int i5 = i4 & 14;
        int i6 = i5 ^ 6;
        boolean z2 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            ColorPropertyValues$createState$$inlined$animateColor$1 colorPropertyValues$createState$$inlined$animateColor$1 = new ColorPropertyValues$createState$$inlined$animateColor$1(0);
            colorPropertyValues$createState$$inlined$animateColor$1.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(colorPropertyValues$createState$$inlined$animateColor$1);
            composer.updateRememberedValue(objRememberedValue2);
        }
        boolean zBooleanValue3 = ((Boolean) ((State) objRememberedValue2).getValue()).booleanValue();
        composer.startReplaceGroup(1880460593);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.ColorPropertyValues.createState.<anonymous> (Animator.kt:205)");
        }
        long j3 = zBooleanValue3 ? ((Color) ((Keyframe) CollectionsKt.last(((PropertyValuesHolderColor) ((Timestamp) CollectionsKt.last(this.timestamps)).holder).animatorKeyframes)).value).value : ((Color) ((Keyframe) CollectionsKt.first(((PropertyValuesHolderColor) ((Timestamp) CollectionsKt.first(this.timestamps)).holder).animatorKeyframes)).value).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Color colorM434boximpl2 = Color.m434boximpl(j3);
        boolean z3 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue3 = composer.rememberedValue();
        if (z3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
            ColorPropertyValues$createState$$inlined$animateColor$1 colorPropertyValues$createState$$inlined$animateColor$12 = new ColorPropertyValues$createState$$inlined$animateColor$1(1);
            colorPropertyValues$createState$$inlined$animateColor$12.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue3 = SnapshotStateKt.derivedStateOf(colorPropertyValues$createState$$inlined$animateColor$12);
            composer.updateRememberedValue(objRememberedValue3);
        }
        Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transition, colorM434boximpl, colorM434boximpl2, (FiniteAnimationSpec) propertyValues$createAnimationSpec$1.invoke(((State) objRememberedValue3).getValue(), composer, 0), twoWayConverterImpl, composer, i5 | ((i4 << 6) & 458752));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return transitionAnimationStateCreateTransitionAnimation;
    }
}
