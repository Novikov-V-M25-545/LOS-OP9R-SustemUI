package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.interaction.DragInteraction$Stop;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SliderKt$debouncedValueState$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableLongState $debounceStartTimestamp$delegate;
    final /* synthetic */ MutableFloatState $debouncedValue$delegate;
    final /* synthetic */ InteractionSource $interactionSource;
    final /* synthetic */ SliderState $sliderState;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.volume.ui.compose.slider.SliderKt$debouncedValueState$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ MutableLongState $debounceStartTimestamp$delegate;
        public /* synthetic */ MutableFloatState $debouncedValue$delegate;
        public /* synthetic */ SliderState $sliderState;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            if (((Interaction) obj) instanceof DragInteraction$Stop) {
                MutableLongState mutableLongState = this.$debounceStartTimestamp$delegate;
                long jCurrentTimeMillis = System.currentTimeMillis();
                SpringSpec springSpec = SliderKt.DefaultAnimationSpec;
                ((ParcelableSnapshotMutableLongState) mutableLongState).setLongValue(jCurrentTimeMillis);
                ((ParcelableSnapshotMutableFloatState) this.$debouncedValue$delegate).setFloatValue(this.$sliderState.valueState$delegate.getFloatValue());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$debouncedValueState$1$1(InteractionSource interactionSource, SliderState sliderState, MutableLongState mutableLongState, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$interactionSource = interactionSource;
        this.$sliderState = sliderState;
        this.$debounceStartTimestamp$delegate = mutableLongState;
        this.$debouncedValue$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$debouncedValueState$1$1(this.$interactionSource, this.$sliderState, this.$debounceStartTimestamp$delegate, this.$debouncedValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderKt$debouncedValueState$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) this.$interactionSource).interactions;
        SliderState sliderState = this.$sliderState;
        MutableLongState mutableLongState = this.$debounceStartTimestamp$delegate;
        MutableFloatState mutableFloatState = this.$debouncedValue$delegate;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$sliderState = sliderState;
        anonymousClass1.$debounceStartTimestamp$delegate = mutableLongState;
        anonymousClass1.$debouncedValue$delegate = mutableFloatState;
        VarHandle.storeStoreFence();
        this.label = 1;
        sharedFlowImpl.collect(anonymousClass1, this);
        return coroutineSingletons;
    }
}
