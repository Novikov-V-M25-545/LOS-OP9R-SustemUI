package com.android.wm.shell.bubbles;

import com.android.wm.shell.R;
import com.android.wm.shell.shared.bubbles.DismissView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DismissViewUtils {
    public static final DismissView.Config defaultConfig;

    static {
        DismissView.Config config = new DismissView.Config();
        config.dismissViewResId = R.id.dismiss_view;
        config.targetSizeResId = R.dimen.floating_dismiss_background_size;
        config.iconSizeResId = R.dimen.floating_dismiss_icon_size;
        config.bottomMarginResId = R.dimen.floating_dismiss_bottom_margin;
        config.floatingGradientHeightResId = R.dimen.floating_dismiss_gradient_height;
        config.floatingGradientColorResId = android.R.color.system_neutral1_900;
        config.backgroundResId = R.drawable.floating_dismiss_background;
        config.iconResId = R.drawable.floating_dismiss_ic_close;
        config.applyMarginOverNavBarInset = true;
        VarHandle.storeStoreFence();
        defaultConfig = config;
    }
}
