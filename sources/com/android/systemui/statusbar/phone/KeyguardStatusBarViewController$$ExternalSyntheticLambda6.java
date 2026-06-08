package com.android.systemui.statusbar.phone;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.policy.UserInfoController$OnUserInfoChangedListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda6 implements UserInfoController$OnUserInfoChangedListener {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.policy.UserInfoController$OnUserInfoChangedListener
    public final void onUserInfoChanged(Drawable drawable) {
        ((KeyguardStatusBarView) this.f$0.mView).mMultiUserAvatar.setImageDrawable(drawable);
    }
}
