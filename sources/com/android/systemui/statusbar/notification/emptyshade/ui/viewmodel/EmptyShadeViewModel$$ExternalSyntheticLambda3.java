package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EmptyShadeViewModel$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenModeInteractor f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ CoroutineDispatcher f$2;

    public /* synthetic */ EmptyShadeViewModel$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ZenModeInteractor zenModeInteractor = this.f$0;
                EmptyShadeViewModel emptyShadeViewModel = (EmptyShadeViewModel) this.f$1;
                return FlowKt.flowOn(FlowKt.flowCombine((Flow) zenModeInteractor.modesHidingNotifications$delegate.getValue(), (Flow) emptyShadeViewModel.primaryLocale$delegate.getValue(), new EmptyShadeViewModel$text$2$1(emptyShadeViewModel, null)), this.f$2);
            case 1:
                EmptyShadeViewModel emptyShadeViewModel2 = (EmptyShadeViewModel) this.f$1;
                ZenModeInteractor zenModeInteractor2 = this.f$0;
                return FlowKt.flowOn(emptyShadeViewModel2.dumpWhileCollecting(zenModeInteractor2.areNotificationsHiddenInShade, "areNotificationsHiddenInShade"), this.f$2);
            default:
                ZenModeInteractor zenModeInteractor3 = this.f$0;
                NotificationSettingsInteractor notificationSettingsInteractor = (NotificationSettingsInteractor) this.f$1;
                return FlowKt.flowOn(FlowKt.flowCombine((Flow) zenModeInteractor3.modesHidingNotifications$delegate.getValue(), notificationSettingsInteractor.isNotificationHistoryEnabled, new EmptyShadeViewModel$onClick$2$1(3, null)), this.f$2);
        }
    }
}
