package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.windowdecor.tiling.TilingDisplayReconnectEventHandler;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DesktopTasksController$restoreDisplay$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Integer $activeDeskId;
    final /* synthetic */ Map $boundsByTaskId;
    final /* synthetic */ int $displayId;
    final /* synthetic */ List $excludedTasks;
    final /* synthetic */ ActivityManager.RunningTaskInfo $globallyFocusedTask;
    final /* synthetic */ DesktopDisplay $preservedDisplay;
    final /* synthetic */ Map $preservedTaskIdsByDeskId;
    final /* synthetic */ DesktopRepository $repository;
    final /* synthetic */ Ref$ObjectRef $runOnTransitStartList;
    final /* synthetic */ TilingDisplayReconnectEventHandler $tilingReconnectHandler;
    final /* synthetic */ int $userId;
    final /* synthetic */ WindowContainerTransaction $wct;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ DesktopTasksController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopTasksController$restoreDisplay$1(Map map, ActivityManager.RunningTaskInfo runningTaskInfo, DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, TilingDisplayReconnectEventHandler tilingDisplayReconnectEventHandler, Ref$ObjectRef ref$ObjectRef, int i, int i2, Integer num, DesktopRepository desktopRepository, DesktopDisplay desktopDisplay, List list, Map map2, Continuation continuation) {
        super(2, continuation);
        this.$preservedTaskIdsByDeskId = map;
        this.$globallyFocusedTask = runningTaskInfo;
        this.this$0 = desktopTasksController;
        this.$wct = windowContainerTransaction;
        this.$tilingReconnectHandler = tilingDisplayReconnectEventHandler;
        this.$runOnTransitStartList = ref$ObjectRef;
        this.$displayId = i;
        this.$userId = i2;
        this.$activeDeskId = num;
        this.$repository = desktopRepository;
        this.$preservedDisplay = desktopDisplay;
        this.$excludedTasks = list;
        this.$boundsByTaskId = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DesktopTasksController$restoreDisplay$1(this.$preservedTaskIdsByDeskId, this.$globallyFocusedTask, this.this$0, this.$wct, this.$tilingReconnectHandler, this.$runOnTransitStartList, this.$displayId, this.$userId, this.$activeDeskId, this.$repository, this.$preservedDisplay, this.$excludedTasks, this.$boundsByTaskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DesktopTasksController$restoreDisplay$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:22:0x0132, B:19:0x012a], limit reached: 97 */
    /* JADX WARN: Path cross not found for [B:66:0x0278, B:70:0x028d], limit reached: 97 */
    /* JADX WARN: Path cross not found for [B:70:0x028d, B:66:0x0278], limit reached: 97 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024c A[EDGE_INSN: B:85:0x024c->B:57:0x024c BREAK  A[LOOP:0: B:27:0x0180->B:89:0x0180], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x00fa -> B:6:0x005f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController$restoreDisplay$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
