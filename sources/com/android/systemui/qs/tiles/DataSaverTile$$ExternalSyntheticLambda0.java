package com.android.systemui.qs.tiles;

import android.R;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DataSaverTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DataSaverTile f$0;
    public /* synthetic */ Expandable f$1;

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
        DataSaverTile dataSaverTile = this.f$0;
        Expandable expandable = this.f$1;
        SystemUIDialog systemUIDialogCreate = dataSaverTile.mSystemUIDialogFactory.create(dataSaverTile.mShadeDialogContextInteractor.getContext());
        systemUIDialogCreate.setTitle(R.string.date_and_time);
        systemUIDialogCreate.setMessage(R.string.data_usage_wifi_limit_snoozed_title);
        DataSaverTile$$ExternalSyntheticLambda1 dataSaverTile$$ExternalSyntheticLambda1 = new DataSaverTile$$ExternalSyntheticLambda1();
        dataSaverTile$$ExternalSyntheticLambda1.f$0 = dataSaverTile;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.data_usage_wifi_limit_title, dataSaverTile$$ExternalSyntheticLambda1);
        systemUIDialogCreate.setNeutralButton(R.string.cancel, null, true);
        SystemUIDialog.setShowForAllUsers(systemUIDialogCreate);
        if (expandable == null) {
            systemUIDialogCreate.show();
            return;
        }
        DialogTransitionAnimator.Controller controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "start_data_saver", expandable);
        if (controllerM != null) {
            dataSaverTile.mDialogTransitionAnimator.show(systemUIDialogCreate, controllerM, false);
        } else {
            systemUIDialogCreate.show();
        }
    }
}
