package com.android.systemui.keyguard.ui.binder;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSettingsViewBinder$animateVisibility$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $this_animateVisibility;
    public /* synthetic */ boolean $visible;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.$visible) {
                    this.$this_animateVisibility.setAlpha(0.0f);
                    this.$this_animateVisibility.setVisibility(0);
                }
                break;
            default:
                if (!this.$visible) {
                    this.$this_animateVisibility.setVisibility(8);
                }
                break;
        }
    }
}
