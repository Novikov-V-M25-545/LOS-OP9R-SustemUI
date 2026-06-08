package com.android.keyguard;

import android.view.View;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda4 implements View.OnLongClickListener {
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        BouncerHapticPlayer bouncerHapticPlayer = keyguardPinBasedInputViewController.mBouncerHapticPlayer;
        if (keyguardPinBasedInputViewController.mPasswordEntry.isEnabled()) {
            ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).resetPasswordText(true, true);
        }
        bouncerHapticPlayer.getClass();
        MSDLPlayer mSDLPlayer = (MSDLPlayer) bouncerHapticPlayer.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
        return true;
    }
}
