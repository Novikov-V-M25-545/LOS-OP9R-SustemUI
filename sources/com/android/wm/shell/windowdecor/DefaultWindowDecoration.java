package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.util.Size;
import android.view.Choreographer;
import android.view.Display;
import android.view.IWindowSession;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DragResizeInputListener;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.caption.AppHandleController;
import com.android.wm.shell.windowdecor.caption.AppHandleController$$ExternalSyntheticLambda2;
import com.android.wm.shell.windowdecor.caption.AppHeaderController;
import com.android.wm.shell.windowdecor.caption.AppHeaderController$closeMaximizeWindowRunnable$1;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultWindowDecoration extends WindowDecoration2 {
    public AppToWebRepository appToWebRepository;
    public ShellExecutor bgExecutor;
    public Choreographer choreographer;
    public Context context;
    public DesktopConfig desktopConfig;
    public DesktopModeCompatPolicy desktopModeCompatPolicy;
    public DesktopModeEventLogger desktopModeEventLogger;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public DragResizeWindowGeometry.DisabledEdge disabledResizingEdge;
    public DisplayController displayController;
    public TaskPositioner dragPositioningCallback;
    public DragResizeInputListener dragResizeListener;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListener;
    public Handler handler;
    public boolean isDragging;
    public boolean isRecentsTransitionRunning;
    public LockTaskChangeListener lockTaskChangeListener;
    public MainCoroutineDispatcher mainDispatcher;
    public ShellExecutor mainExecutor;
    public CoroutineScope mainScope;
    public MultiInstanceHelper multiInstanceHelper;
    public View.OnClickListener onClickListener;
    public View.OnGenericMotionListener onGenericMotionListener;
    public View.OnLongClickListener onLongClickListener;
    public View.OnTouchListener onTouchListener;
    public ResizeVeil resizeVeil;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public SplitScreenController splitScreenController;
    public DefaultWindowDecoration$$ExternalSyntheticLambda0 surfaceControlBuilderSupplier;
    public DefaultWindowDecoration$$ExternalSyntheticLambda0 surfaceControlTransactionSupplier;
    public SyncTransactionQueue syncQueue;
    public ShellTaskOrganizer taskOrganizer;
    public Point taskPositionInParent;
    public WindowDecorTaskResourceLoader taskResourceLoader;
    public Transitions transitions;
    public Context userContext;
    public DefaultWindowDecoration$$ExternalSyntheticLambda0 windowContainerTransactionSupplier;
    public WindowDecorCaptionRepository windowDecorCaptionRepository;
    public WindowDecorViewHostSupplier windowDecorViewHostSupplier;
    public WindowDecorationActions windowDecorationActions;
    public WindowManagerWrapper windowManagerWrapper;

    @Override // com.android.wm.shell.windowdecor.WindowDecoration2, java.lang.AutoCloseable
    public final void close() {
        ((WindowDecorTaskResourceLoaderImpl) this.taskResourceLoader).onWindowDecorClosed(this.taskInfo);
        DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
        if (dragResizeInputListener != null) {
            dragResizeInputListener.close();
        }
        this.dragResizeListener = null;
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil != null) {
            resizeVeil.dispose();
        }
        this.resizeVeil = null;
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.exclusionRegionListener;
        (exclusionRegionListenerImpl != null ? exclusionRegionListenerImpl : null).onExclusionRegionDismissed(this.taskInfo.taskId);
        super.close();
    }

    /* JADX WARN: Type inference failed for: r2v19, types: [com.android.wm.shell.windowdecor.caption.AppHeaderController$$ExternalSyntheticLambda6] */
    /* JADX WARN: Type inference failed for: r3v19, types: [com.android.wm.shell.windowdecor.caption.AppHeaderController$$ExternalSyntheticLambda6] */
    @Override // com.android.wm.shell.windowdecor.WindowDecoration2
    public final CaptionController createCaptionController(CaptionController.CaptionType captionType) {
        int iOrdinal = captionType.ordinal();
        HandleMenu.HandleMenuFactory handleMenuFactory = HandleMenu.HandleMenuFactory.INSTANCE;
        if (iOrdinal == 0) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            WindowDecorViewHostSupplier windowDecorViewHostSupplier = this.windowDecorViewHostSupplier;
            Context context = this.context;
            Context context2 = this.userContext;
            Transitions transitions = this.transitions;
            DisplayController displayController = this.displayController;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
            SplitScreenController splitScreenController = this.splitScreenController;
            DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
            ShellTaskOrganizer shellTaskOrganizer = this.taskOrganizer;
            SurfaceControl surfaceControl = this.taskSurface;
            SurfaceControl surfaceControl2 = this.decorationContainerSurface;
            if (surfaceControl2 == null) {
                throw new IllegalStateException("Expected non-null decoration container surface");
            }
            Handler handler = this.handler;
            MainCoroutineDispatcher mainCoroutineDispatcher = this.mainDispatcher;
            CoroutineScope coroutineScope = this.mainScope;
            WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
            MultiInstanceHelper multiInstanceHelper = this.multiInstanceHelper;
            WindowDecorCaptionRepository windowDecorCaptionRepository = this.windowDecorCaptionRepository;
            DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
            DesktopState desktopState = this.desktopState;
            WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
            Context context3 = this.decorWindowContext;
            Context context4 = context3 != null ? context3 : null;
            View.OnTouchListener onTouchListener = this.onTouchListener;
            View.OnTouchListener onTouchListener2 = onTouchListener == null ? null : onTouchListener;
            View.OnClickListener onClickListener = this.onClickListener;
            if (onClickListener == null) {
                onClickListener = null;
            }
            AppToWebRepository appToWebRepository = this.appToWebRepository;
            View.OnClickListener onClickListener2 = onClickListener;
            AppHandleViewHolder.Factory factory = new AppHandleViewHolder.Factory();
            AppHandleController$$ExternalSyntheticLambda2 appHandleController$$ExternalSyntheticLambda2 = new AppHandleController$$ExternalSyntheticLambda2();
            AppHandleController appHandleController = new AppHandleController(runningTaskInfo, windowDecorViewHostSupplier);
            appHandleController.context = context;
            appHandleController.userContext = context2;
            appHandleController.transitions = transitions;
            appHandleController.displayController = displayController;
            appHandleController.taskResourceLoader = windowDecorTaskResourceLoader;
            appHandleController.splitScreenController = splitScreenController;
            appHandleController.desktopUserRepositories = desktopUserRepositories;
            appHandleController.taskOrganizer = shellTaskOrganizer;
            appHandleController.taskSurface = surfaceControl;
            appHandleController.decorationSurface = surfaceControl2;
            appHandleController.mainHandler = handler;
            appHandleController.mainDispatcher = mainCoroutineDispatcher;
            appHandleController.mainScope = coroutineScope;
            appHandleController.windowManagerWrapper = windowManagerWrapper;
            appHandleController.multiInstanceHelper = multiInstanceHelper;
            appHandleController.windowDecorHandleRepository = windowDecorCaptionRepository;
            appHandleController.desktopModeUiEventLogger = desktopModeUiEventLogger;
            appHandleController.desktopState = desktopState;
            appHandleController.windowDecorationActions = windowDecorationActions;
            appHandleController.decorWindowContext = context4;
            appHandleController.onCaptionTouchListener = onTouchListener2;
            appHandleController.onCaptionButtonClickListener = onClickListener2;
            appHandleController.appToWebRepository = appToWebRepository;
            appHandleController.handleMenuFactory = handleMenuFactory;
            appHandleController.appHandleViewHolderFactory = factory;
            appHandleController.surfaceControlTransactionSupplier = appHandleController$$ExternalSyntheticLambda2;
            appHandleController.captionType = CaptionController.CaptionType.APP_HANDLE;
            appHandleController.handleMenuController = appHandleController;
            appHandleController.manageWindowsMenuController = appHandleController;
            appHandleController.isEducationOrHandleReportingEnabled = DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue() || DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue();
            appHandleController.occludingElements = EmptyList.INSTANCE;
            VarHandle.storeStoreFence();
            return appHandleController;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
        WindowDecorViewHostSupplier windowDecorViewHostSupplier2 = this.windowDecorViewHostSupplier;
        Context context5 = this.context;
        Context context6 = this.userContext;
        DisplayController displayController2 = this.displayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader2 = this.taskResourceLoader;
        SplitScreenController splitScreenController2 = this.splitScreenController;
        DesktopUserRepositories desktopUserRepositories2 = this.desktopUserRepositories;
        Transitions transitions2 = this.transitions;
        SurfaceControl surfaceControl3 = this.taskSurface;
        SurfaceControl surfaceControl4 = this.decorationContainerSurface;
        if (surfaceControl4 == null) {
            throw new IllegalStateException("Expected non-null decoration container surface");
        }
        Handler handler2 = this.handler;
        MainCoroutineDispatcher mainCoroutineDispatcher2 = this.mainDispatcher;
        CoroutineScope coroutineScope2 = this.mainScope;
        SyncTransactionQueue syncTransactionQueue = this.syncQueue;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        WindowManagerWrapper windowManagerWrapper2 = this.windowManagerWrapper;
        MultiInstanceHelper multiInstanceHelper2 = this.multiInstanceHelper;
        WindowDecorCaptionRepository windowDecorCaptionRepository2 = this.windowDecorCaptionRepository;
        DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
        DesktopState desktopState2 = this.desktopState;
        WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
        Context context7 = this.decorWindowContext;
        Context context8 = context7 != null ? context7 : null;
        View.OnTouchListener onTouchListener3 = this.onTouchListener;
        View.OnTouchListener onTouchListener4 = onTouchListener3 == null ? null : onTouchListener3;
        View.OnClickListener onClickListener3 = this.onClickListener;
        View.OnClickListener onClickListener4 = onClickListener3 == null ? null : onClickListener3;
        View.OnLongClickListener onLongClickListener = this.onLongClickListener;
        View.OnLongClickListener onLongClickListener2 = onLongClickListener == null ? null : onLongClickListener;
        View.OnGenericMotionListener onGenericMotionListener = this.onGenericMotionListener;
        if (onGenericMotionListener == null) {
            onGenericMotionListener = null;
        }
        AppToWebRepository appToWebRepository2 = this.appToWebRepository;
        View.OnGenericMotionListener onGenericMotionListener2 = onGenericMotionListener;
        DefaultMaximizeMenuFactory defaultMaximizeMenuFactory = DefaultMaximizeMenuFactory.INSTANCE;
        AppHeaderViewHolder.Factory factory2 = new AppHeaderViewHolder.Factory();
        final int i = 0;
        ?? r3 = new Function0() { // from class: com.android.wm.shell.windowdecor.caption.AppHeaderController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new SurfaceControl.Builder();
                    default:
                        return new SurfaceControl.Transaction();
                }
            }
        };
        final int i2 = 1;
        ?? r2 = new Function0() { // from class: com.android.wm.shell.windowdecor.caption.AppHeaderController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new SurfaceControl.Builder();
                    default:
                        return new SurfaceControl.Transaction();
                }
            }
        };
        AppHeaderController appHeaderController = new AppHeaderController(runningTaskInfo2, windowDecorViewHostSupplier2);
        appHeaderController.context = context5;
        appHeaderController.userContext = context6;
        appHeaderController.displayController = displayController2;
        appHeaderController.taskResourceLoader = windowDecorTaskResourceLoader2;
        appHeaderController.splitScreenController = splitScreenController2;
        appHeaderController.desktopUserRepositories = desktopUserRepositories2;
        appHeaderController.transitions = transitions2;
        appHeaderController.taskSurface = surfaceControl3;
        appHeaderController.decorationSurface = surfaceControl4;
        appHeaderController.mainHandler = handler2;
        appHeaderController.mainDispatcher = mainCoroutineDispatcher2;
        appHeaderController.mainScope = coroutineScope2;
        appHeaderController.syncQueue = syncTransactionQueue;
        appHeaderController.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        appHeaderController.windowManagerWrapper = windowManagerWrapper2;
        appHeaderController.multiInstanceHelper = multiInstanceHelper2;
        appHeaderController.windowDecorCaptionRepository = windowDecorCaptionRepository2;
        appHeaderController.desktopModeUiEventLogger = desktopModeUiEventLogger2;
        appHeaderController.desktopState = desktopState2;
        appHeaderController.windowDecorationActions = windowDecorationActions2;
        appHeaderController.decorWindowContext = context8;
        appHeaderController.onCaptionTouchListener = onTouchListener4;
        appHeaderController.onCaptionButtonClickListener = onClickListener4;
        appHeaderController.onLongClickListener = onLongClickListener2;
        appHeaderController.onCaptionGenericMotionListener = onGenericMotionListener2;
        appHeaderController.appToWebRepository = appToWebRepository2;
        appHeaderController.maximizeMenuFactory = defaultMaximizeMenuFactory;
        appHeaderController.handleMenuFactory = handleMenuFactory;
        appHeaderController.appHeaderViewHolderFactory = factory2;
        appHeaderController.surfaceControlBuilderSupplier = r3;
        appHeaderController.surfaceControlTransactionSupplier = r2;
        appHeaderController.captionType = CaptionController.CaptionType.APP_HEADER;
        appHeaderController.maximizeMenuController = appHeaderController;
        appHeaderController.handleMenuController = appHeaderController;
        appHeaderController.manageWindowsMenuController = appHeaderController;
        AppHeaderController$closeMaximizeWindowRunnable$1 appHeaderController$closeMaximizeWindowRunnable$1 = new AppHeaderController$closeMaximizeWindowRunnable$1();
        appHeaderController$closeMaximizeWindowRunnable$1.this$0 = appHeaderController;
        VarHandle.storeStoreFence();
        appHeaderController.closeMaximizeWindowRunnable = appHeaderController$closeMaximizeWindowRunnable$1;
        appHeaderController.isEducationOrHandleReportingEnabled = DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue() || DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue();
        VarHandle.storeStoreFence();
        return appHeaderController;
    }

    public final int getCornerRadius(CaptionController.CaptionType captionType, boolean z) {
        if (captionType != CaptionController.CaptionType.APP_HEADER || DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX.isTrue() || !((DesktopConfigImpl) this.desktopConfig).useRoundedCorners || z) {
            return -1;
        }
        return this.context.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius);
    }

    public final boolean getInFullImmersive() {
        return this.desktopUserRepositories.getCurrent().isTaskInFullImmersiveState(this.taskInfo.taskId);
    }

    public final ResizeVeil getOrCreateResizeVeil() {
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil == null) {
            resizeVeil = new ResizeVeil(this.context, this.displayController, this.taskResourceLoader, this.mainScope, this.taskSurface, new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.taskInfo);
        }
        this.resizeVeil = resizeVeil;
        return resizeVeil;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams getRelayoutParams(android.content.Context r27, android.app.ActivityManager.RunningTaskInfo r28, com.android.wm.shell.splitscreen.SplitScreenController r29, boolean r30, boolean r31, boolean r32, android.graphics.Region r33, boolean r34, boolean r35, com.android.wm.shell.shared.desktopmode.DesktopConfig r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DefaultWindowDecoration.getRelayoutParams(android.content.Context, android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.splitscreen.SplitScreenController, boolean, boolean, boolean, android.graphics.Region, boolean, boolean, com.android.wm.shell.shared.desktopmode.DesktopConfig, boolean):com.android.wm.shell.windowdecor.WindowDecoration2$RelayoutParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void relayout(android.app.ActivityManager.RunningTaskInfo r12, boolean r13, android.graphics.Region r14) {
        /*
            r11 = this;
            com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda0 r0 = r11.surfaceControlTransactionSupplier
            r0.getClass()
            android.view.SurfaceControl$Transaction r3 = new android.view.SurfaceControl$Transaction
            r3.<init>()
            com.android.wm.shell.shared.desktopmode.DesktopConfig r0 = r11.desktopConfig
            com.android.wm.shell.shared.desktopmode.DesktopConfigImpl r0 = (com.android.wm.shell.shared.desktopmode.DesktopConfigImpl) r0
            boolean r0 = r0.isVeiledResizeEnabled
            if (r0 != 0) goto L1f
            com.android.wm.shell.windowdecor.TaskPositioner r0 = r11.taskDragResizer
            if (r0 == 0) goto L1f
            boolean r0 = r0.isResizingOrAnimating()
            r1 = 1
            if (r0 != r1) goto L1f
        L1d:
            r6 = r1
            goto L21
        L1f:
            r1 = 0
            goto L1d
        L21:
            boolean r5 = r12.isFreeform()
            r9 = 0
            android.view.SurfaceControl r10 = r11.taskSurface
            r4 = r3
            r1 = r11
            r2 = r12
            r7 = r13
            r8 = r14
            r1.relayout(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r5 != 0) goto L35
            r3.apply()
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DefaultWindowDecoration.relayout(android.app.ActivityManager$RunningTaskInfo, boolean, android.graphics.Region):void");
    }

    public final void updateDragResizeListenerIfNeeded(SurfaceControl surfaceControl) {
        CaptionController.CaptionType captionType;
        CaptionController.CaptionType captionType2;
        boolean zEquals = this.taskInfo.positionInParent.equals(this.taskPositionInParent);
        boolean z = !zEquals;
        if (!TaskInfoKt.isDragResizable(this.taskInfo, getInFullImmersive())) {
            if (!zEquals) {
                updateExclusionRegion();
            }
            DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
            if (dragResizeInputListener != null) {
                dragResizeInputListener.close();
            }
            this.dragResizeListener = null;
            return;
        }
        DefaultWindowDecoration$$ExternalSyntheticLambda4 defaultWindowDecoration$$ExternalSyntheticLambda4 = new DefaultWindowDecoration$$ExternalSyntheticLambda4();
        defaultWindowDecoration$$ExternalSyntheticLambda4.f$0 = z;
        defaultWindowDecoration$$ExternalSyntheticLambda4.f$1 = this;
        VarHandle.storeStoreFence();
        if (!Intrinsics.areEqual(surfaceControl, this.decorationContainerSurface)) {
            DragResizeInputListener dragResizeInputListener2 = this.dragResizeListener;
            if (dragResizeInputListener2 != null) {
                dragResizeInputListener2.close();
            }
            this.dragResizeListener = null;
        }
        DragResizeInputListener dragResizeInputListener3 = this.dragResizeListener;
        if (dragResizeInputListener3 == null) {
            Context context = this.context;
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            ShellExecutor shellExecutor = this.mainExecutor;
            ShellExecutor shellExecutor2 = DesktopModeFlags.ENABLE_DRAG_RESIZE_SET_UP_IN_BG_THREAD.isTrue() ? this.bgExecutor : this.mainExecutor;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            Handler handler = this.handler;
            Choreographer choreographer = this.choreographer;
            Display display = this.display;
            Integer numValueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
            if (numValueOf == null) {
                throw new IllegalStateException("expected non-null display");
            }
            int iIntValue = numValueOf.intValue();
            SurfaceControl surfaceControl2 = this.decorationContainerSurface;
            if (surfaceControl2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            TaskPositioner taskPositioner = this.dragPositioningCallback;
            dragResizeInputListener3 = new DragResizeInputListener(context, windowSession, shellExecutor, shellExecutor2, runningTaskInfo, handler, choreographer, iIntValue, surfaceControl2, taskPositioner == null ? null : taskPositioner, new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlBuilderSupplier), new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.displayController, this.desktopModeEventLogger);
        }
        Context context2 = this.decorWindowContext;
        if (context2 == null) {
            context2 = null;
        }
        int scaledTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
        Context context3 = this.decorWindowContext;
        if (context3 == null) {
            context3 = null;
        }
        Resources resources = context3.getResources();
        int cornerRadius = 0;
        boolean z2 = this.isRecentsTransitionRunning && DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue();
        DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX;
        if (desktopExperienceFlags.isTrue()) {
            Resources resources2 = this.context.getResources();
            CaptionController captionController = this.captionController;
            if (captionController == null || (captionType2 = captionController.getCaptionType()) == null) {
                captionType2 = CaptionController.CaptionType.NO_CAPTION;
            }
            int i = (captionType2 == CaptionController.CaptionType.APP_HEADER && desktopExperienceFlags.isTrue() && ((DesktopConfigImpl) this.desktopConfig).useRoundedCorners && !z2) ? R.dimen.desktop_windowing_freeform_rounded_corner_radius : 0;
            if (i != 0) {
                cornerRadius = resources2.getDimensionPixelSize(i);
            }
        } else {
            CaptionController captionController2 = this.captionController;
            if (captionController2 == null || (captionType = captionController2.getCaptionType()) == null) {
                captionType = CaptionController.CaptionType.NO_CAPTION;
            }
            cornerRadius = getCornerRadius(captionType, z2);
        }
        DragResizeWindowGeometry dragResizeWindowGeometry = new DragResizeWindowGeometry(cornerRadius, new Size(this.taskInfo.getConfiguration().windowConfiguration.getBounds().width(), this.taskInfo.getConfiguration().windowConfiguration.getBounds().height()), DragResizeWindowGeometry.getResizeEdgeHandleSize(resources), resources.getDimensionPixelSize(R.dimen.freeform_edge_handle_inset), resources.getDimensionPixelSize(R.dimen.freeform_resize_corner), resources.getDimensionPixelSize(R.dimen.desktop_mode_corner_resize_large), this.disabledResizingEdge);
        DefaultWindowDecoration$updateDragResizeListener$1 defaultWindowDecoration$updateDragResizeListener$1 = new DefaultWindowDecoration$updateDragResizeListener$1();
        defaultWindowDecoration$updateDragResizeListener$1.$onUpdateFinished = defaultWindowDecoration$$ExternalSyntheticLambda4;
        defaultWindowDecoration$updateDragResizeListener$1.$listener = dragResizeInputListener3;
        defaultWindowDecoration$updateDragResizeListener$1.$newGeometry = dragResizeWindowGeometry;
        defaultWindowDecoration$updateDragResizeListener$1.$touchSlop = scaledTouchSlop;
        VarHandle.storeStoreFence();
        if (dragResizeInputListener3.mInputEventReceiver != null) {
            defaultWindowDecoration$updateDragResizeListener$1.run();
        } else {
            dragResizeInputListener3.mOnInitializedCallbacks.add(defaultWindowDecoration$updateDragResizeListener$1);
        }
        this.dragResizeListener = dragResizeInputListener3;
    }

    public final void updateExclusionRegion() {
        Region region;
        DragResizeInputListener dragResizeInputListener;
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.exclusionRegionListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        int i = runningTaskInfo.taskId;
        if (!TaskInfoKt.isDragResizable(runningTaskInfo, getInFullImmersive()) || (dragResizeInputListener = this.dragResizeListener) == null) {
            region = new Region();
        } else {
            DragResizeInputListener.TaskResizeInputEventReceiver taskResizeInputEventReceiver = dragResizeInputListener.mInputEventReceiver;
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
        if (!getInFullImmersive()) {
            int iWidth = this.taskInfo.getConfiguration().windowConfiguration.getBounds().width();
            CaptionController captionController = this.captionController;
            region.union(new Rect(0, 0, iWidth, captionController != null ? captionController.getCaptionHeight() : 0));
            Point point = this.taskInfo.positionInParent;
            region.translate(point.x, point.y);
        }
        exclusionRegionListenerImpl.onExclusionRegionChanged(i, region);
    }

    public final Unit relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, Region region, boolean z4, SurfaceControl surfaceControl) {
        Unit unit;
        boolean zIsTagEnabled;
        Context displayContext;
        Uri uri;
        boolean zIsTagEnabled2 = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled2) {
            Trace.traceBegin(4096L, "DefaultWindowDecoration#relayout");
        }
        try {
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB.isTrue() && (uri = runningTaskInfo.capturedLink) != null) {
                this.appToWebRepository.setCapturedLink(runningTaskInfo.taskId, uri, runningTaskInfo.capturedLinkTimestamp);
            }
            if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() && (displayContext = this.displayController.getDisplayContext(runningTaskInfo.displayId)) != null) {
                this.windowManagerWrapper.windowManager = (WindowManager) displayContext.getSystemService(WindowManager.class);
            }
            int i = 0;
            WindowDecoration2.RelayoutParams relayoutParams = getRelayoutParams(this.context, runningTaskInfo, this.splitScreenController, z, z2, z3, region, this.isRecentsTransitionRunning && DesktopModeFlags.ENABLE_DESKTOP_RECENTS_TRANSITIONS_CORNERS_BUGFIX.isTrue(), this.desktopModeCompatPolicy.shouldExcludeCaptionFromAppBounds(runningTaskInfo), this.desktopConfig, z4);
            getClass();
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            SurfaceControl surfaceControl2 = this.decorationContainerSurface;
            relayout(relayoutParams, transaction, transaction2, windowContainerTransaction, surfaceControl);
            if (!windowContainerTransaction.isEmpty()) {
                if (DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue() && relayoutParams.shouldSetAppBounds) {
                    zIsTagEnabled = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(4096L, "DesktopModeWindowDecoration#relayout-startTransition");
                    }
                    try {
                        Handler handler = this.handler;
                        DefaultWindowDecoration$relayout$1$3$1 defaultWindowDecoration$relayout$1$3$1 = new DefaultWindowDecoration$relayout$1$3$1(i);
                        defaultWindowDecoration$relayout$1$3$1.this$0 = this;
                        defaultWindowDecoration$relayout$1$3$1.$wct = windowContainerTransaction;
                        VarHandle.storeStoreFence();
                        handler.post(defaultWindowDecoration$relayout$1$3$1);
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                    }
                } else {
                    zIsTagEnabled = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(4096L, "DesktopModeWindowDecoration#relayout-applyWCT");
                    }
                    try {
                        ShellExecutor shellExecutor = this.bgExecutor;
                        DefaultWindowDecoration$relayout$1$3$1 defaultWindowDecoration$relayout$1$3$12 = new DefaultWindowDecoration$relayout$1$3$1(1);
                        defaultWindowDecoration$relayout$1$3$12.this$0 = this;
                        defaultWindowDecoration$relayout$1$3$12.$wct = windowContainerTransaction;
                        VarHandle.storeStoreFence();
                        ((HandlerExecutor) shellExecutor).execute(defaultWindowDecoration$relayout$1$3$12);
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                    }
                }
                Trace.endSection();
            }
            if (this.decorationContainerSurface != null) {
                updateDragResizeListenerIfNeeded(surfaceControl2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (zIsTagEnabled2) {
                Trace.traceEnd(4096L);
            }
            return unit;
        } catch (Throwable th) {
            if (zIsTagEnabled2) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
