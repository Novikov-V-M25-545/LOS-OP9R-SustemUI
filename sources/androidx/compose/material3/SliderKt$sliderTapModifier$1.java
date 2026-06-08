package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderKt$sliderTapModifier$1 implements PointerInputEventHandler {
    public /* synthetic */ SliderState $state;

    /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$sliderTapModifier$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ SliderState $state;
        /* synthetic */ long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SliderState sliderState, Continuation continuation) {
            super(3, continuation);
            this.$state = sliderState;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            long j = ((Offset) obj2).packedValue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$state, (Continuation) obj3);
            anonymousClass1.J$0 = j;
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float fIntBitsToFloat;
            float intValue;
            float fIntBitsToFloat2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long j = this.J$0;
            SliderState sliderState = this.$state;
            if (sliderState.orientation == Orientation.Vertical) {
                if (sliderState.reverseVerticalDirection) {
                    intValue = sliderState.totalHeight$delegate.getIntValue();
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                    fIntBitsToFloat = intValue - fIntBitsToFloat2;
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
                }
            } else if (sliderState.isRtl) {
                intValue = sliderState.totalWidth$delegate.getIntValue();
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
                fIntBitsToFloat = intValue - fIntBitsToFloat2;
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            }
            sliderState.pressOffset$delegate.setFloatValue(fIntBitsToFloat - sliderState.rawOffset$delegate.getFloatValue());
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        SliderState sliderState = this.$state;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(sliderState, null);
        SliderKt$$ExternalSyntheticLambda5 sliderKt$$ExternalSyntheticLambda5 = new SliderKt$$ExternalSyntheticLambda5(2);
        sliderKt$$ExternalSyntheticLambda5.f$0 = sliderState;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, anonymousClass1, sliderKt$$ExternalSyntheticLambda5, continuation, 3);
        return objDetectTapGestures$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
