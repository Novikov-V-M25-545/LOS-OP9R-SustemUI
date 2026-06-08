package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ MutableTransitionState f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ Transition.TransitionAnimationState f$3;
    public /* synthetic */ Transition.TransitionAnimationState f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.f$1.targetState$delegate;
        MutableState mutableState = this.f$2;
        Transition.TransitionAnimationState transitionAnimationState = this.f$3;
        Transition.TransitionAnimationState transitionAnimationState2 = this.f$4;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        float fFloatValue = 0.8f;
        float fFloatValue2 = 1.0f;
        reusableGraphicsLayerScope.setScaleX(!z ? ((Number) transitionAnimationState.value$delegate.getValue()).floatValue() : ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() ? 1.0f : 0.8f);
        if (!z) {
            fFloatValue = ((Number) transitionAnimationState.value$delegate.getValue()).floatValue();
        } else if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
            fFloatValue = 1.0f;
        }
        reusableGraphicsLayerScope.setScaleY(fFloatValue);
        if (!z) {
            fFloatValue2 = ((Number) transitionAnimationState2.value$delegate.getValue()).floatValue();
        } else if (!((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
            fFloatValue2 = 0.0f;
        }
        reusableGraphicsLayerScope.setAlpha(fFloatValue2);
        reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(((TransformOrigin) mutableState.getValue()).packedValue);
        return Unit.INSTANCE;
    }
}
