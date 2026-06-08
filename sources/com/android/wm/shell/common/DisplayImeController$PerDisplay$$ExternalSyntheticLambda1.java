package com.android.wm.shell.common;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.wm.shell.common.DisplayImeController;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayImeController$PerDisplay$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DisplayImeController.PerDisplay f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ boolean f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DisplayImeController.PerDisplay perDisplay = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        boolean z = this.f$2;
        SurfaceControl.Transaction transactionAcquire = perDisplay.this$0.mTransactionPool.acquire();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = perDisplay.mImeSourceControl.getSurfacePosition().x;
        float f = perDisplay.mImeSourceControl.getSurfacePosition().y;
        float fHeight = (int) (((1.0f - fFloatValue) * perDisplay.mImeFrame.height()) + f);
        transactionAcquire.setPosition(surfaceControl, i, fHeight);
        if (!perDisplay.mAnimateAlpha && !z) {
            fFloatValue = 1.0f;
        }
        transactionAcquire.setAlpha(surfaceControl, fFloatValue);
        DisplayImeController displayImeController = perDisplay.this$0;
        int i2 = perDisplay.mDisplayId;
        int iImeTop = perDisplay.imeTop(fHeight, f);
        synchronized (displayImeController.mPositionProcessors) {
            try {
                ArrayList arrayList = displayImeController.mPositionProcessors;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((DisplayImeController.ImePositionProcessor) obj).onImePositionChanged(i2, iImeTop);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        transactionAcquire.apply();
        perDisplay.this$0.mTransactionPool.release(transactionAcquire);
    }
}
