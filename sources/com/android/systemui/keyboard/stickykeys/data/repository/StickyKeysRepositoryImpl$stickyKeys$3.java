package com.android.systemui.keyboard.stickykeys.data.repository;

import com.android.systemui.keyboard.stickykeys.StickyKeysLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class StickyKeysRepositoryImpl$stickyKeys$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StickyKeysRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickyKeysRepositoryImpl$stickyKeys$3(StickyKeysRepositoryImpl stickyKeysRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = stickyKeysRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StickyKeysRepositoryImpl$stickyKeys$3 stickyKeysRepositoryImpl$stickyKeys$3 = new StickyKeysRepositoryImpl$stickyKeys$3(this.this$0, continuation);
        stickyKeysRepositoryImpl$stickyKeys$3.L$0 = obj;
        return stickyKeysRepositoryImpl$stickyKeys$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StickyKeysRepositoryImpl$stickyKeys$3 stickyKeysRepositoryImpl$stickyKeys$3 = (StickyKeysRepositoryImpl$stickyKeys$3) create((LinkedHashMap) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        stickyKeysRepositoryImpl$stickyKeys$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.this$0.stickyKeysLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("stickyKeys", LogLevel.VERBOSE, new StickyKeysLogger$$ExternalSyntheticLambda0(1), null);
        ((LogMessageImpl) logMessageObtain).str1 = linkedHashMap.toString();
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
