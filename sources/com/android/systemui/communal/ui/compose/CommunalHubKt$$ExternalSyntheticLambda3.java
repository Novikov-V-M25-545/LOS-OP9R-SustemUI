package com.android.systemui.communal.ui.compose;

import androidx.compose.material3.ColorScheme;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ ColorScheme f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ WidgetConfigurator f$2;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$3;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            r20 = this;
            r0 = r20
            androidx.compose.material3.ColorScheme r1 = r0.f$0
            kotlinx.coroutines.CoroutineScope r2 = r0.f$1
            com.android.systemui.communal.widgets.WidgetConfigurator r3 = r0.f$2
            com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget r0 = r0.f$3
            r4 = r21
            androidx.compose.animation.AnimatedVisibilityScope r4 = (androidx.compose.animation.AnimatedVisibilityScope) r4
            r8 = r22
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            r4 = r23
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L24
            java.lang.String r4 = "com.android.systemui.communal.ui.compose.WidgetConfigureButton.<anonymous> (CommunalHub.kt:1715)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4)
        L24:
            android.view.IWindowManager r4 = com.android.systemui.communal.util.DensityUtils.windowManagerService
            r4 = 16
            float r4 = com.android.systemui.communal.util.DensityUtils.Companion.m960getAdjustedDpu2uoSUM(r4)
            androidx.compose.foundation.shape.RoundedCornerShape r10 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(r4)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            r5 = 48
            float r5 = com.android.systemui.communal.util.DensityUtils.Companion.m960getAdjustedDpu2uoSUM(r5)
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.m139size3ABfNKs(r4, r5)
            androidx.compose.material3.IconButtonColors r7 = new androidx.compose.material3.IconButtonColors
            long r12 = r1.primary
            long r14 = r1.onPrimary
            long r16 = androidx.compose.ui.graphics.Color.Transparent
            r18 = r16
            r11 = r7
            r11.<init>(r12, r14, r16, r18)
            boolean r1 = r8.changedInstance(r2)
            boolean r4 = r8.changedInstance(r3)
            r1 = r1 | r4
            boolean r4 = r8.changedInstance(r0)
            r1 = r1 | r4
            java.lang.Object r4 = r8.rememberedValue()
            if (r1 != 0) goto L66
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L78
        L66:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda6 r4 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda6
            r1 = 0
            r4.<init>(r1)
            r4.f$0 = r2
            r4.f$1 = r3
            r4.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r4)
        L78:
            r11 = r4
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            androidx.compose.runtime.internal.ComposableLambda r12 = com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.f18lambda$1962818462
            r5 = 1572864(0x180000, float:2.204052E-39)
            r6 = 36
            r13 = 0
            androidx.compose.material3.IconButtonKt.FilledIconButton(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
