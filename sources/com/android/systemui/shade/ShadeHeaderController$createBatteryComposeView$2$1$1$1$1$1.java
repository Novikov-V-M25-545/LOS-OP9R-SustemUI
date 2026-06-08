package com.android.systemui.shade;

import android.graphics.Rect;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController$createBatteryComposeView$2$1$1$1$1$1 implements IsAreaDark {
    public /* synthetic */ boolean $dark;

    @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
    public final boolean isDarkTheme(Rect rect) {
        return this.$dark;
    }
}
