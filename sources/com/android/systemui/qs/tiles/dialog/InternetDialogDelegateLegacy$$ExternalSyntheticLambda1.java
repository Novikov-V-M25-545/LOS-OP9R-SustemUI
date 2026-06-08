package com.android.systemui.qs.tiles.dialog;

import androidx.lifecycle.Observer;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda1 implements Observer {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f$0.updateDialogUI((InternetDialogDelegateLegacy.InternetContent) obj);
    }
}
