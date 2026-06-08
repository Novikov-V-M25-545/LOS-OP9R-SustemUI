package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.FloatState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SliderKt$Slider$4$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ AnimationSpec $animationSpec;
    final /* synthetic */ FloatState $debouncedValue$delegate;
    final /* synthetic */ Haptics $haptics;
    final /* synthetic */ SliderHapticsViewModel $hapticsViewModel;
    final /* synthetic */ SliderState $sliderState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$4$1$1(Animatable animatable, SliderState sliderState, AnimationSpec animationSpec, FloatState floatState, Haptics haptics, SliderHapticsViewModel sliderHapticsViewModel, Continuation continuation) {
        super(2, continuation);
        this.$animatable = animatable;
        this.$sliderState = sliderState;
        this.$animationSpec = animationSpec;
        this.$debouncedValue$delegate = floatState;
        this.$haptics = haptics;
        this.$hapticsViewModel = sliderHapticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$Slider$4$1$1(this.$animatable, this.$sliderState, this.$animationSpec, this.$debouncedValue$delegate, this.$haptics, this.$hapticsViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderKt$Slider$4$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, null, r7, r10, 4) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L70
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L18:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3f
        L1c:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.animation.core.Animatable r11 = r10.$animatable
            boolean r11 = r11.isRunning()
            if (r11 != 0) goto L3f
            androidx.compose.animation.core.Animatable r11 = r10.$animatable
            androidx.compose.material3.SliderState r1 = r10.$sliderState
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r1 = r1.valueState$delegate
            float r1 = r1.getFloatValue()
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r1)
            r10.label = r3
            java.lang.Object r11 = r11.snapTo(r4, r10)
            if (r11 != r0) goto L3f
            goto L6f
        L3f:
            androidx.compose.animation.core.Animatable r3 = r10.$animatable
            androidx.compose.runtime.FloatState r11 = r10.$debouncedValue$delegate
            androidx.compose.animation.core.SpringSpec r1 = com.android.systemui.volume.ui.compose.slider.SliderKt.DefaultAnimationSpec
            float r11 = r11.getFloatValue()
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r11)
            androidx.compose.animation.core.AnimationSpec r5 = r10.$animationSpec
            androidx.compose.material3.SliderState r11 = r10.$sliderState
            com.android.systemui.volume.ui.compose.slider.Haptics r1 = r10.$haptics
            com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel r6 = r10.$hapticsViewModel
            com.android.systemui.volume.ui.compose.slider.SliderKt$Slider$4$1$1$$ExternalSyntheticLambda0 r7 = new com.android.systemui.volume.ui.compose.slider.SliderKt$Slider$4$1$1$$ExternalSyntheticLambda0
            r7.<init>()
            r7.f$0 = r11
            r7.f$1 = r1
            r7.f$2 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.label = r2
            r6 = 0
            r9 = 4
            r8 = r10
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L70
        L6f:
            return r0
        L70:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.ui.compose.slider.SliderKt$Slider$4$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
