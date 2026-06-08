package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatusBarRegionSamplingViewModel.Factory f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PhoneStatusBarView f$2;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatusBarRegionSamplingViewModel.Factory factory = this.f$0;
        int i = this.f$1;
        PhoneStatusBarView phoneStatusBarView = this.f$2;
        return factory.create(i, phoneStatusBarView, phoneStatusBarView.requireViewById(R.id.status_bar_start_side_container), phoneStatusBarView.requireViewById(R.id.clock), phoneStatusBarView.requireViewById(R.id.status_bar_end_side_container), phoneStatusBarView.requireViewById(R.id.system_icons), new StatusBarRegionSamplingViewModel.DefaultRegionSamplingHelperFactory());
    }
}
