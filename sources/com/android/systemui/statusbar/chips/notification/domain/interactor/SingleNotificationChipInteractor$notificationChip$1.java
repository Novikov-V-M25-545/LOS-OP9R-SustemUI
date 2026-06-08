package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.internal.logging.InstanceId;
import com.android.systemui.activity.data.model.AppVisibilityModel;
import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SingleNotificationChipInteractor$notificationChip$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SingleNotificationChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleNotificationChipInteractor$notificationChip$1(SingleNotificationChipInteractor singleNotificationChipInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = singleNotificationChipInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SingleNotificationChipInteractor$notificationChip$1 singleNotificationChipInteractor$notificationChip$1 = new SingleNotificationChipInteractor$notificationChip$1(this.this$0, (Continuation) obj3);
        singleNotificationChipInteractor$notificationChip$1.L$0 = (ActiveNotificationModel) obj;
        singleNotificationChipInteractor$notificationChip$1.L$1 = (AppVisibilityModel) obj2;
        return singleNotificationChipInteractor$notificationChip$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) this.L$0;
        AppVisibilityModel appVisibilityModel = (AppVisibilityModel) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SingleNotificationChipInteractor singleNotificationChipInteractor = this.this$0;
        String str = singleNotificationChipInteractor.extraLogTag;
        Logger logger = singleNotificationChipInteractor.logger;
        PromotedNotificationContentModels promotedNotificationContentModels = activeNotificationModel.promotedContent;
        if (promotedNotificationContentModels == null) {
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda0 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, singleNotificationChipInteractor$$ExternalSyntheticLambda0, null);
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, str, logger, logMessageObtain);
            return null;
        }
        StatusBarIconView statusBarIconView = activeNotificationModel.statusBarChipIconView;
        if (statusBarIconView == null && !StatusBarConnectedDisplays.FLAG.isTrue()) {
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda02 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(2);
            LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, singleNotificationChipInteractor$$ExternalSyntheticLambda02, null);
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain2, str, logger, logMessageObtain2);
            return null;
        }
        String str2 = activeNotificationModel.key;
        String str3 = activeNotificationModel.appName;
        String str4 = activeNotificationModel.packageName;
        long j = singleNotificationChipInteractor.creationTime;
        boolean z = appVisibilityModel.isAppCurrentlyVisible;
        Long l = appVisibilityModel.lastAppVisibleTime;
        InstanceId instanceId = activeNotificationModel.instanceId;
        NotificationChipModel notificationChipModel = new NotificationChipModel();
        notificationChipModel.key = str2;
        notificationChipModel.appName = str3;
        notificationChipModel.packageName = str4;
        notificationChipModel.statusBarChipIconView = statusBarIconView;
        notificationChipModel.promotedContent = promotedNotificationContentModels;
        notificationChipModel.creationTime = j;
        notificationChipModel.isAppVisible = z;
        notificationChipModel.lastAppVisibleTime = l;
        notificationChipModel.instanceId = instanceId;
        VarHandle.storeStoreFence();
        return notificationChipModel;
    }
}
