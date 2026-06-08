package com.android.systemui.communal.ui.compose.section;

import android.content.DialogInterface;
import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ MutableState $dismissingDueToCancel$delegate;
    public /* synthetic */ Function0 $onDismiss;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (((Boolean) this.$dismissingDueToCancel$delegate.getValue()).booleanValue()) {
            return;
        }
        this.$onDismiss.invoke();
    }
}
