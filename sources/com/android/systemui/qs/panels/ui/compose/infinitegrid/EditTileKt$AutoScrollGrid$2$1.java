package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.runtime.State;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditTileKt$AutoScrollGrid$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ State $scrollTarget$delegate;
    int I$0;
    int I$1;
    int I$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$AutoScrollGrid$2$1(State state, ScrollState scrollState, Continuation continuation) {
        super(2, continuation);
        this.$scrollTarget$delegate = state;
        this.$scrollState = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$AutoScrollGrid$2$1(this.$scrollTarget$delegate, this.$scrollState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$AutoScrollGrid$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Integer num = (Integer) this.$scrollTarget$delegate.getValue();
            if (num != null) {
                ScrollState scrollState = this.$scrollState;
                int iIntValue = num.intValue();
                int iAbs = Math.abs(iIntValue - scrollState.value$delegate.getIntValue());
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(iAbs * 2, 0, EasingKt.LinearEasing, 2);
                this.I$0 = iIntValue;
                this.I$1 = 0;
                this.I$2 = iAbs;
                this.label = 1;
                Object objAnimateScrollBy = ScrollExtensionsKt.animateScrollBy(scrollState, iIntValue - scrollState.value$delegate.getIntValue(), tweenSpecTween$default, this);
                if (objAnimateScrollBy != coroutineSingletons) {
                    objAnimateScrollBy = unit;
                }
                if (objAnimateScrollBy == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
