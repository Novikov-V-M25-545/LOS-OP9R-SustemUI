package com.android.systemui.keyguard.domain.interactor;

import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionAuditLogger {
    public AodBurnInViewModel aodBurnInViewModel;
    public DeviceEntryInteractor deviceEntryInteractor;
    public KeyguardInteractor keyguardInteractor;
    public KeyguardOcclusionInteractor keyguardOcclusionInteractor;
    public KeyguardLogger logger;
    public PowerInteractor powerInteractor;
    public CoroutineScope scope;
    public ShadeInteractor shadeInteractor;
    public SharedNotificationContainerViewModel sharedNotificationContainerViewModel;
}
