package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Invalidator;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensitiveContentCoordinatorImpl extends Invalidator implements DynamicPrivacyController.Listener, OnBeforeRenderListListener, Coordinator {
    public DeviceEntryInteractor deviceEntryInteractor;
    public DynamicPrivacyController dynamicPrivacyController;
    public KeyguardStateController keyguardStateController;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public NotificationLockscreenUserManager lockscreenUserManager;
    public SensitiveContentCoordinatorImpl$onSensitiveStateChanged$1 onSensitiveStateChanged;
    public SceneInteractor sceneInteractor;
    public SensitiveContentCoordinatorImpl$screenshareSecretFilter$1 screenshareSecretFilter;
    public SelectedUserInteractor selectedUserInteractor;
    public SensitiveNotificationProtectionController sensitiveNotificationProtectionController;
    public StatusBarStateController statusBarStateController;

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.dynamicPrivacyController.mListeners.add(this);
        SensitiveNotificationProtectionController sensitiveNotificationProtectionController = this.sensitiveNotificationProtectionController;
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).mListeners.addIfAbsent(this.onSensitiveStateChanged);
        notifPipeline.addOnBeforeRenderListListener(this);
        notifPipeline.addPreRenderInvalidator(this);
        notifPipeline.addFinalizeFilter(this.screenshareSecretFilter);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBeforeRenderList$1(java.util.List r15) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorImpl.onBeforeRenderList$1(java.util.List):void");
    }

    @Override // com.android.systemui.statusbar.notification.DynamicPrivacyController.Listener
    public final void onDynamicPrivacyChanged() {
        invalidateList("onDynamicPrivacyChanged");
    }
}
