package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import com.android.app.animation.Interpolators;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialViewBinderKt$animateCredentialViewIn$1 implements Runnable {
    public /* synthetic */ View $this_animateCredentialViewIn;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_animateCredentialViewIn.animate().translationY(0.0f).setDuration(150L).alpha(1.0f).setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN).withLayer().start();
    }
}
