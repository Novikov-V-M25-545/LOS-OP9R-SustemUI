package com.android.systemui.statusbar.pipeline.battery.ui.binder;

import android.graphics.Rect;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnifiedBatteryViewBinder$bind$1$1$1$1$1$isDark$2$1 implements IsAreaDark {
    public static final UnifiedBatteryViewBinder$bind$1$1$1$1$1$isDark$2$1 INSTANCE = new UnifiedBatteryViewBinder$bind$1$1$1$1$1$isDark$2$1();

    @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
    public final boolean isDarkTheme(Rect rect) {
        return true;
    }
}
