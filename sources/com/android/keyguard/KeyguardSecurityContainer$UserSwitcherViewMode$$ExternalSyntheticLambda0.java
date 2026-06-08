package com.android.keyguard;

import android.graphics.drawable.Drawable;
import com.android.keyguard.KeyguardSecurityContainer;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        KeyguardSecurityContainer keyguardSecurityContainer = userSwitcherViewMode.mView;
        KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3();
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3.f$0 = userSwitcherViewMode;
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3.f$1 = (Drawable) obj;
        VarHandle.storeStoreFence();
        keyguardSecurityContainer.post(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3);
    }
}
