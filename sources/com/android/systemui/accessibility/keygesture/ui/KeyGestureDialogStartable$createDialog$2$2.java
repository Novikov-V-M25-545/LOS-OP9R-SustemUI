package com.android.systemui.accessibility.keygesture.ui;

import android.content.DialogInterface;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyGestureDialogStartable$createDialog$2$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate $delegate;
    public /* synthetic */ KeyGestureConfirmInfo $keyGestureConfirmInfo;
    public /* synthetic */ KeyGestureDialogStartable this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.$delegate.onDialogDismissed();
        this.this$0.currentDialog = null;
    }
}
