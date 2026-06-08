package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneStatusBarViewController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ PhoneStatusBarViewController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shade_window_goes_around is enabled.");
        }
        Clock clock = this.this$0.clock;
        if (clock == null) {
            clock = null;
        }
        clock.onDensityOrFontScaleChanged();
    }
}
