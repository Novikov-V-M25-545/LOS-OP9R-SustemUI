package com.android.systemui.statusbar;

import android.os.Trace;
import android.view.Choreographer;
import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.shade.NotificationShadeWindowView;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeDepthController$updateBlurCallback$1 implements Choreographer.FrameCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationShadeDepthController this$0;

    public /* synthetic */ NotificationShadeDepthController$updateBlurCallback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.$r8$classId) {
            case 0:
                NotificationShadeDepthController notificationShadeDepthController = this.this$0;
                notificationShadeDepthController.updateScheduled = false;
                Pair pairComputeBlurAndZoomOut = notificationShadeDepthController.computeBlurAndZoomOut();
                int iIntValue = ((Number) pairComputeBlurAndZoomOut.component1()).intValue();
                float fFloatValue = ((Number) pairComputeBlurAndZoomOut.component2()).floatValue();
                float fZoomOutAsScale = this.this$0.zoomOutAsScale(fFloatValue);
                Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "shade_blur_radius"), iIntValue);
                NotificationShadeDepthController notificationShadeDepthController2 = this.this$0;
                BlurUtils blurUtils = notificationShadeDepthController2.blurUtils;
                NotificationShadeWindowView notificationShadeWindowView = notificationShadeDepthController2.root;
                if (notificationShadeWindowView == null) {
                    notificationShadeWindowView = null;
                }
                blurUtils.applyBlur(notificationShadeWindowView.getViewRootImpl(), iIntValue, false, fZoomOutAsScale);
                NotificationShadeDepthController.access$onBlurApplied(this.this$0, iIntValue, fFloatValue);
                break;
            default:
                NotificationShadeDepthController notificationShadeDepthController3 = this.this$0;
                notificationShadeDepthController3.updateScheduled = false;
                this.this$0.onZoomOutChanged(((Number) notificationShadeDepthController3.computeBlurAndZoomOut().component2()).floatValue());
                break;
        }
    }
}
