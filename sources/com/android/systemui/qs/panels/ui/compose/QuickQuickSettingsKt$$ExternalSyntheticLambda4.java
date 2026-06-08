package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickQuickSettingsKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ SizedTile f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ CoroutineScope f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ QuickQuickSettingsViewModel f$7;
    public /* synthetic */ ContentScope f$8;
    public /* synthetic */ MutableState f$9;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r27, java.lang.Object r28, java.lang.Object r29) {
        /*
            r26 = this;
            r0 = r26
            com.android.systemui.qs.panels.shared.model.SizedTile r1 = r0.f$0
            java.util.List r2 = r0.f$1
            r3 = r2
            int r2 = r0.f$2
            r4 = r3
            int r3 = r0.f$3
            r5 = r4
            int r4 = r0.f$4
            r6 = r5
            boolean r5 = r0.f$5
            r7 = r6
            boolean r6 = r0.f$6
            com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel r8 = r0.f$7
            com.android.compose.animation.scene.ContentScope r9 = r0.f$8
            androidx.compose.runtime.MutableState r10 = r0.f$9
            kotlinx.coroutines.CoroutineScope r13 = r0.f$10
            kotlin.jvm.functions.Function0 r11 = r0.f$11
            r0 = r27
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r12 = r28
            androidx.compose.runtime.Composer r12 = (androidx.compose.runtime.Composer) r12
            r0 = r29
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r14 = r0 & 17
            r15 = 16
            r16 = r7
            r7 = 1
            if (r14 == r15) goto L3a
            r14 = r7
            goto L3b
        L3a:
            r14 = 0
        L3b:
            r0 = r0 & r7
            boolean r0 = r12.shouldExecute(r14, r0)
            if (r0 == 0) goto La5
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L4d
            java.lang.String r0 = "com.android.systemui.qs.panels.ui.compose.QuickQuickSettings.<anonymous>.<anonymous>.<anonymous> (QuickQuickSettings.kt:92)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        L4d:
            java.lang.Object r0 = r1.getTile()
            r14 = r0
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r14 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r14
            r18 = r11
            boolean r11 = r1.isIcon()
            r0 = r16
            com.android.systemui.qs.panels.ui.compose.BounceableInfo r0 = com.android.systemui.qs.panels.ui.compose.BounceableInfoKt.bounceableInfo(r0, r1, r2, r3, r4, r5, r6)
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModelFactoryProvider r15 = r8.tileHapticsViewModelFactoryProvider
            boolean r1 = r12.changed(r10)
            java.lang.Object r2 = r12.rememberedValue()
            if (r1 != 0) goto L74
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L81
        L74:
            com.android.systemui.qs.panels.ui.compose.QuickQuickSettingsKt$$ExternalSyntheticLambda0 r2 = new com.android.systemui.qs.panels.ui.compose.QuickQuickSettingsKt$$ExternalSyntheticLambda0
            r2.<init>(r7)
            r2.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r2)
        L81:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r24 = 48
            r25 = 2688(0xa80, float:3.767E-42)
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            r22 = r12
            r10 = r14
            r14 = r0
            r12 = r2
            com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.Tile(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Laa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Laa
        La5:
            r22 = r12
            r22.skipToGroupEnd()
        Laa:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.QuickQuickSettingsKt$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
