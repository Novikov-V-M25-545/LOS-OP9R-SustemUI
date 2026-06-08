package com.android.systemui.qs.tiles;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.widget.Button;
import android.widget.EditText;
import com.android.internal.net.VpnConfig;
import com.android.internal.net.VpnProfile;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tiles.VpnTile;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VpnTile$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ VpnTile$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VpnTile vpnTile = (VpnTile) this.f$0;
                List list = (List) this.f$1;
                List list2 = (List) this.f$2;
                ArrayList arrayList = (ArrayList) list2;
                CharSequence[] charSequenceArr = new CharSequence[arrayList.size() + list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    charSequenceArr[i] = ((VpnProfile) list.get(i)).name;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    int i3 = size + i2;
                    try {
                        charSequenceArr[i3] = VpnConfig.getVpnLabel(vpnTile.mContext, (String) arrayList.get(i2));
                    } catch (PackageManager.NameNotFoundException unused) {
                        charSequenceArr[i3] = (CharSequence) arrayList.get(i2);
                    }
                }
                AlertDialog.Builder title = new AlertDialog.Builder(vpnTile.mContext).setTitle(R.string.quick_settings_vpn_connect_dialog_title);
                VpnTile$$ExternalSyntheticLambda2 vpnTile$$ExternalSyntheticLambda2 = new VpnTile$$ExternalSyntheticLambda2();
                vpnTile$$ExternalSyntheticLambda2.f$0 = vpnTile;
                vpnTile$$ExternalSyntheticLambda2.f$1 = size;
                vpnTile$$ExternalSyntheticLambda2.f$2 = list;
                vpnTile$$ExternalSyntheticLambda2.f$3 = list2;
                VarHandle.storeStoreFence();
                vpnTile.prepareAndShowDialog(title.setItems(charSequenceArr, vpnTile$$ExternalSyntheticLambda2).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).create());
                ((PanelInteractorImpl) vpnTile.mPanelInteractor).collapsePanels();
                break;
            default:
                EditText editText = (EditText) this.f$0;
                EditText editText2 = (EditText) this.f$1;
                Button button = ((AlertDialog) this.f$2).getButton(-1);
                VpnTile.UsernameAndPasswordWatcher usernameAndPasswordWatcher = new VpnTile.UsernameAndPasswordWatcher();
                usernameAndPasswordWatcher.mUserNameEditor = editText;
                usernameAndPasswordWatcher.mPasswordEditor = editText2;
                usernameAndPasswordWatcher.mOkButton = button;
                usernameAndPasswordWatcher.updateOkButtonState();
                VarHandle.storeStoreFence();
                editText.addTextChangedListener(usernameAndPasswordWatcher);
                editText2.addTextChangedListener(usernameAndPasswordWatcher);
                break;
        }
    }
}
