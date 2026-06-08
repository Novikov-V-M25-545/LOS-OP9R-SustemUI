package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.util.ui.AnimatedValue;
import com.android.systemui.util.ui.AnimatedValueKt$zip$1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardRootViewModel$isAodPromotedNotifVisible$2 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        KeyguardRootViewModel$isAodPromotedNotifVisible$2 keyguardRootViewModel$isAodPromotedNotifVisible$2 = new KeyguardRootViewModel$isAodPromotedNotifVisible$2(5, (Continuation) obj5);
        keyguardRootViewModel$isAodPromotedNotifVisible$2.Z$0 = zBooleanValue;
        keyguardRootViewModel$isAodPromotedNotifVisible$2.L$0 = (AnimatedValue) obj2;
        keyguardRootViewModel$isAodPromotedNotifVisible$2.L$1 = (AnimatedValue) obj3;
        keyguardRootViewModel$isAodPromotedNotifVisible$2.Z$1 = zBooleanValue2;
        return keyguardRootViewModel$isAodPromotedNotifVisible$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        boolean z = this.Z$0;
        AnimatedValue animatedValue = (AnimatedValue) this.L$0;
        AnimatedValue animatedValue2 = (AnimatedValue) this.L$1;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z3 = animatedValue instanceof AnimatedValue.Animating;
        if (z3) {
            obj2 = ((AnimatedValue.Animating) animatedValue).value;
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                throw new NoWhenBranchMatchedException();
            }
            obj2 = ((AnimatedValue.NotAnimating) animatedValue).value;
        }
        boolean z4 = animatedValue2 instanceof AnimatedValue.Animating;
        if (z4) {
            obj3 = ((AnimatedValue.Animating) animatedValue2).value;
        } else {
            if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                throw new NoWhenBranchMatchedException();
            }
            obj3 = ((AnimatedValue.NotAnimating) animatedValue2).value;
        }
        Boolean boolValueOf = Boolean.valueOf(z && ((Boolean) obj2).booleanValue() && !((Boolean) obj3).booleanValue() && z2);
        if (z3) {
            if (z4) {
                return new AnimatedValue.Animating(boolValueOf, new AnimatedValueKt$zip$1(animatedValue, animatedValue2));
            }
            if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
                return new AnimatedValue.Animating(boolValueOf, ((AnimatedValue.Animating) animatedValue).onStopAnimating);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
            throw new NoWhenBranchMatchedException();
        }
        if (z4) {
            return new AnimatedValue.Animating(boolValueOf, ((AnimatedValue.Animating) animatedValue2).onStopAnimating);
        }
        if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
            return new AnimatedValue.NotAnimating(boolValueOf);
        }
        throw new NoWhenBranchMatchedException();
    }
}
