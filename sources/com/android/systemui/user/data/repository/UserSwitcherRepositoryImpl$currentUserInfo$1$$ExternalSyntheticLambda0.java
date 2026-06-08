package com.android.systemui.user.data.repository;

import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserSwitcherRepositoryImpl$currentUserInfo$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ UserSwitcherRepositoryImpl$currentUserInfo$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                UserSwitcherRepositoryImpl userSwitcherRepositoryImpl = this.f$0;
                userSwitcherRepositoryImpl.userInfoController.removeCallback((UserSwitcherRepositoryImpl$currentUserInfo$1$listener$1) this.f$1);
                break;
            default:
                UserSwitcherRepositoryImpl userSwitcherRepositoryImpl2 = this.f$0;
                UserSwitcherController.UserSwitchCallback userSwitchCallback = (UserSwitcherController.UserSwitchCallback) this.f$1;
                UserSwitcherController userSwitcherController = userSwitcherRepositoryImpl2.userSwitcherController;
                UserSwitcherInteractor.UserCallback userCallback = (UserSwitcherInteractor.UserCallback) userSwitcherController.callbackCompatMap.remove(userSwitchCallback);
                if (userCallback != null) {
                    userSwitcherController.getMUserSwitcherInteractor().removeCallback(userCallback);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
