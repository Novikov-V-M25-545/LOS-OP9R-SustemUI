package com.android.systemui.wmshell;

import android.graphics.Color;
import com.android.systemui.statusbar.CommandQueue;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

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
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        int i2 = 0;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                CommandQueue commandQueue = (CommandQueue) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                synchronized (commandQueue.mLock) {
                    commandQueue.mHandler.obtainMessage(3080192, zBooleanValue ? 1 : 0, 0).sendToTarget();
                    break;
                }
                return;
            default:
                RecentTasksController.RecentTasksImpl recentTasksImpl = (RecentTasksController.RecentTasksImpl) ((RecentTasks) obj2);
                ShellExecutor shellExecutor = recentTasksImpl.this$0.mMainExecutor;
                RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2(i2);
                recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$0 = recentTasksImpl;
                recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$1 = (Color) obj;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2);
                return;
        }
    }
}
