package com.android.systemui.user.ui.viewmodel;

import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.shared.model.UserModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserSwitcherViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherViewModel f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                UserSwitcherViewModel userSwitcherViewModel = this.f$0;
                UserActionModel userActionModel = (UserActionModel) this.f$1;
                userSwitcherViewModel.userSwitcherInteractor.executeAction(userActionModel, null);
                if (userActionModel != UserActionModel.ADD_USER) {
                    StateFlowImpl stateFlowImpl = userSwitcherViewModel.isFinishRequiredDueToExecutedAction;
                    Boolean bool = Boolean.TRUE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                }
                break;
            default:
                UserSwitcherViewModel userSwitcherViewModel2 = this.f$0;
                userSwitcherViewModel2.userSwitcherInteractor.selectUser(((UserModel) this.f$1).id, null);
                StateFlowImpl stateFlowImpl2 = userSwitcherViewModel2.userSwitched;
                Boolean bool2 = Boolean.TRUE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool2);
                break;
        }
        return Unit.INSTANCE;
    }
}
