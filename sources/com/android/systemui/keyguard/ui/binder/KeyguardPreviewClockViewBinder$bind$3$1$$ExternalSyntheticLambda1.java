package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import com.android.systemui.shared.clocks.ClockRegistry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClockRegistry f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ClockRegistry clockRegistry = this.f$0;
        ThemeConfig themeConfig = (ThemeConfig) obj;
        switch (i) {
            case 0:
                ClockSettings clockSettings = clockRegistry.settings;
                return ThemeConfig.copy$default(themeConfig, false, clockSettings != null ? clockSettings.getSeedColor() : null, 1, null);
            default:
                ClockSettings clockSettings2 = clockRegistry.settings;
                return ThemeConfig.copy$default(themeConfig, false, clockSettings2 != null ? clockSettings2.getSeedColor() : null, 1, null);
        }
    }
}
