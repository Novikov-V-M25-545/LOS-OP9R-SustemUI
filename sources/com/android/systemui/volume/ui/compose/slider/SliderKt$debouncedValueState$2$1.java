package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SliderKt$debouncedValueState$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $debounceDuration;
    final /* synthetic */ float $incomingValue;
    final /* synthetic */ boolean $shouldDebounce;
    final /* synthetic */ MutableFloatState $valueState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$debouncedValueState$2$1(boolean z, long j, MutableFloatState mutableFloatState, float f, Continuation continuation) {
        super(2, continuation);
        this.$shouldDebounce = z;
        this.$debounceDuration = j;
        this.$valueState = mutableFloatState;
        this.$incomingValue = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$debouncedValueState$2$1(this.$shouldDebounce, this.$debounceDuration, this.$valueState, this.$incomingValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderKt$debouncedValueState$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$shouldDebounce) {
                long j = this.$debounceDuration;
                this.label = 1;
                if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((ParcelableSnapshotMutableFloatState) this.$valueState).setFloatValue(this.$incomingValue);
        return Unit.INSTANCE;
    }
}
