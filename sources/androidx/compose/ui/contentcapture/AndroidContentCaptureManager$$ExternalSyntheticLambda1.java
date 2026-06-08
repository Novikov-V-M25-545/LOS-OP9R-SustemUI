package androidx.compose.ui.contentcapture;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidContentCaptureManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AndroidContentCaptureManager f$0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r18 = this;
            r0 = r18
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r0.f$0
            boolean r1 = r0.isEnabled$ui_release()
            if (r1 != 0) goto Lb
            return
        Lb:
            java.lang.String r1 = "ContentCapture:changeChecker"
            android.os.Trace.beginSection(r1)
            androidx.compose.ui.platform.AndroidComposeView r1 = r0.view     // Catch: java.lang.Throwable -> La3
            r2 = 1
            r1.measureAndLayout(r2)     // Catch: java.lang.Throwable -> La3
            androidx.collection.MutableIntObjectMap r1 = r0.previousSemanticsNodes     // Catch: java.lang.Throwable -> La3
            int[] r2 = r1.keys     // Catch: java.lang.Throwable -> La3
            long[] r1 = r1.metadata     // Catch: java.lang.Throwable -> La3
            int r3 = r1.length     // Catch: java.lang.Throwable -> La3
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L79
            r5 = r4
        L23:
            r6 = r1[r5]     // Catch: java.lang.Throwable -> La3
            long r8 = ~r6     // Catch: java.lang.Throwable -> La3
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L74
            int r8 = r5 - r3
            int r8 = ~r8     // Catch: java.lang.Throwable -> La3
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3d:
            if (r10 >= r8) goto L72
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L6e
            int r11 = r5 << 3
            int r11 = r11 + r10
            r13 = r2[r11]     // Catch: java.lang.Throwable -> La3
            androidx.collection.IntObjectMap r11 = r0.getCurrentSemanticsNodes$ui_release()     // Catch: java.lang.Throwable -> La3
            boolean r11 = r11.containsKey(r13)     // Catch: java.lang.Throwable -> La3
            if (r11 != 0) goto L6e
            java.util.List r11 = r0.bufferedEvents     // Catch: java.lang.Throwable -> La3
            androidx.compose.ui.contentcapture.ContentCaptureEvent r12 = new androidx.compose.ui.contentcapture.ContentCaptureEvent     // Catch: java.lang.Throwable -> La3
            long r14 = r0.currentSemanticsNodesSnapshotTimestampMillis     // Catch: java.lang.Throwable -> La3
            androidx.compose.ui.contentcapture.ContentCaptureEventType r16 = androidx.compose.ui.contentcapture.ContentCaptureEventType.VIEW_DISAPPEAR     // Catch: java.lang.Throwable -> La3
            r17 = 0
            r12.<init>(r13, r14, r16, r17)     // Catch: java.lang.Throwable -> La3
            r11.add(r12)     // Catch: java.lang.Throwable -> La3
            kotlinx.coroutines.channels.BufferedChannel r11 = r0.boundsUpdateChannel     // Catch: java.lang.Throwable -> La3
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La3
            r11.mo2676trySendJP2dKIU(r12)     // Catch: java.lang.Throwable -> La3
        L6e:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3d
        L72:
            if (r8 != r9) goto L79
        L74:
            if (r5 == r3) goto L79
            int r5 = r5 + 1
            goto L23
        L79:
            java.lang.String r1 = "ContentCapture:sendAppearEvents"
            android.os.Trace.beginSection(r1)     // Catch: java.lang.Throwable -> La3
            androidx.compose.ui.platform.AndroidComposeView r1 = r0.view     // Catch: java.lang.Throwable -> L9e
            androidx.compose.ui.semantics.SemanticsOwner r1 = r1.semanticsOwner     // Catch: java.lang.Throwable -> L9e
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getUnmergedRootSemanticsNode()     // Catch: java.lang.Throwable -> L9e
            androidx.compose.ui.platform.SemanticsNodeCopy r2 = r0.previousSemanticsRoot     // Catch: java.lang.Throwable -> L9e
            r0.sendContentCaptureAppearEvents(r1, r2)     // Catch: java.lang.Throwable -> L9e
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La3
            androidx.collection.IntObjectMap r1 = r0.getCurrentSemanticsNodes$ui_release()     // Catch: java.lang.Throwable -> La3
            r0.checkForContentCapturePropertyChanges(r1)     // Catch: java.lang.Throwable -> La3
            r0.updateSemanticsCopy()     // Catch: java.lang.Throwable -> La3
            r0.checkingForSemanticsChanges = r4     // Catch: java.lang.Throwable -> La3
            android.os.Trace.endSection()
            return
        L9e:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La3
            throw r0     // Catch: java.lang.Throwable -> La3
        La3:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticLambda1.run():void");
    }
}
