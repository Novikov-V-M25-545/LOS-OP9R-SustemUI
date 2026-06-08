package com.android.keyguard;

import com.android.internal.widget.LockPatternView;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPatternViewController$$ExternalSyntheticLambda1 implements LockPatternView.ExternalHapticsPlayer {
    public /* synthetic */ KeyguardPatternViewController f$0;

    public final void performCellAddedFeedback() {
        MSDLPlayer mSDLPlayer = (MSDLPlayer) this.f$0.mBouncerHapticPlayer.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.DRAG_INDICATOR_DISCRETE;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }
}
