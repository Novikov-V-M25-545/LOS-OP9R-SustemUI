package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class CommonTileKt$SmallTileContent$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $animateToEnd;
    final /* synthetic */ MutableState $shouldSkipInitialAnimation$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonTileKt$SmallTileContent$2$1(boolean z, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$animateToEnd = z;
        this.$shouldSkipInitialAnimation$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommonTileKt$SmallTileContent$2$1(this.$animateToEnd, this.$shouldSkipInitialAnimation$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommonTileKt$SmallTileContent$2$1 commonTileKt$SmallTileContent$2$1 = (CommonTileKt$SmallTileContent$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        commonTileKt$SmallTileContent$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$shouldSkipInitialAnimation$delegate.setValue(Boolean.valueOf(this.$animateToEnd));
        return Unit.INSTANCE;
    }
}
