package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.back.BottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EdgeToEdgeDialogDelegate implements DialogDelegate {
    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final BackAnimationSpec getBackAnimationSpec(SystemUIDialog$$ExternalSyntheticLambda2 systemUIDialog$$ExternalSyntheticLambda2) {
        Interpolator interpolator = Interpolators.BACK_GESTURE;
        BottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1 bottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1 = new BottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1();
        bottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1.$displayMetricsProvider = systemUIDialog$$ExternalSyntheticLambda2;
        bottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1.$scaleEasing = interpolator;
        VarHandle.storeStoreFence();
        return bottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final /* bridge */ /* synthetic */ int getHeight(SystemUIDialog systemUIDialog) {
        return -1;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final /* bridge */ /* synthetic */ int getWidth(SystemUIDialog systemUIDialog) {
        return -1;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        Window window = ((SystemUIDialog) dialog).getWindow();
        if (window != null) {
            window.setGravity(81);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.setFitInsetsSides(0);
            window.getAttributes().layoutInDisplayCutoutMode = 3;
            window.setAttributes(attributes);
        }
    }
}
