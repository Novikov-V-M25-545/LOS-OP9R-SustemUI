package com.android.wm.shell.desktopmode;

import android.app.TaskInfo;
import android.os.IBinder;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Integer f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ DesktopModeEventLogger$Companion$EnterReason f$4;
    public /* synthetic */ DesktopTasksController f$5;
    public /* synthetic */ Integer f$6;
    public /* synthetic */ TaskInfo f$7;
    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda8 f$8;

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
        DeskTransition deskTransition;
        Integer num = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = this.f$4;
        DesktopTasksController desktopTasksController = this.f$5;
        Integer num2 = this.f$6;
        TaskInfo taskInfo = this.f$7;
        DesktopTasksController$$ExternalSyntheticLambda8 desktopTasksController$$ExternalSyntheticLambda8 = this.f$8;
        IBinder iBinder = (IBinder) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            DesktopTasksController$$ExternalSyntheticLambda15 desktopTasksController$$ExternalSyntheticLambda15 = new DesktopTasksController$$ExternalSyntheticLambda15(0);
            desktopTasksController$$ExternalSyntheticLambda15.f$0 = desktopTasksController;
            desktopTasksController$$ExternalSyntheticLambda15.f$1 = i3;
            VarHandle.storeStoreFence();
            DeskTransition.ActivateDeskWithTask activateDeskWithTask = new DeskTransition.ActivateDeskWithTask(iBinder, i, i2, i3, iIntValue, desktopModeEventLogger$Companion$EnterReason);
            activateDeskWithTask.runOnTransitEnd = desktopTasksController$$ExternalSyntheticLambda15;
            deskTransition = activateDeskWithTask;
        } else {
            DesktopTasksController$$ExternalSyntheticLambda15 desktopTasksController$$ExternalSyntheticLambda152 = new DesktopTasksController$$ExternalSyntheticLambda15(1);
            desktopTasksController$$ExternalSyntheticLambda152.f$0 = desktopTasksController;
            desktopTasksController$$ExternalSyntheticLambda152.f$1 = i3;
            VarHandle.storeStoreFence();
            DeskTransition.ActivateDesk activateDesk = new DeskTransition.ActivateDesk(iBinder, i, i2, i3, desktopModeEventLogger$Companion$EnterReason);
            activateDesk.runOnTransitEnd = desktopTasksController$$ExternalSyntheticLambda152;
            deskTransition = activateDesk;
        }
        desktopTasksController.desksTransitionObserver.addPendingTransition(deskTransition);
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = DesktopModeEventLogger$Companion$MinimizeReason.TASK_LIMIT;
            desktopTasksController.addPendingMinimizeTransition(iBinder, iIntValue2);
        }
        desktopTasksController.addPendingTaskLimitTransition(iBinder, i3, taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null);
        if (desktopTasksController$$ExternalSyntheticLambda8 != null) {
            desktopTasksController$$ExternalSyntheticLambda8.invoke(iBinder);
        }
        return Unit.INSTANCE;
    }
}
