package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.ImageButton;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.apptoweb.OpenByDefaultDialog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopHandleManageWindowsMenu;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.ManageWindowsMenuController;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleController extends CaptionController implements HandleMenuController, ManageWindowsMenuController {
    public AppHandleViewHolder.Factory appHandleViewHolderFactory;
    public AppToWebRepository appToWebRepository;
    public CaptionController.CaptionType captionType;
    public Context context;
    public Context decorWindowContext;
    public SurfaceControl decorationSurface;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public HandleMenu handleMenu;
    public AppHandleController handleMenuController;
    public HandleMenu.HandleMenuFactory handleMenuFactory;
    public boolean isEducationOrHandleReportingEnabled;
    public MainCoroutineDispatcher mainDispatcher;
    public Handler mainHandler;
    public CoroutineScope mainScope;
    public DesktopHandleManageWindowsMenu manageWindowsMenu;
    public AppHandleController manageWindowsMenuController;
    public MultiInstanceHelper multiInstanceHelper;
    public EmptyList occludingElements;
    public View.OnClickListener onCaptionButtonClickListener;
    public View.OnTouchListener onCaptionTouchListener;
    public OpenByDefaultDialog openByDefaultDialog;
    public SplitScreenController splitScreenController;
    public AppHandleController$$ExternalSyntheticLambda2 surfaceControlTransactionSupplier;
    public ShellTaskOrganizer taskOrganizer;
    public WindowDecorTaskResourceLoader taskResourceLoader;
    public SurfaceControl taskSurface;
    public Transitions transitions;
    public Context userContext;
    public AppHandleViewHolder viewHolder;
    public WindowDecorCaptionRepository windowDecorHandleRepository;
    public WindowDecorationActions windowDecorationActions;
    public WindowManagerWrapper windowManagerWrapper;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.caption.AppHandleController$createHandleMenu$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $minimumInstancesFound;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$minimumInstancesFound = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHandleController.this.new AnonymousClass1(this.$minimumInstancesFound, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object appToWebIntent;
            boolean z;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppHandleController appHandleController = AppHandleController.this;
                ComponentName componentName = appHandleController.taskInfo.baseActivity;
                boolean zIsBrowserApp = componentName != null ? AppToWebUtils.isBrowserApp(appHandleController.userContext, componentName.getPackageName(), appHandleController.userContext.getUserId()) : false;
                AppHandleController appHandleController2 = AppHandleController.this;
                appHandleController2.displayController.mDisplayManager.getDisplay(appHandleController2.taskInfo.displayId);
                AppHandleController appHandleController3 = AppHandleController.this;
                DesktopState desktopState = appHandleController3.desktopState;
                Intent intent = AppToWebUtils.GenericBrowserIntent;
                AppToWebRepository appToWebRepository = appHandleController3.appToWebRepository;
                ActivityManager.RunningTaskInfo runningTaskInfo = appHandleController3.taskInfo;
                this.Z$0 = zIsBrowserApp;
                this.label = 1;
                appToWebIntent = appToWebRepository.getAppToWebIntent(runningTaskInfo, zIsBrowserApp, this);
                if (appToWebIntent == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z = zIsBrowserApp;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = this.Z$0;
                ResultKt.throwOnFailure(obj);
                appToWebIntent = obj;
                z = z2;
            }
            Intent intent2 = (Intent) appToWebIntent;
            AppHandleController appHandleController4 = AppHandleController.this;
            boolean z3 = this.$minimumInstancesFound;
            DesktopState desktopState2 = appHandleController4.desktopState;
            DisplayController displayController = appHandleController4.displayController;
            MultiInstanceHelper multiInstanceHelper = appHandleController4.multiInstanceHelper;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = appHandleController4.taskInfo;
            boolean z4 = multiInstanceHelper.supportsMultiInstanceSplit(runningTaskInfo2.userId, runningTaskInfo2.baseActivity) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MULTI_INSTANCE_FEATURES.isTrue();
            boolean z5 = z4 && z3;
            ActivityManager.RunningTaskInfo runningTaskInfo3 = appHandleController4.taskInfo;
            boolean z6 = runningTaskInfo3.appCompatTaskInfo.eligibleForUserAspectRatioButton() && runningTaskInfo3.getWindowingMode() == 1;
            boolean zIsRestartMenuEnabledForDisplayMove = appHandleController4.taskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
            AppHandleViewHolder appHandleViewHolder = appHandleController4.viewHolder;
            if (appHandleViewHolder == null) {
                appHandleViewHolder = null;
            }
            appHandleViewHolder.onHandleMenuOpened();
            HandleMenu.HandleMenuFactory handleMenuFactory = appHandleController4.handleMenuFactory;
            CoroutineScope coroutineScope = appHandleController4.mainScope;
            Context context = appHandleController4.decorWindowContext;
            ActivityManager.RunningTaskInfo runningTaskInfo4 = appHandleController4.taskInfo;
            SurfaceControl surfaceControl = appHandleController4.decorationSurface;
            Display display = displayController.mDisplayManager.getDisplay(runningTaskInfo4.displayId);
            WindowManagerWrapper windowManagerWrapper = appHandleController4.windowManagerWrapper;
            WindowDecorationActions windowDecorationActions = appHandleController4.windowDecorationActions;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = appHandleController4.taskResourceLoader;
            SplitScreenController splitScreenController = appHandleController4.splitScreenController;
            boolean zCanEnterDesktopModeOrShowAppHandle = desktopState2.canEnterDesktopModeOrShowAppHandle();
            boolean zIsDesktopModeSupportedOnDisplay = desktopState2.isDesktopModeSupportedOnDisplay(displayController.mDisplayManager.getDisplay(appHandleController4.taskInfo.displayId));
            DesktopModeUiEventLogger desktopModeUiEventLogger = appHandleController4.desktopModeUiEventLogger;
            AppHandleViewHolder appHandleViewHolder2 = appHandleController4.viewHolder;
            if (appHandleViewHolder2 == null) {
                appHandleViewHolder2 = null;
            }
            ImageButton imageButton = appHandleViewHolder2.captionHandle;
            CaptionController.CaptionRelayoutResult captionRelayoutResult = appHandleController4.captionLayoutResult;
            int i2 = (captionRelayoutResult != null ? captionRelayoutResult : null).captionWidth;
            int i3 = (captionRelayoutResult != null ? captionRelayoutResult : null).captionHeight;
            int i4 = (captionRelayoutResult != null ? captionRelayoutResult : null).captionX;
            if (captionRelayoutResult == null) {
                captionRelayoutResult = null;
            }
            captionRelayoutResult.getClass();
            HandleMenu handleMenuCreate$default = HandleMenu.HandleMenuFactory.create$default(handleMenuFactory, coroutineScope, context, runningTaskInfo4, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, R.layout.desktop_mode_app_handle, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, z4, z5, z6, zIsDesktopModeSupportedOnDisplay, zIsRestartMenuEnabledForDisplayMove, z, intent2, desktopModeUiEventLogger, imageButton, i2, i3, i4, 0);
            AppHandleController$$ExternalSyntheticLambda0 appHandleController$$ExternalSyntheticLambda0 = new AppHandleController$$ExternalSyntheticLambda0(1);
            appHandleController$$ExternalSyntheticLambda0.f$0 = appHandleController4;
            VarHandle.storeStoreFence();
            AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda1 = new AppHandleController$$ExternalSyntheticLambda1(1);
            appHandleController$$ExternalSyntheticLambda1.f$0 = appHandleController4;
            VarHandle.storeStoreFence();
            AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda12 = new AppHandleController$$ExternalSyntheticLambda1(2);
            appHandleController$$ExternalSyntheticLambda12.f$0 = appHandleController4;
            VarHandle.storeStoreFence();
            AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda13 = new AppHandleController$$ExternalSyntheticLambda1(3);
            appHandleController$$ExternalSyntheticLambda13.f$0 = appHandleController4;
            VarHandle.storeStoreFence();
            AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda14 = new AppHandleController$$ExternalSyntheticLambda1(4);
            appHandleController$$ExternalSyntheticLambda14.f$0 = appHandleController4;
            VarHandle.storeStoreFence();
            handleMenuCreate$default.show(appHandleController$$ExternalSyntheticLambda0, appHandleController$$ExternalSyntheticLambda1, appHandleController$$ExternalSyntheticLambda12, appHandleController$$ExternalSyntheticLambda13, appHandleController$$ExternalSyntheticLambda14, appHandleController4.desktopUserRepositories.getProfile(appHandleController4.taskInfo.userId).isTaskInFullImmersiveState(appHandleController4.taskInfo.taskId));
            appHandleController4.handleMenu = handleMenuCreate$default;
            CaptionController.CaptionRelayoutResult captionRelayoutResult2 = appHandleController4.captionLayoutResult;
            appHandleController4.notifyCaptionStateChanged(captionRelayoutResult2 != null ? captionRelayoutResult2 : null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.caption.AppHandleController$createOpenByDefaultDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08791 implements OpenByDefaultDialog.DialogLifecycleListener {
        public /* synthetic */ AppHandleController this$0;

        @Override // com.android.wm.shell.apptoweb.OpenByDefaultDialog.DialogLifecycleListener
        public final void onDialogDismissed() {
            this.this$0.openByDefaultDialog = null;
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final boolean close(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        closeHandleMenu$1();
        DesktopHandleManageWindowsMenu desktopHandleManageWindowsMenu = this.manageWindowsMenu;
        if (desktopHandleManageWindowsMenu != null) {
            desktopHandleManageWindowsMenu.animateClose();
        }
        this.manageWindowsMenu = null;
        AppHandleViewHolder appHandleViewHolder = this.viewHolder;
        if (appHandleViewHolder == null) {
            appHandleViewHolder = null;
        }
        appHandleViewHolder.disposeStatusBarInputLayer();
        AppHandleViewHolder appHandleViewHolder2 = this.viewHolder;
        (appHandleViewHolder2 != null ? appHandleViewHolder2 : null).close();
        if (this.desktopState.canEnterDesktopMode() && this.isEducationOrHandleReportingEnabled) {
            this.windowDecorHandleRepository.notifyCaptionChanged(new CaptionState.NoCaption(this.taskInfo.taskId));
        }
        return super.close(windowContainerTransaction, transaction);
    }

    public final void closeHandleMenu$1() {
        if (isHandleMenuActive()) {
            AppHandleViewHolder appHandleViewHolder = this.viewHolder;
            if (appHandleViewHolder == null) {
                appHandleViewHolder = null;
            }
            appHandleViewHolder.onHandleMenuClosed();
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.close();
            }
            this.handleMenu = null;
            if (this.desktopState.canEnterDesktopMode() && this.isEducationOrHandleReportingEnabled) {
                CaptionController.CaptionRelayoutResult captionRelayoutResult = this.captionLayoutResult;
                notifyCaptionStateChanged(captionRelayoutResult != null ? captionRelayoutResult : null);
            }
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final WindowDecorationViewHolder createCaptionView() {
        AppHandleViewHolder.Factory factory = this.appHandleViewHolderFactory;
        Context context = this.decorWindowContext;
        View.OnTouchListener onTouchListener = this.onCaptionTouchListener;
        View.OnClickListener onClickListener = this.onCaptionButtonClickListener;
        WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
        Handler handler = this.mainHandler;
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        factory.getClass();
        AppHandleViewHolder appHandleViewHolderCreate = AppHandleViewHolder.Factory.create(null, context, onTouchListener, onClickListener, windowManagerWrapper, handler, desktopModeUiEventLogger);
        this.viewHolder = appHandleViewHolderCreate;
        return appHandleViewHolderCreate;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public final void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(z, null), 3);
    }

    @Override // com.android.wm.shell.windowdecor.ManageWindowsMenuController
    public final void createManageWindowsMenu(ArrayList arrayList) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        SplitScreenController splitScreenController = this.splitScreenController;
        CaptionController.CaptionRelayoutResult captionRelayoutResult = this.captionLayoutResult;
        int i = (captionRelayoutResult != null ? captionRelayoutResult : null).captionX;
        if (captionRelayoutResult == null) {
            captionRelayoutResult = null;
        }
        int i2 = captionRelayoutResult.captionWidth;
        WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
        DesktopState desktopState = this.desktopState;
        Context context = this.context;
        AppHandleController$$ExternalSyntheticLambda0 appHandleController$$ExternalSyntheticLambda0 = new AppHandleController$$ExternalSyntheticLambda0(0);
        appHandleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda1 = new AppHandleController$$ExternalSyntheticLambda1(0);
        appHandleController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageWindowsMenu = new DesktopHandleManageWindowsMenu(runningTaskInfo, splitScreenController, i, i2, windowManagerWrapper, desktopState, context, arrayList, appHandleController$$ExternalSyntheticLambda0, appHandleController$$ExternalSyntheticLambda1);
    }

    public final void createOpenByDefaultDialog() {
        if (this.openByDefaultDialog != null) {
            return;
        }
        Context context = this.context;
        Context context2 = this.userContext;
        Transitions transitions = this.transitions;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        SurfaceControl surfaceControl = this.taskSurface;
        DisplayController displayController = this.displayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
        AppHandleController$$ExternalSyntheticLambda2 appHandleController$$ExternalSyntheticLambda2 = this.surfaceControlTransactionSupplier;
        AppHandleController$sam$java_util_function_Supplier$0 appHandleController$sam$java_util_function_Supplier$0 = new AppHandleController$sam$java_util_function_Supplier$0();
        appHandleController$sam$java_util_function_Supplier$0.function = appHandleController$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        CoroutineScope coroutineScope = this.mainScope;
        C08791 c08791 = new C08791();
        c08791.this$0 = this;
        VarHandle.storeStoreFence();
        this.openByDefaultDialog = new OpenByDefaultDialog(context, context2, transitions, runningTaskInfo, surfaceControl, displayController, windowDecorTaskResourceLoader, appHandleController$sam$java_util_function_Supplier$0, coroutineScope, c08791, this.desktopModeUiEventLogger);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final int getCaptionHeight() {
        Resources resources = this.decorWindowContext.getResources();
        DisplayController displayController = this.displayController;
        return SystemBarUtils.getStatusBarHeight(resources, displayController.mDisplayManager.getDisplay(this.taskInfo.displayId).getCutout());
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final CaptionController.CaptionType getCaptionType() {
        return this.captionType;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final int getCaptionWidth() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_width);
    }

    public final Rect getCurrentAppHandleBounds(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        int i = captionRelayoutResult.captionX;
        Rect rect = new Rect(i, 0, captionRelayoutResult.captionWidth + i, captionRelayoutResult.captionHeight);
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController.getSplitPosition(this.taskInfo.taskId) == 1) {
            if (splitScreenController.isLeftRightSplit()) {
                Rect rect2 = new Rect();
                splitScreenController.getStageBounds(new Rect(), rect2);
                rect.offset(rect2.left, 0);
                return rect;
            }
            Rect rect3 = new Rect();
            splitScreenController.getRefStageBounds(new Rect(), rect3);
            rect.offset(0, rect3.top);
        }
        return rect;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final HandleMenuController getHandleMenuController() {
        return this.handleMenuController;
    }

    public final Point getHandlePosition(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        Point point = new Point(captionRelayoutResult.captionX, 0);
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController.getSplitPosition(this.taskInfo.taskId) == 1) {
            if (splitScreenController.isLeftRightSplit()) {
                Rect rect = new Rect();
                splitScreenController.getStageBounds(rect, new Rect());
                point.x = rect.width() + point.x;
                return point;
            }
            Rect rect2 = new Rect();
            splitScreenController.getRefStageBounds(new Rect(), rect2);
            point.y += rect2.top;
        }
        return point;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final ManageWindowsMenuController getManageWindowsMenuController() {
        return this.manageWindowsMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final List getOccludingElements() {
        return this.occludingElements;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public final boolean isHandleMenuActive() {
        return this.handleMenu != null;
    }

    public final void notifyCaptionStateChanged(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        WindowDecorCaptionRepository windowDecorCaptionRepository = this.windowDecorHandleRepository;
        boolean z = this.isEducationOrHandleReportingEnabled;
        DesktopState desktopState = this.desktopState;
        if (desktopState.canEnterDesktopMode() && z) {
            if (!this.isCaptionVisible) {
                if (desktopState.canEnterDesktopMode() && z) {
                    windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(this.taskInfo.taskId));
                    return;
                }
                return;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            boolean zIsHandleMenuActive = isHandleMenuActive();
            Rect currentAppHandleBounds = getCurrentAppHandleBounds(captionRelayoutResult);
            Rect currentAppHandleBounds2 = getCurrentAppHandleBounds(captionRelayoutResult);
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
            int i = runningTaskInfo2.displayId;
            int i2 = runningTaskInfo2.taskId;
            windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHandle(runningTaskInfo, zIsHandleMenuActive, currentAppHandleBounds, new AppHandleIdentifier(currentAppHandleBounds2, i, i2, this.splitScreenController.isTaskInSplitScreen$1(i2) ? AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN : AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_FULLSCREEN), this.hasGlobalFocus));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:5:0x000d, B:9:0x0024, B:11:0x002c, B:15:0x003b, B:21:0x0045, B:22:0x0048, B:26:0x0055, B:28:0x005c, B:30:0x0063, B:31:0x0066, B:32:0x0069, B:23:0x004c, B:25:0x0050), top: B:39:0x000d }] */
    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.wm.shell.windowdecor.caption.CaptionController.CaptionRelayoutResult relayout(com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams r7, android.view.SurfaceControl r8, android.view.Display r9, android.content.Context r10, android.view.SurfaceControl.Transaction r11, android.view.SurfaceControl.Transaction r12, android.window.WindowContainerTransaction r13) {
        /*
            r6 = this;
            r1 = 32
            boolean r3 = android.os.Trace.isTagEnabled(r1)
            if (r3 == 0) goto Ld
            java.lang.String r0 = "AppHandleController#relayout"
            android.os.Trace.traceBegin(r1, r0)
        Ld:
            android.app.ActivityManager$RunningTaskInfo r0 = r6.taskInfo     // Catch: java.lang.Throwable -> L36
            android.content.res.Configuration r0 = r0.configuration     // Catch: java.lang.Throwable -> L36
            android.app.ActivityManager$RunningTaskInfo r4 = r7.runningTaskInfo     // Catch: java.lang.Throwable -> L36
            android.content.res.Configuration r4 = r4.configuration     // Catch: java.lang.Throwable -> L36
            int r0 = r4.diff(r0)     // Catch: java.lang.Throwable -> L36
            r4 = 1073742340(0x40000204, float:2.000123)
            r0 = r0 & r4
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L23
            r0 = r4
            goto L24
        L23:
            r0 = r5
        L24:
            com.android.wm.shell.windowdecor.caption.CaptionController$CaptionRelayoutResult r8 = super.relayout(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L36
            com.android.wm.shell.windowdecor.HandleMenu r9 = r6.handleMenu     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L39
            android.app.ActivityManager$RunningTaskInfo r10 = r6.taskInfo     // Catch: java.lang.Throwable -> L36
            android.content.res.Configuration r10 = r10.configuration     // Catch: java.lang.Throwable -> L36
            int r12 = r8.captionX     // Catch: java.lang.Throwable -> L36
            r9.relayout(r11, r10, r12, r5)     // Catch: java.lang.Throwable -> L36
            goto L39
        L36:
            r0 = move-exception
            r6 = r0
            goto L72
        L39:
            if (r0 == 0) goto L4c
            com.android.wm.shell.apptoweb.OpenByDefaultDialog r9 = r6.openByDefaultDialog     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L40
            goto L41
        L40:
            r4 = r5
        L41:
            if (r4 == 0) goto L4c
            if (r9 == 0) goto L48
            r9.closeMenu()     // Catch: java.lang.Throwable -> L36
        L48:
            r6.createOpenByDefaultDialog()     // Catch: java.lang.Throwable -> L36
            goto L55
        L4c:
            com.android.wm.shell.apptoweb.OpenByDefaultDialog r9 = r6.openByDefaultDialog     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L55
            android.app.ActivityManager$RunningTaskInfo r10 = r6.taskInfo     // Catch: java.lang.Throwable -> L36
            r9.relayout(r10)     // Catch: java.lang.Throwable -> L36
        L55:
            r6.updateViewHolder(r8)     // Catch: java.lang.Throwable -> L36
            boolean r7 = r7.hasGlobalFocus     // Catch: java.lang.Throwable -> L36
            if (r7 != 0) goto L69
            r6.closeHandleMenu$1()     // Catch: java.lang.Throwable -> L36
            com.android.wm.shell.windowdecor.DesktopHandleManageWindowsMenu r7 = r6.manageWindowsMenu     // Catch: java.lang.Throwable -> L36
            if (r7 == 0) goto L66
            r7.animateClose()     // Catch: java.lang.Throwable -> L36
        L66:
            r7 = 0
            r6.manageWindowsMenu = r7     // Catch: java.lang.Throwable -> L36
        L69:
            r6.notifyCaptionStateChanged(r8)     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L71
            android.os.Trace.traceEnd(r1)
        L71:
            return r8
        L72:
            if (r3 == 0) goto L77
            android.os.Trace.traceEnd(r1)
        L77:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.caption.AppHandleController.relayout(com.android.wm.shell.windowdecor.WindowDecoration2$RelayoutParams, android.view.SurfaceControl, android.view.Display, android.content.Context, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.window.WindowContainerTransaction):com.android.wm.shell.windowdecor.caption.CaptionController$CaptionRelayoutResult");
    }

    public final void updateViewHolder(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "AppHandleController#updateViewHolder");
        }
        try {
            AppHandleViewHolder appHandleViewHolder = this.viewHolder;
            if (appHandleViewHolder == null) {
                appHandleViewHolder = null;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            Point handlePosition = getHandlePosition(captionRelayoutResult);
            int i = captionRelayoutResult.captionWidth;
            int i2 = captionRelayoutResult.captionHeight;
            boolean z = this.isCaptionVisible;
            appHandleViewHolder.bindData(new AppHandleViewHolder.HandleData(runningTaskInfo, handlePosition, i, i2, z && !this.isRecentsTransitionRunning, z));
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }
}
