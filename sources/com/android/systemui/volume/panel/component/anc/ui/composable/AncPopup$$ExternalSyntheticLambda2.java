package com.android.systemui.volume.panel.component.anc.ui.composable;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AncPopup$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemUIDialog f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SystemUIDialog systemUIDialog = this.f$0;
        switch (i) {
            case 0:
                systemUIDialog.dismiss();
                break;
            default:
                systemUIDialog.dismiss();
                break;
        }
        return Unit.INSTANCE;
    }
}
