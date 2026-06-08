package com.android.wm.shell.windowdecor.tiling;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.UserHandle;
import android.util.SparseArray;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.core.util.SparseArrayKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTilingDecorViewModel implements DisplayChangeController.OnDisplayChangingListener {
    public CoroutineScope bgScope;
    public Context context;
    public int currentUserId;
    public DesktopModeEventLogger desktopModeEventLogger;
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public FocusTransitionObserver focusTransitionObserver;
    public InteractionJankMonitor interactionJankMonitor;
    public HandlerContext mainDispatcher;
    public ShellExecutor mainExecutor;
    public CoroutineScope mainScope;
    public ReturnToDragStartAnimator returnToDragStartAnimator;
    public RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    public ShellController shellController;
    public ShellTaskOrganizer shellTaskOrganizer;
    public WindowDecorTaskResourceLoader taskResourceLoader;
    public SparseArray tilingHandlerByUserAndDeskId;
    public ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopTilingDecorViewModel this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopTilingDecorViewModel desktopTilingDecorViewModel = this.this$0;
            desktopTilingDecorViewModel.displayController.addDisplayChangingController(desktopTilingDecorViewModel);
        }
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 % 2 == i3 % 2) {
            return;
        }
        SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator = SparseArrayKt.valueIterator(this.tilingHandlerByUserAndDeskId);
        while (anonymousClass1ValueIterator.hasNext()) {
            SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator2 = SparseArrayKt.valueIterator((SparseArray) anonymousClass1ValueIterator.next());
            while (anonymousClass1ValueIterator2.hasNext()) {
                DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) anonymousClass1ValueIterator2.next();
                if (i == desktopTilingWindowDecoration.displayId) {
                    desktopTilingWindowDecoration.resetTilingSession(false);
                }
            }
        }
    }

    public final boolean snapToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorationWrapper windowDecorationWrapper, DesktopTasksController.SnapPosition snapPosition, Rect rect, Rect rect2) {
        boolean z;
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        boolean z2;
        ActivityManager.RunningTaskInfo runningTaskInfo3;
        int i;
        Transitions transitions = this.transitions;
        int i2 = runningTaskInfo.displayId;
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        Integer activeDeskId = desktopUserRepositories.getCurrent().getActiveDeskId(i2);
        if (activeDeskId == null) {
            return false;
        }
        int iIntValue = activeDeskId.intValue();
        Object sparseArray = this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            this.tilingHandlerByUserAndDeskId.set(this.currentUserId, sparseArray);
        }
        Object obj = ((SparseArray) sparseArray).get(iIntValue);
        if (obj == null) {
            SparseArray sparseArray2 = (SparseArray) this.tilingHandlerByUserAndDeskId.get(this.currentUserId);
            Context context = this.context;
            HandlerContext handlerContext = this.mainDispatcher;
            CoroutineScope coroutineScope = this.mainScope;
            DisplayController displayController = this.displayController;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
            int i3 = runningTaskInfo.displayId;
            RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTdaOrganizer;
            ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
            ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler = this.toggleResizeDesktopTaskTransitionHandler;
            ReturnToDragStartAnimator returnToDragStartAnimator = this.returnToDragStartAnimator;
            DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
            FocusTransitionObserver focusTransitionObserver = this.focusTransitionObserver;
            ShellExecutor shellExecutor = this.mainExecutor;
            DesktopState desktopState = this.desktopState;
            ShellController shellController = this.shellController;
            InteractionJankMonitor interactionJankMonitor = this.interactionJankMonitor;
            DesktopTilingWindowDecoration.AnonymousClass1 anonymousClass1 = DesktopTilingWindowDecoration.AnonymousClass1.INSTANCE;
            DesktopTilingWindowDecoration desktopTilingWindowDecoration = new DesktopTilingWindowDecoration();
            desktopTilingWindowDecoration.context = context;
            desktopTilingWindowDecoration.mainDispatcher = handlerContext;
            desktopTilingWindowDecoration.mainScope = coroutineScope;
            desktopTilingWindowDecoration.displayController = displayController;
            desktopTilingWindowDecoration.taskResourceLoader = windowDecorTaskResourceLoader;
            desktopTilingWindowDecoration.displayId = i3;
            desktopTilingWindowDecoration.deskId = iIntValue;
            desktopTilingWindowDecoration.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
            desktopTilingWindowDecoration.transitions = transitions;
            desktopTilingWindowDecoration.shellTaskOrganizer = shellTaskOrganizer;
            desktopTilingWindowDecoration.toggleResizeDesktopTaskTransitionHandler = toggleResizeDesktopTaskTransitionHandler;
            desktopTilingWindowDecoration.returnToDragStartAnimator = returnToDragStartAnimator;
            desktopTilingWindowDecoration.desktopUserRepositories = desktopUserRepositories;
            desktopTilingWindowDecoration.desktopModeEventLogger = desktopModeEventLogger;
            desktopTilingWindowDecoration.focusTransitionObserver = focusTransitionObserver;
            desktopTilingWindowDecoration.mainExecutor = shellExecutor;
            desktopTilingWindowDecoration.desktopState = desktopState;
            desktopTilingWindowDecoration.shellController = shellController;
            desktopTilingWindowDecoration.interactionJankMonitor = interactionJankMonitor;
            desktopTilingWindowDecoration.transactionSupplier = anonymousClass1;
            VarHandle.storeStoreFence();
            sparseArray2.set(iIntValue, desktopTilingWindowDecoration);
            obj = desktopTilingWindowDecoration;
        }
        DesktopTilingWindowDecoration desktopTilingWindowDecoration2 = (DesktopTilingWindowDecoration) obj;
        transitions.registerObserver(desktopTilingWindowDecoration2);
        int i4 = desktopTilingWindowDecoration2.deskId;
        Rect snapBounds = rect2 == null ? desktopTilingWindowDecoration2.getSnapBounds(snapPosition) : rect2;
        Context context2 = desktopTilingWindowDecoration2.context;
        DisplayController displayController2 = desktopTilingWindowDecoration2.displayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader2 = desktopTilingWindowDecoration2.taskResourceLoader;
        HandlerContext handlerContext2 = desktopTilingWindowDecoration2.mainDispatcher;
        CoroutineScope coroutineScope2 = desktopTilingWindowDecoration2.mainScope;
        Supplier supplier = desktopTilingWindowDecoration2.transactionSupplier;
        DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper = new DesktopTilingWindowDecoration.AppResizingHelper();
        appResizingHelper.taskInfo = runningTaskInfo;
        appResizingHelper.windowDecoration = windowDecorationWrapper;
        appResizingHelper.bounds = snapBounds;
        appResizingHelper.displayController = displayController2;
        appResizingHelper.taskResourceLoader = windowDecorTaskResourceLoader2;
        appResizingHelper.mainDispatcher = handlerContext2;
        appResizingHelper.mainScope = coroutineScope2;
        appResizingHelper.transactionSupplier = supplier;
        appResizingHelper.newBounds = new Rect(snapBounds);
        appResizingHelper.displayContext = displayController2.getDisplayContext(runningTaskInfo.displayId);
        context2.createContextAsUser(UserHandle.of(runningTaskInfo.userId), 0);
        VarHandle.storeStoreFence();
        boolean z3 = desktopTilingWindowDecoration2.leftTaskResizingHelper == null && desktopTilingWindowDecoration2.rightTaskResizingHelper == null;
        boolean zEquals = snapBounds.equals(runningTaskInfo.configuration.windowConfiguration.getBounds());
        boolean z4 = !zEquals;
        int iOrdinal = snapPosition.ordinal();
        if (iOrdinal == 0) {
            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper2 = desktopTilingWindowDecoration2.rightTaskResizingHelper;
            if (appResizingHelper2 != null) {
                z = false;
                desktopTilingWindowDecoration2.removeTaskIfTiled(appResizingHelper2.taskInfo.taskId, false, false);
            } else {
                z = false;
            }
            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper3 = desktopTilingWindowDecoration2.leftTaskResizingHelper;
            if (appResizingHelper3 != null && (runningTaskInfo2 = appResizingHelper3.taskInfo) != null) {
                int i5 = runningTaskInfo2.taskId;
                int i6 = runningTaskInfo.taskId;
                if (i5 == i6) {
                    desktopTilingWindowDecoration2.removeTaskIfTiled(i6, z, z);
                }
            }
            desktopTilingWindowDecoration2.rightTaskResizingHelper = appResizingHelper;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper4 = desktopTilingWindowDecoration2.leftTaskResizingHelper;
            if (appResizingHelper4 != null) {
                z2 = false;
                desktopTilingWindowDecoration2.removeTaskIfTiled(appResizingHelper4.taskInfo.taskId, false, false);
            } else {
                z2 = false;
            }
            DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper5 = desktopTilingWindowDecoration2.rightTaskResizingHelper;
            if (appResizingHelper5 != null && (runningTaskInfo3 = appResizingHelper5.taskInfo) != null && (i = runningTaskInfo.taskId) == runningTaskInfo3.taskId) {
                desktopTilingWindowDecoration2.removeTaskIfTiled(i, z2, z2);
            }
            desktopTilingWindowDecoration2.leftTaskResizingHelper = appResizingHelper;
        }
        Configuration configuration = desktopTilingWindowDecoration2.shellController.mLastConfiguration;
        desktopTilingWindowDecoration2.configuration = configuration;
        if (configuration == null) {
            configuration = null;
        }
        desktopTilingWindowDecoration2.isDarkMode = (configuration.uiMode & 48) == 32;
        windowDecorationWrapper.addDragResizeListener(desktopTilingWindowDecoration2);
        DesktopTilingWindowDecoration$$ExternalSyntheticLambda2 desktopTilingWindowDecoration$$ExternalSyntheticLambda2 = new DesktopTilingWindowDecoration$$ExternalSyntheticLambda2();
        desktopTilingWindowDecoration$$ExternalSyntheticLambda2.f$0 = desktopTilingWindowDecoration2;
        desktopTilingWindowDecoration$$ExternalSyntheticLambda2.f$1 = runningTaskInfo;
        desktopTilingWindowDecoration$$ExternalSyntheticLambda2.f$2 = z3;
        VarHandle.storeStoreFence();
        int i7 = runningTaskInfo.taskId;
        int i8 = desktopTilingWindowDecoration2.displayId;
        DesktopUserRepositories desktopUserRepositories2 = desktopTilingWindowDecoration2.desktopUserRepositories;
        int iOrdinal2 = snapPosition.ordinal();
        if (iOrdinal2 == 0) {
            desktopUserRepositories2.getCurrent().addRightTiledTaskToDesk(i8, i7, i4);
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            desktopUserRepositories2.getCurrent().addLeftTiledTaskToDesk(i8, i7, i4);
        }
        DesktopTilingWindowDecoration.logD$2("Snapping taskId=%d on deskId=%d to the %s", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i4), snapPosition.toString());
        if (zEquals) {
            if (snapBounds.equals(rect)) {
                desktopTilingWindowDecoration$$ExternalSyntheticLambda2.invoke();
                return z4;
            }
            desktopTilingWindowDecoration2.returnToDragStartAnimator.start(runningTaskInfo.taskId, windowDecorationWrapper.getTaskSurface(), rect, snapBounds, desktopTilingWindowDecoration$$ExternalSyntheticLambda2);
            return z4;
        }
        WindowContainerTransaction bounds = new WindowContainerTransaction().setBounds(runningTaskInfo.token, snapBounds);
        ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler2 = desktopTilingWindowDecoration2.toggleResizeDesktopTaskTransitionHandler;
        toggleResizeDesktopTaskTransitionHandler2.transitions.startTransition(1112, bounds, toggleResizeDesktopTaskTransitionHandler2);
        toggleResizeDesktopTaskTransitionHandler2.initialBounds = rect;
        toggleResizeDesktopTaskTransitionHandler2.callback = desktopTilingWindowDecoration$$ExternalSyntheticLambda2;
        return z4;
    }

    public static /* synthetic */ void getTilingHandlerByUserAndDeskId$annotations() {
    }
}
