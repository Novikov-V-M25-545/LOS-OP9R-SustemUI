package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Animatable f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ ParcelableSnapshotMutableFloatState f$3;
    public /* synthetic */ AnimationSpec f$4;
    public /* synthetic */ Haptics f$5;
    public /* synthetic */ SliderHapticsViewModel f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderState sliderState = this.f$0;
        Animatable animatable = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.f$3;
        AnimationSpec animationSpec = this.f$4;
        Haptics haptics = this.f$5;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$6;
        if (!((Boolean) sliderState.isDragging$delegate.getValue()).booleanValue() && ((Number) animatable.targetValue$delegate.getValue()).floatValue() != parcelableSnapshotMutableFloatState.getFloatValue() && sliderState.valueState$delegate.getFloatValue() != parcelableSnapshotMutableFloatState.getFloatValue()) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, "Slider#animateValue", null, null, new SliderKt$Slider$4$1$1(animatable, sliderState, animationSpec, parcelableSnapshotMutableFloatState, haptics, sliderHapticsViewModel, null), 6);
        }
        return Unit.INSTANCE;
    }
}
