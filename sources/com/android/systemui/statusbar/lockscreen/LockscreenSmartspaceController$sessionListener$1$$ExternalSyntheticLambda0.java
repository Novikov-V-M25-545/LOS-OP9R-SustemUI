package com.android.systemui.statusbar.lockscreen;

import android.content.Intent;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LockscreenSmartspaceController f$0;
    public /* synthetic */ Intent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.f$0;
        Intent intent = this.f$1;
        if (!lockscreenSmartspaceController.falsingManager.isFalseTap(1)) {
            lockscreenSmartspaceController.activityStarter.startActivity(intent, true, (ActivityTransitionAnimator.Controller) null, false);
        }
        return Unit.INSTANCE;
    }
}
