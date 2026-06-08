package com.android.wm.shell.back;

import android.animation.ValueAnimator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda4 implements ValueAnimator.DurationScaleChangeListener {
    public /* synthetic */ BackAnimationController f$0;

    @Override // android.animation.ValueAnimator.DurationScaleChangeListener
    public final void onChanged(float f) {
        BackAnimationController backAnimationController = this.f$0;
        ShellExecutor shellExecutor = backAnimationController.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = new BackAnimationController$$ExternalSyntheticLambda3(6);
        backAnimationController$$ExternalSyntheticLambda3.f$0 = backAnimationController;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(backAnimationController$$ExternalSyntheticLambda3);
    }
}
