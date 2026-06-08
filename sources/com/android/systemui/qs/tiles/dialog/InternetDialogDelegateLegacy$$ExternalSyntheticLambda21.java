package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.DialogInterface;
import com.android.systemui.Prefs;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda21 implements DialogInterface.OnClickListener {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ Context f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        Context context = this.f$1;
        internetDialogDelegateLegacy.mInternetDetailsContentController.setMobileDataEnabled(internetDialogDelegateLegacy.mDefaultDataSubId, context, false);
        internetDialogDelegateLegacy.mMobileDataToggle.setChecked(false);
        Prefs.putBoolean(context, "QsHasTurnedOffMobileData", true);
    }
}
