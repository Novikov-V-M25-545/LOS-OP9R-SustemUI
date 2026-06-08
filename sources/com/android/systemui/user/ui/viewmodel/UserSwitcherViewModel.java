package com.android.systemui.user.ui.viewmodel;

import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.drawable.CircularDrawable;
import com.android.systemui.common.ui.drawable.CircularDrawable$$ExternalSyntheticLambda0;
import com.android.systemui.user.domain.interactor.GuestUserInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor$special$$inlined$map$2;
import com.android.systemui.user.shared.model.UserModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherViewModel {
    public final StateFlowImpl _isMenuVisible;
    public final GuestUserInteractor guestUserInteractor;
    public final StateFlowImpl hasCancelButtonBeenClicked;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isFinishRequested;
    public final StateFlowImpl isFinishRequiredDueToExecutedAction;
    public final StateFlowImpl isMenuVisible;
    public final UserSwitcherViewModel$special$$inlined$map$5 isOpenMenuButtonVisible;
    public final UserSwitcherViewModel$special$$inlined$map$1 maximumUserColumns;
    public final UserSwitcherViewModel$special$$inlined$map$1 menu;
    public final UserSwitcherViewModel$special$$inlined$map$1 selectedUser;
    public final StateFlowImpl userSwitched;
    public final UserSwitcherInteractor userSwitcherInteractor;
    public final UserSwitcherViewModel$special$$inlined$map$1 users;

    public UserSwitcherViewModel(UserSwitcherInteractor userSwitcherInteractor, GuestUserInteractor guestUserInteractor) {
        this.userSwitcherInteractor = userSwitcherInteractor;
        this.guestUserInteractor = guestUserInteractor;
        UserSwitcherInteractor$special$$inlined$map$2 selectedUser = userSwitcherInteractor.getSelectedUser();
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = new UserSwitcherViewModel$special$$inlined$map$1(0);
        userSwitcherViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        userSwitcherViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.selectedUser = userSwitcherViewModel$special$$inlined$map$1;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 users = userSwitcherInteractor.getUsers();
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$12 = new UserSwitcherViewModel$special$$inlined$map$1(1);
        userSwitcherViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = users;
        userSwitcherViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.users = userSwitcherViewModel$special$$inlined$map$12;
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$13 = new UserSwitcherViewModel$special$$inlined$map$1(2);
        userSwitcherViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = userSwitcherViewModel$special$$inlined$map$12;
        userSwitcherViewModel$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.maximumUserColumns = userSwitcherViewModel$special$$inlined$map$13;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isMenuVisible = stateFlowImplMutableStateFlow;
        this.isMenuVisible = stateFlowImplMutableStateFlow;
        Flow actions = userSwitcherInteractor.getActions();
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$14 = new UserSwitcherViewModel$special$$inlined$map$1(3);
        userSwitcherViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = actions;
        userSwitcherViewModel$special$$inlined$map$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.menu = userSwitcherViewModel$special$$inlined$map$14;
        UserSwitcherViewModel$special$$inlined$map$5 userSwitcherViewModel$special$$inlined$map$5 = new UserSwitcherViewModel$special$$inlined$map$5();
        userSwitcherViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = userSwitcherViewModel$special$$inlined$map$14;
        VarHandle.storeStoreFence();
        this.isOpenMenuButtonVisible = userSwitcherViewModel$special$$inlined$map$5;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.hasCancelButtonBeenClicked = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this.isFinishRequiredDueToExecutedAction = stateFlowImplMutableStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this.userSwitched = stateFlowImplMutableStateFlow4;
        this.isFinishRequested = FlowKt.combine(stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow3, stateFlowImplMutableStateFlow4, new UserSwitcherViewModel$createFinishRequestedFlow$1(4, null));
    }

    public static final UserViewModel access$toViewModel(UserSwitcherViewModel userSwitcherViewModel, UserModel userModel) {
        UserSwitcherViewModel$$ExternalSyntheticLambda0 userSwitcherViewModel$$ExternalSyntheticLambda0;
        int i = userModel.id;
        boolean z = userModel.isSelected;
        Text resource = (userModel.isGuest && z) ? new Text.Resource(R.string.guest_exit_quick_settings_button) : userModel.name;
        CircularDrawable circularDrawable = new CircularDrawable(userModel.image);
        circularDrawable.path$delegate = LazyKt__LazyJVMKt.lazy(new CircularDrawable$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        boolean z2 = userModel.isSelectable;
        float f = z2 ? 1.0f : 0.38f;
        if (z2) {
            UserSwitcherViewModel$$ExternalSyntheticLambda0 userSwitcherViewModel$$ExternalSyntheticLambda02 = new UserSwitcherViewModel$$ExternalSyntheticLambda0(1);
            userSwitcherViewModel$$ExternalSyntheticLambda02.f$0 = userSwitcherViewModel;
            userSwitcherViewModel$$ExternalSyntheticLambda02.f$1 = userModel;
            VarHandle.storeStoreFence();
            userSwitcherViewModel$$ExternalSyntheticLambda0 = userSwitcherViewModel$$ExternalSyntheticLambda02;
        } else {
            userSwitcherViewModel$$ExternalSyntheticLambda0 = null;
        }
        UserViewModel userViewModel = new UserViewModel();
        userViewModel.viewKey = i;
        userViewModel.name = resource;
        userViewModel.image = circularDrawable;
        userViewModel.isSelectionMarkerVisible = z;
        userViewModel.alpha = f;
        userViewModel.onClicked = userSwitcherViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return userViewModel;
    }
}
