package com.android.systemui.qs.tiles;

import android.content.DialogInterface;
import com.android.internal.net.VpnProfile;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VpnTile$$ExternalSyntheticLambda2 implements DialogInterface.OnClickListener {
    public /* synthetic */ VpnTile f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ List f$3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        VpnTile vpnTile = this.f$0;
        int i2 = this.f$1;
        List list = this.f$2;
        List list2 = this.f$3;
        if (i < i2) {
            vpnTile.getClass();
            vpnTile.connectVpnOrAskForCredentials((VpnProfile) list.get(i));
        } else {
            ((SecurityControllerImpl) vpnTile.mController).launchVpnApp((String) list2.get(i - i2));
        }
    }
}
