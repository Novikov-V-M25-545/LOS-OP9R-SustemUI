package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.back.BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DialogDelegate {
    default BackAnimationSpec getBackAnimationSpec(SystemUIDialog$$ExternalSyntheticLambda2 systemUIDialog$$ExternalSyntheticLambda2) {
        Interpolator interpolator = Interpolators.BACK_GESTURE;
        Interpolator interpolator2 = Interpolators.LINEAR;
        BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1 backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1 = new BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1();
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$displayMetricsProvider = systemUIDialog$$ExternalSyntheticLambda2;
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$translateXEasing = interpolator;
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$translateYEasing = interpolator2;
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$scaleEasing = interpolator;
        VarHandle.storeStoreFence();
        return backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1;
    }

    default int getHeight(SystemUIDialog systemUIDialog) {
        int i = SystemUIDialog.$r8$clinit;
        return -2;
    }

    default int getWidth(SystemUIDialog systemUIDialog) {
        return SystemUIDialog.getDefaultDialogWidth(systemUIDialog);
    }

    default void beforeCreate(Dialog dialog) {
    }

    default void onStart(Dialog dialog) {
    }

    default void onStop(Dialog dialog) {
    }

    default void onConfigurationChanged(Dialog dialog, Configuration configuration) {
    }

    default void onCreate(Dialog dialog, Bundle bundle) {
    }

    default void onWindowFocusChanged(Dialog dialog, boolean z) {
    }
}
