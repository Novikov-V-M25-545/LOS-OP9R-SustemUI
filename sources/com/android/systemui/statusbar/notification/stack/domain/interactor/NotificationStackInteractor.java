package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationStackInteractor {
    public final Flow isShowingOnLockscreen;

    public NotificationStackInteractor(KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor) {
        ReadonlyStateFlow readonlyStateFlow = keyguardInteractor.statusBarState;
        NotificationStackInteractor$special$$inlined$map$1 notificationStackInteractor$special$$inlined$map$1 = new NotificationStackInteractor$special$$inlined$map$1(0);
        notificationStackInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {notificationStackInteractor$special$$inlined$map$1, powerInteractor.isAsleep};
        NotificationStackInteractor$special$$inlined$map$1 notificationStackInteractor$special$$inlined$map$12 = new NotificationStackInteractor$special$$inlined$map$1(1);
        notificationStackInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.isShowingOnLockscreen = FlowKt.distinctUntilChanged(notificationStackInteractor$special$$inlined$map$12);
    }
}
