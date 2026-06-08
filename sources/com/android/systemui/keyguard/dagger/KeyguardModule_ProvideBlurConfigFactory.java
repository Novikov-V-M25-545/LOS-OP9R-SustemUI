package com.android.systemui.keyguard.dagger;

import android.content.res.Resources;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.wm.shell.R;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardModule_ProvideBlurConfigFactory implements Provider {
    public static BlurConfig provideBlurConfig(Resources resources) {
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.max_shade_window_blur_radius);
        BlurConfig blurConfig = new BlurConfig();
        blurConfig.maxBlurRadiusPx = dimensionPixelSize;
        VarHandle.storeStoreFence();
        return blurConfig;
    }
}
