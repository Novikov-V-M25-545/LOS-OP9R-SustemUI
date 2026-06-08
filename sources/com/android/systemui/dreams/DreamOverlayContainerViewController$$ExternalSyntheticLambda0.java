package com.android.systemui.dreams;

import android.os.Handler;
import android.util.MathUtils;
import com.android.systemui.doze.util.BurnInHelperKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayContainerViewController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DreamOverlayContainerViewController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.f$0;
        int iRound = dreamOverlayContainerViewController.mMaxBurnInOffset;
        long jCurrentTimeMillis = System.currentTimeMillis() - dreamOverlayContainerViewController.mJitterStartTimeMillis;
        long j = dreamOverlayContainerViewController.mMillisUntilFullJitter;
        if (jCurrentTimeMillis < j) {
            iRound = Math.round(MathUtils.lerp(0.0f, iRound, jCurrentTimeMillis / j));
        }
        int i = iRound / 2;
        int burnInOffset = BurnInHelperKt.getBurnInOffset(iRound, true) - i;
        int burnInOffset2 = BurnInHelperKt.getBurnInOffset(iRound, false) - i;
        ((DreamOverlayContainerView) dreamOverlayContainerViewController.mView).setTranslationX(burnInOffset);
        ((DreamOverlayContainerView) dreamOverlayContainerViewController.mView).setTranslationY(burnInOffset2);
        Handler handler = dreamOverlayContainerViewController.mHandler;
        DreamOverlayContainerViewController$$ExternalSyntheticLambda0 dreamOverlayContainerViewController$$ExternalSyntheticLambda0 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda0();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda0.f$0 = dreamOverlayContainerViewController;
        VarHandle.storeStoreFence();
        handler.postDelayed(dreamOverlayContainerViewController$$ExternalSyntheticLambda0, dreamOverlayContainerViewController.mBurnInProtectionUpdateInterval);
    }
}
