package com.android.systemui.qs.tiles;

import android.content.DialogInterface;
import com.android.systemui.Prefs;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DataSaverTile$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public /* synthetic */ DataSaverTile f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        DataSaverTile dataSaverTile = this.f$0;
        dataSaverTile.toggleDataSaver();
        Prefs.putBoolean(dataSaverTile.mContext, "QsDataSaverDialogShown", true);
    }
}
