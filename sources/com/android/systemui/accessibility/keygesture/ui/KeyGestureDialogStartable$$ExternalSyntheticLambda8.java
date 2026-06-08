package com.android.systemui.accessibility.keygesture.ui;

import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate f$0;
    public /* synthetic */ KeyGestureConfirmInfo f$1;
    public /* synthetic */ SystemUIDialog f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyGestureDialogStartable.BaseDialogDelegate baseDialogDelegate = this.f$0;
        KeyGestureConfirmInfo keyGestureConfirmInfo = this.f$1;
        SystemUIDialog systemUIDialog = this.f$2;
        baseDialogDelegate.onPositiveButtonClick(keyGestureConfirmInfo);
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }
}
