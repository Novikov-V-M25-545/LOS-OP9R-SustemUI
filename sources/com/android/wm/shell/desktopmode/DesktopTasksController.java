package com.android.wm.shell.desktopmode;

import android.R;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Slog;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.DisplayAreaInfo;
import android.window.RemoteTransition;
import android.window.TaskSnapshotManager;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.core.util.SparseArrayKt;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.policy.DesktopModeCompatUtils;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$showIndicator$1;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.ClientFullscreenRequestTransitionHandler;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer$DeskRecreationFactory;
import com.android.wm.shell.desktopmode.data.TopTransparentFullscreenTaskData;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer$createDesk$1;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.desktopmode.DesktopTaskToFrontReason;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController implements RemoteCallable, Transitions.TransitionHandler, DragAndDropController.DragAndDropListener, UserChangeListener {
    public static final long APP_HANDLE_DRAG_HOLD_CUJ_TIMEOUT_MS = TimeUnit.SECONDS.toMillis(10);
    public static final IBinder SYNTHETIC_TRANSITION = new Binder();
    public static final DesktopExperienceFlags.DesktopExperienceFlag enableAltTabKqsFlatenning = new DesktopExperienceFlags.DesktopExperienceFlag(DesktopTasksController$Companion$enableAltTabKqsFlatenning$1.INSTANCE, true, "com.android.launcher3.enable_alt_tab_kqs_flatenning");
    public Optional bubbleController;
    public ClientFullscreenRequestTransitionHandler clientFullscreenRequestTransitionHandler;
    public Context context;
    public DeskSwitchTransitionHandler deskSwitchTransitionHandler;
    public DesksOrganizer desksOrganizer;
    public DesksTransitionObserver desksTransitionObserver;
    public DesktopConfig desktopConfig;
    public ShellExecutor desktopExecutor;
    public Optional desktopFirstListenerManager;
    public DesktopImmersiveController desktopImmersiveController;
    public DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    public DesktopModeImpl desktopMode;
    public DesktopModeCompatPolicy desktopModeCompatPolicy;
    public DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler;
    public DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopModeEnterExitTransitionListener;
    public DesktopModeEventLogger desktopModeEventLogger;
    public DesktopModeShellCommandHandler desktopModeShellCommandHandler;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public DesktopState desktopState;
    public Optional desktopTasksLimiter;
    public DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    public DisplayController displayController;
    public DragAndDropController dragAndDropController;
    public Binder dragAndDropFullscreenCookie;
    public DesktopTasksController$dragToDesktopStateListener$1 dragToDesktopStateListener;
    public DragToDesktopTransitionHandler dragToDesktopTransitionHandler;
    public EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler;
    public ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler;
    public FocusTransitionObserver focusTransitionObserver;
    public FreeformTaskTransitionStarter freeformTaskTransitionStarter;
    public Handler handler;
    public HomeIntentProvider homeIntentProvider;
    public InteractionJankMonitor interactionJankMonitor;
    public KeyguardManager keyguardManager;
    public LatencyTracker latencyTracker;
    public DesktopTasksController$$ExternalSyntheticLambda5 mOnAnimationFinishedCallback;
    public ShellExecutor mainExecutor;
    public CoroutineScope mainScope;
    public DesktopModeMoveToDisplayTransitionHandler moveToDisplayTransitionHandler;
    public MultiInstanceHelper multiInstanceHelper;
    public DesktopDisplayEventHandler onDeskRemovedListener;
    public OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver;
    public DesktopDisplayEventHandler preserveDisplayRequestHandler;
    public RecentTasksController recentTasksController;
    public RecentsTransitionHandler recentsTransitionHandler;
    public int recentsTransitionState;
    public ReturnToDragStartAnimator returnToDragStartAnimator;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public ShellCommandHandler shellCommandHandler;
    public ShellController shellController;
    public ShellTaskOrganizer shellTaskOrganizer;
    public DesktopModeWindowDecorViewModel snapEventHandler;
    public SplitScreenController splitScreenController;
    public SyncTransactionQueue syncQueue;
    public TaskSnapshotManager taskSnapshotManager;
    public DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 taskbarDesktopTaskListener;
    public int toDesktopAnimationDurationMs;
    public ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler;
    public Transitions transitions;
    public UserProfileContexts userProfileContexts;
    public DesktopUserRepositories userRepositories;
    public DesktopModeVisualIndicator visualIndicator;
    public VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler;
    public WindowDragTransitionHandler windowDragTransitionHandler;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DesktopTasksController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    DesktopTasksController desktopTasksController = this.this$0;
                    DesktopTasksController.logD$4("onInit", new Object[0]);
                    ShellCommandHandler shellCommandHandler = desktopTasksController.shellCommandHandler;
                    DesktopTasksController$onInit$1 desktopTasksController$onInit$1 = new DesktopTasksController$onInit$1();
                    desktopTasksController$onInit$1.$tmp0 = desktopTasksController;
                    VarHandle.storeStoreFence();
                    shellCommandHandler.addDumpCallback(desktopTasksController$onInit$1, desktopTasksController);
                    shellCommandHandler.addCommandCallback("desktopmode", desktopTasksController.desktopModeShellCommandHandler, desktopTasksController);
                    ShellController shellController = desktopTasksController.shellController;
                    DesktopTasksController$onInit$2 desktopTasksController$onInit$2 = new DesktopTasksController$onInit$2();
                    desktopTasksController$onInit$2.this$0 = desktopTasksController;
                    VarHandle.storeStoreFence();
                    shellController.addExternalInterface("com.android.wm.shell.desktopmode.IDesktopMode", desktopTasksController$onInit$2, desktopTasksController);
                    shellController.addUserChangeListener(desktopTasksController);
                    desktopTasksController.updateCurrentUser(ActivityManager.getCurrentUser());
                    desktopTasksController.transitions.addHandler(desktopTasksController);
                    desktopTasksController.clientFullscreenRequestTransitionHandler.desktopTasksController = desktopTasksController;
                    desktopTasksController.dragToDesktopTransitionHandler.dragToDesktopStateListener = desktopTasksController.dragToDesktopStateListener;
                    RecentsTransitionHandler recentsTransitionHandler = desktopTasksController.recentsTransitionHandler;
                    DesktopTasksController$onInit$3 desktopTasksController$onInit$3 = new DesktopTasksController$onInit$3();
                    desktopTasksController$onInit$3.this$0 = desktopTasksController;
                    VarHandle.storeStoreFence();
                    recentsTransitionHandler.mStateListeners.add(desktopTasksController$onInit$3);
                    desktopTasksController.dragAndDropController.mListeners.add(desktopTasksController);
                    DesksOrganizer desksOrganizer = desktopTasksController.desksOrganizer;
                    DesktopTasksController$$ExternalSyntheticLambda17 desktopTasksController$$ExternalSyntheticLambda17 = new DesktopTasksController$$ExternalSyntheticLambda17(0);
                    desktopTasksController$$ExternalSyntheticLambda17.f$0 = desktopTasksController;
                    VarHandle.storeStoreFence();
                    RootTaskDesksOrganizer rootTaskDesksOrganizer = (RootTaskDesksOrganizer) desksOrganizer;
                    if (!rootTaskDesksOrganizer.onTaskInfoChangedListeners.contains(desktopTasksController$$ExternalSyntheticLambda17)) {
                        rootTaskDesksOrganizer.onTaskInfoChangedListeners.add(desktopTasksController$$ExternalSyntheticLambda17);
                        break;
                    }
                    break;
                default:
                    this.this$0.releaseVisualIndicator();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DesktopRepositoryInitializer$DeskRecreationFactory, SingleInstanceRemoteListener.RemoteCall {
        public /* synthetic */ DesktopTasksController this$0;

        @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
        public void accept(Object obj) {
            IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy = (IDesktopTaskListener$Stub$Proxy) obj;
            DesktopTasksController desktopTasksController = this.this$0;
            DesktopRepository.MultiDesktopData multiDesktopData = desktopTasksController.userRepositories.getCurrent().desktopData;
            Sequence sequenceDesksSequence = multiDesktopData.desksSequence();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : sequenceDesksSequence) {
                Integer numValueOf = Integer.valueOf(((Desk) obj2).displayId);
                Object arrayList = linkedHashMap.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                List list = (List) entry.getValue();
                Desk activeDesk = multiDesktopData.getActiveDesk(iIntValue);
                Integer numValueOf2 = activeDesk != null ? Integer.valueOf(activeDesk.deskId) : null;
                DisplayDeskState displayDeskState = new DisplayDeskState();
                displayDeskState.displayId = iIntValue;
                displayDeskState.activeDeskId = numValueOf2 != null ? numValueOf2.intValue() : -1;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf(((Desk) it2.next()).deskId));
                }
                displayDeskState.deskIds = CollectionsKt.toIntArray(arrayList3);
                arrayList2.add(displayDeskState);
            }
            DisplayDeskState[] displayDeskStateArr = (DisplayDeskState[]) arrayList2.toArray(new DisplayDeskState[0]);
            int i = desktopTasksController.shellController.mUserId;
            int i2 = ((DesktopConfigImpl) desktopTasksController.desktopConfig).maxDeskLimit;
            boolean z = i2 == 0 || desktopTasksController.userRepositories.getProfile(i).desktopData.getNumberOfDesks() < i2;
            Parcel parcelObtain = Parcel.obtain(iDesktopTaskListener$Stub$Proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IDesktopTaskListener");
                parcelObtain.writeTypedArray(displayDeskStateArr, 0);
                parcelObtain.writeBoolean(z);
                iDesktopTaskListener$Stub$Proxy.mRemote.transact(1, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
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
        @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer$DeskRecreationFactory
        public Object recreateDesk(int i, int i2, int i3, Continuation continuation) {
            DesktopTasksController desktopTasksController = this.this$0;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
            DesktopTasksController$createDeskSuspending$2$1 desktopTasksController$createDeskSuspending$2$1 = new DesktopTasksController$createDeskSuspending$2$1(1);
            desktopTasksController$createDeskSuspending$2$1.$cont = safeContinuation;
            VarHandle.storeStoreFence();
            desktopTasksController.createDeskRoot(i2, i, desktopTasksController$createDeskSuspending$2$1);
            Object orThrow = safeContinuation.getOrThrow();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return orThrow;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DesktopModeImpl {
        public /* synthetic */ DesktopTasksController this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries entries$0 = EnumEntriesKt.enumEntries(DesktopExperienceFlags.values());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SnapPosition {
        public static final /* synthetic */ SnapPosition[] $VALUES;
        public static final SnapPosition LEFT;
        public static final SnapPosition RIGHT;

        static {
            SnapPosition snapPosition = new SnapPosition("RIGHT", 0);
            RIGHT = snapPosition;
            SnapPosition snapPosition2 = new SnapPosition("LEFT", 1);
            LEFT = snapPosition2;
            SnapPosition[] snapPositionArr = {snapPosition, snapPosition2};
            $VALUES = snapPositionArr;
            EnumEntriesKt.enumEntries(snapPositionArr);
        }

        public static SnapPosition valueOf(String str) {
            return (SnapPosition) Enum.valueOf(SnapPosition.class, str);
        }

        public static SnapPosition[] values() {
            return (SnapPosition[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$addPendingMinimizeTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08581 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ int $taskIdToMinimize;
        public /* synthetic */ Object $taskToMinimize;
        public /* synthetic */ Object $transition;

        public /* synthetic */ C08581(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason;
            switch (this.$r8$classId) {
                case 0:
                    DesktopTasksLimiter desktopTasksLimiter = (DesktopTasksLimiter) obj;
                    IBinder iBinder = (IBinder) this.$transition;
                    ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.$taskToMinimize;
                    desktopTasksLimiter.addPendingMinimizeChange(iBinder, runningTaskInfo != null ? runningTaskInfo.displayId : 0, this.$taskIdToMinimize, DesktopModeEventLogger$Companion$MinimizeReason.TASK_LIMIT);
                    return;
                case 1:
                    ((DesktopTasksController) obj).moveToFullscreen(this.$taskIdToMinimize, (DesktopModeTransitionSource) this.$transition, (RemoteTransition) this.$taskToMinimize);
                    return;
                case 2:
                    DesktopTasksController desktopTasksController = (DesktopTasksController) obj;
                    int i = this.$taskIdToMinimize;
                    RemoteTransition remoteTransition = (RemoteTransition) this.$transition;
                    IBinder iBinder2 = DesktopTasksController.SYNTHETIC_TRANSITION;
                    int iOrdinal = ((DesktopTaskToFrontReason) this.$taskToMinimize).ordinal();
                    if (iOrdinal == 0) {
                        desktopModeEventLogger$Companion$UnminimizeReason = DesktopModeEventLogger$Companion$UnminimizeReason.UNKNOWN;
                    } else if (iOrdinal == 1) {
                        desktopModeEventLogger$Companion$UnminimizeReason = DesktopModeEventLogger$Companion$UnminimizeReason.TASKBAR_TAP;
                    } else if (iOrdinal == 2) {
                        desktopModeEventLogger$Companion$UnminimizeReason = DesktopModeEventLogger$Companion$UnminimizeReason.ALT_TAB;
                    } else {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        desktopModeEventLogger$Companion$UnminimizeReason = DesktopModeEventLogger$Companion$UnminimizeReason.TASKBAR_MANAGE_WINDOW;
                    }
                    DesktopTasksController.moveTaskToFront$default(desktopTasksController, i, 0, remoteTransition, desktopModeEventLogger$Companion$UnminimizeReason, 2);
                    return;
                case 3:
                    DesktopTasksController desktopTasksController2 = (DesktopTasksController) obj;
                    Intent intent = (Intent) this.$transition;
                    Bundle bundle = (Bundle) this.$taskToMinimize;
                    int i2 = this.$taskIdToMinimize;
                    int i3 = desktopTasksController2.shellController.mUserId;
                    DesktopRepository profile = desktopTasksController2.userRepositories.getProfile(i3);
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    DisplayLayout displayLayout = desktopTasksController2.displayController.getDisplayLayout(i2);
                    if (displayLayout == null) {
                        return;
                    }
                    Rect rectCalculateDefaultDesktopTaskBounds = DesktopModeUtils.calculateDefaultDesktopTaskBounds(displayLayout);
                    Integer orCreateDefaultDeskId = desktopTasksController2.getOrCreateDefaultDeskId(i2, i3);
                    if (orCreateDefaultDeskId != null) {
                        int iIntValue = orCreateDefaultDeskId.intValue();
                        if (DesktopModeFlags.ENABLE_CASCADING_WINDOWS.isTrue()) {
                            Rect rect = new Rect();
                            displayLayout.getStableBounds(rect);
                            DesktopModeUtils.cascadeWindow(desktopTasksController2.context, desktopTasksController2.recentTasksController, profile, desktopTasksController2.shellTaskOrganizer, rectCalculateDefaultDesktopTaskBounds, displayLayout, iIntValue, rect);
                        }
                        PendingIntent activityAsUser = PendingIntent.getActivityAsUser(desktopTasksController2.context, 0, intent, 1140850688, null, UserHandle.of(i3));
                        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
                        activityOptionsFromBundle.setLaunchWindowingMode(5);
                        activityOptionsFromBundle.setPendingIntentBackgroundActivityStartMode(3);
                        activityOptionsFromBundle.setLaunchBounds(rectCalculateDefaultDesktopTaskBounds);
                        activityOptionsFromBundle.setLaunchDisplayId(i2);
                        if (DesktopModeFlags.ENABLE_SHELL_INITIAL_BOUNDS_REGRESSION_BUG_FIX.isTrue()) {
                            activityOptionsFromBundle.setFlexibleLaunchSize(true);
                        }
                        windowContainerTransaction.sendPendingIntent(activityAsUser, intent, activityOptionsFromBundle.toBundle());
                        DesktopTasksController.startLaunchTransition$default(desktopTasksController2, 1, windowContainerTransaction, null, null, orCreateDefaultDeskId, i2, i3, null, null, 392);
                        return;
                    }
                    return;
                default:
                    IBinder iBinder3 = (IBinder) this.$transition;
                    int i4 = this.$taskIdToMinimize;
                    Integer num = (Integer) this.$taskToMinimize;
                    DesktopTasksLimiter.MinimizeTransitionObserver minimizeTransitionObserver = ((DesktopTasksLimiter) obj).minimizeTransitionObserver;
                    DesktopTasksLimiter.LaunchDetails launchDetails = new DesktopTasksLimiter.LaunchDetails();
                    launchDetails.deskId = i4;
                    launchDetails.taskId = num;
                    VarHandle.storeStoreFence();
                    minimizeTransitionObserver.pendingTaskLimitTransitionTokens.put(iBinder3, launchDetails);
                    return;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$createDeskRoot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08591 implements DesksOrganizer.OnCreateCallback {
        public /* synthetic */ int $displayId;
        public /* synthetic */ Function1 $onResult;
        public /* synthetic */ int $userId;
        public /* synthetic */ DesktopTasksController this$0;

        @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer.OnCreateCallback
        public final void onCreated(int i) {
            DesktopTasksController.logD$4("createDesk obtained deskId=%d for displayId=%d and userId=%d", Integer.valueOf(i), Integer.valueOf(this.$displayId), Integer.valueOf(this.$userId));
            this.$onResult.invoke(Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$minimizeTask$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08602 implements Consumer {
        public /* synthetic */ int $displayId;
        public /* synthetic */ Enum $minimizeReason;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ int $taskId;
        public /* synthetic */ IBinder $transition;

        public /* synthetic */ C08602(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    IBinder iBinder = this.$transition;
                    iBinder.getClass();
                    ((DesktopTasksLimiter) obj).addPendingMinimizeChange(iBinder, this.$displayId, this.$taskId, (DesktopModeEventLogger$Companion$MinimizeReason) this.$minimizeReason);
                    break;
                default:
                    IBinder iBinder2 = this.$transition;
                    int i = this.$displayId;
                    int i2 = this.$taskId;
                    DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason = (DesktopModeEventLogger$Companion$UnminimizeReason) this.$minimizeReason;
                    DesktopTasksLimiter.MinimizeTransitionObserver minimizeTransitionObserver = ((DesktopTasksLimiter) obj).minimizeTransitionObserver;
                    minimizeTransitionObserver.pendingUnminimizeTransitionTokensAndTasks.put(iBinder2, new DesktopTasksLimiter.TaskDetails(i, i2, null, desktopModeEventLogger$Companion$UnminimizeReason, 12));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$moveTaskToDefaultDeskAndActivate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08611 extends SuspendLambda implements Function2 {
        final /* synthetic */ IMoveToDesktopCallback $callback;
        final /* synthetic */ int $displayId;
        final /* synthetic */ RemoteTransition $remoteTransition;
        final /* synthetic */ int $taskId;
        final /* synthetic */ DesktopModeTransitionSource $transitionSource;
        final /* synthetic */ int $userId;
        final /* synthetic */ WindowContainerTransaction $wct;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08611(int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, Continuation continuation) {
            super(2, continuation);
            this.$taskId = i;
            this.$displayId = i2;
            this.$userId = i3;
            this.$wct = windowContainerTransaction;
            this.$transitionSource = desktopModeTransitionSource;
            this.$remoteTransition = remoteTransition;
            this.$callback = iMoveToDesktopCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopTasksController.this.new C08611(this.$taskId, this.$displayId, this.$userId, this.$wct, this.$transitionSource, this.$remoteTransition, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08611) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopTasksController desktopTasksController;
            int i;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DesktopTasksController desktopTasksController2 = DesktopTasksController.this;
                    int i3 = this.$taskId;
                    int i4 = this.$displayId;
                    int i5 = this.$userId;
                    this.L$0 = desktopTasksController2;
                    this.I$0 = i3;
                    this.label = 1;
                    Integer defaultDeskId = desktopTasksController2.userRepositories.getProfile(i5).getDefaultDeskId(i4);
                    Object num = defaultDeskId != null ? new Integer(defaultDeskId.intValue()) : desktopTasksController2.createDeskSuspending(i4, i5, false, this);
                    if (num == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    desktopTasksController = desktopTasksController2;
                    i = i3;
                    obj = num;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i6 = this.I$0;
                    DesktopTasksController desktopTasksController3 = (DesktopTasksController) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i = i6;
                    desktopTasksController = desktopTasksController3;
                }
                desktopTasksController.moveTaskToDesk(i, ((Number) obj).intValue(), this.$userId, this.$wct, this.$transitionSource, this.$remoteTransition, this.$callback);
            } catch (Throwable th) {
                DesktopTasksController desktopTasksController4 = DesktopTasksController.this;
                Object[] objArr = {th.getMessage()};
                IBinder iBinder = DesktopTasksController.SYNTHETIC_TRANSITION;
                desktopTasksController4.getClass();
                DesktopTasksController.logE$2("Failed to move task to default desk: %s", objArr);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$requestFloat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08621 implements Consumer {
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((BubbleController) obj).getClass();
        }
    }

    public static void activateDesk$default(DesktopTasksController desktopTasksController, int i, int i2, RemoteTransition remoteTransition, Integer num, DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason, int i3) {
        Integer num2;
        DesktopTasksController desktopTasksController2;
        int i4;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason2;
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.mUserId;
        }
        int i5 = i2;
        RemoteTransition remoteTransition2 = (i3 & 4) != 0 ? null : remoteTransition;
        if ((i3 & 8) != 0) {
            num2 = null;
            i4 = i;
            desktopModeEventLogger$Companion$EnterReason2 = desktopModeEventLogger$Companion$EnterReason;
            desktopTasksController2 = desktopTasksController;
        } else {
            num2 = num;
            desktopTasksController2 = desktopTasksController;
            i4 = i;
            desktopModeEventLogger$Companion$EnterReason2 = desktopModeEventLogger$Companion$EnterReason;
        }
        desktopTasksController2.activateDesk(i4, i5, remoteTransition2, num2, desktopModeEventLogger$Companion$EnterReason2);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static kotlin.jvm.functions.Function1 addDeskActivationChanges$default(com.android.wm.shell.desktopmode.DesktopTasksController r18, int r19, android.window.WindowContainerTransaction r20, android.app.TaskInfo r21, int r22, int r23, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason r24, boolean r25, int r26) {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.addDeskActivationChanges$default(com.android.wm.shell.desktopmode.DesktopTasksController, int, android.window.WindowContainerTransaction, android.app.TaskInfo, int, int, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason, boolean, int):kotlin.jvm.functions.Function1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DesktopTasksController$$ExternalSyntheticLambda7 addMoveToFullscreenChanges$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, boolean z, int i, int i2) {
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.CLIENT_REQUEST_ENTER_FULLSCREEN;
        int i3 = (i2 & 8) != 0 ? taskInfo.displayId : i;
        byte b = (i2 & 16) == 0;
        if ((i2 & 32) != 0) {
            desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.FULLSCREEN_LAUNCH;
        }
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason2 = desktopModeEventLogger$Companion$ExitReason;
        desktopTasksController.getClass();
        int displayForDesk = taskInfo.displayId;
        if (displayForDesk == -1) {
            displayForDesk = i3;
        }
        logV$4("addMoveToFullscreenChanges taskId=%d sourceDisplayId=%d destinationDisplayId=%d willExitDesktop=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(displayForDesk), Integer.valueOf(i3), Boolean.valueOf(z));
        DisplayAreaInfo displayAreaInfo = desktopTasksController.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i3);
        displayAreaInfo.getClass();
        if (b == false) {
            windowContainerTransaction.setWindowingMode(taskInfo.token, displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 1 ? 0 : 1);
        }
        windowContainerTransaction.setBounds(taskInfo.token, new Rect());
        Function1 function1PerformDesktopExitCleanUp$default = null;
        windowContainerTransaction.setAppBounds(taskInfo.token, (Rect) null);
        if (((DesktopConfigImpl) desktopTasksController.desktopConfig).useDesktopOverrideDensity) {
            windowContainerTransaction.setDensityDpi(taskInfo.token, desktopTasksController.context.getResources().getDisplayMetrics().densityDpi);
        }
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || taskInfo.displayId != i3) {
            windowContainerTransaction.reparent(taskInfo.token, displayAreaInfo.token, true);
        } else if (enableAltTabKqsFlatenning.isTrue()) {
            windowContainerTransaction.reorder(taskInfo.token, true);
        }
        int i4 = taskInfo.userId;
        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i4);
        Integer deskIdForTask = profile.getDeskIdForTask(taskInfo.taskId);
        if (deskIdForTask == null) {
            deskIdForTask = enableAltTabKqsFlatenning.isTrue() ? profile.getActiveDeskId(i3) : null;
        }
        if (z) {
            if (deskIdForTask != null) {
                displayForDesk = profile.desktopData.getDisplayForDesk(deskIdForTask.intValue());
            } else if (!DesktopExperienceFlags.MOVE_TO_NEXT_DISPLAY_SHORTCUT_WITH_PROJECTED_MODE.isTrue()) {
                displayForDesk = i3;
            }
            function1PerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(desktopTasksController, windowContainerTransaction, deskIdForTask, displayForDesk, i4, true, deskIdForTask != null ? profile.isOnlyTaskInDesk(taskInfo.taskId, deskIdForTask.intValue()) : false ? Integer.valueOf(taskInfo.taskId) : null, DesktopExperienceFlags.MOVE_TO_NEXT_DISPLAY_SHORTCUT_WITH_PROJECTED_MODE.isTrue() && i3 != taskInfo.displayId, desktopModeEventLogger$Companion$ExitReason2, 384);
        }
        DesktopTasksController$$ExternalSyntheticLambda7 desktopTasksController$$ExternalSyntheticLambda7 = new DesktopTasksController$$ExternalSyntheticLambda7();
        desktopTasksController$$ExternalSyntheticLambda7.f$0 = function1PerformDesktopExitCleanUp$default;
        desktopTasksController$$ExternalSyntheticLambda7.f$1 = desktopModeEventLogger$Companion$ExitReason2;
        desktopTasksController$$ExternalSyntheticLambda7.f$2 = desktopTasksController;
        desktopTasksController$$ExternalSyntheticLambda7.f$3 = taskInfo;
        VarHandle.storeStoreFence();
        return desktopTasksController$$ExternalSyntheticLambda7;
    }

    public static void createDesk$default(DesktopTasksController desktopTasksController, int i, int i2, boolean z, boolean z2, DesktopTasksController$createDeskSuspending$2$1 desktopTasksController$createDeskSuspending$2$1, int i3) {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.DISPLAY_CONNECT;
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.mUserId;
        }
        int i4 = 1;
        if ((i3 & 4) != 0) {
            z = true;
        }
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        if ((i3 & 16) != 0) {
            desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
        }
        Object desktopTasksController$$ExternalSyntheticLambda6 = desktopTasksController$createDeskSuspending$2$1;
        if ((i3 & 32) != 0) {
            desktopTasksController$$ExternalSyntheticLambda6 = new DesktopTasksController$$ExternalSyntheticLambda6(0);
        }
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)};
        desktopTasksController.getClass();
        DesktopUserRepositories desktopUserRepositories = desktopTasksController.userRepositories;
        logV$4("createDesk displayId=%d, userId=%d enforceDeskLimit=%b", objArr);
        if (!desktopTasksController.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            logW$3(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "createDesk displayId ", " does not support desktops, ignoring request"), new Object[0]);
            return;
        }
        DesktopRepository profile = desktopUserRepositories.getProfile(i2);
        if (z) {
            int i5 = ((DesktopConfigImpl) desktopTasksController.desktopConfig).maxDeskLimit;
            DesktopRepository profile2 = desktopUserRepositories.getProfile(i2);
            if (i5 != 0 && profile2.desktopData.getNumberOfDesks() >= i5) {
                logW$3("createDesk already at desk-limit, ignoring request", new Object[0]);
                return;
            }
        }
        DesktopTasksController$$ExternalSyntheticLambda0 desktopTasksController$$ExternalSyntheticLambda0 = new DesktopTasksController$$ExternalSyntheticLambda0(i4);
        desktopTasksController$$ExternalSyntheticLambda0.f$1 = desktopTasksController;
        desktopTasksController$$ExternalSyntheticLambda0.f$2 = i;
        desktopTasksController$$ExternalSyntheticLambda0.f$6 = i2;
        desktopTasksController$$ExternalSyntheticLambda0.f$0 = profile;
        desktopTasksController$$ExternalSyntheticLambda0.f$3 = desktopTasksController$$ExternalSyntheticLambda6;
        desktopTasksController$$ExternalSyntheticLambda0.f$4 = z2;
        desktopTasksController$$ExternalSyntheticLambda0.f$5 = desktopModeEventLogger$Companion$EnterReason;
        VarHandle.storeStoreFence();
        desktopTasksController.createDeskRoot(i, i2, desktopTasksController$$ExternalSyntheticLambda0);
    }

    public static final void dumpFlags$dumpFlag(PrintWriter printWriter, String str, String str2, int i, boolean z, boolean z2, boolean z3) {
        String strRepeat = StringsKt__StringsJVMKt.repeat(i - str2.length(), " ");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("Flag ");
        sb.append(str2);
        sb.append(strRepeat);
        sb.append(" - ");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" (default: ", ", overridable: ", sb, z, z2);
        sb.append(z3);
        sb.append(")");
        printWriter.println(sb.toString());
    }

    public static void logD$4(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTasksController", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logE$2(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTasksController", objArr);
        ProtoLog.e(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logV$4(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTasksController", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW$3(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTasksController", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static /* synthetic */ boolean moveTaskToDefaultDeskAndActivate$default(DesktopTasksController desktopTasksController, int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, int i2) {
        RemoteTransition remoteTransition2 = remoteTransition;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if ((i2 & 8) != 0) {
            remoteTransition2 = null;
        }
        return desktopTasksController.moveTaskToDefaultDeskAndActivate(i, windowContainerTransaction, desktopModeTransitionSource, remoteTransition2, (i2 & 16) != 0 ? null : iMoveToDesktopCallback);
    }

    public static void moveTaskToDesk$default(DesktopTasksController desktopTasksController, int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, int i4) {
        if ((i4 & 4) != 0) {
            i3 = desktopTasksController.shellController.mUserId;
        }
        int i5 = i3;
        if ((i4 & 8) != 0) {
            windowContainerTransaction = new WindowContainerTransaction();
        }
        desktopTasksController.moveTaskToDesk(i, i2, i5, windowContainerTransaction, desktopModeTransitionSource, null, null);
    }

    public static void moveTaskToFront$default(DesktopTasksController desktopTasksController, int i, int i2, RemoteTransition remoteTransition, DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason, int i3) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.mUserId;
        }
        if ((i3 & 4) != 0) {
            remoteTransition = null;
        }
        desktopTasksController.moveTaskToFront(i, i2, remoteTransition, desktopModeEventLogger$Companion$UnminimizeReason);
    }

    public static Function1 performDesktopExitCleanUp$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, boolean z, Integer num2, boolean z2, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason, int i3) {
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1;
        boolean z3 = (i3 & 64) != 0 ? true : z2;
        boolean z4 = (i3 & 128) == 0;
        boolean z5 = (i3 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) == 0;
        DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider = desktopTasksController.desktopWallpaperActivityTokenProvider;
        DesktopState desktopState = desktopTasksController.desktopState;
        logV$4("performDesktopExitCleanUp deskId=%d displayId=%d userId=%d willExitDesktop=%b removingLastTaskId=%d shouldEndUpAtHome=%b skipWallpaperAndHomeOrdering=%b skipUpdatingExitDesktopListener=%b exitReason=%s", num, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), num2, Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5), desktopModeEventLogger$Companion$ExitReason);
        if (!z) {
            return null;
        }
        if (!z5 && !desktopState.enableMultipleDesktops() && (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 = desktopTasksController.desktopModeEnterExitTransitionListener) != null) {
            desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1.onExitDesktopModeTransitionStarted(z3);
        }
        if ((!z4 || !DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) && !desktopState.getShouldShowHomeBehindDesktop()) {
            if (DesktopModeFlags.ENABLE_DESKTOP_WALLPAPER_ACTIVITY_FOR_SYSTEM_USER.isTrue()) {
                WindowContainerToken token = desktopWallpaperActivityTokenProvider.getToken(i);
                if (token != null) {
                    logV$4("moveWallpaperActivityToBack", new Object[0]);
                    windowContainerTransaction.reorder(token, false);
                }
            } else {
                WindowContainerToken token2 = desktopWallpaperActivityTokenProvider.getToken(i);
                if (token2 != null) {
                    logV$4("removeWallpaperTask", new Object[0]);
                    windowContainerTransaction.removeTask(token2);
                }
            }
            if (z3) {
                logV$4("addLaunchHomePendingIntent displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
                desktopTasksController.homeIntentProvider.addLaunchHomePendingIntent(windowContainerTransaction, i, Integer.valueOf(i2));
            }
        }
        return (!DesktopExperienceFlags.ENABLE_REMOVE_DESK_ON_LAST_TASK_REMOVAL.isTrue() || num2 == null || DesktopFirstUtilsKt.isDisplayDesktopFirst(desktopTasksController.rootTaskDisplayAreaOrganizer, i)) ? desktopTasksController.addDeskDeactivationChanges(windowContainerTransaction, num, i2, i, false, desktopModeEventLogger$Companion$ExitReason) : desktopTasksController.addDeskRemovalChanges(windowContainerTransaction, num, i, i2, num2, desktopModeEventLogger$Companion$ExitReason);
    }

    public static void removeAllDesks$default(DesktopTasksController desktopTasksController, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        int i = desktopTasksController.shellController.mUserId;
        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i);
        Set allDeskIds = profile.getAllDeskIds();
        logV$4("removeAllDesks userId=%d reason=%s deskIds=%s", Integer.valueOf(i), desktopModeEventLogger$Companion$ExitReason, allDeskIds);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        ArrayList arrayList = new ArrayList();
        Iterator it = allDeskIds.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int displayForDesk = profile.desktopData.getDisplayForDesk(iIntValue);
            Integer numValueOf = Integer.valueOf(iIntValue);
            DesktopTasksController desktopTasksController2 = desktopTasksController;
            DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason2 = desktopModeEventLogger$Companion$ExitReason;
            DesktopTasksController$$ExternalSyntheticLambda13 desktopTasksController$$ExternalSyntheticLambda13AddDeskRemovalChanges = desktopTasksController2.addDeskRemovalChanges(windowContainerTransaction, numValueOf, displayForDesk, i, null, desktopModeEventLogger$Companion$ExitReason2);
            if (desktopTasksController$$ExternalSyntheticLambda13AddDeskRemovalChanges != null) {
                arrayList.add(desktopTasksController$$ExternalSyntheticLambda13AddDeskRemovalChanges);
            }
            desktopTasksController = desktopTasksController2;
            desktopModeEventLogger$Companion$ExitReason = desktopModeEventLogger$Companion$ExitReason2;
        }
        DesktopTasksController desktopTasksController3 = desktopTasksController;
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || !windowContainerTransaction.isEmpty()) {
            IBinder iBinderStartTransition = desktopTasksController3.transitions.startTransition(2, windowContainerTransaction, null);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                iBinderStartTransition.getClass();
                ((Function1) obj).invoke(iBinderStartTransition);
            }
        }
    }

    public static void removeDesk$default(DesktopTasksController desktopTasksController, int i, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        int i2 = desktopTasksController.shellController.mUserId;
        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i2);
        if (profile.getAllDeskIds().contains(Integer.valueOf(i))) {
            desktopTasksController.removeDesk(profile.desktopData.getDisplayForDesk(i), i, i2, desktopModeEventLogger$Companion$ExitReason);
        } else {
            logW$3("Request to remove desk=%d but desk not found for user=%d", Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public static /* synthetic */ void startLaunchTransition$default(DesktopTasksController desktopTasksController, int i, WindowContainerTransaction windowContainerTransaction, Integer num, RemoteTransition remoteTransition, Integer num2, int i2, int i3, DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason, DragEvent dragEvent, int i4) {
        if ((i4 & 8) != 0) {
            remoteTransition = null;
        }
        if ((i4 & 128) != 0) {
            desktopModeEventLogger$Companion$UnminimizeReason = DesktopModeEventLogger$Companion$UnminimizeReason.UNKNOWN;
        }
        if ((i4 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
            dragEvent = null;
        }
        desktopTasksController.startLaunchTransition(i, windowContainerTransaction, num, remoteTransition, num2, i2, i3, desktopModeEventLogger$Companion$UnminimizeReason, dragEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void activateDesk(int r18, int r19, android.window.RemoteTransition r20, java.lang.Integer r21, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason r22) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.activateDesk(int, int, android.window.RemoteTransition, java.lang.Integer, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason):void");
    }

    public final Integer addAndGetMinimizeChanges(int i, WindowContainerTransaction windowContainerTransaction, Integer num, boolean z) {
        DesktopTasksLimiter desktopTasksLimiter;
        if (DesktopExperienceFlags.ENABLE_DESKTOP_TASK_LIMIT_SEPARATE_TRANSITION.isTrue() || (desktopTasksLimiter = (DesktopTasksLimiter) this.desktopTasksLimiter.orElse(null)) == null) {
            return null;
        }
        if (num != null && z) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        DesktopTasksLimiter.logV("addAndGetMinimizeTaskChanges, newFrontTask=%d", num);
        Integer taskIdToMinimize = desktopTasksLimiter.getTaskIdToMinimize(desktopTasksLimiter.desktopUserRepositories.getCurrent().getExpandedTasksIdsInDeskOrdered(i), num, z);
        if (taskIdToMinimize != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = desktopTasksLimiter.shellTaskOrganizer.getRunningTaskInfo(taskIdToMinimize.intValue());
            if (runningTaskInfo != null) {
                if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                    ((RootTaskDesksOrganizer) desktopTasksLimiter.desksOrganizer).minimizeTask(i, runningTaskInfo, windowContainerTransaction);
                    return taskIdToMinimize;
                }
                windowContainerTransaction.reorder(runningTaskInfo.token, false).getClass();
            }
        }
        return taskIdToMinimize;
    }

    public final Function1 addDeskActivationWithMovingTaskChanges(int i, WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, DesktopModeTransitionSource desktopModeTransitionSource) {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason;
        int i2 = runningTaskInfo.userId;
        switch (desktopModeTransitionSource.ordinal()) {
            case 0:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.ADB_COMMAND;
                break;
            case 1:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_DRAG;
                break;
            case 2:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.OVERVIEW_TASK_MENU;
                break;
            case 3:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_MENU_BUTTON;
                break;
            case 4:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                break;
            case 5:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.RECENTS;
                break;
            case 6:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.TASKBAR_ICON;
                break;
            default:
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
                break;
        }
        Function1 function1AddDeskActivationChanges$default = addDeskActivationChanges$default(this, i, windowContainerTransaction, runningTaskInfo, i2, 0, desktopModeEventLogger$Companion$EnterReason, false, 360);
        addMoveToDeskTaskChanges(i, runningTaskInfo, windowContainerTransaction);
        return function1AddDeskActivationChanges$default;
    }

    public final DesktopTasksController$$ExternalSyntheticLambda8 addDeskDeactivationChanges(WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, boolean z, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || num == null) {
            return null;
        }
        ((RootTaskDesksOrganizer) this.desksOrganizer).deactivateDesk(windowContainerTransaction, num.intValue(), false);
        DesktopTasksController$$ExternalSyntheticLambda8 desktopTasksController$$ExternalSyntheticLambda8 = new DesktopTasksController$$ExternalSyntheticLambda8();
        desktopTasksController$$ExternalSyntheticLambda8.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda8.f$1 = i;
        desktopTasksController$$ExternalSyntheticLambda8.f$2 = num;
        desktopTasksController$$ExternalSyntheticLambda8.f$3 = i2;
        desktopTasksController$$ExternalSyntheticLambda8.f$4 = z;
        desktopTasksController$$ExternalSyntheticLambda8.f$5 = desktopModeEventLogger$Companion$ExitReason;
        VarHandle.storeStoreFence();
        return desktopTasksController$$ExternalSyntheticLambda8;
    }

    public final DesktopTasksController$$ExternalSyntheticLambda13 addDeskRemovalChanges(WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, Integer num2, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        Set setRemoveDesk;
        if (num == null) {
            return null;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            setRemoveDesk = profile.getActiveTaskIdsInDesk(num.intValue());
            if (DesktopExperienceFlags.ENABLE_REMOVE_DESK_ON_LAST_TASK_REMOVAL.isTrue()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : setRemoveDesk) {
                    int iIntValue = ((Number) obj).intValue();
                    if (num2 == null || iIntValue != num2.intValue()) {
                        arrayList.add(obj);
                    }
                }
                setRemoveDesk = CollectionsKt.toSet(arrayList);
            }
        } else {
            setRemoveDesk = profile.removeDesk(num.intValue(), true);
        }
        Iterator it = setRemoveDesk.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue2);
            if (runningTaskInfo != null) {
                windowContainerTransaction.removeTask(runningTaskInfo.token);
            } else {
                RecentTasksController recentTasksController = this.recentTasksController;
                if (recentTasksController != null) {
                    recentTasksController.mActivityTaskManager.removeTask(iIntValue2);
                }
            }
        }
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            return null;
        }
        ((RootTaskDesksOrganizer) this.desksOrganizer).removeDesk(num.intValue(), i2, windowContainerTransaction);
        DesktopTasksController$$ExternalSyntheticLambda13 desktopTasksController$$ExternalSyntheticLambda13 = new DesktopTasksController$$ExternalSyntheticLambda13(0);
        desktopTasksController$$ExternalSyntheticLambda13.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda13.f$1 = i2;
        desktopTasksController$$ExternalSyntheticLambda13.f$2 = i;
        desktopTasksController$$ExternalSyntheticLambda13.f$3 = num;
        desktopTasksController$$ExternalSyntheticLambda13.f$4 = setRemoveDesk;
        desktopTasksController$$ExternalSyntheticLambda13.f$5 = desktopModeEventLogger$Companion$ExitReason;
        VarHandle.storeStoreFence();
        return desktopTasksController$$ExternalSyntheticLambda13;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addMoveTaskToFrontChanges(android.window.WindowContainerTransaction r5, java.lang.Integer r6, android.app.ActivityManager.RunningTaskInfo r7) {
        /*
            r4 = this;
            int r0 = r7.taskId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r6}
            java.lang.String r1 = "addMoveTaskToFrontChanges taskId=%s deskId=%s"
            logV$4(r1, r0)
            com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel r0 = r4.snapEventHandler
            if (r0 != 0) goto L14
            r0 = 0
        L14:
            com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel r0 = r0.mDesktopTilingDecorViewModel
            r0.getClass()
            int r1 = r7.displayId
            com.android.wm.shell.desktopmode.DesktopUserRepositories r2 = r0.desktopUserRepositories
            com.android.wm.shell.desktopmode.data.DesktopRepository r2 = r2.getCurrent()
            java.lang.Integer r1 = r2.getActiveDeskId(r1)
            r2 = 1
            if (r1 == 0) goto L47
            int r1 = r1.intValue()
            android.util.SparseArray r3 = r0.tilingHandlerByUserAndDeskId
            int r0 = r0.currentUserId
            java.lang.Object r0 = r3.get(r0)
            android.util.SparseArray r0 = (android.util.SparseArray) r0
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.get(r1)
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration r0 = (com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration) r0
            if (r0 == 0) goto L47
            int r1 = r7.taskId
            boolean r0 = r0.moveTiledPairToFront(r1, r2)
            goto L48
        L47:
            r0 = 0
        L48:
            if (r0 == 0) goto L4b
            return
        L4b:
            if (r6 == 0) goto L62
            android.window.DesktopExperienceFlags r0 = android.window.DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND
            boolean r0 = r0.isTrue()
            if (r0 != 0) goto L56
            goto L62
        L56:
            com.android.wm.shell.desktopmode.multidesks.DesksOrganizer r4 = r4.desksOrganizer
            int r6 = r6.intValue()
            com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer r4 = (com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer) r4
            r4.reorderTaskToFront(r6, r7, r5)
            return
        L62:
            android.window.WindowContainerToken r4 = r7.token
            android.window.WindowContainerTransaction r4 = r5.reorder(r4, r2, r2)
            r4.getClass()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.addMoveTaskToFrontChanges(android.window.WindowContainerTransaction, java.lang.Integer, android.app.ActivityManager$RunningTaskInfo):void");
    }

    public final void addMoveToDeskTaskChanges(int i, ActivityManager.RunningTaskInfo runningTaskInfo, WindowContainerTransaction windowContainerTransaction) {
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        int displayForDesk = profile.desktopData.getDisplayForDesk(i);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(displayForDesk);
        if (displayLayout == null) {
            return;
        }
        logV$4("addMoveToDeskTaskChanges taskId=%d deskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i), Integer.valueOf(displayForDesk));
        Rect inheritedExistingTaskBounds = DesktopModeUtils.getInheritedExistingTaskBounds(profile, this.shellTaskOrganizer, runningTaskInfo, i);
        if (inheritedExistingTaskBounds != null) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, inheritedExistingTaskBounds);
        } else {
            windowContainerTransaction.setBounds(runningTaskInfo.token, getInitialBounds(displayLayout, runningTaskInfo, i));
        }
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            ((RootTaskDesksOrganizer) this.desksOrganizer).moveTaskToDesk(windowContainerTransaction, i, runningTaskInfo, false);
        } else {
            DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(displayForDesk);
            displayAreaInfo.getClass();
            windowContainerTransaction.setWindowingMode(runningTaskInfo.token, displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5 ? 0 : 5);
            windowContainerTransaction.reorder(runningTaskInfo.token, true).getClass();
        }
        DesktopConfigImpl desktopConfigImpl = (DesktopConfigImpl) this.desktopConfig;
        if (desktopConfigImpl.useDesktopOverrideDensity) {
            windowContainerTransaction.setDensityDpi(runningTaskInfo.token, desktopConfigImpl.desktopDensityOverride);
        }
    }

    public final DesktopTasksController$$ExternalSyntheticLambda17 addOnDisplayDisconnectChanges(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        logD$4(TextFieldBuffer$$ExternalSyntheticOutline0.m("addOnDisplayDisconnectChanges: disconnectedDisplayId=", i, i2, ", destinationDisplayId="), new Object[0]);
        ArrayList arrayList = new ArrayList();
        DesktopDisplayEventHandler desktopDisplayEventHandler = this.preserveDisplayRequestHandler;
        if (desktopDisplayEventHandler != null) {
            DesktopDisplayEventHandler.logV$2("requestPreserveDisplay displayId=%d", Integer.valueOf(i));
            String str = (String) desktopDisplayEventHandler.uniqueIdByDisplayId.get(Integer.valueOf(i));
            if (str != null) {
                DesktopRepository current = desktopDisplayEventHandler.desktopUserRepositories.getCurrent();
                DesktopRepository.MultiDesktopData multiDesktopData = current.desktopData;
                DesktopRepository.logD("preserveDisplay for displayId=%d, uniqueId=%s", Integer.valueOf(i), str);
                if (current.preservedDisplaysByUniqueId.containsKey(str) && DesktopExperienceFlags.ENABLE_EXTERNAL_DISPLAY_PERSISTENCE_BUGFIX.isTrue()) {
                    DesktopRepository.logD("Display already preserved; aborting.", new Object[0]);
                } else {
                    List orderedDesks = multiDesktopData.getOrderedDesks(i);
                    if (orderedDesks == null || !orderedDesks.isEmpty()) {
                        Iterator it = orderedDesks.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (!((Desk) it.next()).activeTasks.isEmpty()) {
                                DesktopDisplay desktopDisplay = new DesktopDisplay(-1);
                                Set set = desktopDisplay.orderedDesks;
                                Iterator it2 = orderedDesks.iterator();
                                while (it2.hasNext()) {
                                    set.add(((Desk) it2.next()).deepCopy());
                                }
                                Desk activeDesk = multiDesktopData.getActiveDesk(i);
                                desktopDisplay.activeDeskId = activeDesk != null ? Integer.valueOf(activeDesk.deskId) : null;
                                current.preservedDisplaysByUniqueId.put(str, desktopDisplay);
                            }
                        }
                    }
                }
            }
        }
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(i2);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i2);
        if (displayLayout == null) {
            logE$2(SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "addOnDisplayDisconnectChanges: no display layout found for destinationDisplayId="), new Object[0]);
        }
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
        SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator = SparseArrayKt.valueIterator((desktopModeWindowDecorViewModel != null ? desktopModeWindowDecorViewModel : null).mDesktopTilingDecorViewModel.tilingHandlerByUserAndDeskId);
        while (anonymousClass1ValueIterator.hasNext()) {
            SparseArray sparseArray = (SparseArray) anonymousClass1ValueIterator.next();
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            while (true) {
                if (!(i3 < sparseArray.size())) {
                    break;
                }
                int i4 = i3 + 1;
                int iKeyAt = sparseArray.keyAt(i3);
                DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) sparseArray.get(iKeyAt);
                if (i == desktopTilingWindowDecoration.displayId) {
                    desktopTilingWindowDecoration.resetTilingSession(true);
                    arrayList2.add(Integer.valueOf(iKeyAt));
                }
                i3 = i4;
            }
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                sparseArray.remove(((Number) obj).intValue());
            }
        }
        logV$4("removeHomeTask in displayId=%d", Integer.valueOf(i));
        ActivityManager.RunningTaskInfo homeTask = getHomeTask(i);
        if (homeTask != null) {
            windowContainerTransaction.removeRootTask(homeTask.getToken());
        }
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        DesktopTasksController$$ExternalSyntheticLambda0 desktopTasksController$$ExternalSyntheticLambda0 = new DesktopTasksController$$ExternalSyntheticLambda0(2);
        desktopTasksController$$ExternalSyntheticLambda0.f$2 = i;
        desktopTasksController$$ExternalSyntheticLambda0.f$4 = zIsDesktopModeSupportedOnDisplay;
        desktopTasksController$$ExternalSyntheticLambda0.f$1 = this;
        desktopTasksController$$ExternalSyntheticLambda0.f$5 = windowContainerTransaction;
        desktopTasksController$$ExternalSyntheticLambda0.f$0 = arrayList;
        desktopTasksController$$ExternalSyntheticLambda0.f$6 = i2;
        desktopTasksController$$ExternalSyntheticLambda0.f$3 = displayLayout;
        VarHandle.storeStoreFence();
        desktopUserRepositories.forAllRepositories(desktopTasksController$$ExternalSyntheticLambda0);
        DesktopTasksController$$ExternalSyntheticLambda17 desktopTasksController$$ExternalSyntheticLambda17 = new DesktopTasksController$$ExternalSyntheticLambda17(1);
        desktopTasksController$$ExternalSyntheticLambda17.f$0 = arrayList;
        VarHandle.storeStoreFence();
        return desktopTasksController$$ExternalSyntheticLambda17;
    }

    public final void addPendingAppLaunchTransition(IBinder iBinder, int i, Integer num, Integer num2) {
        if (DesktopModeFlags.ENABLE_DESKTOP_APP_LAUNCH_TRANSITIONS_BUGFIX.isTrue()) {
            DesktopMixedTransitionHandler desktopMixedTransitionHandler = this.desktopMixedTransitionHandler;
            desktopMixedTransitionHandler.pendingMixedTransitions.add(new DesktopMixedTransitionHandler.PendingMixedTransition.Launch(iBinder, Integer.valueOf(i), num, num2, null, null));
        }
    }

    public final void addPendingMinimizeTransition(IBinder iBinder, int i) {
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = DesktopModeEventLogger$Companion$MinimizeReason.TASK_LIMIT;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        Optional optional = this.desktopTasksLimiter;
        C08581 c08581 = new C08581(0);
        c08581.$transition = iBinder;
        c08581.$taskToMinimize = runningTaskInfo;
        c08581.$taskIdToMinimize = i;
        VarHandle.storeStoreFence();
        optional.ifPresent(c08581);
    }

    public final void addPendingTaskLimitTransition(IBinder iBinder, int i, Integer num) {
        if (DesktopExperienceFlags.ENABLE_DESKTOP_TASK_LIMIT_SEPARATE_TRANSITION.isTrue()) {
            Optional optional = this.desktopTasksLimiter;
            C08581 c08581 = new C08581(4);
            c08581.$transition = iBinder;
            c08581.$taskIdToMinimize = i;
            c08581.$taskToMinimize = num;
            VarHandle.storeStoreFence();
            optional.ifPresent(c08581);
        }
    }

    public final void applyFreeformDisplayChange(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, DisplayLayout displayLayout, DisplayLayout displayLayout2, DesktopTaskTilingState desktopTaskTilingState, int i, Rect rect) {
        int i2;
        double d;
        Rect rectCalculateMaximizeBounds;
        Rect dividerBounds;
        Rect dividerBounds2;
        if (displayLayout2 == null || displayLayout == null) {
            return;
        }
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        double d2 = ((double) displayLayout.mDensityDpi) / ((double) displayLayout2.mDensityDpi);
        double dWidth = ((double) bounds.width()) * d2;
        double dHeight = ((double) bounds.height()) * d2;
        int iWidth = displayLayout2.mWidth - bounds.width();
        int iHeight = displayLayout2.mHeight - bounds.height();
        double d3 = ((double) displayLayout.mWidth) - dWidth;
        double d4 = ((double) displayLayout.mHeight) - dHeight;
        if (iWidth != 0) {
            d = (((double) bounds.left) * d3) / ((double) iWidth);
            i2 = 2;
        } else {
            i2 = 2;
            d = d3 / ((double) 2);
        }
        double d5 = d;
        double d6 = iHeight != 0 ? (((double) bounds.top) * d4) / ((double) iHeight) : d4 / ((double) i2);
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        displayLayout2.getStableBounds(rect2);
        displayLayout.getStableBounds(rect3);
        if (desktopTaskTilingState == DesktopTaskTilingState.LEFT) {
            if (rect == null) {
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
                dividerBounds2 = (desktopModeWindowDecorViewModel != null ? desktopModeWindowDecorViewModel : null).getDividerBounds(i);
            } else {
                dividerBounds2 = rect;
            }
            rectCalculateMaximizeBounds = new Rect(rect3.left, rect3.top, dividerBounds2.left, rect3.bottom);
        } else if (desktopTaskTilingState == DesktopTaskTilingState.RIGHT) {
            if (rect == null) {
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel2 = this.snapEventHandler;
                dividerBounds = (desktopModeWindowDecorViewModel2 != null ? desktopModeWindowDecorViewModel2 : null).getDividerBounds(i);
            } else {
                dividerBounds = rect;
            }
            rectCalculateMaximizeBounds = new Rect(dividerBounds.right, rect3.top, rect3.right, rect3.bottom);
        } else if (d3 < 0.0d || d4 < 0.0d || (bounds.width() >= rect2.width() && bounds.height() >= rect2.height())) {
            rectCalculateMaximizeBounds = DesktopModeUtils.calculateMaximizeBounds(runningTaskInfo, displayLayout);
        } else {
            rectCalculateMaximizeBounds = new Rect(0, 0, (int) dWidth, (int) dHeight);
            rectCalculateMaximizeBounds.offsetTo((int) RangesKt.coerceIn(d5, 0.0d, d3), (int) RangesKt.coerceIn(d6, 0.0d, d4));
        }
        windowContainerTransaction.setBounds(runningTaskInfo.token, rectCalculateMaximizeBounds);
    }

    public final Integer closeTopTransparentFullscreenTask(WindowContainerTransaction windowContainerTransaction, int i, Integer num, int i2) {
        if (DesktopExperienceFlags.FORCE_CLOSE_TOP_TRANSPARENT_FULLSCREEN_TASK.isTrue()) {
            DesktopRepository profile = this.userRepositories.getProfile(i2);
            Desk desk = profile.desktopData.getDesk(i);
            TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = desk != null ? desk.topTransparentFullscreenTaskData : null;
            if (topTransparentFullscreenTaskData != null) {
                int i3 = topTransparentFullscreenTaskData.taskId;
                if (num == null || i3 != num.intValue()) {
                    logD$4("closeTopTransparentFullscreenTask: taskId=%d, deskId=%d", Integer.valueOf(i3), Integer.valueOf(i));
                    windowContainerTransaction.removeTask(topTransparentFullscreenTaskData.token);
                    return Integer.valueOf(i3);
                }
                logD$4("closeTopTransparentFullscreenTask: task relaunching as freeform, not closing, taskId=%d, deskId=%d", Integer.valueOf(i3), Integer.valueOf(i));
                profile.clearTopTransparentFullscreenTaskData(i);
                return null;
            }
        }
        return null;
    }

    public final void createDeskRoot(int i, int i2, Function1 function1) {
        Object obj = null;
        if (i == -1) {
            logW$3("createDesk attempt with invalid displayId", Integer.valueOf(i));
            function1.invoke(null);
            return;
        }
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            logD$4("createDesk reusing displayId=%d for single-desk", Integer.valueOf(i));
            function1.invoke(Integer.valueOf(i));
            return;
        }
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue() && UserManager.isHeadlessSystemUserMode() && i2 == 0) {
            logW$3("createDesk ignoring attempt for system user", new Object[0]);
            function1.invoke(null);
            return;
        }
        DesksOrganizer desksOrganizer = this.desksOrganizer;
        C08591 c08591 = new C08591();
        c08591.this$0 = this;
        c08591.$displayId = i;
        c08591.$userId = i2;
        c08591.$onResult = function1;
        VarHandle.storeStoreFence();
        RootTaskDesksOrganizer rootTaskDesksOrganizer = (RootTaskDesksOrganizer) desksOrganizer;
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2)};
        rootTaskDesksOrganizer.getClass();
        RootTaskDesksOrganizer.logV("createDesk in displayId=%d userId=%s", objArr);
        RootTaskDesksOrganizer.DeskRoot deskRootFirstUnassignedDesk = rootTaskDesksOrganizer.firstUnassignedDesk(i, i2);
        if (deskRootFirstUnassignedDesk != null) {
            deskRootFirstUnassignedDesk.users.add(Integer.valueOf(i2));
            c08591.onCreated(deskRootFirstUnassignedDesk.deskId);
            return;
        }
        Iterator it = rootTaskDesksOrganizer.createDeskRootRequests.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((RootTaskDesksOrganizer.CreateDeskRequest) next).userId == null) {
                obj = next;
                break;
            }
        }
        RootTaskDesksOrganizer.CreateDeskRequest createDeskRequest = (RootTaskDesksOrganizer.CreateDeskRequest) obj;
        if (createDeskRequest == null) {
            rootTaskDesksOrganizer.createDeskRoot(i, Integer.valueOf(i2), c08591);
            return;
        }
        rootTaskDesksOrganizer.createDeskRootRequests.remove(createDeskRequest);
        List list = rootTaskDesksOrganizer.createDeskRootRequests;
        Integer numValueOf = Integer.valueOf(i2);
        RootTaskDesksOrganizer$createDesk$1 rootTaskDesksOrganizer$createDesk$1 = new RootTaskDesksOrganizer$createDesk$1();
        rootTaskDesksOrganizer$createDesk$1.$unassignedRequest = createDeskRequest;
        rootTaskDesksOrganizer$createDesk$1.$callback = c08591;
        VarHandle.storeStoreFence();
        list.add(new RootTaskDesksOrganizer.CreateDeskRequest(createDeskRequest.displayId, numValueOf, rootTaskDesksOrganizer$createDesk$1));
    }

    public final Object createDeskSuspending(int i, int i2, boolean z, SuspendLambda suspendLambda) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
        DesktopTasksController$createDeskSuspending$2$1 desktopTasksController$createDeskSuspending$2$1 = new DesktopTasksController$createDeskSuspending$2$1(0);
        desktopTasksController$createDeskSuspending$2$1.$cont = safeContinuation;
        VarHandle.storeStoreFence();
        createDesk$default(this, i, i2, z, false, desktopTasksController$createDeskSuspending$2$1, 24);
        Object orThrow = safeContinuation.getOrThrow();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return orThrow;
    }

    public final ActivityOptions createNewWindowOptions(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        int i2;
        Rect initialBounds;
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        if (runningTaskInfo.isFreeform()) {
            i2 = 5;
        } else {
            if (runningTaskInfo.getWindowingMode() != 1 && !TaskInfoKt.isMultiWindow(runningTaskInfo)) {
                throw new IllegalStateException(("Invalid windowing mode: " + runningTaskInfo.getWindowingMode()).toString());
            }
            i2 = 6;
        }
        if (i2 == 5) {
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(runningTaskInfo.displayId);
            initialBounds = displayLayout != null ? getInitialBounds(displayLayout, runningTaskInfo, i) : null;
        } else {
            if (i2 != 6) {
                throw new IllegalStateException(("Invalid windowing mode: " + i2).toString());
            }
            initialBounds = new Rect();
        }
        int displayForDesk = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() ? profile.desktopData.getDisplayForDesk(i) : 0;
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(i2);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsMakeBasic.setLaunchBounds(initialBounds);
        activityOptionsMakeBasic.setLaunchDisplayId(displayForDesk);
        return activityOptionsMakeBasic;
    }

    public final boolean doesAnyTaskRequireTaskbarRounding(int i, int i2, Integer num) {
        List expandedTasksOrdered = this.userRepositories.getProfile(i2).getExpandedTasksOrdered(i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : expandedTasksOrdered) {
            int iIntValue = ((Number) obj).intValue();
            if (num == null || iIntValue != num.intValue()) {
                arrayList.add(obj);
            }
        }
        boolean z = false;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj2 = arrayList.get(i3);
                i3++;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(((Number) obj2).intValue());
                if (runningTaskInfo == null) {
                    return false;
                }
                logD$4("taskInfo = %s", runningTaskInfo);
                if (doesTaskRequireTaskbarRounding(i, runningTaskInfo.configuration.windowConfiguration.getBounds())) {
                    z = true;
                    break;
                }
            }
        }
        logD$4("doesAnyTaskRequireTaskbarRounding = %s", Boolean.valueOf(z));
        return z;
    }

    public final boolean doesTaskRequireTaskbarRounding(int i, Rect rect) {
        boolean zAreEqual;
        boolean z = getSnapBounds(i, SnapPosition.LEFT).equals(rect) || getSnapBounds(i, SnapPosition.RIGHT).equals(rect);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout == null) {
            zAreEqual = false;
        } else {
            Rect rect2 = new Rect();
            displayLayout.getStableBounds(rect2);
            float f = DesktopModeUtils.DESKTOP_MODE_INITIAL_BOUNDS_SCALE;
            zAreEqual = Intrinsics.areEqual(rect, rect2);
        }
        logD$4("isTaskSnappedToHalfScreen(taskInfo) = %s", Boolean.valueOf(z));
        logD$4("isMaximizedToStableBoundsEdges(taskInfo, stableBounds) = %s", Boolean.valueOf(zAreEqual));
        return z || zAreEqual;
    }

    public final void exitSplitIfApplicable(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        if (splitScreenController.isTaskInSplitScreen$1(runningTaskInfo.taskId)) {
            SplitScreenController splitScreenController2 = this.splitScreenController;
            SplitScreenController splitScreenController3 = splitScreenController2 == null ? null : splitScreenController2;
            if (splitScreenController2 == null) {
                splitScreenController2 = null;
            }
            splitScreenController3.prepareExitSplitScreen(splitScreenController2.getStageOfTask(runningTaskInfo.taskId), 12, windowContainerTransaction);
            SplitScreenController splitScreenController4 = this.splitScreenController;
            StageCoordinator transitionHandler = (splitScreenController4 != null ? splitScreenController4 : null).getTransitionHandler();
            if (transitionHandler != null) {
                transitionHandler.setSplitsVisible(false);
            }
        }
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.context;
    }

    public final int getDisplayIdForTaskOrDefault(TaskInfo taskInfo) {
        Integer numValueOf;
        int i;
        DesktopState desktopState = this.desktopState;
        if (taskInfo != null && (i = taskInfo.displayId) != -1 && desktopState.isDesktopModeSupportedOnDisplay(i)) {
            return taskInfo.displayId;
        }
        int globallyFocusedDisplayId = this.focusTransitionObserver.getGloballyFocusedDisplayId();
        if (globallyFocusedDisplayId != -1 && desktopState.isDesktopModeSupportedOnDisplay(globallyFocusedDisplayId)) {
            return globallyFocusedDisplayId;
        }
        int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
        int length = displayIds.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                numValueOf = null;
                break;
            }
            int i3 = displayIds[i2];
            if (desktopState.isDesktopModeSupportedOnDisplay(i3)) {
                numValueOf = Integer.valueOf(i3);
                break;
            }
            i2++;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final ActivityManager.RunningTaskInfo getFocusedDesktopTask(int i, int i2) {
        ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
        int i3 = 0;
        Object obj = null;
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || !DesktopExperienceFlags.EXCLUDE_DESK_ROOTS_FROM_DESKTOP_TASKS.isTrue()) {
            ArrayList runningTasks = shellTaskOrganizer.getRunningTasks(i);
            int size = runningTasks.size();
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj2 = runningTasks.get(i3);
                i3++;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj2;
                if (runningTaskInfo.isFocused && runningTaskInfo.getWindowingMode() == 5) {
                    obj = obj2;
                    break;
                }
            }
            return (ActivityManager.RunningTaskInfo) obj;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer activeDeskId = profile.getActiveDeskId(i);
        if (activeDeskId == null) {
            return null;
        }
        int iIntValue = activeDeskId.intValue();
        ArrayList runningTasks2 = shellTaskOrganizer.getRunningTasks(i);
        int size2 = runningTasks2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                break;
            }
            Object obj3 = runningTasks2.get(i4);
            i4++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) obj3;
            if (runningTaskInfo2.isFocused) {
                int i5 = runningTaskInfo2.taskId;
                Desk desk = profile.desktopData.getDesk(iIntValue);
                if (desk == null ? false : desk.activeTasks.contains(Integer.valueOf(i5))) {
                    obj = obj3;
                    break;
                }
            }
        }
        return (ActivityManager.RunningTaskInfo) obj;
    }

    public final List getFocusedNonDesktopTasks(int i, int i2) {
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        ArrayList runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        ArrayList arrayList = new ArrayList();
        int size = runningTasks.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = runningTasks.get(i3);
            i3++;
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
            boolean z = runningTaskInfo.isFocused;
            boolean z2 = !DesktopExperienceFlags.EXCLUDE_DESK_ROOTS_FROM_DESKTOP_TASKS.isTrue() ? !(runningTaskInfo.getWindowingMode() == 1 || runningTaskInfo.getWindowingMode() == 6) : profile.isActiveTask(runningTaskInfo.taskId) || profile.getAllDeskIds().contains(Integer.valueOf(runningTaskInfo.taskId));
            boolean z3 = runningTaskInfo.getActivityType() == 2;
            if (z && z2 && !z3) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ActivityManager.RunningTaskInfo getHomeTask(int i) {
        Object obj;
        ArrayList runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        int size = runningTasks.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = runningTasks.get(i2);
            i2++;
            if (((ActivityManager.RunningTaskInfo) obj).getActivityType() == 2) {
                break;
            }
        }
        return (ActivityManager.RunningTaskInfo) obj;
    }

    public final Rect getInitialBounds(DisplayLayout displayLayout, TaskInfo taskInfo, int i) {
        DisplayLayout displayLayout2;
        TaskInfo taskInfo2;
        Rect rectCalculateDefaultDesktopTaskBounds;
        int i2;
        int i3;
        ActivityInfo.WindowLayout windowLayout;
        DesktopRepository profile = this.userRepositories.getProfile(taskInfo.userId);
        boolean z = false;
        if (DesktopModeFlags.ENABLE_WINDOWING_DYNAMIC_INITIAL_BOUNDS.isTrue()) {
            Context displayContext = this.displayController.getDisplayContext(profile.desktopData.getDisplayForDesk(i));
            if (displayContext == null) {
                displayContext = this.context;
            }
            displayLayout2 = displayLayout;
            taskInfo2 = taskInfo;
            rectCalculateDefaultDesktopTaskBounds = DesktopModeUtils.calculateInitialBounds$default(displayLayout2, taskInfo2, 0.0f, this.desktopModeCompatPolicy.shouldExcludeCaptionFromAppBounds(taskInfo) ? SystemBarUtils.getDesktopViewAppHeaderHeightPx(displayContext) : 0, null, 20);
        } else {
            displayLayout2 = displayLayout;
            taskInfo2 = taskInfo;
            rectCalculateDefaultDesktopTaskBounds = DesktopModeUtils.calculateDefaultDesktopTaskBounds(displayLayout2);
        }
        if (!profile.isActiveTask(taskInfo2.taskId)) {
            Rect rect = new Rect();
            displayLayout2.getStableBoundsForDesktopMode(rect);
            ActivityInfo activityInfo = taskInfo2.topActivityInfo;
            if (activityInfo == null || (windowLayout = activityInfo.windowLayout) == null) {
                i2 = 0;
                i3 = 0;
            } else {
                int i4 = windowLayout.gravity;
                i3 = i4 & 7;
                i2 = i4 & 112;
            }
            if (i2 > 0 || i3 > 0) {
                DesktopModeCompatUtils.applyLayoutGravity(i2, i3, rectCalculateDefaultDesktopTaskBounds, rect);
                z = true;
            }
        }
        if (!DesktopModeFlags.ENABLE_CASCADING_WINDOWS.isTrue() || z) {
            return rectCalculateDefaultDesktopTaskBounds;
        }
        Rect rect2 = rectCalculateDefaultDesktopTaskBounds;
        DesktopModeUtils.cascadeWindow(this.context, this.recentTasksController, profile, this.shellTaskOrganizer, rect2, displayLayout2, i, new Rect());
        return rect2;
    }

    public final int getNextFocusedTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Object obj;
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(runningTaskInfo.displayId, runningTaskInfo.userId);
        if (orCreateDefaultDeskId == null) {
            return -1;
        }
        int iIntValue = orCreateDefaultDeskId.intValue();
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        List expandedTasksIdsInDeskOrdered = profile.getExpandedTasksIdsInDeskOrdered(iIntValue);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : expandedTasksIdsInDeskOrdered) {
            if (((Number) obj2).intValue() != runningTaskInfo.taskId) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (!profile.isClosingTask(((Number) obj).intValue())) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer getOrCreateDefaultDeskId(int r7, int r8) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.getOrCreateDefaultDeskId(int, int):java.lang.Integer");
    }

    public final DesktopModeVisualIndicator getOrCreateVisualIndicator(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, DesktopModeVisualIndicator.DragStartState dragStartState) {
        DesktopModeVisualIndicator.DragStartState dragStartState2;
        DisplayController displayController = this.displayController;
        DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
        if (desktopModeVisualIndicator != null) {
            dragStartState2 = dragStartState;
            if (desktopModeVisualIndicator.mDragStartState != dragStartState2) {
                Slog.e("DesktopTasksController", "Visual indicator from previous motion event was never released");
                releaseVisualIndicator();
            }
        } else {
            dragStartState2 = dragStartState;
        }
        DesktopModeVisualIndicator desktopModeVisualIndicator2 = this.visualIndicator;
        if (desktopModeVisualIndicator2 == null) {
            ShellExecutor shellExecutor = this.desktopExecutor;
            ShellExecutor shellExecutor2 = this.mainExecutor;
            SyncTransactionQueue syncTransactionQueue = this.syncQueue;
            Context displayContext = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() ? displayController.getDisplayContext(runningTaskInfo.displayId) : this.context;
            RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
            BubbleController bubbleController = (BubbleController) this.bubbleController.orElse(null);
            BubblePositioner bubblePositioner = bubbleController != null ? bubbleController.mBubblePositioner : null;
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
            if (desktopModeWindowDecorViewModel == null) {
                desktopModeWindowDecorViewModel = null;
            }
            DisplayLayout displayLayout = displayController.getDisplayLayout(runningTaskInfo.displayId);
            desktopModeVisualIndicator2 = new DesktopModeVisualIndicator(shellExecutor, shellExecutor2, syncTransactionQueue, runningTaskInfo, displayController, displayContext, surfaceControl, rootTaskDisplayAreaOrganizer, dragStartState2, bubblePositioner, desktopModeWindowDecorViewModel, false, SplitScreenUtils.isLeftRightSplit(runningTaskInfo.displayId, displayContext.getResources().getBoolean(R.bool.config_lockUiMode), true, displayLayout != null && displayLayout.mWidth > displayLayout.mHeight));
        }
        if (this.visualIndicator == null) {
            this.visualIndicator = desktopModeVisualIndicator2;
        }
        return desktopModeVisualIndicator2;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mainExecutor;
    }

    public final Rect getSnapBounds(int i, SnapPosition snapPosition) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        int iWidth = rect.width() / 2;
        int iOrdinal = snapPosition.ordinal();
        if (iOrdinal == 0) {
            int i2 = rect.right;
            return new Rect(i2 - iWidth, rect.top, i2, rect.bottom);
        }
        if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = rect.left;
        return new Rect(i3, rect.top, iWidth + i3, rect.bottom);
    }

    public final DesktopModeVisualIndicator getVisualIndicator() {
        return this.visualIndicator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bb A[PHI: r12
  0x01bb: PHI (r12v8 android.graphics.Rect) = (r12v3 android.graphics.Rect), (r12v2 android.graphics.Rect) binds: [B:96:0x021a, B:91:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020d  */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.window.WindowContainerTransaction handleFreeformTaskPlacement(android.app.ActivityManager.RunningTaskInfo r27, android.os.IBinder r28, int r29, java.lang.Integer r30, android.graphics.Rect r31, int r32, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason r33) {
        /*
            Method dump skipped, instruction units count: 808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.handleFreeformTaskPlacement(android.app.ActivityManager$RunningTaskInfo, android.os.IBinder, int, java.lang.Integer, android.graphics.Rect, int, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason):android.window.WindowContainerTransaction");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.window.WindowContainerTransaction handleRequest(android.os.IBinder r19, android.window.TransitionRequestInfo r20) {
        /*
            Method dump skipped, instruction units count: 1941
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.handleRequest(android.os.IBinder, android.window.TransitionRequestInfo):android.window.WindowContainerTransaction");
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
    public final void handleSnapResizingTaskOnDrag(ActivityManager.RunningTaskInfo runningTaskInfo, SnapPosition snapPosition, SurfaceControl surfaceControl, Rect rect, Rect rect2, MotionEvent motionEvent) {
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod;
        releaseVisualIndicator();
        int i = 2;
        if (runningTaskInfo.isResizeable || !DesktopModeFlags.DISABLE_NON_RESIZABLE_APP_SNAP_RESIZE.isTrue()) {
            DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = snapPosition == SnapPosition.LEFT ? DesktopModeEventLogger$Companion$ResizeTrigger.DRAG_LEFT : DesktopModeEventLogger$Companion$ResizeTrigger.DRAG_RIGHT;
            this.interactionJankMonitor.begin(surfaceControl, this.context, this.handler, 118, "drag_resizable");
            if (motionEvent == null) {
                desktopModeEventLogger$Companion$InputMethod = DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
            } else {
                int toolType = motionEvent.getToolType(motionEvent.findPointerIndex(motionEvent.getPointerId(0)));
                desktopModeEventLogger$Companion$InputMethod = toolType == 2 ? DesktopModeEventLogger$Companion$InputMethod.STYLUS : toolType == 3 ? DesktopModeEventLogger$Companion$InputMethod.MOUSE : (toolType == 1 && motionEvent.getSource() == 8194) ? DesktopModeEventLogger$Companion$InputMethod.TOUCHPAD : (toolType == 1 && motionEvent.getSource() == 4098) ? DesktopModeEventLogger$Companion$InputMethod.TOUCH : DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
            }
            snapToHalfScreen(runningTaskInfo, surfaceControl, rect, snapPosition, desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$InputMethod);
            return;
        }
        this.interactionJankMonitor.begin(surfaceControl, this.context, this.handler, 118, "drag_non_resizable");
        ReturnToDragStartAnimator returnToDragStartAnimator = this.returnToDragStartAnimator;
        int i2 = runningTaskInfo.taskId;
        DesktopTasksController$$ExternalSyntheticLambda9 desktopTasksController$$ExternalSyntheticLambda9 = new DesktopTasksController$$ExternalSyntheticLambda9(i);
        desktopTasksController$$ExternalSyntheticLambda9.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda9.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        returnToDragStartAnimator.start(i2, surfaceControl, rect, rect2, desktopTasksController$$ExternalSyntheticLambda9);
    }

    public final boolean isDesktopFirstLegacy(int i) {
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_BASED_DEFAULT_TO_DESKTOP_BUGFIX.isTrue()) {
            return DesktopFirstUtilsKt.isDisplayDesktopFirst(rootTaskDisplayAreaOrganizer, i);
        }
        if (this.desktopState.enterDesktopByDefaultOnFreeformDisplay()) {
            if (i != 0) {
                return true;
            }
            DisplayAreaInfo displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
            if (displayAreaInfo == null) {
                logW$3("isDesktopFirstLegacy cannot find DisplayAreaInfo for displayId=%d. This could happen when the display is a non-trusted virtual display.", Integer.valueOf(i));
                return false;
            }
            if (displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5) {
                return true;
            }
        }
        return false;
    }

    public final boolean isOnlyVisibleNonClosingTask(int i, int i2, int i3) {
        DesktopRepository profile = this.userRepositories.getProfile(i3);
        return DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue() ? profile.isOnlyVisibleNonClosingTask(i, i2) : profile.isOnlyVisibleNonClosingTask(i, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031 A[PHI: r0
  0x0031: PHI (r0v13 java.lang.String) = (r0v3 java.lang.String), (r0v6 java.lang.String), (r0v9 java.lang.String), (r0v14 java.lang.String) binds: [B:10:0x0016, B:15:0x0022, B:20:0x002e, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isPipAllowedInAppOps(android.app.ActivityManager.RunningTaskInfo r5) {
        /*
            r4 = this;
            android.content.ComponentName r0 = r5.baseActivity
            r1 = 0
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getPackageName()
            if (r0 != 0) goto L31
        Lb:
            android.content.ComponentName r0 = r5.topActivity
            r2 = 0
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.getPackageName()
            goto L16
        L15:
            r0 = r2
        L16:
            if (r0 != 0) goto L31
            android.content.ComponentName r0 = r5.origActivity
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getPackageName()
            goto L22
        L21:
            r0 = r2
        L22:
            if (r0 != 0) goto L31
            android.content.ComponentName r0 = r5.realActivity
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.getPackageName()
            goto L2e
        L2d:
            r0 = r2
        L2e:
            if (r0 != 0) goto L31
            goto L53
        L31:
            android.content.Context r2 = r4.context
            java.lang.String r3 = "appops"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.app.AppOpsManager r2 = (android.app.AppOpsManager) r2
            android.content.Context r4 = r4.context     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            int r3 = r5.userId     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfoAsUser(r0, r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            int r4 = r4.uid     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            r3 = 67
            int r4 = r2.checkOpNoThrow(r3, r4, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            if (r4 != 0) goto L53
            r4 = 1
            return r4
        L53:
            return r1
        L54:
            int r4 = r5.userId
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r4}
            java.lang.String r5 = "isPipAllowedInAppOps: Failed to find applicationInfo for packageName=%s and userId=%d"
            logW$3(r5, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.isPipAllowedInAppOps(android.app.ActivityManager$RunningTaskInfo):boolean");
    }

    public final DesktopTasksController$$ExternalSyntheticLambda2 minimizeMultiActivityPipTask(WindowContainerTransaction windowContainerTransaction, Integer num, ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD$4("minimizeMultiActivityPipTask taskId=%d deskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), num, Integer.valueOf(runningTaskInfo.displayId));
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            DesksOrganizer desksOrganizer = this.desksOrganizer;
            if (num == null) {
                throw new IllegalStateException("Expected non-null deskId");
            }
            ((RootTaskDesksOrganizer) desksOrganizer).minimizeTask(num.intValue(), runningTaskInfo, windowContainerTransaction);
        } else {
            windowContainerTransaction.reorder(runningTaskInfo.token, false).getClass();
        }
        DesktopTasksController$$ExternalSyntheticLambda2 desktopTasksController$$ExternalSyntheticLambda2 = new DesktopTasksController$$ExternalSyntheticLambda2(1);
        desktopTasksController$$ExternalSyntheticLambda2.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda2.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        return desktopTasksController$$ExternalSyntheticLambda2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void minimizeTask(android.app.ActivityManager.RunningTaskInfo r19, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$MinimizeReason r20) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.minimizeTask(android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$MinimizeReason):void");
    }

    public final void moveHomeTaskToTop(int i, WindowContainerTransaction windowContainerTransaction) {
        logV$4("moveHomeTaskToTop in displayId=%d", Integer.valueOf(i));
        ActivityManager.RunningTaskInfo homeTask = getHomeTask(i);
        if (homeTask != null) {
            windowContainerTransaction.reorder(homeTask.getToken(), true);
        }
    }

    public final boolean moveTaskToDefaultDeskAndActivate(int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback) {
        TaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            RecentTasksController recentTasksController = this.recentTasksController;
            runningTaskInfo = recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null;
        }
        if (runningTaskInfo == null) {
            logW$3("moveTaskToDefaultDeskAndActivate taskId=%d not found", Integer.valueOf(i));
            return false;
        }
        int displayIdForTaskOrDefault = getDisplayIdForTaskOrDefault(runningTaskInfo);
        int i2 = runningTaskInfo.userId;
        if (DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() && !this.desktopState.isDesktopModeSupportedOnDisplay(displayIdForTaskOrDefault) && desktopModeTransitionSource != DesktopModeTransitionSource.ADB_COMMAND && desktopModeTransitionSource != DesktopModeTransitionSource.OVERVIEW_TASK_MENU) {
            logW$3(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(displayIdForTaskOrDefault, "moveTaskToDefaultDeskAndActivate display=", " does not support desk"), new Object[0]);
            return false;
        }
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() && DesktopExperienceFlags.ENABLE_DEFAULT_DESK_WITHOUT_WARMUP_MIGRATION.isTrue()) {
            BuildersKt.launch$default(this.mainScope, null, null, new C08611(i, displayIdForTaskOrDefault, i2, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback, null), 3);
            return true;
        }
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(displayIdForTaskOrDefault, i2);
        if (orCreateDefaultDeskId != null) {
            return moveTaskToDesk(i, orCreateDefaultDeskId.intValue(), i2, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback);
        }
        return false;
    }

    public final boolean moveTaskToDesk(int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback) {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason;
        IBinder iBinderMoveToDesktop;
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1;
        IBinder iBinderMoveToDesktop2;
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12;
        OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver = this.overviewToDesktopTransitionObserver;
        RecentTasksController recentTasksController = this.recentTasksController;
        int i4 = this.toDesktopAnimationDurationMs;
        DesktopState desktopState = this.desktopState;
        EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler = this.enterDesktopTaskTransitionHandler;
        Transitions transitions = this.transitions;
        ShellExecutor shellExecutor = this.mainExecutor;
        DesktopImmersiveController desktopImmersiveController = this.desktopImmersiveController;
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        logV$4("moveTaskToDesk taskId=%d deskId=%d source=%s", Integer.valueOf(i), Integer.valueOf(i2), desktopModeTransitionSource);
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo != null) {
            DesktopRepository profile = desktopUserRepositories.getProfile(runningTaskInfo.userId);
            int displayForDesk = profile.desktopData.getDisplayForDesk(i2);
            logV$4("moveRunningTaskToDesk taskId=%d deskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i2), Integer.valueOf(displayForDesk));
            exitSplitIfApplicable(windowContainerTransaction, runningTaskInfo);
            Integer numValueOf = Integer.valueOf(runningTaskInfo.taskId);
            DesktopImmersiveController.ExitReason exitReason = DesktopImmersiveController.ExitReason.APP_NOT_IMMERSIVE;
            DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable = desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, displayForDesk, numValueOf);
            Function1 function1AddDeskActivationWithMovingTaskChanges = addDeskActivationWithMovingTaskChanges(i2, windowContainerTransaction, runningTaskInfo, desktopModeTransitionSource);
            if (remoteTransition != null) {
                OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(shellExecutor, remoteTransition);
                iBinderMoveToDesktop2 = transitions.startTransition(3, windowContainerTransaction, oneShotRemoteHandler);
                oneShotRemoteHandler.mTransition = iBinderMoveToDesktop2;
            } else {
                iBinderMoveToDesktop2 = enterDesktopTaskTransitionHandler.moveToDesktop(windowContainerTransaction, desktopModeTransitionSource);
                if (iMoveToDesktopCallback != null) {
                    Map map = overviewToDesktopTransitionObserver.transitionToCallback;
                    Pair pair = new Pair(iBinderMoveToDesktop2, iMoveToDesktopCallback);
                    map.put(pair.getFirst(), pair.getSecond());
                }
            }
            if (!desktopState.enableMultipleDesktops() && (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12 = this.desktopModeEnterExitTransitionListener) != null) {
                desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12.onEnterDesktopModeTransitionStarted(i4);
            }
            function1AddDeskActivationWithMovingTaskChanges.invoke(iBinderMoveToDesktop2);
            DesktopImmersiveController.ExitResult.Exit exitAsExit = exitResultExitImmersiveIfApplicable.asExit();
            if (exitAsExit != null) {
                exitAsExit.runOnTransitionStart.invoke(iBinderMoveToDesktop2);
            }
            if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                profile.setActiveDesk(displayForDesk, i2);
                return true;
            }
        } else {
            if ((recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null) == null) {
                logW$3("moveTaskToDesk taskId=%d not found", Integer.valueOf(i));
                return false;
            }
            int displayForDesk2 = desktopUserRepositories.getProfile(i3).desktopData.getDisplayForDesk(i2);
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(displayForDesk2);
            if (displayLayout == null) {
                return false;
            }
            ActivityManager.RecentTaskInfo recentTaskInfoFindTaskInBackground = recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null;
            if (recentTaskInfoFindTaskInBackground == null) {
                logW$3("moveBackgroundTaskToDesktop taskId=%d not found", Integer.valueOf(i));
                return false;
            }
            logV$4("moveBackgroundTaskToDesktop with taskId=%d to deskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
            switch (desktopModeTransitionSource.ordinal()) {
                case 0:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.ADB_COMMAND;
                    break;
                case 1:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_DRAG;
                    break;
                case 2:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.OVERVIEW_TASK_MENU;
                    break;
                case 3:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_MENU_BUTTON;
                    break;
                case 4:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                    break;
                case 5:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.RECENTS;
                    break;
                case 6:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.TASKBAR_ICON;
                    break;
                default:
                    desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
                    break;
            }
            ActivityManager.RecentTaskInfo recentTaskInfo = recentTaskInfoFindTaskInBackground;
            Function1 function1AddDeskActivationChanges$default = addDeskActivationChanges$default(this, i2, windowContainerTransaction, recentTaskInfo, i3, 0, desktopModeEventLogger$Companion$EnterReason, false, 360);
            Integer numValueOf2 = Integer.valueOf(i);
            DesktopImmersiveController.ExitReason exitReason2 = DesktopImmersiveController.ExitReason.APP_NOT_IMMERSIVE;
            DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable2 = desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, 0, numValueOf2);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchWindowingMode(5);
            activityOptionsMakeBasic.setLaunchBounds(getInitialBounds(displayLayout, recentTaskInfo, i2));
            activityOptionsMakeBasic.setLaunchDisplayId(displayForDesk2);
            windowContainerTransaction.startTask(i, activityOptionsMakeBasic.toBundle());
            if (remoteTransition != null) {
                OneShotRemoteHandler oneShotRemoteHandler2 = new OneShotRemoteHandler(shellExecutor, remoteTransition);
                iBinderMoveToDesktop = transitions.startTransition(3, windowContainerTransaction, oneShotRemoteHandler2);
                oneShotRemoteHandler2.mTransition = iBinderMoveToDesktop;
            } else {
                iBinderMoveToDesktop = enterDesktopTaskTransitionHandler.moveToDesktop(windowContainerTransaction, desktopModeTransitionSource);
                if (iMoveToDesktopCallback != null) {
                    Map map2 = overviewToDesktopTransitionObserver.transitionToCallback;
                    Pair pair2 = new Pair(iBinderMoveToDesktop, iMoveToDesktopCallback);
                    map2.put(pair2.getFirst(), pair2.getSecond());
                }
            }
            if (!desktopState.enableMultipleDesktops() && (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 = this.desktopModeEnterExitTransitionListener) != null) {
                desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1.onEnterDesktopModeTransitionStarted(i4);
            }
            function1AddDeskActivationChanges$default.invoke(iBinderMoveToDesktop);
            DesktopImmersiveController.ExitResult.Exit exitAsExit2 = exitResultExitImmersiveIfApplicable2.asExit();
            if (exitAsExit2 != null) {
                exitAsExit2.runOnTransitionStart.invoke(iBinderMoveToDesktop);
            }
        }
        return true;
    }

    public final void moveTaskToFront(int i, int i2, RemoteTransition remoteTransition, DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason) {
        int iIntValue;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo != null) {
            moveTaskToFront(runningTaskInfo, remoteTransition, desktopModeEventLogger$Companion$UnminimizeReason);
            return;
        }
        logV$4("moveBackgroundTaskToFront taskId=%s unminimizeReason=%s", Integer.valueOf(i), desktopModeEventLogger$Companion$UnminimizeReason);
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Integer deskIdForTask = profile.getDeskIdForTask(i);
        if (deskIdForTask != null) {
            iIntValue = deskIdForTask.intValue();
        } else {
            RecentTasksController recentTasksController = this.recentTasksController;
            int displayIdForTaskOrDefault = getDisplayIdForTaskOrDefault(recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null);
            logV$4("background taskId=%s did not have desk associated, using default desk of displayId=%d", Integer.valueOf(i), Integer.valueOf(displayIdForTaskOrDefault));
            Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(displayIdForTaskOrDefault, i2);
            if (orCreateDefaultDeskId == null) {
                return;
            } else {
                iIntValue = orCreateDefaultDeskId.intValue();
            }
        }
        int displayForDesk = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() ? profile.desktopData.getDisplayForDesk(iIntValue) : 0;
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(5);
        activityOptionsMakeBasic.setLaunchDisplayId(displayForDesk);
        windowContainerTransaction.startTask(i, activityOptionsMakeBasic.toBundle());
        startLaunchTransition$default(this, 1, windowContainerTransaction, Integer.valueOf(i), remoteTransition, Integer.valueOf(iIntValue), displayForDesk, i2, desktopModeEventLogger$Companion$UnminimizeReason, null, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void moveToDisplay(android.app.ActivityManager.RunningTaskInfo r18, int r19, android.graphics.Rect r20, com.android.wm.shell.transition.Transitions.TransitionHandler r21, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason r22, int r23) {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.moveToDisplay(android.app.ActivityManager$RunningTaskInfo, int, android.graphics.Rect, com.android.wm.shell.transition.Transitions$TransitionHandler, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason, int):void");
    }

    public final void moveToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
        RecentTasksController recentTasksController;
        logV$4("moveToFullscreen taskId=%d transitionSource=%s remoteTransition=%s", Integer.valueOf(i), desktopModeTransitionSource, remoteTransition);
        TaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            runningTaskInfo = (!enableAltTabKqsFlatenning.isTrue() || (recentTasksController = this.recentTasksController) == null) ? null : recentTasksController.findTaskInBackground(i);
        }
        if (runningTaskInfo != null) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
            (desktopModeWindowDecorViewModel != null ? desktopModeWindowDecorViewModel : null).removeTaskIfTiled(runningTaskInfo.displayId, i);
            moveToFullscreenWithAnimation(runningTaskInfo, runningTaskInfo.positionInParent, desktopModeTransitionSource, remoteTransition);
        }
    }

    public final void moveToFullscreenWithAnimation(TaskInfo taskInfo, Point point, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
        int i;
        IBinder iBinderStartTransition;
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1;
        FocusTransitionObserver focusTransitionObserver = this.focusTransitionObserver;
        int globallyFocusedDisplayId = taskInfo.displayId;
        if (globallyFocusedDisplayId != -1) {
            i = globallyFocusedDisplayId;
        } else if (focusTransitionObserver.getGloballyFocusedDisplayId() != -1) {
            globallyFocusedDisplayId = focusTransitionObserver.getGloballyFocusedDisplayId();
            i = globallyFocusedDisplayId;
        } else {
            i = 0;
        }
        logV$4("moveToFullscreenWithAnimation taskId=%d displayId=%d source=%s remoteTransition=%s", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i), desktopModeTransitionSource, remoteTransition);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (enableAltTabKqsFlatenning.isTrue() && this.shellTaskOrganizer.getRunningTaskInfo(taskInfo.taskId) == null && (taskInfo instanceof ActivityManager.RecentTaskInfo)) {
            logV$4("moveToFullscreenWithAnimation taskId=%d is in background, adding start WCT", Integer.valueOf(taskInfo.taskId));
            int i2 = taskInfo.taskId;
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchWindowingMode(1);
            activityOptionsMakeBasic.setLaunchDisplayId(i);
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            windowContainerTransaction.startTask(i2, activityOptionsMakeBasic.toBundle());
        }
        DesktopTasksController$$ExternalSyntheticLambda7 desktopTasksController$$ExternalSyntheticLambda7AddMoveToFullscreenChanges$default = addMoveToFullscreenChanges$default(this, windowContainerTransaction, taskInfo, willExitDesktop(taskInfo.taskId, i, taskInfo.userId, true), i, 48);
        if (!isDesktopFirstLegacy(i)) {
            moveHomeTaskToTop(i, windowContainerTransaction);
            windowContainerTransaction.reorder(taskInfo.token, true);
        }
        if (remoteTransition != null) {
            OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mainExecutor, remoteTransition);
            iBinderStartTransition = this.transitions.startTransition(3, windowContainerTransaction, oneShotRemoteHandler);
            oneShotRemoteHandler.mTransition = iBinderStartTransition;
        } else {
            ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler = this.exitDesktopTaskTransitionHandler;
            DesktopTasksController$$ExternalSyntheticLambda5 desktopTasksController$$ExternalSyntheticLambda5 = this.mOnAnimationFinishedCallback;
            exitDesktopTaskTransitionHandler.mLatencyTracker.onActionStart(32);
            exitDesktopTaskTransitionHandler.mPosition = point;
            exitDesktopTaskTransitionHandler.mOnAnimationFinishedCallback = desktopTasksController$$ExternalSyntheticLambda5;
            Transitions transitions = exitDesktopTaskTransitionHandler.mTransitions;
            int iOrdinal = desktopModeTransitionSource.ordinal();
            iBinderStartTransition = transitions.startTransition(iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 4 ? 1108 : 1107 : 1106 : 1105, windowContainerTransaction, exitDesktopTaskTransitionHandler);
            exitDesktopTaskTransitionHandler.mPendingTransitionTokens.add(iBinderStartTransition);
        }
        iBinderStartTransition.getClass();
        desktopTasksController$$ExternalSyntheticLambda7AddMoveToFullscreenChanges$default.invoke(iBinderStartTransition);
        if (isOnlyVisibleNonClosingTask(taskInfo.taskId, i, taskInfo.userId) || DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || this.desktopState.enableMultipleDesktops() || (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 = this.desktopModeEnterExitTransitionListener) == null) {
            return;
        }
        desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1.onExitDesktopModeTransitionStarted(false);
    }

    public final void moveToNextDisplay(int i, DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason, Function1 function1) {
        Object next;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            logW$3("moveToNextDisplay: taskId=%d not found", Integer.valueOf(i));
            return;
        }
        int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
        DesktopTasksController$moveToNextDisplay$$inlined$sortedBy$1 desktopTasksController$moveToNextDisplay$$inlined$sortedBy$1 = new DesktopTasksController$moveToNextDisplay$$inlined$sortedBy$1();
        desktopTasksController$moveToNextDisplay$$inlined$sortedBy$1.$task$inlined = runningTaskInfo;
        VarHandle.storeStoreFence();
        int length = displayIds.length;
        Integer[] numArr = new Integer[length];
        int length2 = displayIds.length;
        for (int i2 = 0; i2 < length2; i2++) {
            numArr[i2] = Integer.valueOf(displayIds[i2]);
        }
        if (length > 1) {
            Arrays.sort(numArr, desktopTasksController$moveToNextDisplay$$inlined$sortedBy$1);
        }
        Iterator it = Arrays.asList(numArr).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Boolean) function1.invoke(next)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Integer num = (Integer) next;
        if (num == null) {
            logW$3("moveToNextDisplay: next display not found", new Object[0]);
        } else {
            moveToDisplay(runningTaskInfo, num.intValue(), null, null, desktopModeEventLogger$Companion$EnterReason, 0);
        }
    }

    public final void onDisplayDpiChanging(int i, Configuration configuration, DisplayLayout displayLayout) {
        DisplayLayout displayLayout2;
        Context displayContext;
        int i2;
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue() || (displayLayout2 = this.displayController.getDisplayLayout(i)) == null || displayLayout == null) {
            return;
        }
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        double d = ((double) displayLayout2.mDensityDpi) / ((double) displayLayout.mDensityDpi);
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
        if (desktopModeWindowDecorViewModel == null) {
            desktopModeWindowDecorViewModel = null;
        }
        DesktopTilingDecorViewModel desktopTilingDecorViewModel = desktopModeWindowDecorViewModel.mDesktopTilingDecorViewModel;
        SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
        if (sparseArray != null && configuration != null) {
            SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator = SparseArrayKt.valueIterator(sparseArray);
            while (anonymousClass1ValueIterator.hasNext()) {
                DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) anonymousClass1ValueIterator.next();
                int i3 = desktopTilingWindowDecoration.displayId;
                if (i3 == i) {
                    DisplayController displayController = desktopTilingWindowDecoration.displayController;
                    DisplayLayout displayLayout3 = displayController.getDisplayLayout(i3);
                    if (displayLayout3 == null || (displayContext = displayController.getDisplayContext(i3)) == null) {
                        i2 = i3;
                    } else {
                        DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper = desktopTilingWindowDecoration.rightTaskResizingHelper;
                        Rect rect2 = appResizingHelper != null ? appResizingHelper.bounds : null;
                        DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper2 = desktopTilingWindowDecoration.leftTaskResizingHelper;
                        Rect rect3 = appResizingHelper2 != null ? appResizingHelper2.bounds : null;
                        Rect rect4 = new Rect();
                        displayLayout3.getStableBounds(rect4);
                        Rect rect5 = rect3;
                        i2 = i3;
                        Rect dividerBoundsForZombieSession = DesktopTilingWindowDecoration.Companion.getDividerBoundsForZombieSession(rect5, rect2, rect4, rect, d, displayContext);
                        if (dividerBoundsForZombieSession != null) {
                            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper3 = desktopTilingWindowDecoration.rightTaskResizingHelper;
                            if (appResizingHelper3 != null) {
                                appResizingHelper3.bounds.set(rect4);
                            }
                            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper4 = desktopTilingWindowDecoration.leftTaskResizingHelper;
                            if (appResizingHelper4 != null) {
                                appResizingHelper4.bounds.set(rect4);
                            }
                            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper5 = desktopTilingWindowDecoration.leftTaskResizingHelper;
                            if (appResizingHelper5 != null) {
                                appResizingHelper5.bounds.right = dividerBoundsForZombieSession.left;
                            }
                            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper6 = desktopTilingWindowDecoration.rightTaskResizingHelper;
                            if (appResizingHelper6 != null) {
                                appResizingHelper6.bounds.left = dividerBoundsForZombieSession.right;
                            }
                        }
                    }
                    DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = desktopTilingWindowDecoration.desktopTilingDividerWindowManager;
                    if (desktopTilingDividerWindowManager != null) {
                        desktopTilingDividerWindowManager.release();
                    }
                    desktopTilingWindowDecoration.desktopTilingDividerWindowManager = desktopTilingWindowDecoration.initTilingManagerForDisplay(i2, configuration);
                }
            }
        }
        displayLayout2.getStableBounds(new Rect());
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int i4 = desktopUserRepositories.getCurrent().userId;
        DesktopTasksController$$ExternalSyntheticLambda13 desktopTasksController$$ExternalSyntheticLambda13 = new DesktopTasksController$$ExternalSyntheticLambda13(1);
        desktopTasksController$$ExternalSyntheticLambda13.f$1 = i4;
        desktopTasksController$$ExternalSyntheticLambda13.f$2 = i;
        desktopTasksController$$ExternalSyntheticLambda13.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda13.f$3 = windowContainerTransaction;
        desktopTasksController$$ExternalSyntheticLambda13.f$4 = displayLayout2;
        desktopTasksController$$ExternalSyntheticLambda13.f$5 = displayLayout;
        VarHandle.storeStoreFence();
        desktopUserRepositories.forAllRepositories(desktopTasksController$$ExternalSyntheticLambda13);
        this.transitions.startTransition(6, windowContainerTransaction, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDragPositioningMove(android.app.ActivityManager.RunningTaskInfo r9, android.view.SurfaceControl r10, int r11, float r12, float r13, android.graphics.Rect r14) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.onDragPositioningMove(android.app.ActivityManager$RunningTaskInfo, android.view.SurfaceControl, int, float, float, android.graphics.Rect):void");
    }

    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            boolean zIsTaskInFullImmersiveState = this.userRepositories.getProfile(runningTaskInfo.userId).isTaskInFullImmersiveState(runningTaskInfo.taskId);
            boolean requestingImmersive = TaskInfoKt.getRequestingImmersive(runningTaskInfo);
            if (!zIsTaskInFullImmersiveState || requestingImmersive || this.recentsTransitionState >= 2) {
                return;
            }
            logV$4("onTaskInfoChanged taskId=%d stopped requesting immersive, breaking out of desktop-immersive mode", Integer.valueOf(runningTaskInfo.taskId));
            this.desktopImmersiveController.moveTaskToNonImmersive(runningTaskInfo, DesktopImmersiveController.ExitReason.APP_NOT_IMMERSIVE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onUnhandledDrag(android.app.PendingIntent r15, int r16, android.view.DragEvent r17, com.android.wm.shell.draganddrop.GlobalDragListener.AnonymousClass1 r18) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.onUnhandledDrag(android.app.PendingIntent, int, android.view.DragEvent, com.android.wm.shell.draganddrop.GlobalDragListener$onUnhandledDrop$1):boolean");
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        logV$4("onUserChanged previousUserId=%d, newUserId=%d", Integer.valueOf(this.shellController.mUserId), Integer.valueOf(i));
        updateCurrentUser(i);
    }

    public final Function1 performDesktopExitCleanupIfNeeded(int i, Integer num, int i2, int i3, WindowContainerTransaction windowContainerTransaction, Integer num2, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        if (isOnlyVisibleNonClosingTask(i, i2, i3)) {
            return performDesktopExitCleanUp$default(this, windowContainerTransaction, num, i2, i3, true, num2, true, desktopModeEventLogger$Companion$ExitReason, 384);
        }
        return null;
    }

    public final void prepareForDeskActivation(int i, WindowContainerTransaction windowContainerTransaction) {
        Integer numValueOf = Integer.valueOf(i);
        DesktopState desktopState = this.desktopState;
        logD$4("prepareForDeskActivation displayId=%d shouldShowHomeBehindDesktop=%b", numValueOf, Boolean.valueOf(desktopState.getShouldShowHomeBehindDesktop()));
        moveHomeTaskToTop((DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) ? i : this.context.getDisplayId(), windowContainerTransaction);
        if ((i == 0 || DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_WALLPAPER_ACTIVITY.isTrue() && !desktopState.getShouldShowHomeBehindDesktop()) {
            DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider = this.desktopWallpaperActivityTokenProvider;
            logV$4("addWallpaperActivity", new Object[0]);
            if (DesktopModeFlags.ENABLE_DESKTOP_WALLPAPER_ACTIVITY_FOR_SYSTEM_USER.isTrue()) {
                WindowContainerToken token = desktopWallpaperActivityTokenProvider.getToken(i);
                if (token != null) {
                    windowContainerTransaction.reorder(token, true);
                    return;
                }
                Intent intent = new Intent(this.context, (Class<?>) DesktopWallpaperActivity.class);
                DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY;
                if (desktopExperienceFlags.isTrue()) {
                    intent.addFlags(268435456);
                    intent.addFlags(134217728);
                }
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setLaunchWindowingMode(1);
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
                if (desktopExperienceFlags.isTrue()) {
                    activityOptionsMakeBasic.setLaunchDisplayId(i);
                }
                windowContainerTransaction.sendPendingIntent(PendingIntent.getActivity(this.context, 0, intent, 67108864), intent, activityOptionsMakeBasic.toBundle());
                return;
            }
            int i2 = this.shellController.mUserId;
            UserHandle userHandleOf = UserHandle.of(i2);
            Context contextCreateContextAsUser = this.context.createContextAsUser(userHandleOf, 0);
            Intent intent2 = new Intent(contextCreateContextAsUser, (Class<?>) DesktopWallpaperActivity.class);
            if (desktopWallpaperActivityTokenProvider.getToken(i) == null && DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) {
                intent2.addFlags(268435456);
                intent2.addFlags(134217728);
            }
            intent2.putExtra("android.intent.extra.user_handle", i2);
            ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
            activityOptionsMakeBasic2.setLaunchWindowingMode(1);
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(3);
            if (DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) {
                activityOptionsMakeBasic2.setLaunchDisplayId(i);
            }
            windowContainerTransaction.sendPendingIntent(PendingIntent.getActivityAsUser(contextCreateContextAsUser, 0, intent2, 67108864, null, userHandleOf), intent2, activityOptionsMakeBasic2.toBundle());
        }
    }

    public final void releaseVisualIndicator() {
        DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
        if (desktopModeVisualIndicator != null) {
            int i = 1;
            desktopModeVisualIndicator.mIsReleased = true;
            VisualIndicatorViewContainer visualIndicatorViewContainer = desktopModeVisualIndicator.mVisualIndicatorViewContainer;
            if (!visualIndicatorViewContainer.isReleased) {
                ShellExecutor shellExecutor = visualIndicatorViewContainer.desktopExecutor;
                VisualIndicatorViewContainer$releaseVisualIndicator$1 visualIndicatorViewContainer$releaseVisualIndicator$1 = new VisualIndicatorViewContainer$releaseVisualIndicator$1();
                visualIndicatorViewContainer$releaseVisualIndicator$1.this$0 = visualIndicatorViewContainer;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(visualIndicatorViewContainer$releaseVisualIndicator$1);
                SurfaceControl surfaceControl = visualIndicatorViewContainer.indicatorLeash;
                if (surfaceControl != null) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    transaction.remove(surfaceControl);
                    visualIndicatorViewContainer.indicatorLeash = null;
                    SyncTransactionQueue syncTransactionQueue = visualIndicatorViewContainer.syncQueue;
                    VisualIndicatorViewContainer$showIndicator$1.AnonymousClass1 anonymousClass1 = new VisualIndicatorViewContainer$showIndicator$1.AnonymousClass1(i);
                    anonymousClass1.$t = transaction;
                    VarHandle.storeStoreFence();
                    syncTransactionQueue.runInSync(anonymousClass1);
                }
                visualIndicatorViewContainer.isReleased = true;
            }
        }
        this.visualIndicator = null;
    }

    public final void removeDesk(int i, int i2, int i3, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
            logV$4("removeDesk deskId=%d from displayId=%d of userId=%d", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3));
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            DesktopTasksController$$ExternalSyntheticLambda13 desktopTasksController$$ExternalSyntheticLambda13AddDeskRemovalChanges = addDeskRemovalChanges(windowContainerTransaction, Integer.valueOf(i2), i, i3, null, desktopModeEventLogger$Companion$ExitReason);
            if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() || !windowContainerTransaction.isEmpty()) {
                IBinder iBinderStartTransition = this.transitions.startTransition(2, windowContainerTransaction, null);
                if (desktopTasksController$$ExternalSyntheticLambda13AddDeskRemovalChanges != null) {
                    iBinderStartTransition.getClass();
                    desktopTasksController$$ExternalSyntheticLambda13AddDeskRemovalChanges.invoke(iBinderStartTransition);
                }
            }
        }
    }

    public final void requestFloat(ActivityManager.RunningTaskInfo runningTaskInfo, Boolean bool) {
        DragToDesktopTransitionHandler dragToDesktopTransitionHandler = this.dragToDesktopTransitionHandler;
        boolean inProgress$1 = dragToDesktopTransitionHandler.getInProgress$1();
        if (runningTaskInfo.getWindowingMode() == 1 || runningTaskInfo.isFreeform() || inProgress$1 || TaskInfoKt.isMultiWindow(runningTaskInfo)) {
            if (inProgress$1) {
                releaseVisualIndicator();
                dragToDesktopTransitionHandler.cancelDragToDesktopTransition(Intrinsics.areEqual(bool, Boolean.TRUE) ? DragToDesktopTransitionHandler.CancelState.CANCEL_BUBBLE_LEFT : DragToDesktopTransitionHandler.CancelState.CANCEL_BUBBLE_RIGHT);
            } else {
                Optional optional = this.bubbleController;
                C08621 c08621 = new C08621();
                VarHandle.storeStoreFence();
                optional.ifPresent(c08621);
            }
        }
    }

    public final void requestSplit(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        DragToDesktopTransitionHandler dragToDesktopTransitionHandler = this.dragToDesktopTransitionHandler;
        boolean inProgress$1 = dragToDesktopTransitionHandler.getInProgress$1();
        if (runningTaskInfo.getWindowingMode() == 1 || runningTaskInfo.isFreeform() || inProgress$1) {
            if (inProgress$1) {
                releaseVisualIndicator();
                dragToDesktopTransitionHandler.cancelDragToDesktopTransition(z ? DragToDesktopTransitionHandler.CancelState.CANCEL_SPLIT_LEFT : DragToDesktopTransitionHandler.CancelState.CANCEL_SPLIT_RIGHT);
                return;
            }
            logV$4("Split requested for task=%d in desk=%d", Integer.valueOf(runningTaskInfo.taskId), profile.getDeskIdForTask(runningTaskInfo.taskId));
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            if (!DesktopModeFlags.ENABLE_INPUT_LAYER_TRANSITION_FIX.isTrue()) {
                windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 6);
            }
            if (((DesktopConfigImpl) this.desktopConfig).useDesktopOverrideDensity) {
                windowContainerTransaction.setDensityDpi(runningTaskInfo.token, this.context.getResources().getDisplayMetrics().densityDpi);
            }
            SplitScreenController splitScreenController = this.splitScreenController;
            if (splitScreenController == null) {
                splitScreenController = null;
            }
            splitScreenController.requestEnterSplitSelect(runningTaskInfo, !z ? 1 : 0, runningTaskInfo.configuration.windowConfiguration.getBounds(), true, windowContainerTransaction);
        }
    }

    public final boolean shouldForceEnterDesktopByDesktopFirstPolicy(ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2) {
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        if (!DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_BASED_DEFAULT_TO_DESKTOP_BUGFIX.isTrue()) {
            return isDesktopFirstLegacy(i2);
        }
        DesktopRepository profile = desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i2);
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_POLICY_IN_LPM.isTrue() && zIsDisplayDesktopFirst) {
            return false;
        }
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_TOP_FULLSCREEN_BUGFIX.isTrue()) {
            boolean zIsAnyDeskActive = profile.isAnyDeskActive(i2);
            ActivityManager.RunningTaskInfo runningTaskInfo3 = (ActivityManager.RunningTaskInfo) this.focusTransitionObserver.mFocusedTaskOnDisplay.get(i2);
            ActivityManager.RunningTaskInfo runningTaskInfo4 = shellTaskOrganizer.getRunningTaskInfo(runningTaskInfo3 != null ? runningTaskInfo3.taskId : -1);
            boolean z = runningTaskInfo4 != null && runningTaskInfo4.getWindowingMode() == 1;
            boolean z2 = runningTaskInfo4 != null && runningTaskInfo4.getActivityType() == 2;
            logV$4("shouldForceEnterDesktopByDesktopFirstPolicy: anyDeskActive=%s isFullscreenFocused=%s isNonHomeFocused=%s", Boolean.valueOf(zIsAnyDeskActive), Boolean.valueOf(z), Boolean.valueOf(!z2));
            if (zIsDisplayDesktopFirst && !zIsAnyDeskActive && z && !z2) {
                logV$4("shouldForceEnterDesktopByDesktopFirstPolicy: no switch as the other fullscreen task is focused on desktop-first display#%s", Integer.valueOf(i2));
                return false;
            }
        }
        if (!DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_FULLSCREEN_REFOCUS_BUGFIX.isTrue() || !zIsDisplayDesktopFirst || desktopUserRepositories.getProfile(runningTaskInfo.userId).isActiveTask(runningTaskInfo.taskId) || (runningTaskInfo2 = shellTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId)) == null || runningTaskInfo.getWindowingMode() != 1 || !TransitionUtil.isOpeningType(i) || runningTaskInfo2.getWindowingMode() != 1 || runningTaskInfo2.displayId != runningTaskInfo.displayId) {
            return zIsDisplayDesktopFirst;
        }
        logV$4("shouldForceEnterDesktopByDesktopFirstPolicy: no switch as fullscreen relaunch on desktop-first display#%s", Integer.valueOf(i2));
        return false;
    }

    public final boolean shouldFullscreenTaskLaunchSwitchToDesktop(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        if (isDesktopFirstLegacy(runningTaskInfo.displayId)) {
            boolean zShouldForceEnterDesktopByDesktopFirstPolicy = shouldForceEnterDesktopByDesktopFirstPolicy(runningTaskInfo, i, runningTaskInfo.displayId);
            logV$4("shouldFullscreenTaskLaunchSwitchToDesktop, forceEnterDesktop=%s", Boolean.valueOf(zShouldForceEnterDesktopByDesktopFirstPolicy));
            return zShouldForceEnterDesktopByDesktopFirstPolicy;
        }
        boolean zIsAnyDeskActive = this.userRepositories.getProfile(runningTaskInfo.userId).isAnyDeskActive(runningTaskInfo.displayId);
        logV$4("shouldFullscreenTaskLaunchSwitchToDesktop, isAnyDeskActive=%s", Boolean.valueOf(zIsAnyDeskActive));
        return zIsAnyDeskActive;
    }

    public final void snapToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Rect rect, SnapPosition snapPosition, DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod) {
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1;
        Integer deskIdForTask = this.userRepositories.getProfile(runningTaskInfo.userId).getDeskIdForTask(runningTaskInfo.taskId);
        this.desktopModeEventLogger.logTaskResizingStarted(desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$InputMethod, runningTaskInfo, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), this.displayController, deskIdForTask);
        Rect snapBounds = getSnapBounds(runningTaskInfo.displayId, snapPosition);
        this.desktopModeEventLogger.logTaskResizingEnded(desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$InputMethod, runningTaskInfo, Integer.valueOf(snapBounds.width()), Integer.valueOf(snapBounds.height()), this.displayController, deskIdForTask);
        if (DesktopExperienceFlags.ENABLE_TILE_RESIZING.isTrue()) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
            if (desktopModeWindowDecorViewModel == null) {
                desktopModeWindowDecorViewModel = null;
            }
            if (!desktopModeWindowDecorViewModel.mDesktopTilingDecorViewModel.snapToHalfScreen(runningTaskInfo, (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(runningTaskInfo.taskId), snapPosition, rect, null) || (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 = this.taskbarDesktopTaskListener) == null) {
                return;
            }
            desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1.onTaskbarCornerRoundingUpdate(true);
            return;
        }
        if (snapBounds.equals(runningTaskInfo.configuration.windowConfiguration.getBounds())) {
            if (snapBounds.equals(rect) || surfaceControl == null) {
                return;
            }
            this.returnToDragStartAnimator.start(runningTaskInfo.taskId, surfaceControl, rect, snapBounds, null);
            return;
        }
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12 = this.taskbarDesktopTaskListener;
        if (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12 != null) {
            desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12.onTaskbarCornerRoundingUpdate(true);
        }
        ToggleResizeDesktopTaskTransitionHandler.startTransition$default(this.toggleResizeDesktopTaskTransitionHandler, new WindowContainerTransaction().setBounds(runningTaskInfo.token, snapBounds), rect, 4);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.IBinder startLaunchTransition(int r27, android.window.WindowContainerTransaction r28, java.lang.Integer r29, android.window.RemoteTransition r30, java.lang.Integer r31, int r32, int r33, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$UnminimizeReason r34, android.view.DragEvent r35) {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.startLaunchTransition(int, android.window.WindowContainerTransaction, java.lang.Integer, android.window.RemoteTransition, java.lang.Integer, int, int, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$UnminimizeReason, android.view.DragEvent):android.os.IBinder");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void toggleDesktopTaskSize(android.app.ActivityManager.RunningTaskInfo r17, com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction r18) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.toggleDesktopTaskSize(android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction):void");
    }

    public final void updateCurrentUser(int i) {
        DesktopTilingDecorViewModel desktopTilingDecorViewModel;
        int i2;
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.snapEventHandler;
        if (desktopModeWindowDecorViewModel == null || i == (i2 = (desktopTilingDecorViewModel = desktopModeWindowDecorViewModel.mDesktopTilingDecorViewModel).currentUserId)) {
            return;
        }
        try {
            SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(i2);
            if (sparseArray == null) {
                return;
            }
            SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator = SparseArrayKt.valueIterator(sparseArray);
            while (anonymousClass1ValueIterator.hasNext()) {
                ((DesktopTilingWindowDecoration) anonymousClass1ValueIterator.next()).hideDividerBar();
            }
        } finally {
            desktopTilingDecorViewModel.currentUserId = i;
        }
    }

    public final Function1 updateDesksActivationOnDisconnection(int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, boolean z) {
        return z ? addDeskActivationChanges$default(this, i, windowContainerTransaction, null, i3, i2, DesktopModeEventLogger$Companion$EnterReason.DESK_REPARENT, false, 300) : addDeskDeactivationChanges(windowContainerTransaction, Integer.valueOf(i), i3, i2, false, DesktopModeEventLogger$Companion$ExitReason.DISPLAY_DISCONNECTED);
    }

    public final boolean willExitDesktop(int i, int i2, int i3, boolean z) {
        if (z && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            return true;
        }
        return isOnlyVisibleNonClosingTask(i, i2, i3);
    }

    public final void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo, RemoteTransition remoteTransition, DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason) {
        Integer deskIdForTask = this.userRepositories.getProfile(runningTaskInfo.userId).getDeskIdForTask(runningTaskInfo.taskId);
        logV$4("moveTaskToFront taskId=%s deskId=%s", Integer.valueOf(runningTaskInfo.taskId), deskIdForTask);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        addMoveTaskToFrontChanges(windowContainerTransaction, deskIdForTask, runningTaskInfo);
        startLaunchTransition$default(this, 3, windowContainerTransaction, Integer.valueOf(runningTaskInfo.taskId), remoteTransition, deskIdForTask, runningTaskInfo.displayId, runningTaskInfo.userId, desktopModeEventLogger$Companion$UnminimizeReason, null, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IDesktopModeImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public DesktopTasksController controller;
        public DesktopTasksController$IDesktopModeImpl$deskChangeListener$1 deskChangeListener;
        public DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopModeEntryExitTransitionListener;
        public SingleInstanceRemoteListener remoteListener;
        public DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 taskbarDesktopTaskListener;
        public DesktopTasksController$IDesktopModeImpl$visibleTasksListener$1 visibleTasksListener;

        /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Consumer {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ IDesktopModeImpl this$0;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        DesktopTasksController desktopTasksController = (DesktopTasksController) obj;
                        IDesktopModeImpl iDesktopModeImpl = this.this$0;
                        desktopTasksController.getClass();
                        SingleInstanceRemoteListener singleInstanceRemoteListener = iDesktopModeImpl.remoteListener;
                        SingleInstanceRemoteListener singleInstanceRemoteListener2 = singleInstanceRemoteListener != null ? singleInstanceRemoteListener : null;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.this$0 = desktopTasksController;
                        VarHandle.storeStoreFence();
                        singleInstanceRemoteListener2.call(anonymousClass2);
                        DesktopState desktopState = desktopTasksController.desktopState;
                        ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
                        DesktopUserRepositories desktopUserRepositories = desktopTasksController.userRepositories;
                        if (desktopState.enableMultipleDesktops()) {
                            desktopUserRepositories.getCurrent().deskChangeListeners.put(iDesktopModeImpl.deskChangeListener, shellExecutor);
                        }
                        desktopUserRepositories.getCurrent().addVisibleTasksListener(iDesktopModeImpl.visibleTasksListener, shellExecutor);
                        desktopTasksController.taskbarDesktopTaskListener = iDesktopModeImpl.taskbarDesktopTaskListener;
                        desktopTasksController.desktopModeEnterExitTransitionListener = iDesktopModeImpl.desktopModeEntryExitTransitionListener;
                        break;
                    default:
                        DesktopTasksController desktopTasksController2 = (DesktopTasksController) obj;
                        IDesktopModeImpl iDesktopModeImpl2 = this.this$0;
                        desktopTasksController2.getClass();
                        DesktopState desktopState2 = desktopTasksController2.desktopState;
                        DesktopUserRepositories desktopUserRepositories2 = desktopTasksController2.userRepositories;
                        if (desktopState2.enableMultipleDesktops()) {
                            desktopUserRepositories2.getCurrent().deskChangeListeners.remove(iDesktopModeImpl2.deskChangeListener);
                        }
                        desktopUserRepositories2.getCurrent().visibleTasksListeners.remove(iDesktopModeImpl2.visibleTasksListener);
                        desktopTasksController2.taskbarDesktopTaskListener = null;
                        desktopTasksController2.desktopModeEnterExitTransitionListener = null;
                        break;
                }
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            SingleInstanceRemoteListener singleInstanceRemoteListener = this.remoteListener;
            if (singleInstanceRemoteListener == null) {
                singleInstanceRemoteListener = null;
            }
            singleInstanceRemoteListener.unregister();
            this.controller = null;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            int i3 = 1;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.desktopmode.IDesktopMode");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.desktopmode.IDesktopMode");
                return true;
            }
            int i4 = 2;
            IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy = null;
            IMoveToDesktopCallback iMoveToDesktopCallback = null;
            int i5 = 0;
            switch (i) {
                case 1:
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController = this.controller;
                    DesktopTasksController$IDesktopModeImpl$createDesk$1 desktopTasksController$IDesktopModeImpl$createDesk$1 = new DesktopTasksController$IDesktopModeImpl$createDesk$1();
                    desktopTasksController$IDesktopModeImpl$createDesk$1.$displayId = i6;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController, "createDesk", desktopTasksController$IDesktopModeImpl$createDesk$1, false);
                    return true;
                case 2:
                    int i7 = parcel.readInt();
                    RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    int i8 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController2 = this.controller;
                    DesktopTasksController$IDesktopModeImpl$activateDesk$1 desktopTasksController$IDesktopModeImpl$activateDesk$1 = new DesktopTasksController$IDesktopModeImpl$activateDesk$1(i5);
                    desktopTasksController$IDesktopModeImpl$activateDesk$1.$deskId = i7;
                    desktopTasksController$IDesktopModeImpl$activateDesk$1.$remoteTransition = remoteTransition;
                    desktopTasksController$IDesktopModeImpl$activateDesk$1.$taskIdInFront = i8;
                    desktopTasksController$IDesktopModeImpl$activateDesk$1.$transitionSource = desktopModeTransitionSource;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController2, "activateDesk", desktopTasksController$IDesktopModeImpl$activateDesk$1, false);
                    return true;
                case 3:
                    int i9 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource2 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController3 = this.controller;
                    DesktopTasksController$IDesktopModeImpl$removeDesk$1 desktopTasksController$IDesktopModeImpl$removeDesk$1 = new DesktopTasksController$IDesktopModeImpl$removeDesk$1(i5);
                    desktopTasksController$IDesktopModeImpl$removeDesk$1.$deskId = i9;
                    desktopTasksController$IDesktopModeImpl$removeDesk$1.$transitionSource = desktopModeTransitionSource2;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController3, "removeDesk", desktopTasksController$IDesktopModeImpl$removeDesk$1, false);
                    return true;
                case 4:
                    DesktopModeTransitionSource desktopModeTransitionSource3 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController4 = this.controller;
                    DesktopTasksController$setSnapEventHandler$1 desktopTasksController$setSnapEventHandler$1 = new DesktopTasksController$setSnapEventHandler$1(i4);
                    desktopTasksController$setSnapEventHandler$1.this$0 = desktopModeTransitionSource3;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController4, "removeAllDesks", desktopTasksController$setSnapEventHandler$1, false);
                    return true;
                case 5:
                    int i10 = parcel.readInt();
                    RemoteTransition remoteTransition2 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    int i11 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource4 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController5 = this.controller;
                    DesktopTasksController$IDesktopModeImpl$activateDesk$1 desktopTasksController$IDesktopModeImpl$activateDesk$12 = new DesktopTasksController$IDesktopModeImpl$activateDesk$1(i3);
                    desktopTasksController$IDesktopModeImpl$activateDesk$12.$deskId = i10;
                    desktopTasksController$IDesktopModeImpl$activateDesk$12.$remoteTransition = remoteTransition2;
                    desktopTasksController$IDesktopModeImpl$activateDesk$12.$taskIdInFront = i11;
                    desktopTasksController$IDesktopModeImpl$activateDesk$12.$transitionSource = desktopModeTransitionSource4;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController5, "showDesktopApps", desktopTasksController$IDesktopModeImpl$activateDesk$12, false);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.readInt();
                    parcel.enforceNoDataAvail();
                    ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: stashDesktopApps is deprecated", new Object[0]);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.readInt();
                    parcel.enforceNoDataAvail();
                    ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: hideStashedDesktopApps is deprecated", new Object[0]);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    int i12 = parcel.readInt();
                    RemoteTransition remoteTransition3 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    DesktopTaskToFrontReason desktopTaskToFrontReason = (DesktopTaskToFrontReason) parcel.readTypedObject(DesktopTaskToFrontReason.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController6 = this.controller;
                    C08581 c08581 = new C08581(i4);
                    c08581.$taskIdToMinimize = i12;
                    c08581.$transition = remoteTransition3;
                    c08581.$taskToMinimize = desktopTaskToFrontReason;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController6, "showDesktopApp", c08581, false);
                    return true;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    int i13 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource5 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    RemoteTransition remoteTransition4 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController7 = this.controller;
                    C08581 c085812 = new C08581(i3);
                    c085812.$taskIdToMinimize = i13;
                    c085812.$transition = desktopModeTransitionSource5;
                    c085812.$taskToMinimize = remoteTransition4;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController7, "moveToFullscreen", c085812, false);
                    return true;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController8 = this.controller;
                    DesktopTasksController$setSnapEventHandler$1 desktopTasksController$setSnapEventHandler$12 = new DesktopTasksController$setSnapEventHandler$1(i3);
                    desktopTasksController$setSnapEventHandler$12.this$0 = runningTaskInfo;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController8, "onDesktopSplitSelectChoice", desktopTasksController$setSnapEventHandler$12, false);
                    return true;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.wm.shell.desktopmode.IDesktopTaskListener");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDesktopTaskListener$Stub$Proxy)) {
                            iDesktopTaskListener$Stub$Proxy = new IDesktopTaskListener$Stub$Proxy();
                            iDesktopTaskListener$Stub$Proxy.mRemote = strongBinder;
                        } else {
                            iDesktopTaskListener$Stub$Proxy = (IDesktopTaskListener$Stub$Proxy) iInterfaceQueryLocalInterface;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: set task listener=%s", new Object[]{iDesktopTaskListener$Stub$Proxy});
                    DesktopTasksController desktopTasksController9 = this.controller;
                    DesktopTasksController$minimizeMultiActivityPipTask$2$1 desktopTasksController$minimizeMultiActivityPipTask$2$1 = new DesktopTasksController$minimizeMultiActivityPipTask$2$1(i3);
                    desktopTasksController$minimizeMultiActivityPipTask$2$1.$transition = iDesktopTaskListener$Stub$Proxy;
                    desktopTasksController$minimizeMultiActivityPipTask$2$1.$task = this;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController9, "setTaskListener", desktopTasksController$minimizeMultiActivityPipTask$2$1, false);
                    return true;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    int i14 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource6 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    RemoteTransition remoteTransition5 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.android.wm.shell.desktopmode.IMoveToDesktopCallback");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IMoveToDesktopCallback)) {
                            IMoveToDesktopCallback$Stub$Proxy iMoveToDesktopCallback$Stub$Proxy = new IMoveToDesktopCallback$Stub$Proxy();
                            iMoveToDesktopCallback$Stub$Proxy.mRemote = strongBinder2;
                            iMoveToDesktopCallback = iMoveToDesktopCallback$Stub$Proxy;
                        } else {
                            iMoveToDesktopCallback = (IMoveToDesktopCallback) iInterfaceQueryLocalInterface2;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController10 = this.controller;
                    DesktopTasksController$IDesktopModeImpl$moveToDesktop$1 desktopTasksController$IDesktopModeImpl$moveToDesktop$1 = new DesktopTasksController$IDesktopModeImpl$moveToDesktop$1();
                    desktopTasksController$IDesktopModeImpl$moveToDesktop$1.$taskId = i14;
                    desktopTasksController$IDesktopModeImpl$moveToDesktop$1.$transitionSource = desktopModeTransitionSource6;
                    desktopTasksController$IDesktopModeImpl$moveToDesktop$1.$remoteTransition = remoteTransition5;
                    desktopTasksController$IDesktopModeImpl$moveToDesktop$1.$callback = iMoveToDesktopCallback;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController10, "moveTaskToDesktop", desktopTasksController$IDesktopModeImpl$moveToDesktop$1, false);
                    parcel2.writeNoException();
                    return true;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    int i15 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource7 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController11 = this.controller;
                    DesktopTasksController$IDesktopModeImpl$removeDesk$1 desktopTasksController$IDesktopModeImpl$removeDesk$12 = new DesktopTasksController$IDesktopModeImpl$removeDesk$1(i4);
                    desktopTasksController$IDesktopModeImpl$removeDesk$12.$deskId = i15;
                    desktopTasksController$IDesktopModeImpl$removeDesk$12.$transitionSource = desktopModeTransitionSource7;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController11, "removeDefaultDeskInDisplay", desktopTasksController$IDesktopModeImpl$removeDesk$12, false);
                    return true;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    int i16 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource8 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController12 = this.controller;
                    DesktopTasksController$IDesktopModeImpl$removeDesk$1 desktopTasksController$IDesktopModeImpl$removeDesk$13 = new DesktopTasksController$IDesktopModeImpl$removeDesk$1(i3);
                    desktopTasksController$IDesktopModeImpl$removeDesk$13.$deskId = i16;
                    desktopTasksController$IDesktopModeImpl$removeDesk$13.$transitionSource = desktopModeTransitionSource8;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController12, "moveTaskToExternalDisplay", desktopTasksController$IDesktopModeImpl$removeDesk$13, false);
                    parcel2.writeNoException();
                    return true;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    int i17 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    DesktopTasksController desktopTasksController13 = this.controller;
                    C08581 c085813 = new C08581(3);
                    c085813.$transition = intent;
                    c085813.$taskToMinimize = bundle;
                    c085813.$taskIdToMinimize = i17;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(desktopTasksController13, "startLaunchIntentTransition", c085813, false);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    public static /* synthetic */ void getDesktopModeEnterExitTransitionListener$annotations() {
    }

    public static /* synthetic */ void getTaskbarDesktopTaskListener$annotations() {
    }
}
