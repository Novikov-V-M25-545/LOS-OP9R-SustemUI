package com.android.systemui.communal.ui.compose.section;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalPopupSection$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ CommunalPopupSection f$0;

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            r6 = this;
            com.android.systemui.communal.ui.compose.section.CommunalPopupSection r0 = r6.f$0
            r1 = r7
            androidx.compose.animation.AnimatedVisibilityScope r1 = (androidx.compose.animation.AnimatedVisibilityScope) r1
            r4 = r8
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r6 = r9.intValue()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L19
            java.lang.String r7 = "com.android.systemui.communal.ui.compose.section.CommunalPopupSection.Popup.<anonymous> (CommunalPopupSection.kt:81)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L19:
            boolean r7 = r4.changedInstance(r0)
            java.lang.Object r8 = r4.rememberedValue()
            if (r7 != 0) goto L2b
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L39
        L2b:
            com.android.systemui.communal.ui.compose.section.CommunalPopupSection$$ExternalSyntheticLambda3 r8 = new com.android.systemui.communal.ui.compose.section.CommunalPopupSection$$ExternalSyntheticLambda3
            r7 = 0
            r8.<init>(r7)
            r8.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r8)
        L39:
            r2 = r8
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            boolean r7 = r4.changedInstance(r0)
            java.lang.Object r8 = r4.rememberedValue()
            if (r7 != 0) goto L4e
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L5c
        L4e:
            com.android.systemui.communal.ui.compose.section.CommunalPopupSection$$ExternalSyntheticLambda3 r8 = new com.android.systemui.communal.ui.compose.section.CommunalPopupSection$$ExternalSyntheticLambda3
            r7 = 1
            r8.<init>(r7)
            r8.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r8)
        L5c:
            r3 = r8
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = r6 & 14
            r0.ButtonToEditWidgets(r1, r2, r3, r4, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L6d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.section.CommunalPopupSection$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
