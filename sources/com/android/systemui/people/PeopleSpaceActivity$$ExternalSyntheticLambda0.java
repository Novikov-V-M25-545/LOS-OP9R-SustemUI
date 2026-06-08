package com.android.systemui.people;

import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PeopleViewModel f$0;
    public /* synthetic */ PeopleSpaceActivity f$1;

    public /* synthetic */ PeopleSpaceActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r6.$r8$classId
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2 = 0
            r3 = 2
            r4 = 1
            switch(r0) {
                case 0: goto L6a;
                default: goto La;
            }
        La:
            com.android.systemui.people.ui.viewmodel.PeopleViewModel r0 = r6.f$0
            com.android.systemui.people.PeopleSpaceActivity r6 = r6.f$1
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            int r5 = com.android.systemui.people.PeopleSpaceActivity.$r8$clinit
            r5 = r8 & 3
            if (r5 == r3) goto L1d
            r2 = r4
        L1d:
            r8 = r8 & r4
            boolean r8 = r7.shouldExecute(r2, r8)
            if (r8 == 0) goto L66
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L2f
            java.lang.String r8 = "com.android.systemui.people.PeopleSpaceActivity.onCreate.<anonymous>.<anonymous> (PeopleSpaceActivity.kt:68)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L2f:
            boolean r8 = r7.changedInstance(r6)
            java.lang.Object r2 = r7.rememberedValue()
            if (r8 != 0) goto L41
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r2 != r8) goto L4e
        L41:
            com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda2 r2 = new com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda2
            r2.<init>()
            r2.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r2)
        L4e:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = com.android.systemui.compose.modifiers.SysuiTestTagKt.TestTagAsResourceIdModifier
            r6.getClass()
            r6 = 384(0x180, float:5.38E-43)
            com.android.systemui.people.ui.compose.PeopleScreenKt.PeopleScreen(r0, r2, r8, r7, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L69
        L66:
            r7.skipToGroupEnd()
        L69:
            return r1
        L6a:
            com.android.systemui.people.ui.viewmodel.PeopleViewModel r0 = r6.f$0
            com.android.systemui.people.PeopleSpaceActivity r6 = r6.f$1
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            int r5 = com.android.systemui.people.PeopleSpaceActivity.$r8$clinit
            r5 = r8 & 3
            if (r5 == r3) goto L7e
            r3 = r4
            goto L7f
        L7e:
            r3 = r2
        L7f:
            r8 = r8 & r4
            boolean r8 = r7.shouldExecute(r3, r8)
            if (r8 == 0) goto Lb5
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L91
            java.lang.String r8 = "com.android.systemui.people.PeopleSpaceActivity.onCreate.<anonymous> (PeopleSpaceActivity.kt:67)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L91:
            com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda0 r8 = new com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda0
            r8.<init>(r4)
            r8.f$0 = r0
            r8.f$1 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 54
            r0 = -566938192(0xffffffffde3535b0, float:-3.264384E18)
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r4, r8, r7, r6)
            r8 = 48
            com.android.compose.theme.PlatformThemeKt.PlatformTheme(r2, r6, r7, r8, r4)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto Lb8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb8
        Lb5:
            r7.skipToGroupEnd()
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.PeopleSpaceActivity$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
