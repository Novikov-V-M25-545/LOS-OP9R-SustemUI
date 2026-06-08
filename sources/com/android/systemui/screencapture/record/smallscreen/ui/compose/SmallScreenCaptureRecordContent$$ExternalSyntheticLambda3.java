package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Rect;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ SmallScreenCaptureRecordViewModel f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            r14 = this;
            android.graphics.Rect r0 = r14.f$0
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel r14 = r14.f$1
            r1 = r15
            androidx.compose.animation.AnimatedVisibilityScope r1 = (androidx.compose.animation.AnimatedVisibilityScope) r1
            r11 = r16
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r1 = r17
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1d
            java.lang.String r1 = "com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent.Content.<anonymous>.<anonymous> (SmallScreenCaptureRecordContent.kt:177)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L1d:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L28
            java.lang.String r1 = "androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L28:
            androidx.compose.runtime.StaticProvidableCompositionLocal r1 = androidx.compose.material3.ColorSchemeKt.LocalColorScheme
            java.lang.Object r1 = r11.consume(r1)
            androidx.compose.material3.ColorScheme r1 = (androidx.compose.material3.ColorScheme) r1
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L39:
            long r4 = r1.surface
            r1 = 28
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m739constructorimpl(r1)
            androidx.compose.foundation.shape.RoundedCornerShape r3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(r1)
            r1 = 2
            float r1 = (float) r1
            float r9 = androidx.compose.ui.unit.Dp.m739constructorimpl(r1)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(r1)
            boolean r2 = r11.changedInstance(r0)
            java.lang.Object r6 = r11.rememberedValue()
            r7 = 1
            if (r2 != 0) goto L65
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L72
        L65:
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda1 r6 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda1
            r6.<init>(r7)
            r6.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r6)
        L72:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r1, r6)
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda2 r0 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda2
            r0.<init>(r7)
            r0.f$0 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r14 = 54
            r1 = -15866233(0xffffffffff0de687, float:-1.8861811E38)
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r7, r0, r11, r14)
            r12 = 12779520(0xc30000, float:1.7907922E-38)
            r13 = 88
            r6 = 0
            r8 = 0
            androidx.compose.material3.SurfaceKt.m300SurfaceT9BRK9s(r2, r3, r4, r6, r8, r9, r10, r11, r12, r13)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L9e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9e:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContent$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
