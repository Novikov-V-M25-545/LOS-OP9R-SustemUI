package com.android.systemui.statusbar.policy;

import android.content.pm.UserInfo;
import android.widget.BaseAdapter;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.user.data.model.UserSwitcherSettingsModel;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.ui.dialog.DialogShowerImpl;
import com.android.systemui.user.utils.MultiUserActionsEvent;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseUserSwitcherAdapter extends BaseAdapter {
    public static final Lazy disabledUserAvatarColorFilter$delegate = LazyKt__LazyJVMKt.lazy(new BaseUserSwitcherAdapter$$ExternalSyntheticLambda0());
    public final UserSwitcherController controller;

    public BaseUserSwitcherAdapter(UserSwitcherController userSwitcherController) {
        this.controller = userSwitcherController;
        WeakReference weakReference = new WeakReference(this);
        UserSwitcherInteractor mUserSwitcherInteractor = userSwitcherController.getMUserSwitcherInteractor();
        UserSwitcherController$addAdapter$1 userSwitcherController$addAdapter$1 = new UserSwitcherController$addAdapter$1();
        userSwitcherController$addAdapter$1.$adapter = weakReference;
        VarHandle.storeStoreFence();
        mUserSwitcherInteractor.addCallback(userSwitcherController$addAdapter$1);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return getUsers().size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return (UserRecord) getUsers().get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    public List getUsers() {
        ArrayList arrayList = (ArrayList) this.controller.getMUserSwitcherInteractor().userRecords.$$delegate_0.getValue();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            UserRecord userRecord = (UserRecord) obj;
            if (!((KeyguardInteractor) this.controller.keyguardInteractor$delegate.getValue()).repository.isKeyguardShowing() || !userRecord.isRestricted) {
                if (((UserSwitcherSettingsModel) this.controller.getMUserSwitcherInteractor().repository._userSwitcherSettings.$$delegate_0.getValue()).isUserSwitcherEnabled || userRecord.isCurrent || userRecord.isSignOut) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    public final void onUserListItemClicked(UserRecord userRecord, DialogShowerImpl dialogShowerImpl) {
        UserActionModel userActionModel;
        UserSwitcherInteractor mUserSwitcherInteractor = this.controller.getMUserSwitcherInteractor();
        mUserSwitcherInteractor.getClass();
        UserInfo userInfo = userRecord.info;
        if (userInfo != null) {
            mUserSwitcherInteractor.uiEventLogger.log(userInfo.isGuest() ? MultiUserActionsEvent.SWITCH_TO_GUEST_FROM_USER_SWITCHER : userInfo.isRestricted() ? MultiUserActionsEvent.SWITCH_TO_RESTRICTED_USER_FROM_USER_SWITCHER : MultiUserActionsEvent.SWITCH_TO_USER_FROM_USER_SWITCHER);
            UserInfo userInfo2 = userRecord.info;
            if (userInfo2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            mUserSwitcherInteractor.selectUser(userInfo2.id, dialogShowerImpl);
            return;
        }
        if (userInfo != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (userRecord.isAddUser) {
            userActionModel = UserActionModel.ADD_USER;
        } else if (userRecord.isAddSupervisedUser) {
            userActionModel = UserActionModel.ADD_SUPERVISED_USER;
        } else if (userRecord.isGuest) {
            userActionModel = UserActionModel.ENTER_GUEST_MODE;
        } else if (userRecord.isManageUsers) {
            userActionModel = UserActionModel.NAVIGATE_TO_USER_MANAGEMENT;
        } else {
            if (!userRecord.isSignOut) {
                throw new IllegalStateException(("Not a known action: " + userRecord).toString());
            }
            userActionModel = UserActionModel.SIGN_OUT;
        }
        mUserSwitcherInteractor.executeAction(userActionModel, dialogShowerImpl);
    }
}
