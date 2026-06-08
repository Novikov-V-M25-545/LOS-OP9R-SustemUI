package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShareContentListKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ RecentTaskViewModel.Factory f$1;
    public /* synthetic */ RecentTaskViewModel f$2;
    public /* synthetic */ ShareContentListViewModel f$3;

    public /* synthetic */ ShareContentListKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r0.$r8$classId
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 1
            switch(r1) {
                case 0: goto L28;
                default: goto La;
            }
        La:
            java.lang.Object r1 = r0.f$0
            r4 = r1
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel r5 = r0.f$3
            com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$Factory r6 = r0.f$1
            com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel r7 = r0.f$2
            r8 = r19
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            r0 = r20
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            int r9 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r3)
            com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt.ShareContentList(r4, r5, r6, r7, r8, r9)
            return r2
        L28:
            java.lang.Object r1 = r0.f$0
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$Factory r4 = r0.f$1
            com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel r5 = r0.f$2
            com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel r0 = r0.f$3
            r13 = r19
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r6 = r20
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r7 = r6 & 3
            r8 = 2
            if (r7 == r8) goto L45
            r7 = r3
            goto L46
        L45:
            r7 = 0
        L46:
            r3 = r3 & r6
            boolean r3 = r13.shouldExecute(r7, r3)
            if (r3 == 0) goto Lb0
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L58
            java.lang.String r3 = "com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentList.<anonymous> (ShareContentList.kt:68)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3)
        L58:
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            float r6 = (float) r8
            androidx.compose.foundation.layout.Arrangement$SpacedAligned r10 = com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(r6, r3)
            boolean r3 = r13.changed(r1)
            boolean r6 = r13.changedInstance(r4)
            r3 = r3 | r6
            boolean r6 = r13.changedInstance(r5)
            r3 = r3 | r6
            boolean r6 = r13.changedInstance(r0)
            r3 = r3 | r6
            java.lang.Object r6 = r13.rememberedValue()
            if (r3 != 0) goto L80
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r6 != r3) goto L93
        L80:
            com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt$$ExternalSyntheticLambda0 r6 = new com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt$$ExternalSyntheticLambda0
            r6.<init>()
            r6.f$0 = r1
            r6.f$1 = r4
            r6.f$2 = r5
            r6.f$3 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r6)
        L93:
            r16 = r6
            kotlin.jvm.functions.Function1 r16 = (kotlin.jvm.functions.Function1) r16
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 495(0x1ef, float:6.94E-43)
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb3
        Lb0:
            r13.skipToGroupEnd()
        Lb3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentListKt$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
