package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderState implements DraggableState {
    public final SliderState$dragScope$1 dragScope;
    public final SliderState$$ExternalSyntheticLambda0 gestureEndAction;
    public final ParcelableSnapshotMutableState isDragging$delegate;
    public boolean isRtl;
    public Function1 onValueChange;
    public Function0 onValueChangeFinished;
    public Orientation orientation;
    public final ParcelableSnapshotMutableFloatState pressOffset$delegate;
    public final ParcelableSnapshotMutableFloatState rawOffset$delegate;
    public boolean reverseVerticalDirection;
    public final MutatorMutex scrollMutex;
    public final boolean shouldAutoSnap = true;
    public final int steps;
    public final ParcelableSnapshotMutableIntState thumbHeight$delegate;
    public final ParcelableSnapshotMutableIntState thumbWidth$delegate;
    public final float[] tickFractions;
    public final ParcelableSnapshotMutableIntState totalHeight$delegate;
    public final ParcelableSnapshotMutableIntState totalWidth$delegate;
    public final ClosedFloatingPointRange valueRange;
    public final ParcelableSnapshotMutableFloatState valueState$delegate;

    /* JADX INFO: renamed from: androidx.compose.material3.SliderState$drag$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ MutatePriority $dragPriority;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$dragPriority = mutatePriority;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SliderState.this.new AnonymousClass2(this.$dragPriority, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SliderState.this.isDragging$delegate.setValue(Boolean.TRUE);
                SliderState sliderState = SliderState.this;
                MutatorMutex mutatorMutex = sliderState.scrollMutex;
                SliderState$dragScope$1 sliderState$dragScope$1 = sliderState.dragScope;
                MutatePriority mutatePriority = this.$dragPriority;
                Function2 function2 = this.$block;
                this.label = 1;
                if (mutatorMutex.mutateWith(sliderState$dragScope$1, mutatePriority, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SliderState.this.isDragging$delegate.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        }
    }

    public SliderState(float f, int i, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        float[] fArr;
        this.steps = i;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.valueState$delegate = new ParcelableSnapshotMutableFloatState(f);
        float f2 = SliderKt.TrackHeight;
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.tickFractions = fArr;
        this.totalWidth$delegate = new ParcelableSnapshotMutableIntState(0);
        this.totalHeight$delegate = new ParcelableSnapshotMutableIntState(0);
        this.thumbWidth$delegate = new ParcelableSnapshotMutableIntState(0);
        this.thumbHeight$delegate = new ParcelableSnapshotMutableIntState(0);
        this.orientation = Orientation.Horizontal;
        this.isDragging$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        SliderState$$ExternalSyntheticLambda0 sliderState$$ExternalSyntheticLambda0 = new SliderState$$ExternalSyntheticLambda0();
        sliderState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.gestureEndAction = sliderState$$ExternalSyntheticLambda0;
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) this.valueRange;
        float f3 = closedFloatRange._start;
        float f4 = closedFloatRange._endInclusive - f3;
        this.rawOffset$delegate = new ParcelableSnapshotMutableFloatState(MathHelpersKt.lerp(0.0f, 0.0f, RangesKt.coerceIn(f4 == 0.0f ? 0.0f : (f - f3) / f4, 0.0f, 1.0f)));
        this.pressOffset$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
        SliderState$dragScope$1 sliderState$dragScope$1 = new SliderState$dragScope$1();
        sliderState$dragScope$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dragScope = sliderState$dragScope$1;
        this.scrollMutex = new MutatorMutex();
    }

    public final void dispatchRawDelta(float f) {
        float fMin;
        float fMax;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.thumbWidth$delegate;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = this.thumbHeight$delegate;
        if (this.orientation == Orientation.Vertical) {
            fMax = Math.max(this.totalHeight$delegate.getIntValue() - (parcelableSnapshotMutableIntState2.getIntValue() / 2.0f), 0.0f);
            fMin = Math.min(parcelableSnapshotMutableIntState2.getIntValue() / 2.0f, fMax);
        } else {
            float fMax2 = Math.max(this.totalWidth$delegate.getIntValue() - (parcelableSnapshotMutableIntState.getIntValue() / 2.0f), 0.0f);
            fMin = Math.min(parcelableSnapshotMutableIntState.getIntValue() / 2.0f, fMax2);
            fMax = fMax2;
        }
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.rawOffset$delegate;
        float floatValue = parcelableSnapshotMutableFloatState.getFloatValue() + f;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.pressOffset$delegate;
        parcelableSnapshotMutableFloatState.setFloatValue(parcelableSnapshotMutableFloatState2.getFloatValue() + floatValue);
        parcelableSnapshotMutableFloatState2.setFloatValue(0.0f);
        float fAccess$snapValueToTick = SliderKt.access$snapValueToTick(parcelableSnapshotMutableFloatState.getFloatValue(), this.tickFractions, fMin, fMax);
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) this.valueRange;
        float f2 = fMax - fMin;
        float fLerp = MathHelpersKt.lerp(closedFloatRange._start, closedFloatRange._endInclusive, RangesKt.coerceIn(f2 == 0.0f ? 0.0f : (fAccess$snapValueToTick - fMin) / f2, 0.0f, 1.0f));
        if (fLerp == this.valueState$delegate.getFloatValue()) {
            return;
        }
        Function1 function1 = this.onValueChange;
        if (function1 != null) {
            function1.invoke(Float.valueOf(fLerp));
        } else {
            setValue(fLerp);
        }
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object drag(Continuation continuation, Function2 function2) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(MutatePriority.UserInput, function2, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public final float getCoercedValueAsFraction() {
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) this.valueRange;
        float f = closedFloatRange._start;
        float f2 = closedFloatRange._endInclusive;
        float fCoerceIn = RangesKt.coerceIn(this.valueState$delegate.getFloatValue(), closedFloatRange._start, closedFloatRange._endInclusive);
        float f3 = SliderKt.TrackHeight;
        float f4 = f2 - f;
        return RangesKt.coerceIn(f4 == 0.0f ? 0.0f : (fCoerceIn - f) / f4, 0.0f, 1.0f);
    }

    public final void setValue(float f) {
        if (this.shouldAutoSnap) {
            ClosedFloatRange closedFloatRange = (ClosedFloatRange) this.valueRange;
            float f2 = closedFloatRange._start;
            float f3 = closedFloatRange._endInclusive;
            f = SliderKt.access$snapValueToTick(RangesKt.coerceIn(f, f2, f3), this.tickFractions, closedFloatRange._start, f3);
        }
        this.valueState$delegate.setFloatValue(f);
    }
}
