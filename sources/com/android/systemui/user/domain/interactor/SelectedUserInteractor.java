package com.android.systemui.user.domain.interactor;

import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SelectedUserInteractor {
    public final Flow isUserSwitching;
    public final UserRepositoryImpl repository;
    public final Flow selectedUser;
    public final UserRepositoryImpl$special$$inlined$map$2 selectedUserInfo;

    public SelectedUserInteractor(UserRepositoryImpl userRepositoryImpl) {
        this.repository = userRepositoryImpl;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = userRepositoryImpl.selectedUserInfo;
        SelectedUserInteractor$special$$inlined$map$1 selectedUserInteractor$special$$inlined$map$1 = new SelectedUserInteractor$special$$inlined$map$1(0);
        selectedUserInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.selectedUser = FlowKt.distinctUntilChanged(selectedUserInteractor$special$$inlined$map$1);
        this.selectedUserInfo = userRepositoryImpl.selectedUserInfo;
        ReadonlyStateFlow readonlyStateFlow = userRepositoryImpl.selectedUser;
        SelectedUserInteractor$special$$inlined$map$1 selectedUserInteractor$special$$inlined$map$12 = new SelectedUserInteractor$special$$inlined$map$1(1);
        selectedUserInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isUserSwitching = FlowKt.distinctUntilChanged(selectedUserInteractor$special$$inlined$map$12);
    }

    public final int getSelectedUserId() {
        return this.repository.getSelectedUserInfo().id;
    }
}
