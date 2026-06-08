package com.android.systemui.user.ui.viewmodel;

import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarUserChipViewModel {
    public final UserSwitcherInteractor interactor;
    public final Flow isChipVisible;
    public final StatusBarUserChipViewModel$$ExternalSyntheticLambda0 onClick;
    public final ChannelFlowTransformLatest userAvatar;
    public final ChannelFlowTransformLatest userName;

    public StatusBarUserChipViewModel(UserSwitcherInteractor userSwitcherInteractor) {
        this.interactor = userSwitcherInteractor;
        this.isChipVisible = !userSwitcherInteractor.repository.isStatusBarUserChipEnabled ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.mapLatest(userSwitcherInteractor.getUsers(), new StatusBarUserChipViewModel$isChipVisible$1(2, null));
        this.userName = FlowKt.mapLatest(userSwitcherInteractor.getSelectedUser(), new StatusBarUserChipViewModel$userName$1(2, null));
        this.userAvatar = FlowKt.mapLatest(userSwitcherInteractor.getSelectedUser(), new StatusBarUserChipViewModel$userAvatar$1(2, null));
        StatusBarUserChipViewModel$$ExternalSyntheticLambda0 statusBarUserChipViewModel$$ExternalSyntheticLambda0 = new StatusBarUserChipViewModel$$ExternalSyntheticLambda0();
        statusBarUserChipViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onClick = statusBarUserChipViewModel$$ExternalSyntheticLambda0;
    }
}
