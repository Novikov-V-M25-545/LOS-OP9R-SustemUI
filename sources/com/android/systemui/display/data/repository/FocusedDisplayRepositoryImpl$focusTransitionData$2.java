package com.android.systemui.display.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FocusedDisplayRepositoryImpl$focusTransitionData$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ LogBuffer $logBuffer;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusedDisplayRepositoryImpl$focusTransitionData$2(LogBuffer logBuffer, Continuation continuation) {
        super(2, continuation);
        this.$logBuffer = logBuffer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FocusedDisplayRepositoryImpl$focusTransitionData$2 focusedDisplayRepositoryImpl$focusTransitionData$2 = new FocusedDisplayRepositoryImpl$focusTransitionData$2(this.$logBuffer, continuation);
        focusedDisplayRepositoryImpl$focusTransitionData$2.L$0 = obj;
        return focusedDisplayRepositoryImpl$focusTransitionData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FocusedDisplayRepositoryImpl$focusTransitionData$2 focusedDisplayRepositoryImpl$focusTransitionData$2 = (FocusedDisplayRepositoryImpl$focusTransitionData$2) create((Pair) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        focusedDisplayRepositoryImpl$focusTransitionData$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.$logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("FocusedDisplayRepository", LogLevel.INFO, new FocusedDisplayRepositoryImpl$focusTransitionData$2$$ExternalSyntheticLambda0(), null);
        ((LogMessageImpl) logMessageObtain).str1 = pair.toString();
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
