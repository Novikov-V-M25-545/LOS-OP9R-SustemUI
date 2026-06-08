package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Trace;
import android.util.SparseArray;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController$$ExternalSyntheticLambda15;
import com.android.wm.shell.desktopmode.DesktopTasksController$$ExternalSyntheticLambda9;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepository$setDeskInactive$1$1;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesksTransitionObserver {
    public Map deskTransitions;
    public DesksOrganizer desksOrganizer;
    public DesktopModeEventLogger desktopModeEventLogger;
    public DesktopUserRepositories desktopUserRepositories;
    public DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    public CoroutineScope mainScope;
    public Map runningDesksTransitions;
    public ShellController shellController;
    public Transitions transitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskToDeskTransition {
        public int displayId;
        public int fromDeskId;
        public int toDeskId;
        public int userId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskToDeskTransition)) {
                return false;
            }
            DeskToDeskTransition deskToDeskTransition = (DeskToDeskTransition) obj;
            return this.displayId == deskToDeskTransition.displayId && this.userId == deskToDeskTransition.userId && this.fromDeskId == deskToDeskTransition.fromDeskId && this.toDeskId == deskToDeskTransition.toDeskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.toDeskId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.fromDeskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, Integer.hashCode(this.displayId) * 31, 31), 31);
        }

        public final String toString() {
            int i = this.displayId;
            int i2 = this.userId;
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "DeskToDeskTransition(displayId=", ", userId=", ", fromDeskId="), this.fromDeskId, ", toDeskId=", this.toDeskId, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserSwitch {
        public int newUserId;
        public int oldUserId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserSwitch)) {
                return false;
            }
            UserSwitch userSwitch = (UserSwitch) obj;
            return this.oldUserId == userSwitch.oldUserId && this.newUserId == userSwitch.newUserId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.newUserId) + (Integer.hashCode(this.oldUserId) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.oldUserId, this.newUserId, "UserSwitch(oldUserId=", ", newUserId=", ")");
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver$handleIndependentDeskTransitionIfNeeded$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowContainerTransaction $wct;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(WindowContainerTransaction windowContainerTransaction, Continuation continuation) {
            super(2, continuation);
            this.$wct = windowContainerTransaction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesksTransitionObserver.this.new AnonymousClass2(this.$wct, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DesksTransitionObserver.this.transitions.startTransition(6, this.$wct, null);
            return Unit.INSTANCE;
        }
    }

    public static boolean isToTop(TransitionInfo.Change change) {
        return change.getMode() == 3 || change.hasFlags(1048576);
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesksTransitionObserver", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesksTransitionObserver", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void addPendingTransition(DeskTransition deskTransition) {
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            Collection linkedHashSet = (Set) this.deskTransitions.get(deskTransition.getToken());
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
            }
            linkedHashSet.add(deskTransition);
            this.deskTransitions.put(deskTransition.getToken(), linkedHashSet);
            logD("Added pending desk transition: %s", deskTransition);
        }
    }

    public final void handleDeactivateDeskTransition(TransitionInfo transitionInfo, DeskTransition.DeactivateDesk deactivateDesk) {
        List<TransitionInfo.Change> changes;
        logD("handleDeactivateDeskTransition: %s", deactivateDesk);
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        int i = deactivateDesk.userId;
        int i2 = deactivateDesk.deskId;
        DesktopRepository profile = desktopUserRepositories.getProfile(i);
        DesktopTasksController$$ExternalSyntheticLambda9 desktopTasksController$$ExternalSyntheticLambda9 = deactivateDesk.runOnTransitEnd;
        if (desktopTasksController$$ExternalSyntheticLambda9 != null) {
            desktopTasksController$$ExternalSyntheticLambda9.invoke();
        }
        if (transitionInfo == null || (changes = transitionInfo.getChanges()) == null) {
            changes = EmptyList.INSTANCE;
        }
        boolean z = false;
        for (TransitionInfo.Change change : changes) {
            DesksOrganizer desksOrganizer = this.desksOrganizer;
            change.getClass();
            if (((RootTaskDesksOrganizer) desksOrganizer).isDeskChange(change, i2)) {
                z = true;
            }
        }
        if (!z) {
            logD("Deactivating desk without transition change", new Object[0]);
        }
        if (deactivateDesk.switchingUser) {
            logD("Skipping repository deactivation because this is a user-switch", new Object[0]);
        } else {
            profile.setDeskInactive(i2);
            this.desktopModeEventLogger.logPendingSessionExit(i2, deactivateDesk.exitReason);
        }
    }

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
    public final void handleDeskTransition(TransitionInfo transitionInfo, DeskTransition deskTransition) {
        Object next;
        Object next2;
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        ActivityManager.RunningTaskInfo taskInfo;
        Integer deskAtEnd;
        ActivityManager.RunningTaskInfo taskInfo2;
        DesksOrganizer desksOrganizer = this.desksOrganizer;
        DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
        logD("Desk transition ready: %s", deskTransition);
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        DesktopRepository profile = desktopUserRepositories.getProfile(deskTransition.getUserId());
        Object obj = null;
        if (deskTransition instanceof DeskTransition.RemoveDesk) {
            DeskTransition.RemoveDesk removeDesk = (DeskTransition.RemoveDesk) deskTransition;
            int i = removeDesk.deskId;
            int i2 = removeDesk.displayId;
            Function0 function0 = removeDesk.runOnTransitEnd;
            if (function0 != null) {
                function0.invoke();
            }
            if (profile.isDeskActive(i)) {
                desktopModeEventLogger.logPendingSessionExit(i, removeDesk.exitReason);
            }
            profile.removeDesk(i, true);
            DesktopDisplayEventHandler desktopDisplayEventHandler = removeDesk.onDeskRemovedListener;
            if (desktopDisplayEventHandler == null || !DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                return;
            }
            DesktopDisplayEventHandler.logV$2("onDeskRemoved deskId=%d displayId=%d", Integer.valueOf(i), Integer.valueOf(i2));
            desktopDisplayEventHandler.createDefaultDesksIfNeeded(Collections.singletonList(Integer.valueOf(i2)), null);
            return;
        }
        if (deskTransition instanceof DeskTransition.ActivateDesk) {
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next3 = it.next();
                TransitionInfo.Change change = (TransitionInfo.Change) next3;
                change.getClass();
                int i3 = ((DeskTransition.ActivateDesk) deskTransition).deskId;
                ((RootTaskDesksOrganizer) desksOrganizer).getClass();
                ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                if (taskInfo3 != null && taskInfo3.taskId == i3 && (taskInfo2 = change.getTaskInfo()) != null && taskInfo2.isVisibleRequested && change.getMode() == 3) {
                    obj = next3;
                    break;
                }
            }
            if (((TransitionInfo.Change) obj) == null) {
                logD("Activating desk without transition change", new Object[0]);
            }
            DeskTransition.ActivateDesk activateDesk = (DeskTransition.ActivateDesk) deskTransition;
            int i4 = activateDesk.deskId;
            profile.setActiveDesk(activateDesk.displayId, i4);
            desktopModeEventLogger.logSessionEnter(i4, activateDesk.enterReason);
            DesktopTasksController$$ExternalSyntheticLambda15 desktopTasksController$$ExternalSyntheticLambda15 = activateDesk.runOnTransitEnd;
            if (desktopTasksController$$ExternalSyntheticLambda15 != null) {
                desktopTasksController$$ExternalSyntheticLambda15.invoke();
                return;
            }
            return;
        }
        if (deskTransition instanceof DeskTransition.ActivateDeskWithTask) {
            DeskTransition.ActivateDeskWithTask activateDeskWithTask = (DeskTransition.ActivateDeskWithTask) deskTransition;
            int i5 = activateDeskWithTask.displayId;
            int i6 = activateDeskWithTask.deskId;
            Iterator it2 = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                TransitionInfo.Change change2 = (TransitionInfo.Change) next;
                change2.getClass();
                if (((RootTaskDesksOrganizer) desksOrganizer).isDeskChange(change2, i6)) {
                    break;
                }
            }
            TransitionInfo.Change change3 = (TransitionInfo.Change) next;
            if (change3 != null) {
                ActivityManager.RunningTaskInfo taskInfo4 = change3.getTaskInfo();
                int i7 = taskInfo4 != null ? taskInfo4.displayId : -1;
                if (i7 != i5) {
                    logW("ActivateDeskWithTask: expected displayId=%d but got displayId=%d", Integer.valueOf(i5), Integer.valueOf(i7));
                }
                profile.setActiveDesk(i5, i6);
                desktopModeEventLogger.logSessionEnter(i6, activateDeskWithTask.enterReason);
            } else {
                logW("ActivateDeskWithTask: did not find desk change", new Object[0]);
            }
            Iterator it3 = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                TransitionInfo.Change change4 = (TransitionInfo.Change) next2;
                ActivityManager.RunningTaskInfo taskInfo5 = change4.getTaskInfo();
                if (taskInfo5 != null && taskInfo5.taskId == activateDeskWithTask.enterTaskId && (taskInfo = change4.getTaskInfo()) != null && taskInfo.isVisibleRequested && (deskAtEnd = ((RootTaskDesksOrganizer) desksOrganizer).getDeskAtEnd(change4)) != null && deskAtEnd.intValue() == i6) {
                    break;
                }
            }
            TransitionInfo.Change change5 = (TransitionInfo.Change) next2;
            if (change5 != null) {
                int i8 = activateDeskWithTask.displayId;
                Rect bounds = null;
                int i9 = activateDeskWithTask.deskId;
                int i10 = activateDeskWithTask.enterTaskId;
                ActivityManager.RunningTaskInfo taskInfo6 = change5.getTaskInfo();
                if (taskInfo6 != null && (configuration = taskInfo6.configuration) != null && (windowConfiguration = configuration.windowConfiguration) != null) {
                    bounds = windowConfiguration.getBounds();
                }
                profile.addTaskToDesk(i8, i9, i10, true, bounds);
            } else {
                logW("ActivateDeskWithTask: did not find task change", new Object[0]);
            }
            DesktopTasksController$$ExternalSyntheticLambda15 desktopTasksController$$ExternalSyntheticLambda152 = activateDeskWithTask.runOnTransitEnd;
            if (desktopTasksController$$ExternalSyntheticLambda152 != null) {
                desktopTasksController$$ExternalSyntheticLambda152.invoke();
                return;
            }
            return;
        }
        if (deskTransition instanceof DeskTransition.DeactivateDesk) {
            handleDeactivateDeskTransition(transitionInfo, (DeskTransition.DeactivateDesk) deskTransition);
            return;
        }
        if (!(deskTransition instanceof DeskTransition.ChangeDeskDisplay)) {
            if (deskTransition instanceof DeskTransition.RemoveDisplay) {
                DeskTransition.RemoveDisplay removeDisplay = (DeskTransition.RemoveDisplay) deskTransition;
                logD("handleRemoveDisplay: %s", removeDisplay);
                DesksTransitionObserver$$ExternalSyntheticLambda0 desksTransitionObserver$$ExternalSyntheticLambda0 = new DesksTransitionObserver$$ExternalSyntheticLambda0();
                desksTransitionObserver$$ExternalSyntheticLambda0.f$0 = removeDisplay;
                VarHandle.storeStoreFence();
                desktopUserRepositories.forAllRepositories(desksTransitionObserver$$ExternalSyntheticLambda0);
                return;
            }
            if (!(deskTransition instanceof DeskTransition.AddTaskToDesk)) {
                throw new NoWhenBranchMatchedException();
            }
            DeskTransition.AddTaskToDesk addTaskToDesk = (DeskTransition.AddTaskToDesk) deskTransition;
            logD("handleAddTaskToDesk: %s", addTaskToDesk);
            DesktopRepository profile2 = desktopUserRepositories.getProfile(addTaskToDesk.userId);
            int i11 = addTaskToDesk.displayId;
            int i12 = addTaskToDesk.deskId;
            int i13 = addTaskToDesk.taskId;
            boolean z = addTaskToDesk.minimized;
            profile2.addTaskToDesk(i11, i12, i13, !z, addTaskToDesk.taskBounds);
            if (z) {
                profile2.minimizeTaskInDesk(addTaskToDesk.displayId, addTaskToDesk.deskId, addTaskToDesk.taskId);
                return;
            }
            return;
        }
        DeskTransition.ChangeDeskDisplay changeDeskDisplay = (DeskTransition.ChangeDeskDisplay) deskTransition;
        logD("handleChangeDeskDisplay: %s", changeDeskDisplay);
        int i14 = changeDeskDisplay.deskId;
        for (DesktopRepository desktopRepository : desktopUserRepositories.getRepositoriesWithDeskId(i14)) {
            int i15 = changeDeskDisplay.displayId;
            String str = changeDeskDisplay.uniqueDisplayId;
            Object[] objArr = {Integer.valueOf(i14), Integer.valueOf(i15), str};
            desktopRepository.getClass();
            DesktopRepository.logD("onDeskDisplayChanged for deskId=%d, newDisplayId=%d, and newUniqueDisplayId=%s", objArr);
            boolean zCanCreateDesks = desktopRepository.canCreateDesks();
            DesktopRepository.MultiDesktopData multiDesktopData = desktopRepository.desktopData;
            Desk desk = multiDesktopData.getDesk(i14);
            if (desk == null) {
                throw new IllegalStateException(("Expected to find desk with id: " + i14).toString());
            }
            Desk deskDeepCopy = desk.deepCopy();
            deskDeepCopy.displayId = i15;
            deskDeepCopy.uniqueDisplayId = str;
            desktopRepository.removeDesk(i14, false);
            switch (multiDesktopData.$r8$classId) {
                case 0:
                    DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) multiDesktopData.desktopDisplays).get(i15);
                    if (desktopDisplay == null) {
                        desktopDisplay = new DesktopDisplay(i15);
                        ((SparseArray) multiDesktopData.desktopDisplays).set(i15, desktopDisplay);
                    }
                    Set<Desk> set = desktopDisplay.orderedDesks;
                    if (set == null || !set.isEmpty()) {
                        for (Desk desk2 : set) {
                            int i16 = deskDeepCopy.deskId;
                            if (i16 == desk2.deskId) {
                                throw new IllegalStateException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Attempting to add desk#", i16, i15, " that already exists in display#").toString());
                            }
                        }
                    }
                    desktopDisplay.orderedDesks.add(deskDeepCopy);
                    break;
            }
            boolean zCanCreateDesks2 = desktopRepository.canCreateDesks();
            for (Map.Entry entry : desktopRepository.deskChangeListeners.entrySet()) {
                DesktopRepository.DeskChangeListener deskChangeListener = (DesktopRepository.DeskChangeListener) entry.getKey();
                Executor executor = (Executor) entry.getValue();
                DesktopRepository$setDeskInactive$1$1 desktopRepository$setDeskInactive$1$1 = new DesktopRepository$setDeskInactive$1$1(1);
                desktopRepository$setDeskInactive$1$1.$listener = deskChangeListener;
                desktopRepository$setDeskInactive$1$1.$displayId = i15;
                desktopRepository$setDeskInactive$1$1.$deskId = i14;
                VarHandle.storeStoreFence();
                executor.execute(desktopRepository$setDeskInactive$1$1);
                if (zCanCreateDesks != zCanCreateDesks2) {
                    deskChangeListener.onCanCreateDesksChanged(zCanCreateDesks2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleIndependentDeskTransitionIfNeeded(android.window.TransitionInfo r28) {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver.handleIndependentDeskTransitionIfNeeded(android.window.TransitionInfo):void");
    }

    public final void onTransitionFinished(IBinder iBinder) {
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            this.runningDesksTransitions.remove(iBinder);
            Set<DeskTransition> set = (Set) this.deskTransitions.remove(iBinder);
            if (set != null) {
                for (DeskTransition deskTransition : set) {
                    if (deskTransition instanceof DeskTransition.DeactivateDesk) {
                        handleDeactivateDeskTransition(null, (DeskTransition.DeactivateDesk) deskTransition);
                    } else {
                        logW("Unexpected desk transition finished without being handled: %s", deskTransition);
                    }
                }
            }
        }
    }

    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            Set set = (Set) this.deskTransitions.remove(iBinder);
            if (set != null) {
                Map map = this.deskTransitions;
                Set set2 = set;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DeskTransition) it.next()).copyWithToken(iBinder2));
                }
                map.put(iBinder2, CollectionsKt.toMutableSet(arrayList));
            }
            Set set3 = (Set) this.runningDesksTransitions.remove(iBinder);
            if (set3 != null) {
                Map map2 = this.runningDesksTransitions;
                Set set4 = set3;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set4, 10));
                Iterator it2 = set4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((DeskTransition) it2.next()).copyWithToken(iBinder2));
                }
                map2.put(iBinder2, CollectionsKt.toMutableSet(arrayList2));
            }
        }
    }

    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo) {
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "DesksTransitionObserver#onTransitionReady");
        }
        try {
            if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                    return;
                }
                return;
            }
            Set set = (Set) this.deskTransitions.remove(iBinder);
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    handleDeskTransition(transitionInfo, (DeskTransition) it.next());
                }
            }
            Set set2 = set;
            if (set2 == null || set2.isEmpty()) {
                handleIndependentDeskTransitionIfNeeded(transitionInfo);
            } else {
                this.runningDesksTransitions.put(iBinder, set);
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }
}
