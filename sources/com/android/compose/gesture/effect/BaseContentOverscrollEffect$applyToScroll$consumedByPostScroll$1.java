package com.android.compose.gesture.effect;

import androidx.compose.animation.core.Animatable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BaseContentOverscrollEffect$applyToScroll$consumedByPostScroll$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $currentOffset;
    final /* synthetic */ float $overscroll;
    int label;
    final /* synthetic */ BaseContentOverscrollEffect this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseContentOverscrollEffect$applyToScroll$consumedByPostScroll$1(BaseContentOverscrollEffect baseContentOverscrollEffect, float f, float f2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseContentOverscrollEffect;
        this.$currentOffset = f;
        this.$overscroll = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseContentOverscrollEffect$applyToScroll$consumedByPostScroll$1(this.this$0, this.$currentOffset, this.$overscroll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseContentOverscrollEffect$applyToScroll$consumedByPostScroll$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable animatable = this.this$0.animatable;
            Float f = new Float(this.$currentOffset + this.$overscroll);
            this.label = 1;
            if (animatable.snapTo(f, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
