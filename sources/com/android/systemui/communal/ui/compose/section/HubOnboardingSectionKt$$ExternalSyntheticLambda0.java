package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HubOnboardingSectionKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SystemUIDialogFactory f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ MutableState f$4;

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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SystemUIDialogFactory systemUIDialogFactory = this.f$1;
        MutableState mutableState = this.f$2;
        Function0 function0 = this.f$3;
        MutableState mutableState2 = this.f$4;
        HubOnboardingSectionKt$$ExternalSyntheticLambda2 hubOnboardingSectionKt$$ExternalSyntheticLambda2 = new HubOnboardingSectionKt$$ExternalSyntheticLambda2();
        hubOnboardingSectionKt$$ExternalSyntheticLambda2.f$0 = mutableState;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default = SystemUIDialogFactoryExtKt.m2582createBottomSheet6ZxE2Lo$default(systemUIDialogFactory, null, ComposableLambdaKt.composableLambdaInstance(19620036, true, hubOnboardingSectionKt$$ExternalSyntheticLambda2), true, Dp.m739constructorimpl(627), 7);
        HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1 hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1 = new HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1();
        hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1.$onDismiss = function0;
        hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1.$dismissingDueToCancel$delegate = mutableState2;
        VarHandle.storeStoreFence();
        componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default.setOnDismissListener(hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1);
        HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2 hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2 = new HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2();
        hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2.$dismissingDueToCancel$delegate = mutableState2;
        VarHandle.storeStoreFence();
        componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default.setOnCancelListener(hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2);
        componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default.show();
        mutableState.setValue(componentSystemUIDialogM2582createBottomSheet6ZxE2Lo$default);
        HubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1 hubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1 = new HubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1();
        hubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1.$dialog$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return hubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1;
    }
}
