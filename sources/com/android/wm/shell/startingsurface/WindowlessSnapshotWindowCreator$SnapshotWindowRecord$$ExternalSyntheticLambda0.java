package com.android.wm.shell.startingsurface;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.wm.shell.startingsurface.WindowlessSnapshotWindowCreator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ WindowlessSnapshotWindowCreator.SnapshotWindowRecord f$0;
    public /* synthetic */ ValueAnimator f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        WindowlessSnapshotWindowCreator.SnapshotWindowRecord snapshotWindowRecord = this.f$0;
        ValueAnimator valueAnimator2 = this.f$1;
        SurfaceControl.Transaction transaction = this.f$2;
        SurfaceControl surfaceControl = snapshotWindowRecord.mChildSurface;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            valueAnimator2.cancel();
        } else {
            transaction.setAlpha(snapshotWindowRecord.mChildSurface, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            transaction.apply();
        }
    }
}
