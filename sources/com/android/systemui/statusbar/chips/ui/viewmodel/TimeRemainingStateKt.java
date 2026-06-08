package com.android.systemui.statusbar.chips.ui.viewmodel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TimeRemainingStateKt {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState rememberTimeRemainingState(long r4, com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer.AnonymousClass1 r6, androidx.compose.runtime.Composer r7) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "com.android.systemui.statusbar.chips.ui.viewmodel.rememberTimeRemainingState (TimeRemainingState.kt:102)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            boolean r0 = r7.changed(r6)
            boolean r1 = r7.changed(r4)
            r0 = r0 | r1
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L22
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L57
        L22:
            com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState r1 = new com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState
            r1.<init>()
            r1.timeSource = r6
            r1.futureTimeMillis = r4
            long r2 = r6.getCurrentTime()
            long r2 = r4 - r2
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r2 = kotlin.time.DurationKt.toDuration(r2, r0)
            kotlin.time.Duration r0 = kotlin.time.Duration.m2656boximpl(r2)
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0)
            r1.durationRemaining$delegate = r0
            com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState$$ExternalSyntheticLambda0 r0 = new com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.DerivedSnapshotState r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0)
            r1.timeRemainingData$delegate = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r1)
        L57:
            com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState r1 = (com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState) r1
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.LocalLifecycleOwner
            java.lang.Object r0 = r7.consume(r0)
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            boolean r5 = r7.changedInstance(r0)
            boolean r2 = r7.changedInstance(r1)
            r5 = r5 | r2
            java.lang.Object r2 = r7.rememberedValue()
            if (r5 != 0) goto L7c
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r2 != r5) goto L85
        L7c:
            com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingStateKt$rememberTimeRemainingState$1$1 r2 = new com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingStateKt$rememberTimeRemainingState$1$1
            r5 = 0
            r2.<init>(r0, r1, r5)
            r7.updateRememberedValue(r2)
        L85:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r6, r4, r2, r7)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L93
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingStateKt.rememberTimeRemainingState(long, com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer$1, androidx.compose.runtime.Composer):com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState");
    }
}
