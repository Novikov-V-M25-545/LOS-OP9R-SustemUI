package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarNotificationChipsInteractor$start$1$1$2$interactor$1 implements Function {
    public /* synthetic */ ActiveNotificationModel $notif;
    public /* synthetic */ StatusBarNotificationChipsInteractor this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = this.this$0;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass32 anonymousClass32 = statusBarNotificationChipsInteractor.singleNotificationChipInteractorFactory;
        ActiveNotificationModel activeNotificationModel = this.$notif;
        ((SystemClockImpl) statusBarNotificationChipsInteractor.systemClock).getClass();
        return anonymousClass32.create(activeNotificationModel, System.currentTimeMillis());
    }
}
