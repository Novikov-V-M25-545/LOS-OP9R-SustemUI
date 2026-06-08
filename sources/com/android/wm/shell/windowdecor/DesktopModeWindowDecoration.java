package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.app.assist.AssistContent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.util.Size;
import android.view.Choreographer;
import android.view.Display;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.apptoweb.AssistContentRequester$requestAssistContent$1;
import com.android.wm.shell.apptoweb.OpenByDefaultDialog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DragResizeInputListener;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$runOnAppChipGlobalLayout$1;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Supplier;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeWindowDecoration extends WindowDecoration implements HandleMenuController, ManageWindowsMenuController, MaximizeMenuController {
    static final long CLOSE_MAXIMIZE_MENU_DELAY_MS = 150;
    public AppHandleViewHolder.Factory mAppHandleViewHolderFactory;
    public AppHeaderViewHolder.Factory mAppHeaderViewHolderFactory;
    public long mAppToWebEducationRequestTimestamp;
    public AssistContentRequester mAssistContentRequester;
    public CapturedLink mCapturedLink;
    public Choreographer mChoreographer;
    public DesktopModeWindowDecoration$$ExternalSyntheticLambda1 mCloseHandleMenuFunction;
    public DesktopModeWindowDecoration$$ExternalSyntheticLambda1 mCloseMaximizeMenuFunction;
    public DesktopModeWindowDecoration$$ExternalSyntheticLambda20 mCloseMaximizeWindowRunnable;
    public DesktopConfig mDesktopConfig;
    public DesktopModeCompatPolicy mDesktopModeCompatPolicy;
    public DesktopModeUiEventLogger mDesktopModeUiEventLogger;
    public DesktopState mDesktopState;
    public DesktopUserRepositories mDesktopUserRepositories;
    public DragResizeWindowGeometry.DisabledEdge mDisabledResizingEdge;
    public TaskPositioner mDragPositioningCallback;
    public DragResizeInputListener mDragResizeListener;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl mExclusionRegionListener;
    public Uri mGenericLink;
    public AppToWebGenericLinksParser mGenericLinksParser;
    public HandleMenu mHandleMenu;
    public HandleMenu.HandleMenuFactory mHandleMenuFactory;
    public Handler mHandler;
    public boolean mIsAppHeaderMaximizeButtonHovered;
    public boolean mIsDragging;
    public boolean mIsMaximizeMenuHovered;
    public boolean mIsRecentsTransitionRunning;
    public Rect mLastValidDragArea;
    public LockTaskChangeListener mLockTaskChangeListener;
    public MainCoroutineDispatcher mMainDispatcher;
    public ShellExecutor mMainExecutor;
    public CoroutineScope mMainScope;
    public ManageWindowsViewContainer mManageWindowsMenu;
    public MaximizeMenu mMaximizeMenu;
    public DefaultMaximizeMenuFactory mMaximizeMenuFactory;
    public boolean mMinimumInstancesFound;
    public MultiInstanceHelper mMultiInstanceHelper;
    public View.OnClickListener mOnCaptionButtonClickListener;
    public View.OnGenericMotionListener mOnCaptionGenericMotionListener;
    public View.OnLongClickListener mOnCaptionLongClickListener;
    public View.OnTouchListener mOnCaptionTouchListener;
    public OpenByDefaultDialog mOpenByDefaultDialog;
    public Point mPositionInParent;
    public WindowDecoration.RelayoutParams mRelayoutParams;
    public ResizeVeil mResizeVeil;
    public WindowDecoration.RelayoutResult mResult;
    public RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public SplitScreenController mSplitScreenController;
    public SyncTransactionQueue mSyncQueue;
    public WindowDecorTaskResourceLoader mTaskResourceLoader;
    public Transitions mTransitions;
    public Uri mWebUri;
    public WindowDecorCaptionRepository mWindowDecorCaptionRepository;
    public WindowDecorationViewHolder mWindowDecorViewHolder;
    public WindowDecorationActions mWindowDecorationActions;
    public WindowManagerWrapper mWindowManagerWrapper;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.DesktopModeWindowDecoration$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WindowDecoration.SurfaceControlViewHostFactory {
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.DesktopModeWindowDecoration$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OpenByDefaultDialog.DialogLifecycleListener {
        public /* synthetic */ DesktopModeWindowDecoration this$0;

        @Override // com.android.wm.shell.apptoweb.OpenByDefaultDialog.DialogLifecycleListener
        public final void onDialogCreated() {
            this.this$0.closeHandleMenu();
        }

        @Override // com.android.wm.shell.apptoweb.OpenByDefaultDialog.DialogLifecycleListener
        public final void onDialogDismissed() {
            this.this$0.mOpenByDefaultDialog = null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class CapturedLink {
        public long mTimeStamp;
        public Uri mUri;
        public boolean mUsed;
    }

    public static AppHeaderViewHolder asAppHeader(WindowDecorationViewHolder windowDecorationViewHolder) {
        if (windowDecorationViewHolder instanceof AppHeaderViewHolder) {
            return (AppHeaderViewHolder) windowDecorationViewHolder;
        }
        return null;
    }

    public static boolean isDragResizable(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (z) {
            return false;
        }
        return DesktopModeFlags.ENABLE_WINDOWING_SCALED_RESIZING.isTrue() ? runningTaskInfo.isFreeform() : runningTaskInfo.isFreeform() && runningTaskInfo.isResizeable;
    }

    public static boolean isEducationOrHandleReportingEnabled() {
        return DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue() || DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void updateRelayoutParams(com.android.wm.shell.windowdecor.WindowDecoration.RelayoutParams r9, android.content.Context r10, android.app.ActivityManager.RunningTaskInfo r11, com.android.wm.shell.splitscreen.SplitScreenController r12, boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, boolean r18, android.view.InsetsState r19, boolean r20, android.graphics.Region r21, boolean r22, boolean r23, com.android.wm.shell.shared.desktopmode.DesktopConfig r24, boolean r25, boolean r26, java.util.function.Supplier r27) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeWindowDecoration.updateRelayoutParams(com.android.wm.shell.windowdecor.WindowDecoration$RelayoutParams, android.content.Context, android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.splitscreen.SplitScreenController, boolean, boolean, boolean, boolean, boolean, boolean, android.view.InsetsState, boolean, android.graphics.Region, boolean, boolean, com.android.wm.shell.shared.desktopmode.DesktopConfig, boolean, boolean, java.util.function.Supplier):void");
    }

    public final boolean canOpenMaximizeMenu$1(boolean z) {
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            return (z || (this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId) && TaskInfoKt.getRequestingImmersive(this.mTaskInfo))) ? false : true;
        }
        return !z;
    }

    public final boolean checkTouchEventInCaption(MotionEvent motionEvent) {
        PointF pointFOffsetCaptionLocation$1 = offsetCaptionLocation$1(motionEvent);
        float f = pointFOffsetCaptionLocation$1.x;
        WindowDecoration.RelayoutResult relayoutResult = this.mResult;
        if (f < relayoutResult.mCaptionX || f > r1 + relayoutResult.mCaptionWidth) {
            return false;
        }
        float f2 = pointFOffsetCaptionLocation$1.y;
        return f2 >= 0.0f && f2 <= ((float) relayoutResult.mCaptionHeight);
    }

    public final boolean checkTouchEventInFocusedCaptionHandle(MotionEvent motionEvent) {
        if (isHandleMenuActive() || !(this.mWindowDecorViewHolder instanceof AppHandleViewHolder)) {
            return false;
        }
        DesktopModeFlags desktopModeFlags = DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX;
        if (desktopModeFlags.isTrue()) {
            return false;
        }
        if ((this.mWindowDecorViewHolder instanceof AppHandleViewHolder) && desktopModeFlags.isTrue() && isCaptionVisible$1()) {
            return true;
        }
        return checkTouchEventInCaption(motionEvent);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration, java.lang.AutoCloseable
    public final void close() throws Exception {
        ((WindowDecorTaskResourceLoaderImpl) this.mTaskResourceLoader).onWindowDecorClosed(this.mTaskInfo);
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        if (dragResizeInputListener != null) {
            dragResizeInputListener.close();
            this.mDragResizeListener = null;
        }
        closeHandleMenu();
        closeManageWindowsMenu$2();
        this.mExclusionRegionListener.onExclusionRegionDismissed(this.mTaskInfo.taskId);
        ResizeVeil resizeVeil = this.mResizeVeil;
        if (resizeVeil != null) {
            resizeVeil.dispose();
            this.mResizeVeil = null;
        }
        disposeStatusBarInputLayer$1();
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        if (windowDecorationViewHolder != null) {
            windowDecorationViewHolder.close();
            this.mWindowDecorViewHolder = null;
        }
        if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
            notifyNoCaptionHandle();
        }
        super.close();
    }

    public void closeHandleMenu() {
        if (isHandleMenuActive()) {
            this.mWindowDecorViewHolder.onHandleMenuClosed();
            this.mHandleMenu.close();
            this.mHandleMenu = null;
            if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
                notifyCaptionStateChanged$1();
            }
        }
    }

    public final void closeManageWindowsMenu$2() {
        ManageWindowsViewContainer manageWindowsViewContainer = this.mManageWindowsMenu;
        if (manageWindowsViewContainer != null) {
            manageWindowsViewContainer.animateClose();
        }
        this.mManageWindowsMenu = null;
    }

    public void closeMaximizeMenu() {
        if (isMaximizeMenuActive()) {
            MaximizeMenu maximizeMenu = this.mMaximizeMenu;
            DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(7);
            desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            maximizeMenu.close(desktopModeWindowDecoration$$ExternalSyntheticLambda1);
            this.mMaximizeMenu = null;
        }
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public final void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        this.mMinimumInstancesFound = z;
        Intent intent = AppToWebUtils.GenericBrowserIntent;
        AssistContentRequester assistContentRequester = this.mAssistContentRequester;
        int i = this.mTaskInfo.taskId;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda23 desktopModeWindowDecoration$$ExternalSyntheticLambda23 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda23();
        desktopModeWindowDecoration$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        ShellExecutor shellExecutor = assistContentRequester.systemInteractionExecutor;
        AssistContentRequester$requestAssistContent$1 assistContentRequester$requestAssistContent$1 = new AssistContentRequester$requestAssistContent$1();
        assistContentRequester$requestAssistContent$1.this$0 = assistContentRequester;
        assistContentRequester$requestAssistContent$1.$callback = desktopModeWindowDecoration$$ExternalSyntheticLambda23;
        assistContentRequester$requestAssistContent$1.$taskId = i;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(assistContentRequester$requestAssistContent$1);
    }

    @Override // com.android.wm.shell.windowdecor.ManageWindowsMenuController
    public final void createManageWindowsMenu(ArrayList arrayList) {
        int i = 0;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda0 desktopModeWindowDecoration$$ExternalSyntheticLambda0 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda0(i);
        desktopModeWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (!this.mTaskInfo.isFreeform()) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            SplitScreenController splitScreenController = this.mSplitScreenController;
            WindowDecoration.RelayoutResult relayoutResult = this.mResult;
            int i2 = relayoutResult.mCaptionX;
            int i3 = relayoutResult.mCaptionWidth;
            WindowManagerWrapper windowManagerWrapper = this.mWindowManagerWrapper;
            DesktopState desktopState = this.mDesktopState;
            Context context = this.mContext;
            DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(6);
            desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mManageWindowsMenu = new DesktopHandleManageWindowsMenu(runningTaskInfo, splitScreenController, i2, i3, windowManagerWrapper, desktopState, context, arrayList, desktopModeWindowDecoration$$ExternalSyntheticLambda0, desktopModeWindowDecoration$$ExternalSyntheticLambda1);
            return;
        }
        Rect bounds = this.mTaskInfo.configuration.windowConfiguration.getBounds();
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
        int i4 = bounds.left;
        WindowDecoration.RelayoutResult relayoutResult2 = this.mResult;
        int i5 = i4 + relayoutResult2.mCaptionX;
        int i6 = bounds.top + relayoutResult2.mCaptionTopPadding;
        DisplayController displayController = this.mDisplayController;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.mRootTaskDisplayAreaOrganizer;
        Context context2 = this.mContext;
        DesktopUserRepositories desktopUserRepositories = this.mDesktopUserRepositories;
        Supplier supplier = this.mSurfaceControlBuilderSupplier;
        Supplier supplier2 = this.mSurfaceControlTransactionSupplier;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda12 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(i);
        desktopModeWindowDecoration$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManageWindowsMenu = new DesktopHeaderManageWindowsMenu(runningTaskInfo2, i5, i6, displayController, rootTaskDisplayAreaOrganizer, context2, desktopUserRepositories, supplier, supplier2, arrayList, desktopModeWindowDecoration$$ExternalSyntheticLambda0, desktopModeWindowDecoration$$ExternalSyntheticLambda12);
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void createMaximizeMenu() {
        if (isMaximizeMenuActive()) {
            return;
        }
        this.mDesktopModeUiEventLogger.log(this.mTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU);
        DefaultMaximizeMenuFactory defaultMaximizeMenuFactory = this.mMaximizeMenuFactory;
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.mRootTaskDisplayAreaOrganizer;
        DisplayController displayController = this.mDisplayController;
        WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        Context context = this.mDecorWindowContext;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda12 desktopModeWindowDecoration$$ExternalSyntheticLambda12 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda12(1);
        desktopModeWindowDecoration$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        Supplier supplier = this.mSurfaceControlTransactionSupplier;
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.mDesktopModeUiEventLogger;
        defaultMaximizeMenuFactory.getClass();
        MaximizeMenu maximizeMenuCreate = DefaultMaximizeMenuFactory.create(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, runningTaskInfo, context, desktopModeWindowDecoration$$ExternalSyntheticLambda12, supplier, desktopModeUiEventLogger);
        this.mMaximizeMenu = maximizeMenuCreate;
        DesktopModeFlags desktopModeFlags = DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP;
        boolean z = desktopModeFlags.isTrue() && this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId);
        boolean z2 = desktopModeFlags.isTrue() && TaskInfoKt.getRequestingImmersive(this.mTaskInfo);
        boolean z3 = this.mTaskInfo.isResizeable;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda0 desktopModeWindowDecoration$$ExternalSyntheticLambda0 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda0(2);
        desktopModeWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = this.mCloseMaximizeMenuFunction;
        maximizeMenuCreate.show(z, z2, z3, desktopModeWindowDecoration$$ExternalSyntheticLambda0, desktopModeWindowDecoration$$ExternalSyntheticLambda1, desktopModeWindowDecoration$$ExternalSyntheticLambda1);
    }

    public final void createOpenByDefaultDialog$2() {
        if (this.mOpenByDefaultDialog != null) {
            return;
        }
        Context context = this.mContext;
        Context context2 = this.mUserContext;
        Transitions transitions = this.mTransitions;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        SurfaceControl leash = getLeash();
        DisplayController displayController = this.mDisplayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.mTaskResourceLoader;
        Supplier supplier = this.mSurfaceControlTransactionSupplier;
        CoroutineScope coroutineScope = this.mMainScope;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOpenByDefaultDialog = new OpenByDefaultDialog(context, context2, transitions, runningTaskInfo, leash, displayController, windowDecorTaskResourceLoader, supplier, coroutineScope, anonymousClass2, this.mDesktopModeUiEventLogger);
    }

    public final void createResizeVeilIfNeeded() {
        if (this.mResizeVeil != null) {
            return;
        }
        this.mResizeVeil = new ResizeVeil(this.mContext, this.mDisplayController, this.mTaskResourceLoader, this.mMainScope, getLeash(), this.mSurfaceControlTransactionSupplier, this.mTaskInfo);
    }

    public final void disposeStatusBarInputLayer$1() {
        if ((this.mWindowDecorViewHolder instanceof AppHandleViewHolder) && DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
            (windowDecorationViewHolder instanceof AppHandleViewHolder ? (AppHandleViewHolder) windowDecorationViewHolder : null).disposeStatusBarInputLayer();
        }
    }

    public final int getCaptionHeight(int i) {
        Integer numValueOf;
        Context context = this.mContext;
        Display display = this.mDisplay;
        if (i == 1) {
            numValueOf = Integer.valueOf(SystemBarUtils.getStatusBarHeight(context.getResources(), display.getCutout()));
        } else {
            numValueOf = Integer.valueOf(WindowDecoration.loadDimensionPixelSize(SystemBarUtils.getDesktopViewAppHeaderHeightId(), context.getResources()));
        }
        return numValueOf.intValue();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public final int getCaptionViewId() {
        return R.id.desktop_mode_caption;
    }

    public final Rect getCurrentAppHandleBounds() {
        if (!DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue()) {
            WindowDecoration.RelayoutResult relayoutResult = this.mResult;
            int i = relayoutResult.mCaptionX;
            return new Rect(i, 0, relayoutResult.mCaptionWidth + i, relayoutResult.mCaptionHeight);
        }
        if (!(this.mWindowDecorViewHolder instanceof AppHandleViewHolder) || !isCaptionVisible$1()) {
            return new Rect();
        }
        WindowDecoration.RelayoutResult relayoutResult2 = this.mResult;
        int i2 = relayoutResult2.mCaptionX;
        Rect rect = new Rect(i2, 0, relayoutResult2.mCaptionWidth + i2, relayoutResult2.mCaptionHeight);
        if (this.mSplitScreenController.getSplitPosition(this.mTaskInfo.taskId) == 1) {
            if (this.mSplitScreenController.isLeftRightSplit()) {
                Rect rect2 = new Rect();
                this.mSplitScreenController.getStageBounds(new Rect(), rect2);
                rect.offset(rect2.left, 0);
                return rect;
            }
            Rect rect3 = new Rect();
            this.mSplitScreenController.getRefStageBounds(new Rect(), rect3);
            rect.offset(0, rect3.top);
        }
        return rect;
    }

    public final boolean isCaptionVisible$1() {
        return this.mTaskInfo.isVisible && this.mIsCaptionVisible;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public final boolean isHandleMenuActive() {
        return this.mHandleMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final boolean isMaximizeMenuActive() {
        return this.mMaximizeMenu != null;
    }

    public final void notifyCaptionStateChanged$1() {
        AppHandleIdentifier.AppHandleWindowingMode appHandleWindowingMode;
        if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
            if (!isCaptionVisible$1()) {
                notifyNoCaptionHandle();
                return;
            }
            WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
            if (!(windowDecorationViewHolder instanceof AppHandleViewHolder)) {
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(windowDecorationViewHolder);
                if (appHeaderViewHolderAsAppHeader != null) {
                    DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(2);
                    desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    View view = appHeaderViewHolderAsAppHeader.openMenuButton;
                    AppHeaderViewHolder$runOnAppChipGlobalLayout$1 appHeaderViewHolder$runOnAppChipGlobalLayout$1 = new AppHeaderViewHolder$runOnAppChipGlobalLayout$1(0);
                    appHeaderViewHolder$runOnAppChipGlobalLayout$1.$runnable = desktopModeWindowDecoration$$ExternalSyntheticLambda1;
                    VarHandle.storeStoreFence();
                    view.post(appHeaderViewHolder$runOnAppChipGlobalLayout$1);
                    return;
                }
                return;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            boolean zIsHandleMenuActive = isHandleMenuActive();
            Rect currentAppHandleBounds = getCurrentAppHandleBounds();
            Rect currentAppHandleBounds2 = getCurrentAppHandleBounds();
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
            int i = runningTaskInfo2.displayId;
            int i2 = runningTaskInfo2.taskId;
            if (this.mSplitScreenController.isTaskInSplitScreen$1(i2)) {
                appHandleWindowingMode = AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN;
            } else {
                if (!(this.mWindowDecorViewHolder instanceof AppHandleViewHolder)) {
                    throw new IllegalArgumentException("Attempting to get the AppHandleWindowingMode of a task that does not have an app handle");
                }
                appHandleWindowingMode = AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_FULLSCREEN;
            }
            this.mWindowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHandle(runningTaskInfo, zIsHandleMenuActive, currentAppHandleBounds, new AppHandleIdentifier(currentAppHandleBounds2, i, i2, appHandleWindowingMode), this.mHasGlobalFocus));
        }
    }

    public final void notifyNoCaptionHandle() {
        if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
            this.mWindowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(this.mTaskInfo.taskId));
        }
    }

    public final PointF offsetCaptionLocation$1(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(this.mTaskInfo.taskId);
        if (runningTaskInfo == null) {
            return pointF;
        }
        Point point = runningTaskInfo.positionInParent;
        pointF.offset(-point.x, -point.y);
        return pointF;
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
    public void onAssistContentReceived(AssistContent assistContent) {
        Uri sessionTransferUri;
        Intent browserIntent = null;
        if (assistContent == null) {
            sessionTransferUri = null;
        } else {
            Intent intent = AppToWebUtils.GenericBrowserIntent;
            sessionTransferUri = assistContent.getSessionTransferUri();
            if (sessionTransferUri == null) {
                sessionTransferUri = assistContent.getWebUri();
            }
        }
        this.mWebUri = sessionTransferUri;
        ComponentName componentName = this.mTaskInfo.baseActivity;
        if (componentName != null) {
            String str = (String) this.mGenericLinksParser.genericLinksMap.get(componentName.getPackageName());
            this.mGenericLink = str == null ? null : Uri.parse(str);
        }
        MultiInstanceHelper multiInstanceHelper = this.mMultiInstanceHelper;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        boolean z = multiInstanceHelper.supportsMultiInstanceSplit(runningTaskInfo.userId, runningTaskInfo.baseActivity) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MULTI_INSTANCE_FEATURES.isTrue();
        boolean z2 = z && this.mMinimumInstancesFound;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
        boolean z3 = runningTaskInfo2.appCompatTaskInfo.eligibleForUserAspectRatioButton() && runningTaskInfo2.getWindowingMode() == 1;
        boolean zIsRestartMenuEnabledForDisplayMove = this.mTaskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId);
        Intent intent2 = AppToWebUtils.GenericBrowserIntent;
        ComponentName componentName2 = this.mTaskInfo.baseActivity;
        boolean z4 = componentName2 != null && AppToWebUtils.isBrowserApp(this.mContext, componentName2.getPackageName(), this.mUserContext.getUserId());
        if (z4) {
            Uri uri = this.mWebUri;
            if (uri != null) {
                browserIntent = AppToWebUtils.getAppIntent(uri, this.mContext.getPackageManager(), this.mUserContext.getUserId());
            }
        } else {
            Uri uri2 = this.mWebUri;
            if (uri2 == null) {
                CapturedLink capturedLink = this.mCapturedLink;
                uri2 = (capturedLink == null || capturedLink.mUsed) ? this.mGenericLink : capturedLink.mUri;
            }
            if (uri2 != null) {
                browserIntent = AppToWebUtils.getBrowserIntent(uri2, this.mContext.getPackageManager(), this.mUserContext.getUserId());
            }
        }
        Intent intent3 = browserIntent;
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        View view = windowDecorationViewHolder instanceof AppHandleViewHolder ? ((AppHandleViewHolder) windowDecorationViewHolder).captionHandle : asAppHeader(windowDecorationViewHolder).rootView;
        HandleMenu.HandleMenuFactory handleMenuFactory = this.mHandleMenuFactory;
        CoroutineScope coroutineScope = this.mMainScope;
        WindowManagerWrapper windowManagerWrapper = this.mWindowManagerWrapper;
        WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.mTaskResourceLoader;
        int i = this.mRelayoutParams.mLayoutResId;
        SplitScreenController splitScreenController = this.mSplitScreenController;
        boolean zCanEnterDesktopModeOrShowAppHandle = this.mDesktopState.canEnterDesktopModeOrShowAppHandle();
        boolean zIsDesktopModeSupportedOnDisplay = this.mDesktopState.isDesktopModeSupportedOnDisplay(this.mDisplay);
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.mDesktopModeUiEventLogger;
        WindowDecoration.RelayoutResult relayoutResult = this.mResult;
        int i2 = relayoutResult.mCaptionWidth;
        int i3 = relayoutResult.mCaptionHeight;
        int i4 = relayoutResult.mCaptionX;
        int i5 = relayoutResult.mCaptionTopPadding;
        handleMenuFactory.getClass();
        this.mHandleMenu = new HandleMenu(coroutineScope, this.mDecorWindowContext, this.mTaskInfo, this.mDecorationContainerSurface, this.mDisplay, this, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, z, z2, z3, zIsDesktopModeSupportedOnDisplay, zIsRestartMenuEnabledForDisplayMove, z4, intent3, desktopModeUiEventLogger, view, i2, i3, i4, i5, new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(0), new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(1), new HandleMenu.HandleMenuFactory());
        this.mWindowDecorViewHolder.onHandleMenuOpened();
        HandleMenu handleMenu = this.mHandleMenu;
        int i6 = 1;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda0 desktopModeWindowDecoration$$ExternalSyntheticLambda0 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda0(i6);
        desktopModeWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(i6);
        desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda12 = this.mCloseHandleMenuFunction;
        handleMenu.show(desktopModeWindowDecoration$$ExternalSyntheticLambda0, desktopModeWindowDecoration$$ExternalSyntheticLambda1, desktopModeWindowDecoration$$ExternalSyntheticLambda12, desktopModeWindowDecoration$$ExternalSyntheticLambda12, desktopModeWindowDecoration$$ExternalSyntheticLambda12, zIsTaskInFullImmersiveState);
        if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
            notifyCaptionStateChanged$1();
        }
        this.mMinimumInstancesFound = false;
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void onMaximizeButtonHoverEnter() {
        if (this.mTaskInfo.isFocused) {
            asAppHeader(this.mWindowDecorViewHolder).onMaximizeWindowHoverEnter();
        }
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void onMaximizeButtonHoverExit() {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        if (appHeaderViewHolderAsAppHeader != null) {
            appHeaderViewHolderAsAppHeader.maximizeButtonView.cancelHoverAnimation();
        }
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void onMaximizeHoverStateChanged() {
        if (this.mIsMaximizeMenuHovered || this.mIsAppHeaderMaximizeButtonHovered) {
            this.mHandler.removeCallbacks(this.mCloseMaximizeWindowRunnable);
        } else if (isMaximizeMenuActive()) {
            this.mHandler.postDelayed(this.mCloseMaximizeWindowRunnable, CLOSE_MAXIMIZE_MENU_DELAY_MS);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region) {
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.mSurfaceControlTransactionSupplier.get();
        boolean z2 = !((DesktopConfigImpl) this.mDesktopConfig).isVeiledResizeEnabled && this.mTaskDragResizer.isResizingOrAnimating();
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        relayout(runningTaskInfo, transaction, transaction, zIsFreeform, z2, z, region, false, getLeash());
        if (zIsFreeform) {
            return;
        }
        transaction.apply();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public final void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        closeHandleMenu();
        closeManageWindowsMenu$2();
        closeMaximizeMenu();
        super.releaseViews(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void setAppHeaderMaximizeButtonHovered(boolean z) {
        this.mIsAppHeaderMaximizeButtonHovered = z;
        onMaximizeHoverStateChanged();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{mPositionInParent=");
        sb.append(this.mPositionInParent);
        sb.append(", taskId=");
        sb.append(this.mTaskInfo.taskId);
        sb.append(", windowingMode=");
        sb.append(WindowConfiguration.windowingModeToString(this.mTaskInfo.getWindowingMode()));
        sb.append(", isFocused=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mHasGlobalFocus, "}");
    }

    public final void updateAppHandleViewHolder() {
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        if (windowDecorationViewHolder instanceof AppHandleViewHolder) {
            AppHandleViewHolder appHandleViewHolder = (AppHandleViewHolder) windowDecorationViewHolder;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            boolean zIsCaptionVisible$1 = false;
            Point point = new Point(this.mResult.mCaptionX, 0);
            boolean z = true;
            if (this.mSplitScreenController.getSplitPosition(this.mTaskInfo.taskId) == 1) {
                if (this.mSplitScreenController.isLeftRightSplit()) {
                    Rect rect = new Rect();
                    this.mSplitScreenController.getStageBounds(rect, new Rect());
                    point.x = rect.width() + point.x;
                } else {
                    Rect rect2 = new Rect();
                    this.mSplitScreenController.getRefStageBounds(new Rect(), rect2);
                    point.y += rect2.top;
                }
            }
            WindowDecoration.RelayoutResult relayoutResult = this.mResult;
            int i = relayoutResult.mCaptionWidth;
            int i2 = relayoutResult.mCaptionHeight;
            if (DesktopModeFlags.ENABLE_INPUT_LAYER_TRANSITION_FIX.isTrue()) {
                if (!isCaptionVisible$1() || this.mIsRecentsTransitionRunning) {
                }
                appHandleViewHolder.bindData(new AppHandleViewHolder.HandleData(runningTaskInfo, point, i, i2, z, isCaptionVisible$1()));
            }
            zIsCaptionVisible$1 = isCaptionVisible$1();
            z = zIsCaptionVisible$1;
            appHandleViewHolder.bindData(new AppHandleViewHolder.HandleData(runningTaskInfo, point, i, i2, z, isCaptionVisible$1()));
        }
    }

    public final void updateDragResizeListenerIfNeeded(SurfaceControl surfaceControl, boolean z) {
        boolean zEquals = this.mTaskInfo.positionInParent.equals(this.mPositionInParent);
        boolean z2 = !zEquals;
        if (!isDragResizable(this.mTaskInfo, z)) {
            if (!zEquals) {
                updateExclusionRegion(z);
            }
            DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
            if (dragResizeInputListener == null) {
                return;
            }
            dragResizeInputListener.close();
            this.mDragResizeListener = null;
            return;
        }
        DesktopModeWindowDecoration$$ExternalSyntheticLambda3 desktopModeWindowDecoration$$ExternalSyntheticLambda3 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda3();
        desktopModeWindowDecoration$$ExternalSyntheticLambda3.f$0 = this;
        desktopModeWindowDecoration$$ExternalSyntheticLambda3.f$1 = z2;
        desktopModeWindowDecoration$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        boolean z3 = true;
        boolean z4 = surfaceControl != this.mDecorationContainerSurface;
        DragResizeInputListener dragResizeInputListener2 = this.mDragResizeListener;
        boolean z5 = dragResizeInputListener2 == null;
        if (!z4 && !z5) {
            z3 = false;
        }
        if (z4 && dragResizeInputListener2 != null) {
            dragResizeInputListener2.close();
            this.mDragResizeListener = null;
        }
        if (z3) {
            this.mDragResizeListener = new DragResizeInputListener(this.mContext, WindowManagerGlobal.getWindowSession(), this.mMainExecutor, DesktopModeFlags.ENABLE_DRAG_RESIZE_SET_UP_IN_BG_THREAD.isTrue() ? this.mBgExecutor : this.mMainExecutor, this.mTaskInfo, this.mHandler, this.mChoreographer, this.mDisplay.getDisplayId(), this.mDecorationContainerSurface, this.mDragPositioningCallback, this.mSurfaceControlBuilderSupplier, this.mSurfaceControlTransactionSupplier, this.mDisplayController, this.mDesktopModeEventLogger);
        }
        DragResizeInputListener dragResizeInputListener3 = this.mDragResizeListener;
        int scaledTouchSlop = ViewConfiguration.get(((WindowDecorLinearLayout) this.mResult.mRootView).getContext()).getScaledTouchSlop();
        Resources resources = ((WindowDecorLinearLayout) this.mResult.mRootView).getResources();
        int i = DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX.isTrue() ? this.mResult.mCornerRadius : this.mRelayoutParams.mCornerRadius;
        WindowDecoration.RelayoutResult relayoutResult = this.mResult;
        DragResizeWindowGeometry dragResizeWindowGeometry = new DragResizeWindowGeometry(i, new Size(relayoutResult.mWidth, relayoutResult.mHeight), DragResizeWindowGeometry.getResizeEdgeHandleSize(resources), resources.getDimensionPixelSize(R.dimen.freeform_edge_handle_inset), resources.getDimensionPixelSize(R.dimen.freeform_resize_corner), resources.getDimensionPixelSize(R.dimen.desktop_mode_corner_resize_large), this.mDisabledResizingEdge);
        DesktopModeWindowDecoration$$ExternalSyntheticLambda19 desktopModeWindowDecoration$$ExternalSyntheticLambda19 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda19();
        desktopModeWindowDecoration$$ExternalSyntheticLambda19.f$0 = desktopModeWindowDecoration$$ExternalSyntheticLambda3;
        desktopModeWindowDecoration$$ExternalSyntheticLambda19.f$1 = dragResizeInputListener3;
        desktopModeWindowDecoration$$ExternalSyntheticLambda19.f$2 = dragResizeWindowGeometry;
        desktopModeWindowDecoration$$ExternalSyntheticLambda19.f$3 = scaledTouchSlop;
        VarHandle.storeStoreFence();
        if (dragResizeInputListener3.mInputEventReceiver != null) {
            desktopModeWindowDecoration$$ExternalSyntheticLambda19.run();
        } else {
            dragResizeInputListener3.mOnInitializedCallbacks.add(desktopModeWindowDecoration$$ExternalSyntheticLambda19);
        }
    }

    public final void updateExclusionRegion(boolean z) {
        Region region;
        this.mPositionInParent.set(this.mTaskInfo.positionInParent);
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.mExclusionRegionListener;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        int i = runningTaskInfo.taskId;
        if (this.mDragResizeListener == null || !isDragResizable(runningTaskInfo, z)) {
            region = new Region();
        } else {
            DragResizeInputListener.TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mDragResizeListener.mInputEventReceiver;
            taskResizeInputEventReceiver.getClass();
            region = new Region();
            DragResizeWindowGeometry dragResizeWindowGeometry = taskResizeInputEventReceiver.mDragResizeWindowGeometry;
            dragResizeWindowGeometry.mTaskEdges.union(region);
            if (DesktopModeFlags.ENABLE_WINDOWING_EDGE_DRAG_RESIZE.isTrue()) {
                DragResizeWindowGeometry.TaskCorners taskCorners = dragResizeWindowGeometry.mLargeTaskCorners;
                region.union(taskCorners.mRightTopCornerBounds);
                region.union(taskCorners.mRightBottomCornerBounds);
                region.union(taskCorners.mLeftTopCornerBounds);
                region.union(taskCorners.mLeftBottomCornerBounds);
            } else {
                DragResizeWindowGeometry.TaskCorners taskCorners2 = dragResizeWindowGeometry.mFineTaskCorners;
                region.union(taskCorners2.mRightTopCornerBounds);
                region.union(taskCorners2.mRightBottomCornerBounds);
                region.union(taskCorners2.mLeftTopCornerBounds);
                region.union(taskCorners2.mLeftBottomCornerBounds);
            }
        }
        if (!z) {
            region.union(new Rect(0, 0, this.mResult.mWidth, getCaptionHeight(this.mTaskInfo.getWindowingMode())));
            Point point = this.mPositionInParent;
            region.translate(point.x, point.y);
        }
        exclusionRegionListenerImpl.onExclusionRegionChanged(i, region);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.android.wm.shell.windowdecor.DesktopModeWindowDecoration, com.android.wm.shell.windowdecor.WindowDecoration] */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, Region region, boolean z4, SurfaceControl surfaceControl) {
        ?? r6;
        Rect rect;
        WindowDecorationViewHolder windowDecorationViewHolderCreate;
        boolean z5;
        Context displayContext;
        CapturedLink capturedLink;
        Trace.beginSection("DesktopModeWindowDecoration#relayout");
        if (DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue()) {
            Uri uri = runningTaskInfo.capturedLink;
            long j = runningTaskInfo.capturedLinkTimestamp;
            if (uri != null && ((capturedLink = this.mCapturedLink) == null || capturedLink.mTimeStamp != j)) {
                CapturedLink capturedLink2 = new CapturedLink();
                capturedLink2.mUri = uri;
                capturedLink2.mTimeStamp = j;
                VarHandle.storeStoreFence();
                this.mCapturedLink = capturedLink2;
            }
        }
        if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() && (displayContext = this.mDisplayController.getDisplayContext(runningTaskInfo.displayId)) != null) {
            this.mWindowManagerWrapper.windowManager = (WindowManager) displayContext.getSystemService(WindowManager.class);
        }
        if (!runningTaskInfo.isFocused && this.mIsAppHeaderMaximizeButtonHovered) {
            setAppHeaderMaximizeButtonHovered(false);
            onMaximizeButtonHoverExit();
        }
        if (isHandleMenuActive()) {
            HandleMenu handleMenu = this.mHandleMenu;
            Configuration configuration = runningTaskInfo.configuration;
            WindowDecoration.RelayoutResult relayoutResult = this.mResult;
            handleMenu.relayout(transaction, configuration, relayoutResult.mCaptionX, relayoutResult.mCaptionTopPadding);
        }
        Configuration configuration2 = this.mWindowDecorConfig;
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(runningTaskInfo.userId).isTaskInFullImmersiveState(runningTaskInfo.taskId);
        WindowDecoration.RelayoutParams relayoutParams = this.mRelayoutParams;
        Context context = this.mContext;
        SplitScreenController splitScreenController = this.mSplitScreenController;
        boolean z6 = this.mIsStatusBarVisible;
        boolean z7 = this.mIsKeyguardVisibleAndOccluded;
        boolean z8 = this.mIsDragging;
        InsetsState insetsState = this.mDisplayController.getInsetsState(runningTaskInfo.displayId);
        boolean z9 = this.mIsRecentsTransitionRunning && DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue();
        boolean zShouldExcludeCaptionFromAppBounds = this.mDesktopModeCompatPolicy.shouldExcludeCaptionFromAppBounds(runningTaskInfo);
        DesktopConfig desktopConfig = this.mDesktopConfig;
        boolean z10 = this.mLockTaskChangeListener.lockTaskMode != 0;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda9 desktopModeWindowDecoration$$ExternalSyntheticLambda9 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda9();
        desktopModeWindowDecoration$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        updateRelayoutParams(relayoutParams, context, runningTaskInfo, splitScreenController, z, z2, z6, z7, zIsTaskInFullImmersiveState, z8, insetsState, z3, region, z9, zShouldExcludeCaptionFromAppBounds, desktopConfig, z4, z10, desktopModeWindowDecoration$$ExternalSyntheticLambda9);
        Configuration configuration3 = this.mRelayoutParams.mWindowDecorConfig;
        boolean z11 = (configuration2 == null || configuration3 == null || (configuration3.diff(configuration2) & 1073742340) == 0) ? false : true;
        OpenByDefaultDialog openByDefaultDialog = this.mOpenByDefaultDialog;
        if (openByDefaultDialog != null) {
            if (z11) {
                openByDefaultDialog.closeMenu();
                createOpenByDefaultDialog$2();
            } else {
                openByDefaultDialog.relayout(runningTaskInfo);
            }
        }
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) this.mResult.mRootView;
        SurfaceControl surfaceControl2 = this.mDecorationContainerSurface;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        relayout(this.mRelayoutParams, transaction, transaction2, windowContainerTransaction, windowDecorLinearLayout, surfaceControl, this.mResult);
        if (windowContainerTransaction.isEmpty()) {
            r6 = 0;
        } else {
            if (DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue() && this.mRelayoutParams.mShouldSetAppBounds) {
                Trace.beginSection("DesktopModeWindowDecoration#relayout-startTransition");
                Handler handler = this.mHandler;
                z5 = false;
                DesktopModeWindowDecoration$$ExternalSyntheticLambda10 desktopModeWindowDecoration$$ExternalSyntheticLambda10 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda10(false ? 1 : 0);
                desktopModeWindowDecoration$$ExternalSyntheticLambda10.f$0 = this;
                desktopModeWindowDecoration$$ExternalSyntheticLambda10.f$1 = windowContainerTransaction;
                VarHandle.storeStoreFence();
                handler.post(desktopModeWindowDecoration$$ExternalSyntheticLambda10);
            } else {
                z5 = false;
                Trace.beginSection("DesktopModeWindowDecoration#relayout-applyWCT");
                ShellExecutor shellExecutor = this.mBgExecutor;
                DesktopModeWindowDecoration$$ExternalSyntheticLambda10 desktopModeWindowDecoration$$ExternalSyntheticLambda102 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda10(1);
                desktopModeWindowDecoration$$ExternalSyntheticLambda102.f$0 = this;
                desktopModeWindowDecoration$$ExternalSyntheticLambda102.f$1 = windowContainerTransaction;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(desktopModeWindowDecoration$$ExternalSyntheticLambda102);
            }
            Trace.endSection();
            r6 = z5;
        }
        if (this.mResult.mRootView == null) {
            if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
                notifyNoCaptionHandle();
            }
            this.mExclusionRegionListener.onExclusionRegionDismissed(this.mTaskInfo.taskId);
            disposeStatusBarInputLayer$1();
            Trace.endSection();
            return;
        }
        int i = 3;
        if (!DesktopModeFlags.SKIP_DECOR_VIEW_RELAYOUT_WHEN_CLOSING_BUGFIX.isTrue() ? windowDecorLinearLayout != this.mResult.mRootView : !(windowDecorLinearLayout == this.mResult.mRootView || !runningTaskInfo.isVisibleRequested)) {
            disposeStatusBarInputLayer$1();
            int i2 = this.mRelayoutParams.mLayoutResId;
            if (i2 == R.layout.desktop_mode_app_handle) {
                AppHandleViewHolder.Factory factory = this.mAppHandleViewHolderFactory;
                View view = this.mResult.mRootView;
                Context context2 = this.mDecorWindowContext;
                View.OnTouchListener onTouchListener = this.mOnCaptionTouchListener;
                View.OnClickListener onClickListener = this.mOnCaptionButtonClickListener;
                WindowManagerWrapper windowManagerWrapper = this.mWindowManagerWrapper;
                Handler handler2 = this.mHandler;
                DesktopModeUiEventLogger desktopModeUiEventLogger = this.mDesktopModeUiEventLogger;
                factory.getClass();
                windowDecorationViewHolderCreate = AppHandleViewHolder.Factory.create(view, context2, onTouchListener, onClickListener, windowManagerWrapper, handler2, desktopModeUiEventLogger);
            } else if (i2 == R.layout.desktop_mode_app_header) {
                AppHeaderViewHolder.Factory factory2 = this.mAppHeaderViewHolderFactory;
                View view2 = this.mResult.mRootView;
                Context context3 = this.mDecorWindowContext;
                WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
                View.OnTouchListener onTouchListener2 = this.mOnCaptionTouchListener;
                View.OnClickListener onClickListener2 = this.mOnCaptionButtonClickListener;
                View.OnLongClickListener onLongClickListener = this.mOnCaptionLongClickListener;
                View.OnGenericMotionListener onGenericMotionListener = this.mOnCaptionGenericMotionListener;
                DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(i);
                desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.mDesktopModeUiEventLogger;
                factory2.getClass();
                windowDecorationViewHolderCreate = AppHeaderViewHolder.Factory.create(view2, context3, windowDecorationActions, onTouchListener2, onClickListener2, onLongClickListener, onGenericMotionListener, desktopModeWindowDecoration$$ExternalSyntheticLambda1, desktopModeUiEventLogger2);
            } else {
                throw new IllegalArgumentException("Unexpected layout resource id");
            }
            this.mWindowDecorViewHolder = windowDecorationViewHolderCreate;
            DesktopModeWindowDecoration$$ExternalSyntheticLambda12 desktopModeWindowDecoration$$ExternalSyntheticLambda12 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda12(r6);
            desktopModeWindowDecoration$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            if (asAppHeader(windowDecorationViewHolderCreate) != null) {
                ((WindowDecorTaskResourceLoaderImpl) this.mTaskResourceLoader).getNameAndHeaderIcon(this.mTaskInfo, desktopModeWindowDecoration$$ExternalSyntheticLambda12);
            }
        }
        if (this.mDesktopState.canEnterDesktopMode() && isEducationOrHandleReportingEnabled()) {
            notifyCaptionStateChanged$1();
        }
        Trace.beginSection("DesktopModeWindowDecoration#relayout-bindData");
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        if (windowDecorationViewHolder instanceof AppHandleViewHolder) {
            updateAppHandleViewHolder();
        } else if (windowDecorationViewHolder instanceof AppHeaderViewHolder) {
            int i3 = this.mTaskInfo.displayId;
            DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i3);
            if (displayLayout == null) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DESKTOP_MODE_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -3190133711518154754L, 4, "DesktopModeWindowDecoration", Long.valueOf(i3));
                }
            } else {
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
                AppHeaderViewHolder.HeaderData headerData = new AppHeaderViewHolder.HeaderData(runningTaskInfo2, DesktopModeUtils.isTaskMaximized(runningTaskInfo2, displayLayout), zIsTaskInFullImmersiveState, z3, canOpenMaximizeMenu$1(r6), isCaptionVisible$1());
                zIsTaskInFullImmersiveState = zIsTaskInFullImmersiveState;
                appHeaderViewHolderAsAppHeader.bindData(headerData);
            }
        }
        Trace.endSection();
        WindowDecorationViewHolder windowDecorationViewHolder2 = this.mWindowDecorViewHolder;
        if (windowDecorationViewHolder2 instanceof AppHeaderViewHolder) {
            int iLoadDimensionPixelSize = WindowDecoration.loadDimensionPixelSize(R.dimen.desktop_mode_app_details_width_minus_text, this.mContext.getResources()) + ((AppHeaderViewHolder) windowDecorationViewHolder2).appNameTextView.getWidth();
            int iLoadDimensionPixelSize2 = WindowDecoration.loadDimensionPixelSize(R.dimen.freeform_required_visible_empty_space_in_header, this.mContext.getResources());
            int iLoadDimensionPixelSize3 = WindowDecoration.loadDimensionPixelSize(R.dimen.desktop_mode_right_edge_buttons_width, this.mContext.getResources());
            int iWidth = this.mTaskInfo.configuration.windowConfiguration.getBounds().width();
            DisplayLayout displayLayout2 = this.mDisplayController.getDisplayLayout(this.mTaskInfo.displayId);
            int i4 = displayLayout2.mWidth;
            Rect rect2 = new Rect();
            displayLayout2.getStableBounds(rect2);
            int i5 = iLoadDimensionPixelSize + iLoadDimensionPixelSize3 + iLoadDimensionPixelSize2;
            rect = new Rect(i5 > iWidth ? r6 : iLoadDimensionPixelSize3 + (-iWidth) + iLoadDimensionPixelSize2, rect2.top, i5 > iWidth ? i4 - iWidth : (i4 - iLoadDimensionPixelSize2) - iLoadDimensionPixelSize, rect2.bottom - iLoadDimensionPixelSize2);
        } else {
            rect = null;
        }
        this.mLastValidDragArea = rect;
        if (!z3) {
            closeHandleMenu();
            closeManageWindowsMenu$2();
            closeMaximizeMenu();
            if (!DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue()) {
                notifyNoCaptionHandle();
            }
        }
        updateDragResizeListenerIfNeeded(surfaceControl2, zIsTaskInFullImmersiveState);
        if (isDragResizable(this.mTaskInfo, zIsTaskInFullImmersiveState) && isMaximizeMenuActive()) {
            if (!this.mTaskInfo.isVisible()) {
                closeMaximizeMenu();
            } else {
                this.mMaximizeMenu.positionMenu(transaction);
            }
        }
        Trace.endSection();
    }
}
