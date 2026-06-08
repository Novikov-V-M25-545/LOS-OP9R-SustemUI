package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda33 implements Function3 {
    public /* synthetic */ State f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004c  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19) {
        /*
            r16 = this;
            r0 = r16
            androidx.compose.runtime.State r1 = r0.f$0
            boolean r2 = r0.f$1
            kotlin.jvm.functions.Function1 r3 = r0.f$2
            kotlin.jvm.functions.Function0 r4 = r0.f$3
            r0 = r17
            androidx.compose.animation.AnimatedVisibilityScope r0 = (androidx.compose.animation.AnimatedVisibilityScope) r0
            r13 = r18
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r0 = r19
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L24
            java.lang.String r0 = "com.android.systemui.communal.ui.compose.Toolbar.<anonymous>.<anonymous> (CommunalHub.kt:1259)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        L24:
            androidx.compose.material3.ButtonColors r8 = com.android.systemui.communal.ui.compose.CommunalHubKt.filledButtonColors(r13)
            androidx.compose.foundation.layout.PaddingValuesImpl r11 = com.android.systemui.communal.ui.compose.Dimensions.ButtonPadding
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r5 = 40
            float r5 = (float) r5
            float r5 = androidx.compose.ui.unit.Dp.m739constructorimpl(r5)
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.m131height3ABfNKs(r0, r5)
            r0.getClass()
            boolean r0 = r13.changed(r1)
            java.lang.Object r6 = r13.rememberedValue()
            if (r0 != 0) goto L4c
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r6 != r0) goto L5a
        L4c:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda0 r6 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda0
            r0 = 2
            r6.<init>(r0)
            r6.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r6)
        L5a:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r5, r6)
            boolean r1 = r13.changed(r2)
            boolean r5 = r13.changed(r3)
            r1 = r1 | r5
            java.lang.Object r5 = r13.rememberedValue()
            if (r1 != 0) goto L77
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L86
        L77:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda45 r5 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda45
            r5.<init>()
            r5.f$0 = r2
            r5.f$1 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r5)
        L86:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r0, r5)
            androidx.compose.runtime.internal.ComposableLambda r12 = com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$1260877735
            r14 = 817889280(0x30c00000, float:1.3969839E-9)
            r15 = 364(0x16c, float:5.1E-43)
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            androidx.compose.material3.ButtonKt.Button(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda33.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
