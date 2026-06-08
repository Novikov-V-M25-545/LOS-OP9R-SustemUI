package com.android.systemui.flashlight.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlashlightDialogDelegate$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ FlashlightDialogDelegate f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlashlightDialogDelegate flashlightDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.createDialog.<anonymous> (FlashlightDialogDelegate.kt:88)");
        }
        flashlightDialogDelegate.FlashlightDialogContent(systemUIDialog, composer, iIntValue & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
