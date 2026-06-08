package com.android.systemui.statusbar.phone.domain.interactor;

import android.graphics.Rect;
import com.android.systemui.plugins.DarkIconDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DarkIconInteractor$Companion$toIsAreaDark$2$1 implements IsAreaDark {
    public /* synthetic */ DarkStateWithoutIntensity $darkState;

    @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
    public final boolean isDarkTheme(Rect rect) {
        DarkStateWithoutIntensity darkStateWithoutIntensity = this.$darkState;
        if (DarkIconDispatcher.isInAreas(darkStateWithoutIntensity.darkIconAreas, rect)) {
            return darkStateWithoutIntensity.isDarkTheme;
        }
        return true;
    }
}
