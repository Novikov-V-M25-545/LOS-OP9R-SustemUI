package com.android.systemui.bouncer.ui.helper;

import com.android.keyguard.AuthInteractionProperties;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerHapticPlayer {
    public Lazy authInteractionProperties$delegate;
    public dagger.Lazy msdlPlayer;

    public final void playAuthenticationFeedback(boolean z) {
        ((MSDLPlayer) this.msdlPlayer.get()).playToken(z ? MSDLToken.UNLOCK : MSDLToken.FAILURE, (AuthInteractionProperties) this.authInteractionProperties$delegate.getValue());
    }
}
