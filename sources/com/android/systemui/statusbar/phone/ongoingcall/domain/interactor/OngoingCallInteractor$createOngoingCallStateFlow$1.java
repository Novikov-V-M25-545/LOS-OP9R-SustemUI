package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import android.app.PendingIntent;
import com.android.internal.logging.InstanceId;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OngoingCallInteractor$createOngoingCallStateFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OngoingCallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingCallInteractor$createOngoingCallStateFlow$1(OngoingCallInteractor ongoingCallInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = ongoingCallInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OngoingCallInteractor$createOngoingCallStateFlow$1 ongoingCallInteractor$createOngoingCallStateFlow$1 = new OngoingCallInteractor$createOngoingCallStateFlow$1(this.this$0, (Continuation) obj3);
        ongoingCallInteractor$createOngoingCallStateFlow$1.L$0 = (ActiveNotificationModel) obj;
        ongoingCallInteractor$createOngoingCallStateFlow$1.Z$0 = zBooleanValue;
        return ongoingCallInteractor$createOngoingCallStateFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Logger logger = this.this$0.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new OngoingCallInteractor$$ExternalSyntheticLambda0(), null);
        int i = activeNotificationModel.uid;
        StatusBarIconView statusBarIconView = activeNotificationModel.statusBarChipIconView;
        long j = activeNotificationModel.whenTime;
        logMessageObtain.setInt1(i);
        logMessageObtain.setLong1(j);
        logMessageObtain.setBool1(statusBarIconView != null);
        logMessageObtain.setBool2(z);
        logger.getBuffer().commit(logMessageObtain);
        PendingIntent pendingIntent = activeNotificationModel.contentIntent;
        String str = activeNotificationModel.key;
        String str2 = activeNotificationModel.appName;
        PromotedNotificationContentModels promotedNotificationContentModels = activeNotificationModel.promotedContent;
        boolean z2 = activeNotificationModel.requestedPromotion;
        InstanceId instanceId = activeNotificationModel.instanceId;
        String str3 = activeNotificationModel.packageName;
        OngoingCallModel.InCall inCall = new OngoingCallModel.InCall();
        inCall.startTimeMs = j;
        inCall.notificationIconView = statusBarIconView;
        inCall.intent = pendingIntent;
        inCall.notificationKey = str;
        inCall.appName = str2;
        inCall.requestedPromotion = z2;
        inCall.promotedContent = promotedNotificationContentModels;
        inCall.isAppVisible = z;
        inCall.notificationInstanceId = instanceId;
        inCall.packageName = str3;
        VarHandle.storeStoreFence();
        return inCall;
    }
}
