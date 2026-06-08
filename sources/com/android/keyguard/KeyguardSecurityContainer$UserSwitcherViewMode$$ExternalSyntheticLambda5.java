package com.android.keyguard;

import android.view.View;
import android.widget.AdapterView;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractorKt;
import com.android.systemui.user.data.source.UserRecord;
import com.android.wm.shell.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5 implements AdapterView.OnItemClickListener {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode.AnonymousClass2 f$1;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        KeyguardSecurityContainer.UserSwitcherViewMode.AnonymousClass2 anonymousClass2 = this.f$1;
        if (userSwitcherViewMode.mFalsingManager.isFalseTap(1) || !view.isEnabled() || userSwitcherViewMode.mPopup == null) {
            return;
        }
        UserRecord userRecord = (UserRecord) ((ArrayList) anonymousClass2.getUsers()).get(i - 1);
        if (userRecord.isManageUsers || userRecord.isAddSupervisedUser) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = userSwitcherViewMode.mUserSwitcherCallback.f$0;
            String string = keyguardSecurityContainerController.mView.getContext().getString(R.string.keyguard_unlock_to_continue);
            keyguardSecurityContainerController.showMessage(string, null, true);
            BouncerMessageInteractor bouncerMessageInteractor = keyguardSecurityContainerController.mBouncerMessageInteractor;
            bouncerMessageInteractor.setMessage(BouncerMessageInteractorKt.defaultMessage(bouncerMessageInteractor.getCurrentSecurityMode(), string, ((Boolean) bouncerMessageInteractor.isFingerprintAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), ((Boolean) bouncerMessageInteractor.isFaceAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), false), null);
        }
        if (!userRecord.isCurrent) {
            anonymousClass2.onUserListItemClicked(userRecord, null);
        }
        userSwitcherViewMode.mPopup.dismiss();
        userSwitcherViewMode.mPopup = null;
    }
}
