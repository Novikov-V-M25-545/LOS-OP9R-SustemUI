package com.android.systemui.communal.domain.interactor;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalInteractor$isCommunalAvailable$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ CommunalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalInteractor$isCommunalAvailable$1(CommunalInteractor communalInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalInteractor$isCommunalAvailable$1 communalInteractor$isCommunalAvailable$1 = new CommunalInteractor$isCommunalAvailable$1(this.this$0, continuation);
        communalInteractor$isCommunalAvailable$1.Z$0 = ((Boolean) obj).booleanValue();
        return communalInteractor$isCommunalAvailable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        CommunalInteractor$isCommunalAvailable$1 communalInteractor$isCommunalAvailable$1 = (CommunalInteractor$isCommunalAvailable$1) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        communalInteractor$isCommunalAvailable$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Logger logger = this.this$0.logger;
        CommunalInteractor$$ExternalSyntheticLambda1 communalInteractor$$ExternalSyntheticLambda1 = new CommunalInteractor$$ExternalSyntheticLambda1(2);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalInteractor$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logger.getBuffer().commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
