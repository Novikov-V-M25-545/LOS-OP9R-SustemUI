package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.phone.PipScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipScheduler$$ExternalSyntheticLambda1 implements PipScheduler.PipAlphaAnimatorSupplier {
    @Override // com.android.wm.shell.pip2.phone.PipScheduler.PipAlphaAnimatorSupplier
    public final PipAlphaAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl) {
        return new PipAlphaAnimator(context, pipSurfaceTransactionHelper, surfaceControl, null, null, 1);
    }
}
