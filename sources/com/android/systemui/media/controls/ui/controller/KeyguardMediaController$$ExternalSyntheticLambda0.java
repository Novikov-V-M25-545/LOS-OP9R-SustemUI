package com.android.systemui.media.controls.ui.controller;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardMediaController$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ KeyguardMediaController f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            com.android.systemui.media.controls.ui.controller.KeyguardMediaController r12 = r12.f$0
            r5 = r13
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r13 = r14.intValue()
            r14 = r13 & 3
            r0 = 2
            r1 = 0
            r2 = 1
            if (r14 == r0) goto L14
            r14 = r2
            goto L15
        L14:
            r14 = r1
        L15:
            r13 = r13 & r2
            boolean r13 = r5.shouldExecute(r14, r13)
            if (r13 == 0) goto L8d
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L27
            java.lang.String r13 = "com.android.systemui.media.controls.ui.controller.KeyguardMediaController.setComposeContent.<anonymous> (KeyguardMediaController.kt:162)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r13)
        L27:
            com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$14 r0 = r12.mediaViewModelFactory
            r13 = r1
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r1 = com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle.Default
            com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility r9 = com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility.WhenAnyCardIsActive
            boolean r14 = r5.changedInstance(r12)
            java.lang.Object r3 = r5.rememberedValue()
            if (r14 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r3 != r14) goto L4d
        L40:
            com.android.systemui.media.controls.ui.controller.KeyguardMediaController$$ExternalSyntheticLambda1 r3 = new com.android.systemui.media.controls.ui.controller.KeyguardMediaController$$ExternalSyntheticLambda1
            r3.<init>(r13)
            r3.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r3)
        L4d:
            r10 = r3
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r6 = new com.android.systemui.media.remedia.ui.compose.MediaUiBehavior
            r7 = 0
            r8 = 0
            r11 = 3
            r6.<init>(r7, r8, r9, r10, r11)
            boolean r13 = r5.changedInstance(r12)
            java.lang.Object r14 = r5.rememberedValue()
            if (r13 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L77
        L6a:
            com.android.systemui.media.controls.ui.controller.KeyguardMediaController$$ExternalSyntheticLambda1 r14 = new com.android.systemui.media.controls.ui.controller.KeyguardMediaController$$ExternalSyntheticLambda1
            r14.<init>(r2)
            r14.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r14)
        L77:
            r3 = r14
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r2 = r6
            r6 = 48
            r7 = 16
            r4 = 0
            com.android.systemui.media.remedia.ui.compose.MediaKt.Media(r0, r1, r2, r3, r4, r5, r6, r7)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L90
        L8d:
            r5.skipToGroupEnd()
        L90:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.KeyguardMediaController$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
