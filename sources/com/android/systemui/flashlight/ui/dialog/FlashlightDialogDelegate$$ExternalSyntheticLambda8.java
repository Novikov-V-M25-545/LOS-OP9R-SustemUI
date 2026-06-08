package com.android.systemui.flashlight.ui.dialog;

import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlashlightDialogDelegate$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ FlashlightSliderViewModel f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FlashlightSliderViewModel flashlightSliderViewModel = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        flashlightSliderViewModel.setFlashlightLevel(0, false);
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }
}
