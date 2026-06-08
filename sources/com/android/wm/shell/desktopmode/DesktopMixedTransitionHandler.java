package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.animation.DesktopToFullscreenTaskAnimator;
import com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.ClientFullscreenRequestTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.MixedTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopMixedTransitionHandler implements MixedTransitionHandler, FreeformTaskTransitionStarter {
    public ClientFullscreenRequestTransitionHandler clientFullscreenRequestTransitionHandler;
    public CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler;
    public DeskSwitchTransitionHandler deskSwitchTransitionHandler;
    public DesksTransitionObserver desksTransitionObserver;
    public DesktopImmersiveController desktopImmersiveController;
    public DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler;
    public DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler;
    public FreeformTaskTransitionHandler freeformTaskTransitionHandler;
    public List pendingMixedTransitions;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public Optional systemModalsTransitionHandler;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopMixedTransitionHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopMixedTransitionHandler desktopMixedTransitionHandler = this.this$0;
            desktopMixedTransitionHandler.transitions.addHandler(desktopMixedTransitionHandler);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class PendingMixedTransition {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ClientEnterFullscreenFromDesktop extends PendingMixedTransition {
            public int fromDesktopTask;
            public IBinder transition;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ClientEnterFullscreenFromDesktop)) {
                    return false;
                }
                ClientEnterFullscreenFromDesktop clientEnterFullscreenFromDesktop = (ClientEnterFullscreenFromDesktop) obj;
                return Intrinsics.areEqual(this.transition, clientEnterFullscreenFromDesktop.transition) && this.fromDesktopTask == clientEnterFullscreenFromDesktop.fromDesktopTask;
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public final IBinder getTransition() {
                return this.transition;
            }

            public final int hashCode() {
                return Integer.hashCode(this.fromDesktopTask) + (this.transition.hashCode() * 31);
            }

            public final String toString() {
                return "ClientEnterFullscreenFromDesktop(transition=" + this.transition + ", fromDesktopTask=" + this.fromDesktopTask + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ClientExitFullscreenToDesktop extends PendingMixedTransition {
            public Integer closingTopTransparentTask;
            public Integer minimizingTask;
            public int toDesktopTask;
            public IBinder transition;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ClientExitFullscreenToDesktop)) {
                    return false;
                }
                ClientExitFullscreenToDesktop clientExitFullscreenToDesktop = (ClientExitFullscreenToDesktop) obj;
                return Intrinsics.areEqual(this.transition, clientExitFullscreenToDesktop.transition) && this.toDesktopTask == clientExitFullscreenToDesktop.toDesktopTask && Intrinsics.areEqual(this.minimizingTask, clientExitFullscreenToDesktop.minimizingTask) && Intrinsics.areEqual(this.closingTopTransparentTask, clientExitFullscreenToDesktop.closingTopTransparentTask);
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public final IBinder getTransition() {
                return this.transition;
            }

            public final int hashCode() {
                int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.toDesktopTask, this.transition.hashCode() * 31, 31);
                Integer num = this.minimizingTask;
                int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.closingTopTransparentTask;
                return iHashCode + (num2 != null ? num2.hashCode() : 0);
            }

            public final String toString() {
                return "ClientExitFullscreenToDesktop(transition=" + this.transition + ", toDesktopTask=" + this.toDesktopTask + ", minimizingTask=" + this.minimizingTask + ", closingTopTransparentTask=" + this.closingTopTransparentTask + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Close extends PendingMixedTransition {
            public final IBinder transition;

            public Close(IBinder iBinder) {
                this.transition = iBinder;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Close) && Intrinsics.areEqual(this.transition, ((Close) obj).transition);
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public final IBinder getTransition() {
                return this.transition;
            }

            public final int hashCode() {
                return this.transition.hashCode();
            }

            public final String toString() {
                return "Close(transition=" + this.transition + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Launch extends PendingMixedTransition {
            public final Integer closingTopTransparentTask;
            public final DragEvent dragEvent;
            public final Integer exitingImmersiveTask;
            public final Integer launchingTask;
            public final Integer minimizingTask;
            public final IBinder transition;

            public Launch(IBinder iBinder, Integer num, Integer num2, Integer num3, Integer num4, DragEvent dragEvent) {
                this.transition = iBinder;
                this.launchingTask = num;
                this.minimizingTask = num2;
                this.closingTopTransparentTask = num3;
                this.exitingImmersiveTask = num4;
                this.dragEvent = dragEvent;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Launch)) {
                    return false;
                }
                Launch launch = (Launch) obj;
                return Intrinsics.areEqual(this.transition, launch.transition) && Intrinsics.areEqual(this.launchingTask, launch.launchingTask) && Intrinsics.areEqual(this.minimizingTask, launch.minimizingTask) && Intrinsics.areEqual(this.closingTopTransparentTask, launch.closingTopTransparentTask) && Intrinsics.areEqual(this.exitingImmersiveTask, launch.exitingImmersiveTask) && Intrinsics.areEqual(this.dragEvent, launch.dragEvent);
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public final IBinder getTransition() {
                return this.transition;
            }

            public final int hashCode() {
                int iHashCode = this.transition.hashCode() * 31;
                Integer num = this.launchingTask;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.minimizingTask;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Integer num3 = this.closingTopTransparentTask;
                int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
                Integer num4 = this.exitingImmersiveTask;
                int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
                DragEvent dragEvent = this.dragEvent;
                return iHashCode5 + (dragEvent != null ? dragEvent.hashCode() : 0);
            }

            public final String toString() {
                return "Launch(transition=" + this.transition + ", launchingTask=" + this.launchingTask + ", minimizingTask=" + this.minimizingTask + ", closingTopTransparentTask=" + this.closingTopTransparentTask + ", exitingImmersiveTask=" + this.exitingImmersiveTask + ", dragEvent=" + this.dragEvent + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Minimize extends PendingMixedTransition {
            public final boolean isLastTask;
            public final int minimizingTask;
            public final IBinder transition;

            public Minimize(IBinder iBinder, int i, boolean z) {
                this.transition = iBinder;
                this.minimizingTask = i;
                this.isLastTask = z;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Minimize)) {
                    return false;
                }
                Minimize minimize = (Minimize) obj;
                return Intrinsics.areEqual(this.transition, minimize.transition) && this.minimizingTask == minimize.minimizingTask && this.isLastTask == minimize.isLastTask;
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public final IBinder getTransition() {
                return this.transition;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.isLastTask) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.minimizingTask, this.transition.hashCode() * 31, 31);
            }

            public final String toString() {
                IBinder iBinder = this.transition;
                StringBuilder sb = new StringBuilder("Minimize(transition=");
                sb.append(iBinder);
                sb.append(", minimizingTask=");
                sb.append(this.minimizingTask);
                sb.append(", isLastTask=");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isLastTask, ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SwitchDesk extends PendingMixedTransition {
            public IBinder transition;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SwitchDesk) && Intrinsics.areEqual(this.transition, ((SwitchDesk) obj).transition);
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public final IBinder getTransition() {
                return this.transition;
            }

            public final int hashCode() {
                return this.transition.hashCode();
            }

            public final String toString() {
                return "SwitchDesk(transition=" + this.transition + ")";
            }
        }

        public abstract IBinder getTransition();
    }

    public static boolean dispatchToLeftoverHandler$default(DesktopMixedTransitionHandler desktopMixedTransitionHandler, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Transitions transitions = desktopMixedTransitionHandler.transitions;
        DesktopMixedTransitionHandler$dispatchToLeftoverHandler$1 desktopMixedTransitionHandler$dispatchToLeftoverHandler$1 = new DesktopMixedTransitionHandler$dispatchToLeftoverHandler$1();
        desktopMixedTransitionHandler$dispatchToLeftoverHandler$1.$finishCallback = transitionFinishCallback;
        VarHandle.storeStoreFence();
        return transitions.dispatchTransition(iBinder, transitionInfo, transaction, transaction2, desktopMixedTransitionHandler$dispatchToLeftoverHandler$1, desktopMixedTransitionHandler) != null;
    }

    public static TransitionInfo.Change findLaunchChange(TransitionInfo transitionInfo) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            if (change.getMode() == 1 && change.getTaskInfo() != null) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                taskInfo.getClass();
                if (taskInfo.isFreeform()) {
                    break;
                }
            }
        }
        return (TransitionInfo.Change) next;
    }

    public static TransitionInfo.Change findTaskChange(TransitionInfo transitionInfo, int i) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (taskInfo != null && taskInfo.taskId == i) {
                break;
            }
        }
        return (TransitionInfo.Change) next;
    }

    public static void logV$7(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopMixedTransitionHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW$5(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopMixedTransitionHandler", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static WindowContainerTransaction merge(WindowContainerTransaction windowContainerTransaction, WindowContainerTransaction windowContainerTransaction2) {
        return windowContainerTransaction2 == null ? windowContainerTransaction : windowContainerTransaction == null ? windowContainerTransaction2 : merge(windowContainerTransaction, windowContainerTransaction2);
    }

    public final boolean animateSwitchDeskTransitionIfNeeded(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        Object next2;
        int i;
        int i2;
        Set set = (Set) this.desksTransitionObserver.runningDesksTransitions.get(iBinder);
        DesksTransitionObserver.DeskToDeskTransition deskToDeskTransition = null;
        if (set != null) {
            Set set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((DeskTransition) it.next()).getUserId()));
            }
            if (CollectionsKt.distinct(arrayList).size() <= 1) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : set2) {
                    DeskTransition deskTransition = (DeskTransition) obj;
                    if ((deskTransition instanceof DeskTransition.ActivateDesk) || (deskTransition instanceof DeskTransition.ActivateDeskWithTask) || (deskTransition instanceof DeskTransition.DeactivateDesk)) {
                        arrayList2.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    DeskTransition deskTransition2 = (DeskTransition) obj2;
                    if (deskTransition2 instanceof DeskTransition.ActivateDesk) {
                        i2 = ((DeskTransition.ActivateDesk) deskTransition2).displayId;
                    } else if (deskTransition2 instanceof DeskTransition.ActivateDeskWithTask) {
                        i2 = ((DeskTransition.ActivateDeskWithTask) deskTransition2).displayId;
                    } else {
                        if (!(deskTransition2 instanceof DeskTransition.DeactivateDesk)) {
                            throw new IllegalStateException(("Unexpected transition type: " + deskTransition2).toString());
                        }
                        i2 = ((DeskTransition.DeactivateDesk) deskTransition2).displayId;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    Object arrayList3 = linkedHashMap.get(numValueOf);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList3);
                    }
                    ((List) arrayList3).add(deskTransition2);
                }
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    List list = (List) entry.getValue();
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        if (((DeskTransition) next) instanceof DeskTransition.DeactivateDesk) {
                            break;
                        }
                    }
                    DeskTransition.DeactivateDesk deactivateDesk = next instanceof DeskTransition.DeactivateDesk ? (DeskTransition.DeactivateDesk) next : null;
                    if (deactivateDesk != null) {
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it4.next();
                            DeskTransition deskTransition3 = (DeskTransition) next2;
                            if ((deskTransition3 instanceof DeskTransition.ActivateDeskWithTask) || (deskTransition3 instanceof DeskTransition.ActivateDesk)) {
                                break;
                            }
                        }
                        DeskTransition deskTransition4 = (DeskTransition) next2;
                        if (deskTransition4 != null) {
                            int i4 = deactivateDesk.deskId;
                            if (deskTransition4 instanceof DeskTransition.ActivateDesk) {
                                i = ((DeskTransition.ActivateDesk) deskTransition4).deskId;
                            } else {
                                if (!(deskTransition4 instanceof DeskTransition.ActivateDeskWithTask)) {
                                    throw new IllegalStateException(("Unexpected transition type: " + deskTransition4).toString());
                                }
                                i = ((DeskTransition.ActivateDeskWithTask) deskTransition4).deskId;
                            }
                            if (i4 != i) {
                                int i5 = deactivateDesk.userId;
                                deskToDeskTransition = new DesksTransitionObserver.DeskToDeskTransition();
                                deskToDeskTransition.displayId = iIntValue;
                                deskToDeskTransition.userId = i5;
                                deskToDeskTransition.fromDeskId = i4;
                                deskToDeskTransition.toDeskId = i;
                                VarHandle.storeStoreFence();
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        if (deskToDeskTransition == null) {
            return false;
        }
        int i6 = deskToDeskTransition.toDeskId;
        int i7 = deskToDeskTransition.fromDeskId;
        logV$7("Animating mixed desk switch transition from desk=%s to desk%s", Integer.valueOf(i7), Integer.valueOf(i6));
        this.deskSwitchTransitionHandler.pendingTransitions.put(iBinder, new DeskSwitchTransitionHandler.PendingSwitch(deskToDeskTransition.displayId, deskToDeskTransition.userId, i7, i6));
        return this.deskSwitchTransitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    public final void applyMinimizeChangeReparenting$1(SurfaceControl.Transaction transaction, TransitionInfo.Change change, TransitionInfo transitionInfo) {
        if (!TransitionUtil.isOpeningMode(transitionInfo.getType())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (change.getTaskInfo() == null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        taskInfo.getClass();
        if (!taskInfo.isFreeform()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        logV$7("Reparenting minimizing task#%d", Integer.valueOf(taskInfo.taskId));
        this.rootTaskDisplayAreaOrganizer.reparentToDisplayArea(taskInfo.displayId, transaction, change.getLeash());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        List list = this.pendingMixedTransitions;
        DesktopMixedTransitionHandler$$ExternalSyntheticLambda0 desktopMixedTransitionHandler$$ExternalSyntheticLambda0 = new DesktopMixedTransitionHandler$$ExternalSyntheticLambda0();
        desktopMixedTransitionHandler$$ExternalSyntheticLambda0.f$0 = iBinder;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.removeAll(list, desktopMixedTransitionHandler$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        boolean z;
        DesktopUserRepositories desktopUserRepositories;
        boolean zContains;
        boolean z2;
        boolean z3;
        boolean zAreEqual;
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        ActivityManager.RunningTaskInfo taskInfo3;
        Object obj;
        TransitionInfo.Change changeFindLaunchChange;
        DragEvent dragEvent;
        ActivityManager.RunningTaskInfo taskInfo4;
        ActivityManager.RunningTaskInfo taskInfo5;
        ActivityManager.RunningTaskInfo taskInfo6;
        Object next2;
        TransitionInfo.Change change;
        ActivityManager.RunningTaskInfo taskInfo7;
        ClientFullscreenRequestTransitionHandler clientFullscreenRequestTransitionHandler = this.clientFullscreenRequestTransitionHandler;
        Iterator it = this.pendingMixedTransitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PendingMixedTransition) next).getTransition(), iBinder)) {
                break;
            }
        }
        PendingMixedTransition pendingMixedTransition = (PendingMixedTransition) next;
        int i = 0;
        if (pendingMixedTransition == null) {
            boolean zAnimateSwitchDeskTransitionIfNeeded = animateSwitchDeskTransitionIfNeeded(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            if (!zAnimateSwitchDeskTransitionIfNeeded) {
                logV$7("No pending desktop transition", new Object[0]);
            }
            return zAnimateSwitchDeskTransitionIfNeeded;
        }
        this.pendingMixedTransitions.remove(pendingMixedTransition);
        logV$7("Animating pending mixed transition: %s", pendingMixedTransition);
        int i2 = 2;
        if (pendingMixedTransition instanceof PendingMixedTransition.Close) {
            if (transitionInfo.getType() != 2) {
                change = null;
            } else {
                Iterator it2 = transitionInfo.getChanges().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    TransitionInfo.Change change2 = (TransitionInfo.Change) next2;
                    if (change2.getMode() == 2 && !change2.hasFlags(2) && ((taskInfo7 = change2.getTaskInfo()) == null || taskInfo7.taskId != -1)) {
                        ActivityManager.RunningTaskInfo taskInfo8 = change2.getTaskInfo();
                        if (taskInfo8 != null && taskInfo8.getWindowingMode() == 5) {
                            break;
                        }
                    }
                }
                change = (TransitionInfo.Change) next2;
            }
            if (change == null) {
                logW$5("Should have closing desktop task", new Object[0]);
                return false;
            }
            ActivityManager.RunningTaskInfo taskInfo9 = change.getTaskInfo();
            logV$7("Animating mixed close transition task#%s", taskInfo9 != null ? Integer.valueOf(taskInfo9.taskId) : null);
            List<TransitionInfo.Change> changes = transitionInfo.getChanges();
            if (changes == null || !changes.isEmpty()) {
                for (TransitionInfo.Change change3 : changes) {
                    if (TransitionUtil.isClosingMode(change3.getMode()) && change3.getTaskInfo() != null) {
                        ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                        ActivityManager.RunningTaskInfo taskInfo10 = change3.getTaskInfo();
                        taskInfo10.getClass();
                        if (DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo10)) {
                            return dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                        }
                    }
                }
            }
            return this.closeDesktopTaskTransitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.Launch) {
            PendingMixedTransition.Launch launch = (PendingMixedTransition.Launch) pendingMixedTransition;
            Integer num = launch.exitingImmersiveTask;
            TransitionInfo.Change changeFindTaskChange = num != null ? findTaskChange(transitionInfo, num.intValue()) : null;
            Integer num2 = launch.minimizingTask;
            TransitionInfo.Change changeFindTaskChange2 = num2 != null ? findTaskChange(transitionInfo, num2.intValue()) : null;
            Integer num3 = launch.closingTopTransparentTask;
            TransitionInfo.Change changeFindTaskChange3 = num3 != null ? findTaskChange(transitionInfo, num3.intValue()) : null;
            Integer num4 = launch.launchingTask;
            if (num4 != null) {
                changeFindLaunchChange = findTaskChange(transitionInfo, num4.intValue());
                if (DesktopModeFlags.ENABLE_DESKTOP_OPENING_DEEPLINK_MINIMIZE_ANIMATION_BUGFIX.isTrue() && changeFindLaunchChange == null) {
                    changeFindLaunchChange = findLaunchChange(transitionInfo);
                }
            } else {
                changeFindLaunchChange = findLaunchChange(transitionInfo);
            }
            if (changeFindLaunchChange == null) {
                if (changeFindTaskChange != null) {
                    throw new IllegalStateException("Check failed.");
                }
                logV$7("No launch Change, returning", new Object[0]);
                return false;
            }
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            ref$IntRef2.element = -1;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1 desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1 = new DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1(i);
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1.$subAnimationCount = ref$IntRef2;
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1.$combinedWct = ref$ObjectRef;
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1.this$0 = this;
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1.$finishCallback = transitionFinishCallback;
            VarHandle.storeStoreFence();
            ActivityManager.RunningTaskInfo taskInfo11 = changeFindLaunchChange.getTaskInfo();
            taskInfo11.getClass();
            logV$7("Animating mixed launch transition task#%d, minimizingTask#%s closingTopTransparentTask#%s immersiveExitTask#%s", Integer.valueOf(taskInfo11.taskId), (changeFindTaskChange2 == null || (taskInfo6 = changeFindTaskChange2.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo6.taskId), (changeFindTaskChange3 == null || (taskInfo5 = changeFindTaskChange3.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo5.taskId), (changeFindTaskChange == null || (taskInfo4 = changeFindTaskChange.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo4.taskId));
            if (DesktopModeFlags.ENABLE_DESKTOP_APP_LAUNCH_TRANSITIONS_BUGFIX.isTrue() && changeFindTaskChange2 != null) {
                applyMinimizeChangeReparenting$1(transaction, changeFindTaskChange2, transitionInfo);
            }
            if (DesktopExperienceFlags.ENABLE_DESKTOP_TAB_TEARING_LAUNCH_ANIMATION.isTrue() && (dragEvent = launch.dragEvent) != null) {
                this.desktopModeDragAndDropTransitionHandler.startAnimation(transitionInfo, dragEvent, transaction, transitionFinishCallback);
                return true;
            }
            if (changeFindTaskChange3 != null) {
                Optional optional = this.systemModalsTransitionHandler;
                DesktopMixedTransitionHandler$animateLaunchTransition$2 desktopMixedTransitionHandler$animateLaunchTransition$2 = new DesktopMixedTransitionHandler$animateLaunchTransition$2(0);
                desktopMixedTransitionHandler$animateLaunchTransition$2.this$0 = this;
                desktopMixedTransitionHandler$animateLaunchTransition$2.$closeTopTransparentFullscreenTaskChange = changeFindTaskChange3;
                desktopMixedTransitionHandler$animateLaunchTransition$2.$topTransparentAnimationCount = ref$IntRef;
                desktopMixedTransitionHandler$animateLaunchTransition$2.$info = transitionInfo;
                desktopMixedTransitionHandler$animateLaunchTransition$2.$startTransaction = transaction;
                desktopMixedTransitionHandler$animateLaunchTransition$2.$finishTransaction = transaction2;
                desktopMixedTransitionHandler$animateLaunchTransition$2.$finishCb = desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1;
                VarHandle.storeStoreFence();
                optional.ifPresent(desktopMixedTransitionHandler$animateLaunchTransition$2);
            }
            if (changeFindTaskChange == null) {
                ref$IntRef2.element = ref$IntRef.element + 1;
                return dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1);
            }
            ref$IntRef2.element = ref$IntRef.element + 2;
            transitionInfo.getChanges().remove(changeFindTaskChange);
            this.desktopImmersiveController.animateResizeChange(changeFindTaskChange, transaction, transaction2, desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1);
            return dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, desktopMixedTransitionHandler$animateLaunchTransition$finishCb$1);
        }
        int i3 = 1;
        if (pendingMixedTransition instanceof PendingMixedTransition.Minimize) {
            PendingMixedTransition.Minimize minimize = (PendingMixedTransition.Minimize) pendingMixedTransition;
            if (!(transitionInfo.getType() == 1020 ? DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_BY_MINIMIZE_TRANSITION_BUGFIX.isTrue() : transitionInfo.getType() == 1113 ? DesktopExperienceFlags.ENABLE_DESKTOP_TASK_LIMIT_SEPARATE_TRANSITION.isTrue() : DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue())) {
                logV$7("Not animating pending minimize transition", new Object[0]);
                return false;
            }
            TransitionInfo.Change changeFindTaskChange4 = findTaskChange(transitionInfo, minimize.minimizingTask);
            if (changeFindTaskChange4 == null) {
                logW$5("Should have minimizing desktop task", new Object[0]);
                return false;
            }
            ActivityManager.RunningTaskInfo taskInfo12 = changeFindTaskChange4.getTaskInfo();
            logV$7("Animating mixed minimize transition task#%s", taskInfo12 != null ? Integer.valueOf(taskInfo12.taskId) : null);
            return minimize.isLastTask ? dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback) : this.desktopMinimizationTransitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.SwitchDesk) {
            return animateSwitchDeskTransitionIfNeeded(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.ClientEnterFullscreenFromDesktop) {
            int i4 = ((PendingMixedTransition.ClientEnterFullscreenFromDesktop) pendingMixedTransition).fromDesktopTask;
            TransitionInfo.Change changeFindTaskChange5 = findTaskChange(transitionInfo, i4);
            if (changeFindTaskChange5 == null) {
                logV$7("No from-desktop change, returning", new Object[0]);
                return false;
            }
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            ref$IntRef3.element = -1;
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1 desktopMixedTransitionHandler$animateLaunchTransition$finishCb$12 = new DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1(i3);
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$12.$subAnimationCount = ref$IntRef3;
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$12.$combinedWct = ref$ObjectRef2;
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$12.this$0 = this;
            desktopMixedTransitionHandler$animateLaunchTransition$finishCb$12.$finishCallback = transitionFinishCallback;
            VarHandle.storeStoreFence();
            ActivityManager.RunningTaskInfo taskInfo13 = changeFindTaskChange5.getTaskInfo();
            taskInfo13.getClass();
            logV$7("Animating mixed client enter fullscreen transition task#%d", Integer.valueOf(taskInfo13.taskId));
            ref$IntRef3.element = 1;
            Object[] objArr = {Integer.valueOf(i4), iBinder};
            clientFullscreenRequestTransitionHandler.getClass();
            ClientFullscreenRequestTransitionHandler.logV("startEnterFullscreenFromDesktopAnimation taskId=%d transition=%s", objArr);
            Iterator it3 = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                Object next3 = it3.next();
                ActivityManager.RunningTaskInfo taskInfo14 = ((TransitionInfo.Change) next3).getTaskInfo();
                if (taskInfo14 != null && taskInfo14.taskId == i4) {
                    obj = next3;
                    break;
                }
            }
            if (obj == null) {
                throw new IllegalArgumentException("The task moving to fullscreen must exist in the transition");
            }
            new DesktopToFullscreenTaskAnimator(clientFullscreenRequestTransitionHandler.context, clientFullscreenRequestTransitionHandler.transactionSupplier, clientFullscreenRequestTransitionHandler.displayController).animate((TransitionInfo.Change) obj, transaction, desktopMixedTransitionHandler$animateLaunchTransition$finishCb$12, null, null);
            return true;
        }
        if (!(pendingMixedTransition instanceof PendingMixedTransition.ClientExitFullscreenToDesktop)) {
            throw new NoWhenBranchMatchedException();
        }
        PendingMixedTransition.ClientExitFullscreenToDesktop clientExitFullscreenToDesktop = (PendingMixedTransition.ClientExitFullscreenToDesktop) pendingMixedTransition;
        Integer num5 = clientExitFullscreenToDesktop.minimizingTask;
        int i5 = clientExitFullscreenToDesktop.toDesktopTask;
        TransitionInfo.Change changeFindTaskChange6 = num5 != null ? findTaskChange(transitionInfo, num5.intValue()) : null;
        Integer num6 = clientExitFullscreenToDesktop.closingTopTransparentTask;
        TransitionInfo.Change changeFindTaskChange7 = num6 != null ? findTaskChange(transitionInfo, num6.intValue()) : null;
        TransitionInfo.Change changeFindTaskChange8 = findTaskChange(transitionInfo, i5);
        if (changeFindTaskChange8 == null) {
            logV$7("No to-desktop change, returning", new Object[0]);
            return false;
        }
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        Ref$IntRef ref$IntRef5 = new Ref$IntRef();
        ref$IntRef5.element = -1;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1 desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13 = new DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1(i2);
        desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13.$subAnimationCount = ref$IntRef5;
        desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13.$combinedWct = ref$ObjectRef3;
        desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13.this$0 = this;
        desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13.$finishCallback = transitionFinishCallback;
        VarHandle.storeStoreFence();
        ActivityManager.RunningTaskInfo taskInfo15 = changeFindTaskChange8.getTaskInfo();
        taskInfo15.getClass();
        logV$7("Animating mixed client exit fullscreen transition task#%d, minimizingTask#%s closingTopTransparentTask#%s", Integer.valueOf(taskInfo15.taskId), (changeFindTaskChange6 == null || (taskInfo3 = changeFindTaskChange6.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo3.taskId), (changeFindTaskChange7 == null || (taskInfo2 = changeFindTaskChange7.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo2.taskId));
        if (DesktopModeFlags.ENABLE_DESKTOP_APP_LAUNCH_TRANSITIONS_BUGFIX.isTrue() && changeFindTaskChange6 != null) {
            applyMinimizeChangeReparenting$1(transaction, changeFindTaskChange6, transitionInfo);
        }
        if (changeFindTaskChange7 != null) {
            Optional optional2 = this.systemModalsTransitionHandler;
            DesktopMixedTransitionHandler$animateLaunchTransition$2 desktopMixedTransitionHandler$animateLaunchTransition$22 = new DesktopMixedTransitionHandler$animateLaunchTransition$2(1);
            desktopMixedTransitionHandler$animateLaunchTransition$22.this$0 = this;
            desktopMixedTransitionHandler$animateLaunchTransition$22.$closeTopTransparentFullscreenTaskChange = changeFindTaskChange7;
            desktopMixedTransitionHandler$animateLaunchTransition$22.$topTransparentAnimationCount = ref$IntRef4;
            desktopMixedTransitionHandler$animateLaunchTransition$22.$info = transitionInfo;
            desktopMixedTransitionHandler$animateLaunchTransition$22.$startTransaction = transaction;
            desktopMixedTransitionHandler$animateLaunchTransition$22.$finishTransaction = transaction2;
            desktopMixedTransitionHandler$animateLaunchTransition$22.$finishCb = desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13;
            VarHandle.storeStoreFence();
            optional2.ifPresent(desktopMixedTransitionHandler$animateLaunchTransition$22);
        }
        ref$IntRef5.element = ref$IntRef4.element + 1;
        DesktopUserRepositories desktopUserRepositories2 = clientFullscreenRequestTransitionHandler.desktopUserRepositories;
        ClientFullscreenRequestTransitionHandler.logV("startExitFullscreenToDesktopAnimation taskId=%d transition=%s", Integer.valueOf(i5), iBinder);
        int size = transitionInfo.getChanges().size() * 4;
        int size2 = transitionInfo.getChanges().size() * 3;
        int size3 = transitionInfo.getChanges().size() * 2;
        int size4 = transitionInfo.getChanges().size();
        Iterator it4 = CollectionsKt.withIndex(transitionInfo.getChanges()).iterator();
        TransitionInfo.Change change4 = null;
        while (true) {
            IndexingIterator indexingIterator = (IndexingIterator) it4;
            if (!indexingIterator.iterator.hasNext()) {
                break;
            }
            IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
            int i6 = indexedValue.index;
            TransitionInfo.Change change5 = (TransitionInfo.Change) indexedValue.value;
            SurfaceControl leash = change5.getLeash();
            Rect startAbsBounds = change5.getStartAbsBounds();
            Rect endAbsBounds = change5.getEndAbsBounds();
            int i7 = size;
            Point endRelOffset = change5.getEndRelOffset();
            Iterator it5 = it4;
            ActivityManager.RunningTaskInfo taskInfo16 = change5.getTaskInfo();
            boolean zIsActiveTask = taskInfo16 == null ? false : desktopUserRepositories2.getProfile(taskInfo16.userId).isActiveTask(taskInfo16.taskId);
            ActivityManager.RunningTaskInfo taskInfo17 = change5.getTaskInfo();
            if (taskInfo17 == null) {
                desktopUserRepositories = desktopUserRepositories2;
                z = zIsActiveTask;
                zContains = false;
            } else {
                z = zIsActiveTask;
                desktopUserRepositories = desktopUserRepositories2;
                zContains = desktopUserRepositories2.getProfile(taskInfo17.userId).getDeskIds(taskInfo17.displayId).contains(Integer.valueOf(taskInfo17.taskId));
            }
            ActivityManager.RunningTaskInfo taskInfo18 = change5.getTaskInfo();
            boolean z4 = taskInfo18 != null && taskInfo18.getActivityType() == 2;
            ActivityManager.RunningTaskInfo taskInfo19 = change5.getTaskInfo();
            if (taskInfo19 == null) {
                z2 = zContains;
                z3 = z4;
                zAreEqual = false;
            } else {
                z2 = zContains;
                z3 = z4;
                zAreEqual = Intrinsics.areEqual(clientFullscreenRequestTransitionHandler.desktopWallpaperActivityTokenProvider.getToken(taskInfo19.displayId), taskInfo19.token);
            }
            boolean zIsWallpaper = TransitionUtil.isWallpaper(change5);
            if (z && (taskInfo = change5.getTaskInfo()) != null && taskInfo.taskId == i5) {
                change4 = change5;
            }
            if (z) {
                transaction.setLayer(leash, i7 - i6).setPosition(leash, startAbsBounds.left, startAbsBounds.top).setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height()).show(leash);
            } else if (z2) {
                transaction.setLayer(leash, size2 - i6).setPosition(leash, endRelOffset.x, endRelOffset.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).show(leash);
            } else {
                if (z3 || zAreEqual) {
                    transaction.setLayer(leash, size3 - i6).setPosition(leash, endRelOffset.x, endRelOffset.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).show(leash);
                } else if (zIsWallpaper) {
                    transaction.setLayer(leash, size4 - i6).setPosition(leash, endRelOffset.x, endRelOffset.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).show(leash);
                } else {
                    ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
                    SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "ClientFullscreenRequestTransitionHandler", new Object[]{change5});
                    ProtoLog.w(shellProtoLogGroup, "%s: Unexpected change: %s", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
                }
                size = i7;
                it4 = it5;
                desktopUserRepositories2 = desktopUserRepositories;
            }
            size = i7;
            it4 = it5;
            desktopUserRepositories2 = desktopUserRepositories;
        }
        if (change4 == null) {
            throw new IllegalArgumentException("The task moving to desktop must exist in the transition");
        }
        new EnterDesktopTaskAnimator(clientFullscreenRequestTransitionHandler.context, clientFullscreenRequestTransitionHandler.transactionSupplier, clientFullscreenRequestTransitionHandler.onTaskResizeAnimationListener).animate(change4, transaction, transaction2, desktopMixedTransitionHandler$animateLaunchTransition$finishCb$13, null);
        return true;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final IBinder startMinimizedModeTransition(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_BY_MINIMIZE_TRANSITION_BUGFIX.isTrue()) {
            return this.freeformTaskTransitionHandler.startMinimizedModeTransition(windowContainerTransaction, i, z);
        }
        IBinder iBinderStartTransition = this.transitions.startTransition(1020, windowContainerTransaction, this);
        List list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.Minimize(iBinderStartTransition, i, z));
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final IBinder startPipTransition(WindowContainerTransaction windowContainerTransaction) {
        return this.freeformTaskTransitionHandler.startPipTransition(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final IBinder startRemoveTransition(WindowContainerTransaction windowContainerTransaction) {
        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_TRANSITIONS_BUGFIX.isTrue()) {
            return this.freeformTaskTransitionHandler.startRemoveTransition(windowContainerTransaction);
        }
        IBinder iBinderStartTransition = this.transitions.startTransition(2, windowContainerTransaction, this);
        List list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.Close(iBinderStartTransition));
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public final void startWindowingModeTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        this.freeformTaskTransitionHandler.startWindowingModeTransition(i, windowContainerTransaction);
    }

    public static /* synthetic */ void getPendingMixedTransitions$annotations() {
    }
}
