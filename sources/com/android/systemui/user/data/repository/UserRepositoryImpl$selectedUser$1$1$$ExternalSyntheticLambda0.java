package com.android.systemui.user.data.repository;

import com.android.systemui.settings.UserTrackerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UserRepositoryImpl f$0;
    public /* synthetic */ UserRepositoryImpl$selectedUser$1$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UserRepositoryImpl userRepositoryImpl = this.f$0;
        ((UserTrackerImpl) userRepositoryImpl.tracker).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
