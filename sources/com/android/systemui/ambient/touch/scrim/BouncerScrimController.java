package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerScrimController implements ScrimController {
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;

    @Override // com.android.systemui.ambient.touch.scrim.ScrimController
    public final void expand(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        this.mStatusBarKeyguardViewManager.onPanelExpansionChanged(shadeExpansionChangeEvent);
    }

    @Override // com.android.systemui.ambient.touch.scrim.ScrimController
    public final void reset$1() {
        this.mStatusBarKeyguardViewManager.reset(false, false);
    }

    @Override // com.android.systemui.ambient.touch.scrim.ScrimController
    public final void show(boolean z) {
        this.mStatusBarKeyguardViewManager.showPrimaryBouncer("BouncerScrimController#show", z);
    }
}
