package com.android.systemui.biometrics;

import android.view.ViewPropertyAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AuthContainerView f$0;
    public /* synthetic */ AuthContainerView$$ExternalSyntheticLambda2 f$2;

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
    @Override // java.lang.Runnable
    public final void run() {
        AuthContainerView authContainerView = this.f$0;
        Runnable runnable = this.f$2;
        ViewPropertyAnimator listener = authContainerView.animate().alpha(0.0f).translationY(authContainerView.mTranslationY).setDuration(350L).setInterpolator(authContainerView.mLinearOutSlowIn).setListener(authContainerView.getJankListener$1(authContainerView, "dismiss", 350L));
        AuthContainerView$$ExternalSyntheticLambda6 authContainerView$$ExternalSyntheticLambda6 = new AuthContainerView$$ExternalSyntheticLambda6();
        authContainerView$$ExternalSyntheticLambda6.f$0 = authContainerView;
        VarHandle.storeStoreFence();
        listener.setUpdateListener(authContainerView$$ExternalSyntheticLambda6).withLayer().withEndAction(runnable).start();
    }
}
