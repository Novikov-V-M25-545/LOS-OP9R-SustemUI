package com.android.systemui.notifications.ui.composable.row;

import com.android.compose.animation.scene.AnimatedState;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda5 implements Function3 {
    public /* synthetic */ AnimatedState f$0;
    public /* synthetic */ long f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            r9 = this;
            com.android.compose.animation.scene.AnimatedState r0 = r9.f$0
            long r4 = r9.f$1
            com.android.compose.animation.scene.ElementScopeImpl$contentScope$1 r10 = (com.android.compose.animation.scene.ElementScopeImpl$contentScope$1) r10
            r6 = r11
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r9 = r12.intValue()
            r10 = r9 & 17
            r11 = 16
            r12 = 1
            if (r10 == r11) goto L18
            r10 = r12
            goto L19
        L18:
            r10 = 0
        L19:
            r9 = r9 & r12
            boolean r9 = r6.shouldExecute(r10, r9)
            if (r9 == 0) goto L67
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L2b
            java.lang.String r9 = "com.android.systemui.notifications.ui.composable.row.Chevron.<anonymous>.<anonymous> (NotificationRowPrimitives.kt:167)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r9)
        L2b:
            androidx.compose.ui.graphics.vector.ImageVector r1 = androidx.compose.material.icons.filled.ExpandMoreKt.getExpandMore()
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            boolean r10 = r6.changed(r0)
            java.lang.Object r11 = r6.rememberedValue()
            if (r10 != 0) goto L43
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L50
        L43:
            com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda7 r11 = new com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda7
            r11.<init>()
            r11.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r11)
        L50:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r9, r11)
            r7 = 48
            r8 = 0
            r2 = 0
            androidx.compose.material3.IconKt.m270Iconww6aTOc(r1, r2, r3, r4, r6, r7, r8)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L6a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L6a
        L67:
            r6.skipToGroupEnd()
        L6a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda5.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
