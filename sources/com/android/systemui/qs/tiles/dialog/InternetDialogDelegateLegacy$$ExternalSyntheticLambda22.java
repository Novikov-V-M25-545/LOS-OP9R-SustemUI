package com.android.systemui.qs.tiles.dialog;

import android.content.DialogInterface;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda22 implements DialogInterface.OnClickListener {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ int f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        int i2 = this.f$1;
        InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
        TelephonyManager telephonyManager = (TelephonyManager) internetDetailsContentController.mSubIdTelephonyManagerMap.getOrDefault(Integer.valueOf(i2), internetDetailsContentController.mTelephonyManager);
        if (telephonyManager != null) {
            telephonyManager.setMobileDataPolicyEnabled(3, false);
        } else if (InternetDetailsContentController.DEBUG) {
            Log.d("InternetDetailsContentController", "TelephonyManager is null, can not set mobile data.");
        }
        LinearLayout linearLayout = internetDialogDelegateLegacy.mSecondaryMobileNetworkLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }
}
