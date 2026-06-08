package com.android.systemui.qs.tiles;

import android.content.DialogInterface;
import android.util.Log;
import android.widget.EditText;
import com.android.internal.net.VpnProfile;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VpnTile$$ExternalSyntheticLambda3 implements DialogInterface.OnClickListener {
    public /* synthetic */ VpnTile f$0;
    public /* synthetic */ VpnProfile f$1;
    public /* synthetic */ EditText f$2;
    public /* synthetic */ EditText f$3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        VpnTile vpnTile = this.f$0;
        VpnProfile vpnProfile = this.f$1;
        EditText editText = this.f$2;
        EditText editText2 = this.f$3;
        vpnProfile.username = editText.getText().toString();
        vpnProfile.password = editText2.getText().toString();
        SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) vpnTile.mController;
        securityControllerImpl.getClass();
        try {
            securityControllerImpl.mVpnManager.startLegacyVpn(vpnProfile);
        } catch (IllegalStateException e) {
            Log.e("SecurityController", "Failed to connect", e);
        }
    }
}
