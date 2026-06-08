package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationSettingsInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Flow flow = this.f$0.isNotificationHistoryEnabled;
        FooterViewModel$special$$inlined$map$3 footerViewModel$special$$inlined$map$3 = new FooterViewModel$special$$inlined$map$3(1);
        footerViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return footerViewModel$special$$inlined$map$3;
    }
}
