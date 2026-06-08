package com.android.systemui.qs;

import android.content.Intent;
import com.android.systemui.animation.ActivityTransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeaderPrivacyIconsController$showSafetyCenter$1$1 implements Runnable {
    public /* synthetic */ Intent $startSafetyCenter;
    public /* synthetic */ HeaderPrivacyIconsController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        headerPrivacyIconsController.activityStarter.startActivity(this.$startSafetyCenter, true, (ActivityTransitionAnimator.Controller) ActivityTransitionAnimator.Companion.fromView$default(headerPrivacyIconsController.privacyChip, null, 62));
    }
}
