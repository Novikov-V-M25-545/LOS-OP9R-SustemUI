package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.statusbar.StatusBarIconView;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1 implements FlowCollector {
    public /* synthetic */ ContrastColorUtil $contrastColorUtil$inlined;
    public /* synthetic */ StatusBarIconView $view$inlined;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:5:0x000f, B:7:0x0020, B:9:0x002b, B:20:0x005a, B:10:0x0030, B:16:0x0046, B:18:0x0056), top: B:28:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.systemui.statusbar.StatusBarIconView r8 = r6.$view$inlined
            r0 = 4096(0x1000, double:2.0237E-320)
            boolean r2 = android.os.Trace.isTagEnabled(r0)
            if (r2 == 0) goto Lf
            java.lang.String r3 = "SBIV#bindIconColors"
            android.os.Trace.traceBegin(r0, r3)
        Lf:
            com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel$IconColorsImpl r7 = (com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel.IconColorsImpl) r7     // Catch: java.lang.Throwable -> L44
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L44
            r4 = 2131362779(0x7f0a03db, float:1.8345348E38)
            java.lang.Object r4 = r8.getTag(r4)     // Catch: java.lang.Throwable -> L44
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Throwable -> L44
            if (r4 == 0) goto L46
            com.android.internal.util.ContrastColorUtil r6 = r6.$contrastColorUtil$inlined     // Catch: java.lang.Throwable -> L44
            r4 = 2131362778(0x7f0a03da, float:1.8345346E38)
            java.lang.Object r5 = r8.getTag(r4)     // Catch: java.lang.Throwable -> L44
            if (r5 == 0) goto L30
            boolean r6 = r3.equals(r5)     // Catch: java.lang.Throwable -> L44
            goto L3f
        L30:
            android.graphics.drawable.Drawable r3 = r8.getDrawable()     // Catch: java.lang.Throwable -> L44
            boolean r6 = r6.isGrayscaleIcon(r3)     // Catch: java.lang.Throwable -> L44
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L44
            r8.setTag(r4, r3)     // Catch: java.lang.Throwable -> L44
        L3f:
            if (r6 == 0) goto L42
            goto L46
        L42:
            r6 = 0
            goto L5a
        L44:
            r6 = move-exception
            goto L6a
        L46:
            android.graphics.Rect r6 = new android.graphics.Rect     // Catch: java.lang.Throwable -> L44
            r6.<init>()     // Catch: java.lang.Throwable -> L44
            com.android.systemui.util.view.ViewUtilKt.viewBoundsOnScreen(r6, r8)     // Catch: java.lang.Throwable -> L44
            java.util.Collection r3 = r7.areas     // Catch: java.lang.Throwable -> L44
            boolean r6 = com.android.systemui.plugins.DarkIconDispatcher.isInAreas(r3, r6)     // Catch: java.lang.Throwable -> L44
            if (r6 == 0) goto L59
            int r6 = r7.tint     // Catch: java.lang.Throwable -> L44
            goto L5a
        L59:
            r6 = -1
        L5a:
            r8.setStaticDrawableColor(r6)     // Catch: java.lang.Throwable -> L44
            int r6 = r7.tint     // Catch: java.lang.Throwable -> L44
            r8.setDecorColor(r6)     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L67
            android.os.Trace.traceEnd(r0)
        L67:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6a:
            if (r2 == 0) goto L6f
            android.os.Trace.traceEnd(r0)
        L6f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
