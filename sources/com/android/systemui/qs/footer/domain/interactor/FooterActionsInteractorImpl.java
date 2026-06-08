package com.android.systemui.qs.footer.domain.interactor;

import android.app.admin.DevicePolicyEventLogger;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.UserHandle;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.qs.QSSecurityFooterUtils;
import com.android.systemui.qs.QSSecurityFooterUtils$$ExternalSyntheticLambda29;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl;
import com.android.systemui.security.data.repository.SecurityRepositoryImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.supervision.data.repository.SupervisionRepositoryImpl;
import com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsInteractorImpl implements FooterActionsInteractor {
    public final ActivityStarter activityStarter;
    public final Context context;
    public final Flow deviceMonitoringDialogRequests;
    public final DeviceProvisionedController deviceProvisionedController;
    public final FgsManagerController fgsManagerController;
    public final Flow foregroundServicesCount;
    public final ChannelFlowTransformLatest hasNewForegroundServices;
    public final KeyguardStateController keyguardStateController;
    public final MetricsLogger metricsLogger;
    public final QSSecurityFooterUtils qsSecurityFooterUtils;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 securityButtonConfig;
    public final UiEventLogger uiEventLogger;
    public final UserSwitcherInteractor userSwitcherInteractor;
    public final Flow userSwitcherStatus;

    public FooterActionsInteractorImpl(ActivityStarter activityStarter, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, DeviceProvisionedController deviceProvisionedController, KeyguardStateController keyguardStateController, QSSecurityFooterUtils qSSecurityFooterUtils, FgsManagerController fgsManagerController, UserSwitcherInteractor userSwitcherInteractor, SecurityRepositoryImpl securityRepositoryImpl, SupervisionRepositoryImpl supervisionRepositoryImpl, ForegroundServicesRepositoryImpl foregroundServicesRepositoryImpl, UserSwitcherRepositoryImpl userSwitcherRepositoryImpl, BroadcastDispatcher broadcastDispatcher, CoroutineDispatcher coroutineDispatcher, Context context) {
        this.activityStarter = activityStarter;
        this.metricsLogger = metricsLogger;
        this.uiEventLogger = uiEventLogger;
        this.deviceProvisionedController = deviceProvisionedController;
        this.keyguardStateController = keyguardStateController;
        this.qsSecurityFooterUtils = qSSecurityFooterUtils;
        this.fgsManagerController = fgsManagerController;
        this.userSwitcherInteractor = userSwitcherInteractor;
        this.context = context;
        this.securityButtonConfig = FlowKt.flowCombine(securityRepositoryImpl.security, supervisionRepositoryImpl.supervision, new FooterActionsInteractorImpl$securityButtonConfig$1(coroutineDispatcher, this, null));
        this.foregroundServicesCount = foregroundServicesRepositoryImpl.foregroundServicesCount;
        this.hasNewForegroundServices = foregroundServicesRepositoryImpl.hasNewChanges;
        this.userSwitcherStatus = userSwitcherRepositoryImpl.userSwitcherStatus;
        this.deviceMonitoringDialogRequests = broadcastDispatcher.broadcastFlow(new IntentFilter("android.app.action.SHOW_DEVICE_MONITORING_DIALOG"), UserHandle.ALL, 2, null);
    }

    public final void showDeviceMonitoringDialog(Context context, Expandable expandable) {
        QSSecurityFooterUtils qSSecurityFooterUtils = this.qsSecurityFooterUtils;
        qSSecurityFooterUtils.mShouldUseSettingsButton.set(false);
        Handler handler = qSSecurityFooterUtils.mBgHandler;
        QSSecurityFooterUtils$$ExternalSyntheticLambda29 qSSecurityFooterUtils$$ExternalSyntheticLambda29 = new QSSecurityFooterUtils$$ExternalSyntheticLambda29();
        qSSecurityFooterUtils$$ExternalSyntheticLambda29.f$0 = qSSecurityFooterUtils;
        qSSecurityFooterUtils$$ExternalSyntheticLambda29.f$1 = context;
        qSSecurityFooterUtils$$ExternalSyntheticLambda29.f$2 = expandable;
        VarHandle.storeStoreFence();
        handler.post(qSSecurityFooterUtils$$ExternalSyntheticLambda29);
        if (expandable != null) {
            DevicePolicyEventLogger.createEvent(57).write();
        }
    }

    public final void showSettings(Expandable expandable) {
        boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup();
        ActivityStarter activityStarter = this.activityStarter;
        if (!zIsCurrentUserSetup) {
            activityStarter.postQSRunnableDismissingKeyguard(AnonymousClass1.INSTANCE);
        } else {
            this.metricsLogger.action(406);
            activityStarter.startActivity(new Intent("android.settings.SETTINGS"), true, expandable.activityTransitionController(33, null, null, true));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl$showSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }
}
