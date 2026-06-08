package com.android.systemui.unfold;

import com.android.systemui.util.concurrency.PendingTasksContainer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UnfoldLightRevealOverlayAnimation f$0;
    public /* synthetic */ PendingTasksContainer.AnonymousClass1 f$1;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation r0 = r4.f$0
            com.android.systemui.util.concurrency.PendingTasksContainer$registerTask$1 r4 = r4.f$1
            java.lang.String r1 = "UnfoldLightRevealOverlayAnimation#onScreenTurningOn"
            android.os.Trace.beginSection(r1)
            boolean r1 = r0.isFolded     // Catch: java.lang.Throwable -> L55
            r2 = 0
            if (r1 != 0) goto L43
            boolean r1 = r0.isUnfoldHandled     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L43
            android.content.ContentResolver r1 = r0.contentResolver     // Catch: java.lang.Throwable -> L55
            java.lang.String r3 = "animator_duration_scale"
            java.lang.String r1 = android.provider.Settings.Global.getString(r1, r3)     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L27
            java.lang.Float r1 = kotlin.text.StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(r1)     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L27
            float r1 = r1.floatValue()     // Catch: java.lang.Throwable -> L55
            goto L29
        L27:
            r1 = 1065353216(0x3f800000, float:1.0)
        L29:
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2f
            goto L43
        L2f:
            com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$AddOverlayReason r1 = com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation.AddOverlayReason.UNFOLD     // Catch: java.lang.Throwable -> L55
            r0.overlayAddReason = r1     // Catch: java.lang.Throwable -> L55
            com.android.systemui.unfold.FullscreenLightRevealAnimationController r1 = r0.controller     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L38
            r1 = r2
        L38:
            float r2 = r0.calculateRevealAmount(r2)     // Catch: java.lang.Throwable -> L55
            r1.addOverlay(r2, r4)     // Catch: java.lang.Throwable -> L55
            r4 = 1
            r0.isUnfoldHandled = r4     // Catch: java.lang.Throwable -> L55
            goto L4f
        L43:
            com.android.systemui.unfold.FullscreenLightRevealAnimationController r0 = r0.controller     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L48
            goto L49
        L48:
            r2 = r0
        L49:
            r2.ensureOverlayRemoved()     // Catch: java.lang.Throwable -> L55
            r4.run()     // Catch: java.lang.Throwable -> L55
        L4f:
            android.os.Trace.endSection()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L55:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0.invoke():java.lang.Object");
    }
}
