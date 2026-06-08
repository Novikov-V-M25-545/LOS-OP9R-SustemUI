package com.android.wm.shell.pip2.phone;

import android.os.Bundle;
import com.android.wm.shell.common.pip.PipBoundsState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskListener$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PipTaskListener f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipTaskListener pipTaskListener = this.f$0;
        float f = this.f$1;
        PipBoundsState pipBoundsState = pipTaskListener.mPipBoundsState;
        pipBoundsState.setAspectRatio(f);
        if (pipTaskListener.mPipBoundsAlgorithm.transformBoundsToAspectRatioIfValid(pipBoundsState.getBounds(), pipBoundsState.mAspectRatio, true, false).equals(pipBoundsState.getBounds())) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("animating_aspect_ratio_change", true);
        pipTaskListener.mPipTransitionState.setState(5, bundle);
    }
}
