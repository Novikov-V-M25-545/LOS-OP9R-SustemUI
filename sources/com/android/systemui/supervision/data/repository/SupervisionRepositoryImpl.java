package com.android.systemui.supervision.data.repository;

import android.app.admin.DevicePolicyManager;
import android.app.role.RoleManager;
import android.content.Context;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SupervisionRepositoryImpl {
    public final Context context;
    public final DevicePolicyManager devicePolicyManager;
    public final RoleManager roleManager;
    public final Flow supervision;

    public SupervisionRepositoryImpl(Provider provider, UserRepositoryImpl userRepositoryImpl, RoleManager roleManager, DevicePolicyManager devicePolicyManager, Context context, CoroutineDispatcher coroutineDispatcher) {
        this.roleManager = roleManager;
        this.devicePolicyManager = devicePolicyManager;
        this.context = context;
        this.supervision = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(userRepositoryImpl.selectedUserInfo, new SupervisionRepositoryImpl$supervision$1(provider, this, null)), coroutineDispatcher);
    }
}
