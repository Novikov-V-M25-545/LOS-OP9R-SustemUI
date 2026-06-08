package com.android.systemui.brightness.data.repository;

import android.content.Context;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.UserRestrictionChecker;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessPolicyRepositoryImpl {
    public final Context applicationContext;
    public final Flow restrictionPolicy;
    public final UserRestrictionChecker userRestrictionChecker;

    public BrightnessPolicyRepositoryImpl(UserRepositoryImpl userRepositoryImpl, UserRestrictionChecker userRestrictionChecker, Context context, CoroutineDispatcher coroutineDispatcher) {
        this.userRestrictionChecker = userRestrictionChecker;
        this.applicationContext = context;
        this.restrictionPolicy = FlowKt.flowOn(FlowKt.mapLatest(userRepositoryImpl.selectedUserInfo, new BrightnessPolicyRepositoryImpl$restrictionPolicy$1(this, null)), coroutineDispatcher);
    }
}
