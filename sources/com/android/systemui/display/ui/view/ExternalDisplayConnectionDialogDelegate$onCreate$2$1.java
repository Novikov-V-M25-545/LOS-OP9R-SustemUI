package com.android.systemui.display.ui.view;

import android.view.View;
import android.widget.Button;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExternalDisplayConnectionDialogDelegate$onCreate$2$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ ExternalDisplayConnectionDialogDelegate this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate = this.this$0;
                externalDisplayConnectionDialogDelegate.optionSelected = true;
                externalDisplayConnectionDialogDelegate.onStartDesktopClickListener.onClick(this.$this_apply);
                break;
            default:
                ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate2 = this.this$0;
                externalDisplayConnectionDialogDelegate2.optionSelected = true;
                externalDisplayConnectionDialogDelegate2.onStartMirroringClickListener.onClick(this.$this_apply);
                break;
        }
    }
}
