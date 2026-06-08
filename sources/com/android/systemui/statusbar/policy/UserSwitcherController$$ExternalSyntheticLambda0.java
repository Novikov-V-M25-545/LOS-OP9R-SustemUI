package com.android.systemui.statusbar.policy;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.user.domain.interactor.GuestUserInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserSwitcherController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherController f$0;

    public /* synthetic */ UserSwitcherController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        UserSwitcherController userSwitcherController = this.f$0;
        switch (i) {
            case 0:
                return (UserSwitcherInteractor) userSwitcherController.userSwitcherInteractorLazy.get();
            case 1:
                return (GuestUserInteractor) userSwitcherController.guestUserInteractorLazy.get();
            default:
                return (KeyguardInteractor) userSwitcherController.keyguardInteractorLazy.get();
        }
    }
}
