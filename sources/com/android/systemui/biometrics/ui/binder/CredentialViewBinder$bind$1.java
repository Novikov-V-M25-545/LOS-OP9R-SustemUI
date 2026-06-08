package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import com.android.systemui.biometrics.AuthContainerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialViewBinder$bind$1 implements View.OnClickListener {
    public /* synthetic */ AuthContainerView $host;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CredentialViewBinder$bind$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                AuthContainerView authContainerView = this.$host;
                authContainerView.sendEarlyUserCanceled();
                authContainerView.animateAway(3, true);
                break;
            default:
                AuthContainerView authContainerView2 = this.$host;
                authContainerView2.sendEarlyUserCanceled();
                authContainerView2.animateAway(3, true);
                break;
        }
    }
}
