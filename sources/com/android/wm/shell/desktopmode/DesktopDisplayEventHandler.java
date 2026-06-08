package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Trace;
import android.os.UserManager;
import android.util.SparseArray;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.DisplayAreaInfo;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$warmUpDefaultDesk$2;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.TilingDisplayReconnectEventHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopDisplayEventHandler implements DisplayController.OnDisplaysChangedListener, Transitions.TransitionObserver, KeyguardChangeListener {
    public Set boundsChangedByDisplayId;
    public DesksOrganizer desksOrganizer;
    public DesktopDisplayModeController desktopDisplayModeController;
    public DesktopRepositoryInitializerImpl desktopRepositoryInitializer;
    public DesktopState desktopState;
    public DesktopTasksController desktopTasksController;
    public DesktopUserRepositories desktopUserRepositories;
    public Map displayConfigById;
    public DisplayController displayController;
    public KeyguardManager keyguardManager;
    public CoroutineScope mainScope;
    public Map oldDpiLayoutByDisplayId;
    public OnDisplayAreaChangeListener onDisplayAreaChangeListener;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public ShellController shellController;
    public Set stableBoundsChangedByDisplayId;
    public Transitions transitions;
    public Map uniqueIdByDisplayId;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopDisplayEventHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopDisplayEventHandler desktopDisplayEventHandler = this.this$0;
            ShellController shellController = desktopDisplayEventHandler.shellController;
            DesktopTasksController desktopTasksController = desktopDisplayEventHandler.desktopTasksController;
            desktopDisplayEventHandler.displayController.addDisplayWindowListener(desktopDisplayEventHandler);
            if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                desktopTasksController.onDeskRemovedListener = desktopDisplayEventHandler;
                DesktopDisplayEventHandler$onInit$1 desktopDisplayEventHandler$onInit$1 = new DesktopDisplayEventHandler$onInit$1();
                desktopDisplayEventHandler$onInit$1.this$0 = desktopDisplayEventHandler;
                VarHandle.storeStoreFence();
                shellController.addUserChangeListener(desktopDisplayEventHandler$onInit$1);
                if (DesktopExperienceFlags.ENABLE_DISPLAY_RECONNECT_INTERACTION.isTrue()) {
                    desktopTasksController.preserveDisplayRequestHandler = desktopDisplayEventHandler;
                    shellController.addKeyguardChangeListener(desktopDisplayEventHandler);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnDisplayAreaChangeListener implements RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener {
        public DesktopDisplayEventHandler$$ExternalSyntheticLambda0 onDisplayAreaChanged;

        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public final void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
            this.onDisplayAreaChanged.invoke(Integer.valueOf(displayAreaInfo.displayId));
        }

        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public final void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
            this.onDisplayAreaChanged.invoke(Integer.valueOf(displayAreaInfo.displayId));
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler$createDefaultDesksIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08531 extends SuspendLambda implements Function2 {
        final /* synthetic */ Collection $displayIds;
        final /* synthetic */ Integer $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler$createDefaultDesksIfNeeded$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C05081 implements FlowCollector {
            public /* synthetic */ CoroutineScope $$this$launch;
            public /* synthetic */ Collection $displayIds;
            public /* synthetic */ Integer $userId;
            public /* synthetic */ DesktopDisplayEventHandler this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CoroutineScope coroutineScope = this.$$this$launch;
                DesktopDisplayEventHandler desktopDisplayEventHandler = this.this$0;
                Unit unit = Unit.INSTANCE;
                if (!zBooleanValue) {
                    return unit;
                }
                Integer num = this.$userId;
                DesktopRepository profile = num != null ? desktopDisplayEventHandler.desktopUserRepositories.getProfile(num.intValue()) : desktopDisplayEventHandler.desktopUserRepositories.getCurrent();
                int i = profile.userId;
                desktopDisplayEventHandler.getClass();
                if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue() && UserManager.isHeadlessSystemUserMode() && i == 0) {
                    DesktopDisplayEventHandler.logW$2(new Object[0]);
                    CoroutineScopeKt.cancel(coroutineScope, null);
                    return unit;
                }
                Iterator it = this.$displayIds.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue == -1) {
                        DesktopDisplayEventHandler.logV$2("shouldCreateOrWarmUpDesk skipping reason: invalid display", new Object[0]);
                    } else if (!desktopDisplayEventHandler.desktopState.isDesktopModeSupportedOnDisplay(iIntValue)) {
                        DesktopDisplayEventHandler.logV$2("shouldCreateOrWarmUpDesk skipping displayId=%d reason: desktop ineligible", Integer.valueOf(iIntValue));
                    } else if (profile.desktopData.getNumberOfDesks(iIntValue) > 0) {
                        DesktopDisplayEventHandler.logV$2("shouldCreateOrWarmUpDesk skipping displayId=%d reason: has desk(s)", Integer.valueOf(iIntValue));
                    } else if (DesktopFirstUtilsKt.isDisplayDesktopFirst(desktopDisplayEventHandler.rootTaskDisplayAreaOrganizer, iIntValue)) {
                        DesktopDisplayEventHandler.logV$2("Display %d is desktop-first and needs a default desk", new Integer(iIntValue));
                        DesktopTasksController desktopTasksController = desktopDisplayEventHandler.desktopTasksController;
                        int i2 = profile.userId;
                        boolean zIsTrue = DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_ACTIVATION_IN_DESKTOP_FIRST_DISPLAYS.isTrue();
                        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
                        DesktopTasksController.createDesk$default(desktopTasksController, iIntValue, i2, false, zIsTrue, null, 32);
                    } else {
                        DesktopDisplayEventHandler.logV$2("Display %d is touch-first and needs to warm up a desk", new Integer(iIntValue));
                        RootTaskDesksOrganizer rootTaskDesksOrganizer = (RootTaskDesksOrganizer) desktopDisplayEventHandler.desksOrganizer;
                        Object[] objArr = {Integer.valueOf(iIntValue), Integer.valueOf(i)};
                        rootTaskDesksOrganizer.getClass();
                        RootTaskDesksOrganizer.logV("warmUpDefaultDesk in displayId=%d userId=%d", objArr);
                        SparseArray sparseArray = rootTaskDesksOrganizer.deskRootsByDeskId;
                        int size = sparseArray.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                List list = rootTaskDesksOrganizer.createDeskRootRequests;
                                if (list == null || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (((RootTaskDesksOrganizer.CreateDeskRequest) it2.next()).displayId == iIntValue) {
                                            break;
                                        }
                                    }
                                }
                                RootTaskDesksOrganizer$warmUpDefaultDesk$2 rootTaskDesksOrganizer$warmUpDefaultDesk$2 = new RootTaskDesksOrganizer$warmUpDefaultDesk$2();
                                rootTaskDesksOrganizer$warmUpDefaultDesk$2.this$0 = rootTaskDesksOrganizer;
                                VarHandle.storeStoreFence();
                                rootTaskDesksOrganizer.createDeskRoot(iIntValue, null, rootTaskDesksOrganizer$warmUpDefaultDesk$2);
                            } else {
                                int iKeyAt = sparseArray.keyAt(i3);
                                if (((RootTaskDesksOrganizer.DeskRoot) sparseArray.valueAt(i3)).taskInfo.displayId != iIntValue || rootTaskDesksOrganizer.removeDeskRootRequests.contains(Integer.valueOf(iKeyAt))) {
                                    i3++;
                                }
                            }
                        }
                    }
                }
                CoroutineScopeKt.cancel(coroutineScope, null);
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08531(Integer num, Collection collection, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$displayIds = collection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08531 c08531 = DesktopDisplayEventHandler.this.new C08531(this.$userId, this.$displayIds, continuation);
            c08531.L$0 = obj;
            return c08531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C08531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            DesktopDisplayEventHandler desktopDisplayEventHandler = DesktopDisplayEventHandler.this;
            StateFlowImpl stateFlowImpl = desktopDisplayEventHandler.desktopRepositoryInitializer.isInitialized;
            Integer num = this.$userId;
            Collection collection = this.$displayIds;
            C05081 c05081 = new C05081();
            c05081.$userId = num;
            c05081.this$0 = desktopDisplayEventHandler;
            c05081.$$this$launch = coroutineScope;
            c05081.$displayIds = collection;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.label = 1;
            stateFlowImpl.collect(c05081, this);
            return coroutineSingletons;
        }
    }

    public static void logV$2(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopDisplayEventHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW$2(Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopDisplayEventHandler", objArr);
        ProtoLog.w(shellProtoLogGroup, "%s: createDefaultDesksIfNeeded ignoring attempt for ineligible user", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void createDefaultDesksIfNeeded(Collection collection, Integer num) {
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            logV$2("createDefaultDesksIfNeeded displays=%s userId=%d", collection, num);
            if (num != null) {
                int iIntValue = num.intValue();
                if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue() && UserManager.isHeadlessSystemUserMode() && iIntValue == 0) {
                    logW$2(new Object[0]);
                    return;
                }
            }
            BuildersKt.launch$default(this.mainScope, null, null, new C08531(num, collection, null), 3);
        }
    }

    public final boolean handlePotentialReconnect(int i) {
        Display display;
        String uniqueId;
        DesktopTasksController desktopTasksController = this.desktopTasksController;
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        if (!this.keyguardManager.isKeyguardLocked() && (display = this.displayController.mDisplayManager.getDisplay(i)) != null && (uniqueId = display.getUniqueId()) != null) {
            this.uniqueIdByDisplayId.put(Integer.valueOf(i), uniqueId);
            DesktopRepository current = desktopUserRepositories.getCurrent();
            if (!DesktopExperienceFlags.ENABLE_DISPLAY_RECONNECT_INTERACTION.isTrue()) {
                logV$2("handlePotentialReconnect: Reconnect not supported; aborting.", new Object[0]);
                return false;
            }
            DesktopDisplay desktopDisplay = (DesktopDisplay) current.preservedDisplaysByUniqueId.remove(uniqueId);
            if (desktopDisplay == null) {
                logV$2(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("handlePotentialReconnect: No preserved display found for uniqueDisplayId=", uniqueId, "; aborting."), new Object[0]);
                return false;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = desktopDisplay.orderedDesks.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = ((Desk) it.next()).freeformTasksInZOrder;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    arrayList.add(Integer.valueOf(((Number) obj).intValue()));
                }
            }
            ArrayList arrayList3 = new ArrayList(arrayList);
            int i3 = 1;
            if (!this.desktopState.isDesktopModeSupportedOnDisplay(0)) {
                List focusedNonDesktopTasks = desktopTasksController.getFocusedNonDesktopTasks(0, current.userId);
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(focusedNonDesktopTasks, 10));
                Iterator it2 = focusedNonDesktopTasks.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it2.next()).taskId));
                }
                DesktopDisplayEventHandler$$ExternalSyntheticLambda0 desktopDisplayEventHandler$$ExternalSyntheticLambda0 = new DesktopDisplayEventHandler$$ExternalSyntheticLambda0(i3);
                desktopDisplayEventHandler$$ExternalSyntheticLambda0.f$0 = arrayList4;
                VarHandle.storeStoreFence();
                CollectionsKt__MutableCollectionsKt.removeAll(arrayList3, desktopDisplayEventHandler$$ExternalSyntheticLambda0);
            }
            if (!arrayList3.isEmpty()) {
                int i4 = desktopUserRepositories.getCurrent().userId;
                desktopTasksController.getClass();
                DesktopTasksController.logD$4("restoreDisplay: displayId=%d former displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(desktopDisplay.displayId), Integer.valueOf(i4));
                DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i4);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Desk desk : desktopDisplay.orderedDesks) {
                    linkedHashMap.put(Integer.valueOf(desk.deskId), desk.freeformTasksInZOrder);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it3 = desktopDisplay.orderedDesks.iterator();
                while (it3.hasNext()) {
                    linkedHashMap2.putAll(((Desk) it3.next()).boundsByTaskId);
                }
                Integer num = desktopDisplay.activeDeskId;
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = new ArrayList();
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController.snapEventHandler;
                if (desktopModeWindowDecorViewModel == null) {
                    desktopModeWindowDecorViewModel = null;
                }
                Transitions transitions = desktopTasksController.transitions;
                TilingDisplayReconnectEventHandler tilingDisplayReconnectEventHandler = new TilingDisplayReconnectEventHandler();
                tilingDisplayReconnectEventHandler.desktopRepository = profile;
                tilingDisplayReconnectEventHandler.snapEventHandler = desktopModeWindowDecorViewModel;
                tilingDisplayReconnectEventHandler.transitions = transitions;
                tilingDisplayReconnectEventHandler.displayId = i;
                transitions.registerObserver(tilingDisplayReconnectEventHandler);
                tilingDisplayReconnectEventHandler.tilingSessions = new ArrayList();
                VarHandle.storeStoreFence();
                List focusedNonDesktopTasks2 = desktopTasksController.getFocusedNonDesktopTasks(0, i4);
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(focusedNonDesktopTasks2, 10));
                Iterator it4 = focusedNonDesktopTasks2.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it4.next()).taskId));
                }
                BuildersKt.launch$default(desktopTasksController.mainScope, null, null, new DesktopTasksController$restoreDisplay$1(linkedHashMap, desktopTasksController.shellTaskOrganizer.getRunningTaskInfo(desktopTasksController.focusTransitionObserver.getGloballyFocusedTaskId()), desktopTasksController, windowContainerTransaction, tilingDisplayReconnectEventHandler, ref$ObjectRef, i, i4, num, profile, desktopDisplay, arrayList5, linkedHashMap2, null), 3);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDesktopModeEligibleChanged(int i) {
        DesktopDisplayModeController desktopDisplayModeController = this.desktopDisplayModeController;
        if (i == 0) {
            return;
        }
        DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT;
        if (desktopExperienceFlags.isTrue()) {
            desktopDisplayModeController.getClass();
            if (desktopExperienceFlags.isTrue() && desktopDisplayModeController.desktopState.isDesktopModeSupportedOnDisplay(i)) {
                desktopDisplayModeController.updateDisplayWindowingMode(i, 5);
            }
            desktopDisplayModeController.updateDefaultDisplayWindowingMode();
        }
        if (DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue()) {
            if (this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
                boolean zIsKeyguardLocked = this.keyguardManager.isKeyguardLocked();
                logV$2("onDesktopModeEligibleChanged: keyguardLocked=%b, displayId=%d has become desktop eligible", Integer.valueOf(i), Boolean.valueOf(zIsKeyguardLocked));
                if (handlePotentialReconnect(i) || zIsKeyguardLocked) {
                    return;
                }
                createDefaultDesksIfNeeded(Collections.singletonList(Integer.valueOf(i)), null);
                return;
            }
            logV$2("onDesktopModeEligibleChanged: displayId=%d has become desktop ineligible", Integer.valueOf(i));
            DesktopTasksController desktopTasksController = this.desktopTasksController;
            desktopTasksController.getClass();
            DesktopTasksController.logD$4("disconnectDisplay: disconnectedDisplayId=" + i, new Object[0]);
            Context context = desktopTasksController.userProfileContexts.userContext;
            if (context == null) {
                context = null;
            }
            int mainDisplayIdAssignedToUser = UserManager.get(context).getMainDisplayIdAssignedToUser();
            int i2 = mainDisplayIdAssignedToUser != -1 ? mainDisplayIdAssignedToUser : 0;
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            DesktopTasksController$$ExternalSyntheticLambda17 desktopTasksController$$ExternalSyntheticLambda17AddOnDisplayDisconnectChanges = desktopTasksController.addOnDisplayDisconnectChanges(i, i2, windowContainerTransaction);
            IBinder iBinderStartTransition = desktopTasksController.transitions.startTransition(2, windowContainerTransaction, null);
            iBinderStartTransition.getClass();
            desktopTasksController$$ExternalSyntheticLambda17AddOnDisplayDisconnectChanges.invoke(iBinderStartTransition);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        Display display;
        String uniqueId;
        DesktopDisplayModeController desktopDisplayModeController = this.desktopDisplayModeController;
        String strM = SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "DesktopDisplayEventHandler#onDisplayAdded: ");
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, strM);
        }
        try {
            if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                this.rootTaskDisplayAreaOrganizer.registerListener(i, this.onDisplayAreaChangeListener);
            }
            if (i != 0) {
                desktopDisplayModeController.getClass();
                if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() && desktopDisplayModeController.desktopState.isDesktopModeSupportedOnDisplay(i)) {
                    desktopDisplayModeController.updateDisplayWindowingMode(i, 5);
                }
            }
            desktopDisplayModeController.updateDefaultDisplayWindowingMode();
            if (DesktopExperienceFlags.ENABLE_DISPLAY_RECONNECT_INTERACTION.isTrue() && (display = this.displayController.mDisplayManager.getDisplay(i)) != null && (uniqueId = display.getUniqueId()) != null) {
                this.uniqueIdByDisplayId.put(Integer.valueOf(i), uniqueId);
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

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration, DisplayLayout displayLayout) {
        DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i);
        DisplayLayout displayLayout3 = (DisplayLayout) this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i));
        if (displayLayout3 != null) {
            displayLayout = displayLayout3;
        }
        if (displayLayout == null || displayLayout2 == null) {
            return;
        }
        if (configuration != null) {
        }
        if (displayLayout2.mDensityDpi == displayLayout.mDensityDpi) {
            return;
        }
        this.oldDpiLayoutByDisplayId.put(Integer.valueOf(i), displayLayout);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        displayLayout.getStableBounds(rect);
        displayLayout2.getStableBounds(rect2);
        if (!rect.equals(rect2)) {
            if (displayLayout.mWidth != displayLayout2.mWidth || displayLayout.mHeight != displayLayout2.mHeight) {
                this.transitions.registerObserver(this);
                this.boundsChangedByDisplayId.add(Integer.valueOf(i));
            } else if (rect.bottom != rect2.bottom) {
                this.stableBoundsChangedByDisplayId.add(Integer.valueOf(i));
            }
        }
        resizeTasksIfPreconditionsSatisfied(i, configuration, false);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        String strM = SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "DesktopDisplayEventHandler#onDisplayRemoved: ");
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, strM);
        }
        try {
            if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
                OnDisplayAreaChangeListener onDisplayAreaChangeListener = this.onDisplayAreaChangeListener;
                ArrayList arrayList = (ArrayList) rootTaskDisplayAreaOrganizer.mListeners.get(i);
                if (arrayList != null) {
                    arrayList.remove(onDisplayAreaChangeListener);
                }
            }
            if (i != 0) {
                this.desktopDisplayModeController.updateDefaultDisplayWindowingMode();
            }
            this.uniqueIdByDisplayId.remove(Integer.valueOf(i));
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

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        if (z) {
            return;
        }
        Map allDisplaysByUniqueId = this.displayController.getAllDisplaysByUniqueId();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : ((HashMap) allDisplaysByUniqueId).entrySet()) {
            Integer num = (Integer) entry.getValue();
            if (num == null || num.intValue() != 0) {
                num.getClass();
                if (!handlePotentialReconnect(num.intValue())) {
                    linkedHashSet.add(entry.getValue());
                }
            }
        }
        createDefaultDesksIfNeeded(linkedHashSet, null);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onStableInsetsChanging(DisplayLayout displayLayout, int i) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        DisplayLayout displayLayout2 = (DisplayLayout) this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i));
        if (displayLayout2 != null) {
            displayLayout = displayLayout2;
        }
        DisplayLayout displayLayout3 = this.displayController.getDisplayLayout(i);
        Configuration configuration = (Configuration) this.displayConfigById.get(Integer.valueOf(i));
        if (displayLayout == null || displayLayout3 == null) {
            return;
        }
        this.oldDpiLayoutByDisplayId.put(Integer.valueOf(i), displayLayout);
        displayLayout.getStableBounds(rect);
        displayLayout3.getStableBounds(rect2);
        if (!rect.equals(rect2)) {
            if (displayLayout.mWidth != displayLayout3.mWidth || displayLayout.mHeight != displayLayout3.mHeight) {
                this.boundsChangedByDisplayId.add(Integer.valueOf(i));
            } else if (rect.bottom != rect2.bottom) {
                this.stableBoundsChangedByDisplayId.add(Integer.valueOf(i));
            }
        }
        resizeTasksIfPreconditionsSatisfied(i, configuration, false);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (transitionInfo.getChanges().isEmpty()) {
            return;
        }
        int endDisplayId = ((TransitionInfo.Change) transitionInfo.getChanges().get(0)).getEndDisplayId();
        if (this.displayConfigById.containsKey(Integer.valueOf(endDisplayId))) {
            Configuration configuration = (Configuration) this.displayConfigById.get(Integer.valueOf(endDisplayId));
            if (transitionInfo.getType() == 6) {
                resizeTasksIfPreconditionsSatisfied(endDisplayId, configuration, true);
            }
        }
    }

    public final void resizeTasksIfPreconditionsSatisfied(int i, Configuration configuration, boolean z) {
        DesktopTasksController desktopTasksController = this.desktopTasksController;
        if (configuration != null) {
            if (this.oldDpiLayoutByDisplayId.containsKey(Integer.valueOf(i)) && this.stableBoundsChangedByDisplayId.contains(Integer.valueOf(i))) {
                desktopTasksController.onDisplayDpiChanging(i, configuration, (DisplayLayout) this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i)));
                this.oldDpiLayoutByDisplayId.remove(Integer.valueOf(i));
                this.stableBoundsChangedByDisplayId.remove(Integer.valueOf(i));
            } else if (this.oldDpiLayoutByDisplayId.containsKey(Integer.valueOf(i)) && this.boundsChangedByDisplayId.contains(Integer.valueOf(i)) && z) {
                desktopTasksController.onDisplayDpiChanging(i, configuration, (DisplayLayout) this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i)));
                this.transitions.mObservers.remove(this);
                this.oldDpiLayoutByDisplayId.remove(Integer.valueOf(i));
                this.boundsChangedByDisplayId.remove(Integer.valueOf(i));
            }
        }
    }
}
