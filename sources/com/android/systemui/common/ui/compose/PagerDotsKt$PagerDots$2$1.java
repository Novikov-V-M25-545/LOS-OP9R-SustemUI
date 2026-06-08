package com.android.systemui.common.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.ui.graphics.Color;
import java.util.List;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PagerDotsKt$PagerDots$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $activeColor;
    final /* synthetic */ List $colors;
    final /* synthetic */ long $nonActiveColor;
    final /* synthetic */ PagerState $pagerState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerDotsKt$PagerDots$2$1(List list, PagerState pagerState, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.$colors = list;
        this.$pagerState = pagerState;
        this.$activeColor = j;
        this.$nonActiveColor = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PagerDotsKt$PagerDots$2$1 pagerDotsKt$PagerDots$2$1 = new PagerDotsKt$PagerDots$2$1(this.$colors, this.$pagerState, this.$activeColor, this.$nonActiveColor, continuation);
        pagerDotsKt$PagerDots$2$1.L$0 = obj;
        return pagerDotsKt$PagerDots$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PagerDotsKt$PagerDots$2$1 pagerDotsKt$PagerDots$2$1 = (PagerDotsKt$PagerDots$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        pagerDotsKt$PagerDots$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List list = this.$colors;
        PagerState pagerState = this.$pagerState;
        long j = this.$activeColor;
        long j2 = this.$nonActiveColor;
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Animatable animatable = (Animatable) obj2;
            long j3 = i == pagerState.getCurrentPage() ? j : j2;
            if (!ULong.m2651equalsimpl0(((Color) animatable.targetValue$delegate.getValue()).value, j3)) {
                BuildersKt.launch$default(coroutineScope, null, null, new PagerDotsKt$PagerDots$2$1$1$1(animatable, j3, null), 3);
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }
}
