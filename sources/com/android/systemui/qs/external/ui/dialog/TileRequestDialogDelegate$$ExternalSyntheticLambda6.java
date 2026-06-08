package com.android.systemui.qs.external.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileRequestDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    public /* synthetic */ TileRequestDialogDelegate$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                TileRequestDialogDelegate tileRequestDialogDelegate = this.f$0;
                SystemUIDialog systemUIDialog = this.f$1;
                tileRequestDialogDelegate.dialogListener.onClick(systemUIDialog, -2);
                systemUIDialog.dismiss();
                return Unit.INSTANCE;
            case 1:
                TileRequestDialogDelegate tileRequestDialogDelegate2 = this.f$0;
                SystemUIDialog systemUIDialog2 = this.f$1;
                tileRequestDialogDelegate2.dialogListener.onClick(systemUIDialog2, -1);
                systemUIDialog2.dismiss();
                return Unit.INSTANCE;
            default:
                TileRequestDialogDelegate tileRequestDialogDelegate3 = this.f$0;
                return tileRequestDialogDelegate3.tileRequestDialogViewModelFactory.create(this.f$1.getContext(), tileRequestDialogDelegate3.tileData);
        }
    }
}
