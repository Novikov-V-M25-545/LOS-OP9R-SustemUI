package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SliderKt$rememberViewModel$1$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SliderHapticsViewModel $hapticsViewModel;
    final /* synthetic */ MutableFloatState $lastValue$delegate;
    final /* synthetic */ float $value;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$rememberViewModel$1$2$1$1(float f, SliderHapticsViewModel sliderHapticsViewModel, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$value = f;
        this.$hapticsViewModel = sliderHapticsViewModel;
        this.$lastValue$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$rememberViewModel$1$2$1$1(this.$value, this.$hapticsViewModel, this.$lastValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderKt$rememberViewModel$1$2$1$1 sliderKt$rememberViewModel$1$2$1$1 = (SliderKt$rememberViewModel$1$2$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        sliderKt$rememberViewModel$1$2$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        float fRint = (float) Math.rint(this.$value);
        MutableFloatState mutableFloatState = this.$lastValue$delegate;
        SpringSpec springSpec = SliderKt.DefaultAnimationSpec;
        if (fRint != ((ParcelableSnapshotMutableFloatState) mutableFloatState).getFloatValue()) {
            ((ParcelableSnapshotMutableFloatState) this.$lastValue$delegate).setFloatValue(fRint);
            this.$hapticsViewModel.onValueChange(fRint);
        }
        return Unit.INSTANCE;
    }
}
