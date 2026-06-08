package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.io.IOException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StatusBarNotificationChipsInteractor$logSort$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StatusBarNotificationChipsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarNotificationChipsInteractor$logSort$1(StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarNotificationChipsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarNotificationChipsInteractor$logSort$1 statusBarNotificationChipsInteractor$logSort$1 = new StatusBarNotificationChipsInteractor$logSort$1(this.this$0, continuation);
        statusBarNotificationChipsInteractor$logSort$1.L$0 = obj;
        return statusBarNotificationChipsInteractor$logSort$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        StatusBarNotificationChipsInteractor$logSort$1 statusBarNotificationChipsInteractor$logSort$1 = (StatusBarNotificationChipsInteractor$logSort$1) create((List) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        statusBarNotificationChipsInteractor$logSort$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        List list = (List) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String strJoinToString$default = CollectionsKt.joinToString$default(list, null, null, null, new StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(0), 31);
        Logger logger = this.this$0.logger;
        StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 = new StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0, null);
        ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, strJoinToString$default, logger, logMessageObtain);
        return Unit.INSTANCE;
    }
}
