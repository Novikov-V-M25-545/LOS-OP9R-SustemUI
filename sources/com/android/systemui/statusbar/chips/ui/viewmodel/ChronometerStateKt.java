package com.android.systemui.statusbar.chips.ui.viewmodel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChronometerStateKt {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState rememberChronometerState(long r4, boolean r6, com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer.AnonymousClass1 r7, androidx.compose.runtime.Composer r8) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "com.android.systemui.statusbar.chips.ui.viewmodel.rememberChronometerState (ChronometerState.kt:92)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            boolean r0 = r8.changed(r7)
            boolean r1 = r8.changed(r4)
            r0 = r0 | r1
            boolean r1 = r8.changed(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r8.rememberedValue()
            if (r0 != 0) goto L27
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L53
        L27:
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState r1 = new com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState
            r1.<init>()
            r1.timeSource = r7
            r1.eventTimeMillis = r4
            r1.isEventInFuture = r6
            long r2 = r7.getCurrentTime()
            androidx.compose.runtime.ParcelableSnapshotMutableLongState r6 = new androidx.compose.runtime.ParcelableSnapshotMutableLongState
            r6.<init>(r2)
            r1.currentTimeMillis$delegate = r6
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$$ExternalSyntheticLambda0 r6 = new com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$$ExternalSyntheticLambda0
            r6.<init>()
            r6.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.DerivedSnapshotState r6 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r6)
            r1.currentTimeText$delegate = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r1)
        L53:
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState r1 = (com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState) r1
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.LocalLifecycleOwner
            java.lang.Object r6 = r8.consume(r6)
            androidx.lifecycle.LifecycleOwner r6 = (androidx.lifecycle.LifecycleOwner) r6
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            boolean r5 = r8.changedInstance(r6)
            boolean r0 = r8.changedInstance(r1)
            r5 = r5 | r0
            java.lang.Object r0 = r8.rememberedValue()
            if (r5 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L81
        L78:
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerStateKt$rememberChronometerState$1$1 r0 = new com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerStateKt$rememberChronometerState$1$1
            r5 = 0
            r0.<init>(r6, r1, r5)
            r8.updateRememberedValue(r0)
        L81:
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r6, r7, r4, r0, r8)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L8f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerStateKt.rememberChronometerState(long, boolean, com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer$1, androidx.compose.runtime.Composer):com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState");
    }
}
