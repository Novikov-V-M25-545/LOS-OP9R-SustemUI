package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda10 implements Function3 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ ContentListState f$1;
    public /* synthetic */ BaseCommunalViewModel f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ MutableState f$7;

    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            r11 = this;
            androidx.compose.runtime.MutableState r0 = r11.f$0
            com.android.systemui.communal.ui.compose.ContentListState r1 = r11.f$1
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r2 = r11.f$2
            kotlin.jvm.functions.Function0 r7 = r11.f$3
            kotlin.jvm.functions.Function0 r8 = r11.f$4
            androidx.compose.runtime.State r3 = r11.f$5
            androidx.compose.runtime.MutableState r4 = r11.f$6
            androidx.compose.runtime.MutableState r11 = r11.f$7
            androidx.compose.animation.AnimatedVisibilityScope r12 = (androidx.compose.animation.AnimatedVisibilityScope) r12
            r9 = r13
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            java.lang.Integer r14 = (java.lang.Integer) r14
            r14.getClass()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L25
            java.lang.String r12 = "com.android.systemui.communal.ui.compose.CommunalHub.<anonymous>.<anonymous> (CommunalHub.kt:476)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12)
        L25:
            java.lang.Object r12 = r3.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r3 = r12.booleanValue()
            boolean r12 = r9.changed(r0)
            boolean r13 = r9.changedInstance(r1)
            r12 = r12 | r13
            boolean r13 = r9.changedInstance(r2)
            r12 = r12 | r13
            java.lang.Object r13 = r9.rememberedValue()
            if (r12 != 0) goto L4b
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L5d
        L4b:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda6 r13 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda6
            r12 = 2
            r13.<init>(r12)
            r13.f$0 = r0
            r13.f$1 = r1
            r13.f$2 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r13)
        L5d:
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            java.lang.Object r12 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r14.getEmpty()
            if (r12 != r0) goto L79
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18 r12 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18
            r0 = 0
            r12.<init>(r0)
            r12.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r12)
        L79:
            r5 = r12
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r12 = r9.rememberedValue()
            java.lang.Object r14 = r14.getEmpty()
            if (r12 != r14) goto L94
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18 r12 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18
            r14 = 1
            r12.<init>(r14)
            r12.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r12)
        L94:
            r6 = r12
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r10 = 3456(0xd80, float:4.843E-42)
            r4 = r13
            com.android.systemui.communal.ui.compose.CommunalHubKt.Toolbar(r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto La6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La6:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda10.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
