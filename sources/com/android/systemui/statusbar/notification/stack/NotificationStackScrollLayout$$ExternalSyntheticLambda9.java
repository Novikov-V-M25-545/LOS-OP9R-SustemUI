package com.android.systemui.statusbar.notification.stack;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda9 implements Consumer {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ int f$2;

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
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        ArrayList arrayList = this.f$1;
        int i = this.f$2;
        int i2 = NotificationStackScrollLayout.$r8$clinit;
        if (!((Boolean) obj).booleanValue()) {
            notificationStackScrollLayout.onClearAllAnimationsEnd(i, arrayList);
            return;
        }
        NotificationStackScrollLayout$$ExternalSyntheticLambda11 notificationStackScrollLayout$$ExternalSyntheticLambda11 = new NotificationStackScrollLayout$$ExternalSyntheticLambda11();
        notificationStackScrollLayout$$ExternalSyntheticLambda11.f$0 = notificationStackScrollLayout;
        notificationStackScrollLayout$$ExternalSyntheticLambda11.f$1 = arrayList;
        notificationStackScrollLayout$$ExternalSyntheticLambda11.f$2 = i;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.post(notificationStackScrollLayout$$ExternalSyntheticLambda11);
    }
}
