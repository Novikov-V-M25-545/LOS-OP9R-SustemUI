package com.android.systemui.media.controls.ui.controller;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$2 implements View.OnLayoutChangeListener {
    public /* synthetic */ MediaCarouselController this$0;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    @Override // android.view.View.OnLayoutChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        /*
            r0 = this;
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            int r2 = r1.mediaFrameHeight
            android.view.ViewGroup r1 = r1.mediaFrame
            int r1 = r1.getHeight()
            if (r2 != r1) goto L18
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            int r2 = r1.mediaFrameWidth
            android.view.ViewGroup r1 = r1.mediaFrame
            int r1 = r1.getWidth()
            if (r2 == r1) goto L64
        L18:
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            android.view.ViewGroup r2 = r1.mediaFrame
            int r2 = r2.getHeight()
            r1.mediaFrameHeight = r2
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            android.view.ViewGroup r2 = r1.mediaFrame
            int r2 = r2.getWidth()
            r1.mediaFrameWidth = r2
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            com.android.systemui.media.controls.ui.controller.MediaCarouselControllerLogger r2 = r1.debugLogger
            android.view.ViewGroup r1 = r1.mediaFrame
            android.graphics.Rect r1 = com.android.systemui.util.ConvenienceExtensionsKt.getBoundsOnScreen(r1)
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r3 = r0.this$0
            int r3 = r3.desiredLocation
            com.android.systemui.log.LogBuffer r2 = r2.buffer
            com.android.systemui.log.core.LogLevel r4 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.media.controls.ui.controller.MediaCarouselControllerLogger$$ExternalSyntheticLambda0 r5 = new com.android.systemui.media.controls.ui.controller.MediaCarouselControllerLogger$$ExternalSyntheticLambda0
            r6 = 2
            r5.<init>(r6)
            r6 = 0
            java.lang.String r7 = "MediaCarouselCtlrLog"
            com.android.systemui.log.core.LogMessage r4 = r2.obtain(r7, r4, r5, r6)
            r5 = r4
            com.android.systemui.log.LogMessageImpl r5 = (com.android.systemui.log.LogMessageImpl) r5
            java.lang.String r6 = "layout change"
            r5.str1 = r6
            int r6 = r1.width()
            r5.int1 = r6
            int r1 = r1.height()
            r5.int2 = r1
            long r6 = (long) r3
            r5.long1 = r6
            r2.commit(r4)
        L64:
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r0 = r0.this$0
            r0.updatePageIndicatorLocation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaCarouselController$setUpListenersAndCallbacks$2.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
    }
}
