package com.android.systemui.media.controls.ui.controller;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import com.android.systemui.util.animation.MeasurementOutput;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHostStatesManager implements Dumpable {
    public final Set callbacks = new LinkedHashSet();
    public final Set controllers = new LinkedHashSet();
    public final Map carouselSizes = new LinkedHashMap();
    public final Map mediaHostStates = new LinkedHashMap();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onHostStateChanged(int i, MediaHostState mediaHostState);
    }

    public MediaHostStatesManager(DumpManager dumpManager) {
        dumpManager.registerNormalDumpable("MediaHostStatesManager", this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Controllers: " + this.controllers);
        printWriter.println("Callbacks: " + this.callbacks);
        for (Map.Entry entry : this.carouselSizes.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            MeasurementOutput measurementOutput = (MeasurementOutput) entry.getValue();
            int i = measurementOutput.measuredWidth;
            int i2 = measurementOutput.measuredHeight;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(iIntValue, i, "Size ", ": ", " x ");
            sbM.append(i2);
            printWriter.println(sbM.toString());
        }
        for (Map.Entry entry2 : this.mediaHostStates.entrySet()) {
            printWriter.println("Host " + ((Number) entry2.getKey()).intValue() + ": visible " + ((MediaHostState) entry2.getValue()).getVisible());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[Catch: all -> 0x005b, PHI: r7
  0x003d: PHI (r7v6 com.android.systemui.util.animation.MeasurementOutput) = 
  (r7v3 com.android.systemui.util.animation.MeasurementOutput)
  (r7v7 com.android.systemui.util.animation.MeasurementOutput)
 binds: [B:18:0x004b, B:14:0x003b] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x005b, blocks: (B:5:0x000d, B:6:0x001a, B:8:0x0020, B:10:0x0031, B:15:0x003d, B:21:0x0050, B:23:0x0057, B:26:0x005d, B:28:0x0063, B:31:0x006a, B:32:0x006d, B:33:0x006e, B:37:0x0085, B:36:0x007c, B:11:0x0034, B:17:0x0041), top: B:49:0x000d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.util.animation.MeasurementOutput updateCarouselDimensions(int r12, com.android.systemui.media.controls.ui.view.MediaHostState r13) {
        /*
            r11 = this;
            r0 = 4096(0x1000, double:2.0237E-320)
            boolean r2 = android.os.Trace.isTagEnabled(r0)
            if (r2 == 0) goto Ld
            java.lang.String r3 = "MediaHostStatesManager#updateCarouselDimensions"
            android.os.Trace.traceBegin(r0, r3)
        Ld:
            com.android.systemui.util.animation.MeasurementOutput r3 = new com.android.systemui.util.animation.MeasurementOutput     // Catch: java.lang.Throwable -> L5b
            r3.<init>()     // Catch: java.lang.Throwable -> L5b
            java.util.Set r4 = r11.controllers     // Catch: java.lang.Throwable -> L5b
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L5b
            r5 = 0
            r6 = r5
        L1a:
            boolean r7 = r4.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r7 == 0) goto L6e
            java.lang.Object r7 = r4.next()     // Catch: java.lang.Throwable -> L5b
            com.android.systemui.media.controls.ui.controller.MediaViewController r7 = (com.android.systemui.media.controls.ui.controller.MediaViewController) r7     // Catch: java.lang.Throwable -> L5b
            r7.getClass()     // Catch: java.lang.Throwable -> L5b
            java.lang.String r8 = "MediaViewController#getMeasurementsForState"
            boolean r9 = android.os.Trace.isTagEnabled(r0)     // Catch: java.lang.Throwable -> L5b
            if (r9 == 0) goto L34
            android.os.Trace.traceBegin(r0, r8)     // Catch: java.lang.Throwable -> L5b
        L34:
            com.android.systemui.util.animation.TransitionViewState r8 = r7.obtainViewState(r13, r5)     // Catch: java.lang.Throwable -> L67
            if (r8 != 0) goto L41
            r7 = 0
            if (r9 == 0) goto L4e
        L3d:
            android.os.Trace.traceEnd(r0)     // Catch: java.lang.Throwable -> L5b
            goto L4e
        L41:
            com.android.systemui.util.animation.MeasurementOutput r7 = r7.measurement     // Catch: java.lang.Throwable -> L67
            int r10 = r8.measureWidth     // Catch: java.lang.Throwable -> L67
            r7.measuredWidth = r10     // Catch: java.lang.Throwable -> L67
            int r8 = r8.measureHeight     // Catch: java.lang.Throwable -> L67
            r7.measuredHeight = r8     // Catch: java.lang.Throwable -> L67
            if (r9 == 0) goto L4e
            goto L3d
        L4e:
            if (r7 == 0) goto L1a
            int r8 = r7.measuredHeight     // Catch: java.lang.Throwable -> L5b
            int r9 = r3.measuredHeight     // Catch: java.lang.Throwable -> L5b
            r10 = 1
            if (r8 <= r9) goto L5d
            r3.measuredHeight = r8     // Catch: java.lang.Throwable -> L5b
            r6 = r10
            goto L5d
        L5b:
            r11 = move-exception
            goto L9b
        L5d:
            int r7 = r7.measuredWidth     // Catch: java.lang.Throwable -> L5b
            int r8 = r3.measuredWidth     // Catch: java.lang.Throwable -> L5b
            if (r7 <= r8) goto L1a
            r3.measuredWidth = r7     // Catch: java.lang.Throwable -> L5b
            r6 = r10
            goto L1a
        L67:
            r11 = move-exception
            if (r9 == 0) goto L6d
            android.os.Trace.traceEnd(r0)     // Catch: java.lang.Throwable -> L5b
        L6d:
            throw r11     // Catch: java.lang.Throwable -> L5b
        L6e:
            java.util.Map r13 = r11.carouselSizes     // Catch: java.lang.Throwable -> L5b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L5b
            boolean r13 = r13.containsKey(r4)     // Catch: java.lang.Throwable -> L5b
            if (r13 == 0) goto L7c
            if (r6 == 0) goto L85
        L7c:
            java.util.Map r13 = r11.carouselSizes     // Catch: java.lang.Throwable -> L5b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L5b
            r13.put(r4, r3)     // Catch: java.lang.Throwable -> L5b
        L85:
            java.util.Map r11 = r11.carouselSizes     // Catch: java.lang.Throwable -> L5b
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r11 = r11.get(r12)     // Catch: java.lang.Throwable -> L5b
            com.android.systemui.util.animation.MeasurementOutput r11 = (com.android.systemui.util.animation.MeasurementOutput) r11     // Catch: java.lang.Throwable -> L5b
            if (r11 != 0) goto L94
            goto L95
        L94:
            r3 = r11
        L95:
            if (r2 == 0) goto L9a
            android.os.Trace.traceEnd(r0)
        L9a:
            return r3
        L9b:
            if (r2 == 0) goto La0
            android.os.Trace.traceEnd(r0)
        La0:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHostStatesManager.updateCarouselDimensions(int, com.android.systemui.media.controls.ui.view.MediaHostState):com.android.systemui.util.animation.MeasurementOutput");
    }
}
