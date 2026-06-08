package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.headsup.AvalancheController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvalancheController$logDroppedHunsInBackground$1 implements Runnable {
    public /* synthetic */ int $numDropped;
    public /* synthetic */ AvalancheController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        if (1 > this.$numDropped) {
            return;
        }
        while (true) {
            this.this$0.uiEventLogger.log(AvalancheController.ThrottleEvent.AVALANCHE_THROTTLING_HUN_DROPPED);
            if (i == this.$numDropped) {
                return;
            } else {
                i++;
            }
        }
    }
}
