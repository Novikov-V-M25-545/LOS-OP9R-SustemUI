package com.android.systemui.shade;

import com.android.systemui.statusbar.phone.TapAgainView;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesTapAgainViewFactory implements Provider {
    public static TapAgainView providesTapAgainView(NotificationPanelView notificationPanelView) {
        TapAgainView tapAgainView = (TapAgainView) notificationPanelView.requireViewById(R.id.shade_falsing_tap_again);
        tapAgainView.getClass();
        return tapAgainView;
    }
}
