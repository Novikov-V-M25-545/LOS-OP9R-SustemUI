package com.android.systemui.securelockdevice.ui.composable;

import android.view.View;
import com.android.internal.jank.InteractionJankMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SecureLockDeviceBiometricAuthContentKt {
    public static final long TO_BOUNCER_DURATION;
    public static final long TO_GONE_DURATION;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        TO_BOUNCER_DURATION = DurationKt.toDuration(400, durationUnit);
        TO_GONE_DURATION = DurationKt.toDuration(500, durationUnit);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02f0  */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BiometricIconLottie(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r22, androidx.compose.ui.Modifier r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.BiometricIconLottie(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ButtonArea(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.ButtonArea(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SecureLockDeviceContent(com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentImpl.SwitchingProvider.AnonymousClass1 r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.SecureLockDeviceContent(com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$KeyguardBouncerComponentImpl$SwitchingProvider$1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void UdfpsA11yOverlay(com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel r8, androidx.compose.ui.Modifier r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = -1070274362(0xffffffffc034e8c6, float:-2.8267074)
            androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
            boolean r10 = r4.changedInstance(r8)
            if (r10 == 0) goto Lf
            r10 = 4
            goto L10
        Lf:
            r10 = 2
        L10:
            r10 = r10 | r11
            r11 = r10 & 19
            r0 = 18
            r7 = 1
            if (r11 == r0) goto L1a
            r11 = r7
            goto L1b
        L1a:
            r11 = 0
        L1b:
            r10 = r10 & r7
            boolean r10 = r4.shouldExecute(r11, r10)
            if (r10 == 0) goto L61
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2d
            java.lang.String r10 = "com.android.systemui.securelockdevice.ui.composable.UdfpsA11yOverlay (SecureLockDeviceBiometricAuthContent.kt:393)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L2d:
            boolean r10 = r4.changedInstance(r8)
            java.lang.Object r11 = r4.rememberedValue()
            if (r10 != 0) goto L3f
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L4c
        L3f:
            com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda3 r11 = new com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda3
            r11.<init>(r7)
            r11.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r11)
        L4c:
            r1 = r11
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5 = 48
            r6 = 4
            r3 = 0
            r2 = r9
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L65
        L61:
            r2 = r9
            r4.skipToGroupEnd()
        L65:
            androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
            if (r9 == 0) goto L7a
            com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda2 r10 = new com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda2
            r10.<init>(r7)
            r10.f$0 = r8
            r10.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.UdfpsA11yOverlay(com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void handleJankMonitoring(boolean z, boolean z2, boolean z3, boolean z4, InteractionJankMonitor interactionJankMonitor, View view, Function0 function0) {
        if (!z && z3) {
            interactionJankMonitor.begin(view, 149);
            return;
        }
        if (z && z2) {
            interactionJankMonitor.end(149);
            return;
        }
        if (z && !z3) {
            if (z4) {
                interactionJankMonitor.begin(view, 150);
            }
        } else if (!z && z2 && z4) {
            interactionJankMonitor.end(150);
            function0.invoke();
        }
    }
}
