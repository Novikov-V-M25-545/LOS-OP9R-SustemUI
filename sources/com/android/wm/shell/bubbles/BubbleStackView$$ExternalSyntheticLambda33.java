package com.android.wm.shell.bubbles;

import android.window.ScreenCaptureInternal;
import com.android.wm.shell.bubbles.BubbleStackView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda33 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda1 f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda33(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleStackView bubbleStackView = this.f$0;
                BubbleStackView$$ExternalSyntheticLambda1 bubbleStackView$$ExternalSyntheticLambda1 = this.f$1;
                ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = bubbleStackView.mAnimatingOutBubbleBuffer;
                if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null || bubbleStackView.mAnimatingOutBubbleBuffer.getHardwareBuffer().isClosed()) {
                    bubbleStackView$$ExternalSyntheticLambda1.accept(Boolean.FALSE);
                } else if (bubbleStackView.mIsExpanded && bubbleStackView.mAnimatingOutSurfaceReady) {
                    bubbleStackView.mAnimatingOutSurfaceView.getHolder().getSurface().attachAndQueueBufferWithColorSpace(bubbleStackView.mAnimatingOutBubbleBuffer.getHardwareBuffer(), bubbleStackView.mAnimatingOutBubbleBuffer.getColorSpace());
                    bubbleStackView.mAnimatingOutSurfaceView.setAlpha(1.0f);
                    bubbleStackView.mExpandedViewContainer.setVisibility(4);
                    BubbleStackView.AnonymousClass1 anonymousClass1 = bubbleStackView.mSurfaceSynchronizer;
                    BubbleStackView$$ExternalSyntheticLambda33 bubbleStackView$$ExternalSyntheticLambda33 = new BubbleStackView$$ExternalSyntheticLambda33(1);
                    bubbleStackView$$ExternalSyntheticLambda33.f$0 = bubbleStackView;
                    bubbleStackView$$ExternalSyntheticLambda33.f$1 = bubbleStackView$$ExternalSyntheticLambda1;
                    VarHandle.storeStoreFence();
                    anonymousClass1.getClass();
                    BubbleStackView.AnonymousClass1.syncSurfaceAndRun(bubbleStackView$$ExternalSyntheticLambda33);
                } else {
                    bubbleStackView$$ExternalSyntheticLambda1.accept(Boolean.FALSE);
                }
                break;
            default:
                BubbleStackView bubbleStackView2 = this.f$0;
                BubbleStackView$$ExternalSyntheticLambda1 bubbleStackView$$ExternalSyntheticLambda12 = this.f$1;
                BubbleStackView$$ExternalSyntheticLambda56 bubbleStackView$$ExternalSyntheticLambda56 = new BubbleStackView$$ExternalSyntheticLambda56(0);
                bubbleStackView$$ExternalSyntheticLambda56.f$0 = bubbleStackView$$ExternalSyntheticLambda12;
                VarHandle.storeStoreFence();
                bubbleStackView2.post(bubbleStackView$$ExternalSyntheticLambda56);
                break;
        }
    }
}
