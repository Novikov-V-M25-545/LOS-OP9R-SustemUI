package com.android.systemui.volume.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.CsdWarningDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogPlugin$showCsdWarningDialog$2$1 implements Function1 {
    public /* synthetic */ SystemUIDialog $dialog;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((CsdWarningDialog) this.$dialog).dismiss();
                break;
            default:
                ((VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1) this.$dialog).dismiss();
                break;
        }
        return Unit.INSTANCE;
    }
}
