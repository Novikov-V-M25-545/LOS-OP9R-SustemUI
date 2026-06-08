package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ StackedMobileIconViewModelImpl.Factory f$2;
    public /* synthetic */ StateFlow f$3;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$Factory r0 = r8.f$2
            kotlinx.coroutines.flow.StateFlow r8 = r8.f$3
            r4 = r9
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            r10 = r9 & 3
            r1 = 2
            r7 = 1
            if (r10 == r1) goto L15
            r10 = r7
            goto L16
        L15:
            r10 = 0
        L16:
            r9 = r9 & r7
            boolean r9 = r4.shouldExecute(r10, r9)
            if (r9 == 0) goto Lbb
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L28
            java.lang.String r9 = "com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StackedMobileIconBinder.kt:65)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r9)
        L28:
            r9 = -1350002716(0xffffffffaf8897e4, float:-2.484618E-10)
            r4.startReplaceGroup(r9)
            boolean r9 = r4.changedInstance(r0)
            java.lang.Object r10 = r4.rememberedValue()
            if (r9 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L4d
        L40:
            com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$$ExternalSyntheticLambda0 r10 = new com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$$ExternalSyntheticLambda0
            r10.<init>(r7)
            r10.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r10)
        L4d:
            r3 = r10
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 6
            r6 = 6
            java.lang.String r1 = "StackedMobileIconBinder"
            r2 = 0
            java.lang.Object r9 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6)
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl r9 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl) r9
            r4.endReplaceGroup()
            androidx.compose.runtime.MutableState r8 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(r8, r4)
            androidx.compose.runtime.ParcelableSnapshotMutableState r10 = r9.isIconVisible$delegate
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Laa
            r10 = -1349646371(0xffffffffaf8e07dd, float:-2.5835237E-10)
            r4.startReplaceGroup(r10)
            androidx.compose.runtime.DynamicProvidableCompositionLocal r10 = androidx.compose.material3.ContentColorKt.LocalContentColor
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r8)
            androidx.compose.ui.graphics.Color r8 = androidx.compose.ui.graphics.Color.m434boximpl(r0)
            androidx.compose.runtime.ProvidedValue r8 = r10.provides(r8)
            com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda2 r10 = new com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda2
            r10.<init>()
            r10.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r9 = 54
            r0 = -1853952965(0xffffffff917eec3b, float:-2.0109861E-28)
            androidx.compose.runtime.internal.ComposableLambda r9 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r7, r10, r4, r9)
            r10 = 56
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r8, r9, r4, r10)
        La6:
            r4.endReplaceGroup()
            goto Lb1
        Laa:
            r8 = -1353835742(0xffffffffaf4e1b22, float:-1.874523E-10)
            r4.startReplaceGroup(r8)
            goto La6
        Lb1:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lbe
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lbe
        Lbb:
            r4.skipToGroupEnd()
        Lbe:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
