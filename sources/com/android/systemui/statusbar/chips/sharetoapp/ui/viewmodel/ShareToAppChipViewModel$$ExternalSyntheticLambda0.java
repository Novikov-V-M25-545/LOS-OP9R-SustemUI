package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import com.android.systemui.animation.DialogCuj;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShareToAppChipViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DialogCuj dialogCuj = ShareToAppChipViewModel.DIALOG_CUJ;
                return "The media projection stop dialog was dismissed";
            case 1:
                DialogCuj dialogCuj2 = ShareToAppChipViewModel.DIALOG_CUJ;
                return "Stop sharing requested from dialog";
            default:
                return "Hiding the chip as stop dialog is being shown";
        }
    }
}
