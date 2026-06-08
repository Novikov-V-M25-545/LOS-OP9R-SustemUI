package com.android.systemui.qs.tiles;

import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProfilesTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ProfilesTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ProfilesTile profilesTile = this.f$0;
        Expandable expandable = this.f$1;
        KeyguardDismissUtil keyguardDismissUtil = profilesTile.mKeyguardDismissUtil;
        ProfilesTile$$ExternalSyntheticLambda1 profilesTile$$ExternalSyntheticLambda1 = new ProfilesTile$$ExternalSyntheticLambda1();
        profilesTile$$ExternalSyntheticLambda1.f$0 = profilesTile;
        profilesTile$$ExternalSyntheticLambda1.f$1 = expandable;
        VarHandle.storeStoreFence();
        keyguardDismissUtil.executeWhenUnlocked(profilesTile$$ExternalSyntheticLambda1, false, true);
    }
}
