package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.os.Trace;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TaskOrganizer;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RootTaskDesksOrganizer implements DesksOrganizer, ShellTaskOrganizer.TaskListener {
    public SparseArray childLeashes;
    public List createDeskMinimizationRootRequests;
    public List createDeskRootRequests;
    public Map deskMinimizationRootsByDeskId;
    public SparseArray deskRootsByDeskId;
    public LaunchAdjacentController launchAdjacentController;
    public List onTaskInfoChangedListeners;
    public Set removeDeskRootRequests;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public ShellTaskOrganizer shellTaskOrganizer;
    public Optional taskChangeListener;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellCommandHandler $shellCommandHandler;
        public /* synthetic */ RootTaskDesksOrganizer this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final /* synthetic */ class C05101 implements BiConsumer {
            public /* synthetic */ RootTaskDesksOrganizer $tmp0;

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                RootTaskDesksOrganizer rootTaskDesksOrganizer = this.$tmp0;
                rootTaskDesksOrganizer.dump$1((String) obj2, (PrintWriter) obj);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ShellCommandHandler shellCommandHandler = this.$shellCommandHandler;
            RootTaskDesksOrganizer rootTaskDesksOrganizer = this.this$0;
            C05101 c05101 = new C05101();
            c05101.$tmp0 = rootTaskDesksOrganizer;
            VarHandle.storeStoreFence();
            shellCommandHandler.addDumpCallback(c05101, rootTaskDesksOrganizer);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CreateDeskMinimizationRootRequest {
        public DesksOrganizer.OnCreateCallback callback;
        public int deskId;
        public int displayId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateDeskMinimizationRootRequest)) {
                return false;
            }
            CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest = (CreateDeskMinimizationRootRequest) obj;
            return this.displayId == createDeskMinimizationRootRequest.displayId && this.deskId == createDeskMinimizationRootRequest.deskId && Intrinsics.areEqual(this.callback, createDeskMinimizationRootRequest.callback);
        }

        public final int hashCode() {
            return this.callback.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, Integer.hashCode(this.displayId) * 31, 31);
        }

        public final String toString() {
            int i = this.displayId;
            int i2 = this.deskId;
            DesksOrganizer.OnCreateCallback onCreateCallback = this.callback;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "CreateDeskMinimizationRootRequest(displayId=", ", deskId=", ", callback=");
            sbM.append(onCreateCallback);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CreateDeskRequest {
        public final int displayId;
        public final DesksOrganizer.OnCreateCallback onCreateCallback;
        public final Integer userId;

        public CreateDeskRequest(int i, Integer num, DesksOrganizer.OnCreateCallback onCreateCallback) {
            this.displayId = i;
            this.userId = num;
            this.onCreateCallback = onCreateCallback;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateDeskRequest)) {
                return false;
            }
            CreateDeskRequest createDeskRequest = (CreateDeskRequest) obj;
            return this.displayId == createDeskRequest.displayId && Intrinsics.areEqual(this.userId, createDeskRequest.userId) && Intrinsics.areEqual(this.onCreateCallback, createDeskRequest.onCreateCallback);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.displayId) * 31;
            Integer num = this.userId;
            return this.onCreateCallback.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
        }

        public final String toString() {
            return "CreateDeskRequest(displayId=" + this.displayId + ", userId=" + this.userId + ", onCreateCallback=" + this.onCreateCallback + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskMinimizationRoot {
        public final Set children;
        public final int deskId;
        public final SurfaceControl leash;
        public final ActivityManager.RunningTaskInfo taskInfo;
        public final WindowContainerToken token;

        public DeskMinimizationRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set set) {
            this.deskId = i;
            this.taskInfo = runningTaskInfo;
            this.leash = surfaceControl;
            this.children = set;
            this.token = runningTaskInfo.token;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskMinimizationRoot)) {
                return false;
            }
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj;
            return this.deskId == deskMinimizationRoot.deskId && Intrinsics.areEqual(this.taskInfo, deskMinimizationRoot.taskInfo) && Intrinsics.areEqual(this.leash, deskMinimizationRoot.leash) && Intrinsics.areEqual(this.children, deskMinimizationRoot.children);
        }

        public final int hashCode() {
            return this.children.hashCode() + ((this.leash.hashCode() + ((this.taskInfo.hashCode() + (Integer.hashCode(this.deskId) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DeskMinimizationRoot(deskId=" + this.deskId + ", taskInfo=" + this.taskInfo + ", leash=" + this.leash + ", children=" + this.children + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskRoot {
        public final Set children;
        public final int deskId;
        public boolean isLaunchRootRequested;
        public boolean isTaskMoveAllowed;
        public final SurfaceControl leash;
        public final ActivityManager.RunningTaskInfo taskInfo;
        public final WindowContainerToken token;
        public final Set users;

        public DeskRoot(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Set set, Set set2, boolean z, boolean z2) {
            this.deskId = i;
            this.taskInfo = runningTaskInfo;
            this.leash = surfaceControl;
            this.children = set;
            this.users = set2;
            this.isLaunchRootRequested = z;
            this.isTaskMoveAllowed = z2;
            this.token = runningTaskInfo.token;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskRoot)) {
                return false;
            }
            DeskRoot deskRoot = (DeskRoot) obj;
            return this.deskId == deskRoot.deskId && Intrinsics.areEqual(this.taskInfo, deskRoot.taskInfo) && Intrinsics.areEqual(this.leash, deskRoot.leash) && Intrinsics.areEqual(this.children, deskRoot.children) && Intrinsics.areEqual(this.users, deskRoot.users) && this.isLaunchRootRequested == deskRoot.isLaunchRootRequested && this.isTaskMoveAllowed == deskRoot.isTaskMoveAllowed;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isTaskMoveAllowed) + TransitionData$$ExternalSyntheticOutline0.m((this.users.hashCode() + ((this.children.hashCode() + ((this.leash.hashCode() + ((this.taskInfo.hashCode() + (Integer.hashCode(this.deskId) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.isLaunchRootRequested);
        }

        public final String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            SurfaceControl surfaceControl = this.leash;
            Set set = this.children;
            Set set2 = this.users;
            boolean z = this.isLaunchRootRequested;
            boolean z2 = this.isTaskMoveAllowed;
            StringBuilder sb = new StringBuilder("DeskRoot(deskId=");
            sb.append(this.deskId);
            sb.append(", taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", leash=");
            sb.append(surfaceControl);
            sb.append(", children=");
            sb.append(set);
            sb.append(", users=");
            sb.append(set2);
            sb.append(", isLaunchRootRequested=");
            sb.append(z);
            sb.append(", isTaskMoveAllowed=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$addChildToMinimizationRoot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08751 implements BiConsumer {
        public /* synthetic */ int $deskId;
        public /* synthetic */ int $taskId;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj2;
            if (deskMinimizationRoot.deskId == this.$deskId) {
                deskMinimizationRoot.children.add(Integer.valueOf(this.$taskId));
            } else {
                deskMinimizationRoot.children.remove(Integer.valueOf(this.$taskId));
            }
        }
    }

    public static void logD$1(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "RootTaskDesksOrganizer", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "RootTaskDesksOrganizer", objArr);
        ProtoLog.e(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "RootTaskDesksOrganizer", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "RootTaskDesksOrganizer", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void activateDesk(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        Trace.instant(32L, "RootTaskDesksOrganizer#activateDesk: " + i);
        logV("activateDesk %d", Integer.valueOf(i));
        Object obj = this.deskRootsByDeskId.get(i);
        if (obj == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Root not found for desk: ").toString());
        }
        DeskRoot deskRoot = (DeskRoot) obj;
        if (!z) {
            windowContainerTransaction.reorder(deskRoot.token, true);
        }
        updateLaunchRoot(windowContainerTransaction, i, true);
        updateTaskMoveAllowed(windowContainerTransaction, i, true);
    }

    public final void addChildToDesk(int i, int i2) {
        SparseArray sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.keyAt(i3);
            DeskRoot deskRoot = (DeskRoot) sparseArray.valueAt(i3);
            if (deskRoot.deskId == i2) {
                deskRoot.children.add(Integer.valueOf(i));
            } else {
                deskRoot.children.remove(Integer.valueOf(i));
            }
        }
        Iterator it = this.deskMinimizationRootsByDeskId.values().iterator();
        while (it.hasNext()) {
            ((DeskMinimizationRoot) it.next()).children.remove(Integer.valueOf(i));
        }
    }

    public final void addChildToMinimizationRoot(int i, int i2) {
        Map map = this.deskMinimizationRootsByDeskId;
        C08751 c08751 = new C08751();
        c08751.$deskId = i2;
        c08751.$taskId = i;
        VarHandle.storeStoreFence();
        map.forEach(c08751);
        SparseArray sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.keyAt(i3);
            ((DeskRoot) sparseArray.valueAt(i3)).children.remove(Integer.valueOf(i));
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        SurfaceControl surfaceControl = (SurfaceControl) this.childLeashes.get(i);
        if (surfaceControl != null) {
            builder.setParent(surfaceControl);
        }
    }

    public final void createDeskRoot(int i, Integer num, DesksOrganizer.OnCreateCallback onCreateCallback) {
        logV("createDeskRoot in display: %d for user: %d", Integer.valueOf(i), num);
        this.createDeskRootRequests.add(new CreateDeskRequest(i, num, onCreateCallback));
        this.shellTaskOrganizer.createRootTask(new TaskOrganizer.CreateRootTaskRequest().setName("Desk").setDisplayId(i).setWindowingMode(5).setRemoveWithTaskOrganizer(true).setReparentOnDisplayRemoval(DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue()), this);
    }

    public final void deactivateDesk(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        Trace.instant(32L, "RootTaskDesksOrganizer#deactivateDesk: " + i);
        logV("deactivateDesk %d", Integer.valueOf(i));
        DeskRoot deskRoot = (DeskRoot) this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            logW("Attempted to deactivate non-existent desk=%d", Integer.valueOf(i));
            return;
        }
        if (!z) {
            windowContainerTransaction.reorder(deskRoot.taskInfo.token, false);
        }
        updateLaunchRoot(windowContainerTransaction, i, false);
        updateTaskMoveAllowed(windowContainerTransaction, i, false);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void dump$1(String str, PrintWriter printWriter) {
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "RootTaskDesksOrganizer");
        printWriter.println(strM + "launchAdjacentEnabled=" + this.launchAdjacentController.launchAdjacentEnabled);
        printWriter.println(strM + "createDeskRootRequests=" + this.createDeskRootRequests);
        printWriter.println(strM + "removeDeskRootRequests=" + this.removeDeskRootRequests);
        printWriter.println(strM + "numOfDeskRoots=" + this.deskRootsByDeskId.size());
        printWriter.println(strM.concat("Desk Roots:"));
        SparseArray sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            DeskRoot deskRoot = (DeskRoot) sparseArray.valueAt(i);
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) this.deskMinimizationRootsByDeskId.get(Integer.valueOf(iKeyAt));
            printWriter.println(strM + "  #" + iKeyAt + " visible=" + deskRoot.taskInfo.isVisible);
            int i2 = deskRoot.taskInfo.displayId;
            StringBuilder sb = new StringBuilder();
            sb.append(strM);
            sb.append("    displayId=");
            sb.append(i2);
            printWriter.println(sb.toString());
            printWriter.println(strM + "    winMode=" + WindowConfiguration.windowingModeToString(deskRoot.taskInfo.getWindowingMode()));
            printWriter.println(strM + "    isLaunchRootRequested=" + deskRoot.isLaunchRootRequested);
            printWriter.println(strM + "    isTaskMoveAllowed=" + deskRoot.isTaskMoveAllowed);
            printWriter.println(strM + "    children=" + deskRoot.children);
            printWriter.println(strM + "    users=" + deskRoot.users);
            if (deskMinimizationRoot != null) {
                printWriter.println(strM.concat("    minimization root:"));
                printWriter.println(strM + "      rootId=" + deskMinimizationRoot.taskInfo.taskId);
                printWriter.println(strM + "      winMode=" + WindowConfiguration.windowingModeToString(deskMinimizationRoot.taskInfo.getWindowingMode()));
                printWriter.println(strM + "      children=" + deskMinimizationRoot.children);
            } else {
                printWriter.println(strM.concat("    minimization root=null"));
            }
        }
    }

    public final DeskRoot firstUnassignedDesk(int i, int i2) {
        Object next;
        ConstrainedOnceSequence constrainedOnceSequenceAsSequence = SequencesKt.asSequence(SparseArrayKt.valueIterator(this.deskRootsByDeskId));
        RootTaskDesksOrganizer$$ExternalSyntheticLambda0 rootTaskDesksOrganizer$$ExternalSyntheticLambda0 = new RootTaskDesksOrganizer$$ExternalSyntheticLambda0();
        rootTaskDesksOrganizer$$ExternalSyntheticLambda0.f$0 = i2;
        VarHandle.storeStoreFence();
        FilteringSequence filteringSequenceFilterNot = SequencesKt.filterNot(constrainedOnceSequenceAsSequence, rootTaskDesksOrganizer$$ExternalSyntheticLambda0);
        RootTaskDesksOrganizer$$ExternalSyntheticLambda1 rootTaskDesksOrganizer$$ExternalSyntheticLambda1 = new RootTaskDesksOrganizer$$ExternalSyntheticLambda1();
        rootTaskDesksOrganizer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Iterator it = SequencesKt.filterNot(filteringSequenceFilterNot, rootTaskDesksOrganizer$$ExternalSyntheticLambda1).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                next = null;
                break;
            }
            next = anonymousClass1.next();
            if (((DeskRoot) next).taskInfo.displayId == i) {
                break;
            }
        }
        return (DeskRoot) next;
    }

    public final Integer getDeskAtEnd(TransitionInfo.Change change) {
        Object next;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            int i = taskInfo.parentTaskId;
            if (this.deskRootsByDeskId.contains(i)) {
                return Integer.valueOf(i);
            }
            Iterator it = this.deskMinimizationRootsByDeskId.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((DeskMinimizationRoot) next).taskInfo.taskId == i) {
                    break;
                }
            }
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) next;
            if (deskMinimizationRoot != null) {
                return Integer.valueOf(deskMinimizationRoot.deskId);
            }
        }
        return null;
    }

    public final DeskMinimizationRoot getDeskMinimizationRootInChange(TransitionInfo.Change change) {
        Object next;
        Iterator it = this.deskMinimizationRootsByDeskId.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i = ((DeskMinimizationRoot) next).taskInfo.taskId;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (i == (taskInfo != null ? taskInfo.taskId : -1)) {
                break;
            }
        }
        return (DeskMinimizationRoot) next;
    }

    public final boolean isDeskChange(TransitionInfo.Change change) {
        SparseArray sparseArray = this.deskRootsByDeskId;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return sparseArray.contains(taskInfo != null ? taskInfo.taskId : -1) || getDeskMinimizationRootInChange(change) != null;
    }

    public final void minimizeTask(int i, ActivityManager.RunningTaskInfo runningTaskInfo, WindowContainerTransaction windowContainerTransaction) {
        logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("minimizeTask task=", runningTaskInfo.taskId, i, " desk="), new Object[0]);
        minimizeTaskInner(windowContainerTransaction, i, runningTaskInfo, true);
    }

    public final void minimizeTaskInner(WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z) {
        logV("minimizeTaskInner task=%d desk=%d enforceTaskInDesk=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i), Boolean.valueOf(z));
        Object obj = this.deskRootsByDeskId.get(i);
        if (obj == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Root not found for desk: ").toString());
        }
        DeskRoot deskRoot = (DeskRoot) obj;
        Object obj2 = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (obj2 == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: ").toString());
        }
        DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj2;
        int i2 = taskInfo.taskId;
        if (deskMinimizationRoot.children.contains(Integer.valueOf(i2))) {
            logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Task #", i2, i, " is already minimized in desk #"), new Object[0]);
        } else if (!z || deskRoot.children.contains(Integer.valueOf(i2))) {
            windowContainerTransaction.reparent(taskInfo.token, deskMinimizationRoot.token, true);
        } else {
            logE(MutableVectorKt$$ExternalSyntheticOutline0.m(taskInfo.taskId, i, "Attempted to minimize task=", " in desk=", " but it was not a child"), new Object[0]);
        }
    }

    public final void moveTaskToDesk(WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z) {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(taskInfo.taskId, i, "moveTaskToDesk task=", " desk=", " minimized=");
        sbM.append(z);
        logV(sbM.toString(), new Object[0]);
        DeskRoot deskRoot = (DeskRoot) this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            throw new IllegalStateException(("Root not found for desk: " + i).toString());
        }
        if (taskInfo instanceof ActivityManager.RecentTaskInfo) {
            windowContainerTransaction.startTask(taskInfo.taskId, DesktopModeUtils.createActivityOptionsForStartTask(i, this).toBundle());
        }
        windowContainerTransaction.setWindowingMode(taskInfo.token, 0);
        if (z) {
            minimizeTaskInner(windowContainerTransaction, i, taskInfo, false);
        } else {
            windowContainerTransaction.reparent(taskInfo.token, deskRoot.taskInfo.token, true).getClass();
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        Object next;
        ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
        if (this.deskRootsByDeskId.contains(runningTaskInfo.parentTaskId)) {
            int i = runningTaskInfo.parentTaskId;
            int i2 = runningTaskInfo.taskId;
            logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Task #", i2, i, " appeared in desk #"), new Object[0]);
            this.childLeashes.put(i2, surfaceControl);
            addChildToDesk(i2, i);
        } else {
            Iterator it = this.deskMinimizationRootsByDeskId.values().iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                } else {
                    Object next2 = it.next();
                    if (((DeskMinimizationRoot) next2).taskInfo.taskId == runningTaskInfo.parentTaskId) {
                        if (z) {
                            break;
                        }
                        obj2 = next2;
                        z = true;
                    }
                }
            }
            obj2 = null;
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj2;
            if (deskMinimizationRoot != null) {
                int i3 = deskMinimizationRoot.deskId;
                int i4 = runningTaskInfo.taskId;
                logV(MutableVectorKt$$ExternalSyntheticOutline0.m(i4, i3, "Task #", " was minimized in desk #", " "), new Object[0]);
                this.childLeashes.put(i4, surfaceControl);
                addChildToMinimizationRoot(i4, i3);
            } else {
                if (this.deskRootsByDeskId.contains(runningTaskInfo.taskId)) {
                    throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "A root already exists for desk: ").toString());
                }
                Collection collectionValues = this.deskMinimizationRootsByDeskId.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        int i5 = ((DeskMinimizationRoot) it2.next()).taskInfo.taskId;
                        int i6 = runningTaskInfo.taskId;
                        if (i5 == i6) {
                            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i6, "A minimization root already exists with rootId: ").toString());
                        }
                    }
                }
                int i7 = runningTaskInfo.displayId;
                logV("Task #%d appeared in display #%d, deskRootRequests=%s minimizationRootRequests=%s", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i7), this.createDeskRootRequests, this.createDeskMinimizationRootRequests);
                Iterator it3 = this.createDeskRootRequests.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it3.next();
                        if (((CreateDeskRequest) next).displayId == i7) {
                            break;
                        }
                    }
                }
                CreateDeskRequest createDeskRequest = (CreateDeskRequest) next;
                if (createDeskRequest != null) {
                    int i8 = runningTaskInfo.taskId;
                    logV(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i8, "Desk #", " appeared"), new Object[0]);
                    if (runningTaskInfo.getWindowingMode() != 5) {
                        logW("Desk is not in FREEFORM mode: %s", WindowConfiguration.windowingModeToString(runningTaskInfo.getWindowingMode()));
                    }
                    SparseArray sparseArray = this.deskRootsByDeskId;
                    Integer num = createDeskRequest.userId;
                    sparseArray.set(i8, new DeskRoot(i8, runningTaskInfo, surfaceControl, new LinkedHashSet(), num != null ? SetsKt.mutableSetOf(num) : new LinkedHashSet(), false, false));
                    this.createDeskRootRequests.remove(createDeskRequest);
                    DesksOrganizer.OnCreateCallback onCreateCallback = createDeskRequest.onCreateCallback;
                    List list = this.createDeskMinimizationRootRequests;
                    CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest = new CreateDeskMinimizationRootRequest();
                    createDeskMinimizationRootRequest.displayId = i7;
                    createDeskMinimizationRootRequest.deskId = i8;
                    createDeskMinimizationRootRequest.callback = onCreateCallback;
                    VarHandle.storeStoreFence();
                    list.add(createDeskMinimizationRootRequest);
                    shellTaskOrganizer.createRootTask(new TaskOrganizer.CreateRootTaskRequest().setName("MinimizedDesk_" + i8).setDisplayId(i7).setWindowingMode(5).setRemoveWithTaskOrganizer(true).setReparentOnDisplayRemoval(DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue()), this);
                } else {
                    Iterator it4 = this.createDeskMinimizationRootRequests.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next3 = it4.next();
                        if (((CreateDeskMinimizationRootRequest) next3).displayId == i7) {
                            obj = next3;
                            break;
                        }
                    }
                    CreateDeskMinimizationRootRequest createDeskMinimizationRootRequest2 = (CreateDeskMinimizationRootRequest) obj;
                    if (createDeskMinimizationRootRequest2 == null) {
                        logE("Did not find a matching desk minimization root request for task#%d in display#%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
                    } else {
                        int i9 = createDeskMinimizationRootRequest2.deskId;
                        logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Minimization container for desk #", i9, runningTaskInfo.taskId, " appeared with id="), new Object[0]);
                        DeskMinimizationRoot deskMinimizationRoot2 = new DeskMinimizationRoot(i9, runningTaskInfo, surfaceControl, new LinkedHashSet());
                        this.deskMinimizationRootsByDeskId.put(Integer.valueOf(i9), deskMinimizationRoot2);
                        this.createDeskMinimizationRootRequests.remove(createDeskMinimizationRootRequest2);
                        createDeskMinimizationRootRequest2.callback.onCreated(i9);
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        windowContainerTransaction.setHidden(deskMinimizationRoot2.token, true);
                        shellTaskOrganizer.applyTransaction(windowContainerTransaction);
                    }
                }
            }
        }
        updateLaunchAdjacentController();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0195 A[LOOP:0: B:49:0x018f->B:51:0x0195, LOOP_END] */
    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTaskInfoChanged(android.app.ActivityManager.RunningTaskInfo r12) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer.onTaskInfoChanged(android.app.ActivityManager$RunningTaskInfo):void");
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.deskRootsByDeskId.contains(runningTaskInfo.taskId)) {
            Iterator it = this.deskMinimizationRootsByDeskId.values().iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (((DeskMinimizationRoot) next).taskInfo.taskId == runningTaskInfo.taskId) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = next;
                    }
                } else if (z) {
                    obj = obj2;
                }
            }
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj;
            if (deskMinimizationRoot == null) {
                SparseArray sparseArray = this.deskRootsByDeskId;
                int size = sparseArray.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        Iterator it2 = this.deskMinimizationRootsByDeskId.values().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            DeskMinimizationRoot deskMinimizationRoot2 = (DeskMinimizationRoot) it2.next();
                            int i2 = runningTaskInfo.taskId;
                            if (deskMinimizationRoot2.children.remove(Integer.valueOf(i2))) {
                                logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Task #", i2, deskMinimizationRoot2.deskId, " vanished from minimization root of desk #"), new Object[0]);
                                this.childLeashes.remove(runningTaskInfo.taskId);
                                Optional optional = this.taskChangeListener;
                                RootTaskDesksOrganizer$cleanUpChildTask$1 rootTaskDesksOrganizer$cleanUpChildTask$1 = new RootTaskDesksOrganizer$cleanUpChildTask$1();
                                rootTaskDesksOrganizer$cleanUpChildTask$1.$taskInfo = runningTaskInfo;
                                VarHandle.storeStoreFence();
                                optional.ifPresent(rootTaskDesksOrganizer$cleanUpChildTask$1);
                                break;
                            }
                        }
                    } else {
                        int iKeyAt = sparseArray.keyAt(i);
                        if (((DeskRoot) sparseArray.valueAt(i)).children.remove(Integer.valueOf(runningTaskInfo.taskId))) {
                            logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Task #", runningTaskInfo.taskId, iKeyAt, " vanished from desk #"), new Object[0]);
                            this.childLeashes.remove(runningTaskInfo.taskId);
                            Optional optional2 = this.taskChangeListener;
                            RootTaskDesksOrganizer$cleanUpChildTask$1 rootTaskDesksOrganizer$cleanUpChildTask$12 = new RootTaskDesksOrganizer$cleanUpChildTask$1();
                            rootTaskDesksOrganizer$cleanUpChildTask$12.$taskInfo = runningTaskInfo;
                            VarHandle.storeStoreFence();
                            optional2.ifPresent(rootTaskDesksOrganizer$cleanUpChildTask$12);
                            break;
                        }
                        i++;
                    }
                }
            } else {
                int i3 = deskMinimizationRoot.deskId;
                logV(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i3, "Minimization root for desk ", " vanished"), new Object[0]);
                this.deskMinimizationRootsByDeskId.remove(Integer.valueOf(i3));
            }
        } else {
            int i4 = runningTaskInfo.taskId;
            logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Desk #", i4, ((DeskRoot) this.deskRootsByDeskId.get(i4)).taskInfo.displayId, " vanished from display #"), new Object[0]);
            this.deskRootsByDeskId.remove(i4);
            this.removeDeskRootRequests.remove(Integer.valueOf(i4));
        }
        updateLaunchAdjacentController();
    }

    public final void removeDesk(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        logV("removeDesk %d for userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        DeskRoot deskRoot = (DeskRoot) this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            logW("removeDesk attempted to remove non-existent desk=%d", Integer.valueOf(i));
            return;
        }
        updateLaunchRoot(windowContainerTransaction, i, false);
        deskRoot.users.remove(Integer.valueOf(i2));
        if (deskRoot.users.isEmpty()) {
            logD$1("removeDesk %d is no longer used by any users, removing it completely", Integer.valueOf(i));
            this.removeDeskRootRequests.add(Integer.valueOf(i));
            windowContainerTransaction.removeRootTask(deskRoot.token);
            DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
            if (deskMinimizationRoot != null) {
                windowContainerTransaction.removeRootTask(deskMinimizationRoot.token);
            }
        }
    }

    public final void reorderTaskToFront(int i, ActivityManager.RunningTaskInfo runningTaskInfo, WindowContainerTransaction windowContainerTransaction) {
        logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("reorderTaskToFront task=", runningTaskInfo.taskId, i, " desk="), new Object[0]);
        DeskRoot deskRoot = (DeskRoot) this.deskRootsByDeskId.get(i);
        if (deskRoot == null) {
            throw new IllegalStateException(("Root not found for desk: " + i).toString());
        }
        if (deskRoot.children.contains(Integer.valueOf(runningTaskInfo.taskId))) {
            windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
            return;
        }
        Object obj = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (obj == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: ").toString());
        }
        if (!((DeskMinimizationRoot) obj).children.contains(Integer.valueOf(runningTaskInfo.taskId))) {
            logE(MutableVectorKt$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, i, "Attempted to reorder task=", " in desk=", " but it was not a child"), new Object[0]);
            return;
        }
        int i2 = runningTaskInfo.taskId;
        logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("unminimizeTask task=", i2, i, " desk="), new Object[0]);
        Object obj2 = this.deskRootsByDeskId.get(i);
        if (obj2 == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Root not found for desk: ").toString());
        }
        DeskRoot deskRoot2 = (DeskRoot) obj2;
        Object obj3 = this.deskMinimizationRootsByDeskId.get(Integer.valueOf(i));
        if (obj3 == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Minimization root not found for desk: ").toString());
        }
        DeskMinimizationRoot deskMinimizationRoot = (DeskMinimizationRoot) obj3;
        if (deskRoot2.children.contains(Integer.valueOf(i2))) {
            logV(TextFieldBuffer$$ExternalSyntheticOutline0.m("Task #", i2, i, " is already unminimized in desk="), new Object[0]);
        } else if (deskMinimizationRoot.children.contains(Integer.valueOf(i2))) {
            windowContainerTransaction.reparent(runningTaskInfo.token, deskRoot2.token, true);
        } else {
            logE(MutableVectorKt$$ExternalSyntheticOutline0.m(i2, i, "Attempted to unminimize task=", " in desk=", " but it was not a child"), new Object[0]);
        }
        windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
    }

    public final void updateLaunchAdjacentController() {
        LaunchAdjacentController launchAdjacentController = this.launchAdjacentController;
        SparseArray sparseArray = this.deskRootsByDeskId;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            sparseArray.keyAt(i);
            if (((DeskRoot) sparseArray.valueAt(i)).taskInfo.isVisible) {
                launchAdjacentController.setLaunchAdjacentEnabled(false);
                return;
            }
        }
        launchAdjacentController.setLaunchAdjacentEnabled(true);
    }

    public final void updateLaunchRoot(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        Object obj = this.deskRootsByDeskId.get(i);
        if (obj == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Root not found for desk: ").toString());
        }
        DeskRoot deskRoot = (DeskRoot) obj;
        if (deskRoot.isLaunchRootRequested == z) {
            logD$1("updateLaunchRoot desk=%d launch root already set to enabled=%b", Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        deskRoot.isLaunchRootRequested = z;
        logD$1("updateLaunchRoot changing desk=%d launch root to enabled=%b", Integer.valueOf(i), Boolean.valueOf(z));
        if (z) {
            windowContainerTransaction.setLaunchRoot(deskRoot.taskInfo.token, new int[]{5, 0}, new int[]{0, 1});
        } else {
            windowContainerTransaction.setLaunchRoot(deskRoot.taskInfo.token, (int[]) null, (int[]) null);
        }
    }

    public final void updateTaskMoveAllowed(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        Object obj = this.deskRootsByDeskId.get(i);
        if (obj == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Root not found for desk: ").toString());
        }
        DeskRoot deskRoot = (DeskRoot) obj;
        if (deskRoot.isTaskMoveAllowed == z) {
            logD$1("updateTaskMoveAllowed desk=%d Task move allowed already set to allowed=%b", Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        deskRoot.isTaskMoveAllowed = z;
        logD$1("updateTaskMoveAllowed changing desk=%d Task move allowed to allowed=%b", Integer.valueOf(i), Boolean.valueOf(z));
        windowContainerTransaction.setIsTaskMoveAllowed(deskRoot.taskInfo.token, z);
    }

    public final boolean isDeskChange(TransitionInfo.Change change, int i) {
        SparseArray sparseArray = this.deskRootsByDeskId;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (sparseArray.contains(taskInfo != null ? taskInfo.taskId : -1)) {
            ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
            if ((taskInfo2 != null ? taskInfo2.taskId : -1) == i) {
                return true;
            }
        }
        DeskMinimizationRoot deskMinimizationRootInChange = getDeskMinimizationRootInChange(change);
        return deskMinimizationRootInChange != null && deskMinimizationRootInChange.deskId == i;
    }

    public static /* synthetic */ void getChildLeashes$annotations() {
    }

    public static /* synthetic */ void getDeskMinimizationRootsByDeskId$annotations() {
    }

    public static /* synthetic */ void getDeskRootsByDeskId$annotations() {
    }
}
