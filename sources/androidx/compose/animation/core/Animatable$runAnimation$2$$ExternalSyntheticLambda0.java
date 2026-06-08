package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Animatable$runAnimation$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ AnimationState f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Ref$BooleanRef f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        AnimationState animationState = this.f$1;
        Function1 function1 = this.f$2;
        Ref$BooleanRef ref$BooleanRef = this.f$3;
        AnimationScope animationScope = (AnimationScope) obj;
        SuspendAnimationKt.updateState(animationScope, animatable.internalState);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.value$delegate;
        Object objClampToBounds = animatable.clampToBounds(parcelableSnapshotMutableState.getValue());
        if (!Intrinsics.areEqual(objClampToBounds, parcelableSnapshotMutableState.getValue())) {
            animatable.internalState.value$delegate.setValue(objClampToBounds);
            animationState.value$delegate.setValue(objClampToBounds);
            if (function1 != null) {
                function1.invoke(animatable);
            }
            animationScope.cancelAnimation();
            ref$BooleanRef.element = true;
        } else if (function1 != null) {
            function1.invoke(animatable);
        }
        return Unit.INSTANCE;
    }
}
