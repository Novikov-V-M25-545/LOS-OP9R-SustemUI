package com.android.systemui.statusbar.disableflags;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$$ExternalSyntheticLambda10;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisableStateTracker implements CommandQueue.Callbacks {
    public KeyguardStatusBarViewController$$ExternalSyntheticLambda10 callback;
    public Integer displayId;
    public boolean isDisabled;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        Integer num = this.displayId;
        if (num == null || i != num.intValue()) {
            return;
        }
        boolean z2 = ((1048576 & i2) == 0 && (i3 & 2) == 0) ? false : true;
        if (this.isDisabled == z2) {
            return;
        }
        this.isDisabled = z2;
        this.callback.f$0.updateViewState();
    }
}
