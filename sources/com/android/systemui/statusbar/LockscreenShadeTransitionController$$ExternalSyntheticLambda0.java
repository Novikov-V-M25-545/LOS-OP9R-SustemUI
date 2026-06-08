package com.android.systemui.statusbar;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockscreenShadeTransitionController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenShadeTransitionController f$0;

    public /* synthetic */ LockscreenShadeTransitionController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        int i2 = 5;
        LockscreenShadeTransitionController lockscreenShadeTransitionController = this.f$0;
        switch (i) {
            case 0:
                LogBuffer logBuffer = lockscreenShadeTransitionController.logger.buffer;
                logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.DEBUG, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(5), null));
                lockscreenShadeTransitionController.setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(0.0f);
                lockscreenShadeTransitionController.forceApplyAmount = false;
                return Unit.INSTANCE;
            case 1:
                DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass20 anonymousClass20 = lockscreenShadeTransitionController.splitShadeOverScrollerFactory;
                LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(i2);
                lockscreenShadeTransitionController$$ExternalSyntheticLambda0.f$0 = lockscreenShadeTransitionController;
                VarHandle.storeStoreFence();
                LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda02 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(6);
                lockscreenShadeTransitionController$$ExternalSyntheticLambda02.f$0 = lockscreenShadeTransitionController;
                VarHandle.storeStoreFence();
                return anonymousClass20.create(lockscreenShadeTransitionController$$ExternalSyntheticLambda0, lockscreenShadeTransitionController$$ExternalSyntheticLambda02);
            case 2:
                DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass21 anonymousClass21 = lockscreenShadeTransitionController.singleShadeOverScrollerFactory;
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = lockscreenShadeTransitionController.nsslController;
                return anonymousClass21.create(notificationStackScrollLayoutController != null ? notificationStackScrollLayoutController : null);
            case 3:
                return lockscreenShadeTransitionController.keyguardTransitionControllerFactory.create((ShadeLockscreenInteractor) lockscreenShadeTransitionController.shadeLockscreenInteractorLazy.get());
            case 4:
                return lockscreenShadeTransitionController.qS;
            case 5:
                return lockscreenShadeTransitionController.qS;
            default:
                NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = lockscreenShadeTransitionController.nsslController;
                if (notificationStackScrollLayoutController2 == null) {
                    return null;
                }
                return notificationStackScrollLayoutController2;
        }
    }
}
