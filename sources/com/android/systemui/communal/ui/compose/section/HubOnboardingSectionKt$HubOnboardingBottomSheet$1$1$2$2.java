package com.android.systemui.communal.ui.compose.section;

import android.content.DialogInterface;
import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2 implements DialogInterface.OnCancelListener {
    public /* synthetic */ MutableState $dismissingDueToCancel$delegate;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.$dismissingDueToCancel$delegate.setValue(Boolean.TRUE);
    }
}
