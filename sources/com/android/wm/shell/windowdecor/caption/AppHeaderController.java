package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Display;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowInsets;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.apptoweb.OpenByDefaultDialog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DefaultMaximizeMenuFactory;
import com.android.wm.shell.windowdecor.DesktopHeaderManageWindowsMenu;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.ManageWindowsMenuController;
import com.android.wm.shell.windowdecor.MaximizeMenu;
import com.android.wm.shell.windowdecor.MaximizeMenuController;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$runOnAppChipGlobalLayout$1;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHeaderController extends CaptionController implements MaximizeMenuController, HandleMenuController, ManageWindowsMenuController {
    public AppHeaderViewHolder.Factory appHeaderViewHolderFactory;
    public AppToWebRepository appToWebRepository;
    public CaptionController.CaptionType captionType;
    public AppHeaderController$closeMaximizeWindowRunnable$1 closeMaximizeWindowRunnable;
    public Context context;
    public Context decorWindowContext;
    public SurfaceControl decorationSurface;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public HandleMenu handleMenu;
    public AppHeaderController handleMenuController;
    public HandleMenu.HandleMenuFactory handleMenuFactory;
    public boolean isAppHeaderMaximizeButtonHovered;
    public boolean isEducationOrHandleReportingEnabled;
    public boolean isMaximizeMenuHovered;
    public StandaloneCoroutine loadAppInfoJob;
    public MainCoroutineDispatcher mainDispatcher;
    public Handler mainHandler;
    public CoroutineScope mainScope;
    public DesktopHeaderManageWindowsMenu manageWindowsMenu;
    public AppHeaderController manageWindowsMenuController;
    public MaximizeMenu maximizeMenu;
    public AppHeaderController maximizeMenuController;
    public DefaultMaximizeMenuFactory maximizeMenuFactory;
    public MultiInstanceHelper multiInstanceHelper;
    public View.OnClickListener onCaptionButtonClickListener;
    public View.OnGenericMotionListener onCaptionGenericMotionListener;
    public View.OnTouchListener onCaptionTouchListener;
    public View.OnLongClickListener onLongClickListener;
    public OpenByDefaultDialog openByDefaultDialog;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public SplitScreenController splitScreenController;
    public AppHeaderController$$ExternalSyntheticLambda6 surfaceControlBuilderSupplier;
    public AppHeaderController$$ExternalSyntheticLambda6 surfaceControlTransactionSupplier;
    public SyncTransactionQueue syncQueue;
    public WindowDecorTaskResourceLoader taskResourceLoader;
    public SurfaceControl taskSurface;
    public Transitions transitions;
    public Context userContext;
    public AppHeaderViewHolder viewHolder;
    public WindowDecorCaptionRepository windowDecorCaptionRepository;
    public WindowDecorationActions windowDecorationActions;
    public WindowManagerWrapper windowManagerWrapper;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.caption.AppHeaderController$createCaptionView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHeaderController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppHeaderController appHeaderController = AppHeaderController.this;
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = appHeaderController.taskResourceLoader;
                ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderController.taskInfo;
                this.label = 1;
                obj = ((WindowDecorTaskResourceLoaderImpl) windowDecorTaskResourceLoader).getNameAndHeaderIcon(runningTaskInfo, (SuspendLambda) this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            CharSequence charSequence = (CharSequence) pair.component1();
            Bitmap bitmap = (Bitmap) pair.component2();
            AppHeaderViewHolder appHeaderViewHolder = AppHeaderController.this.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            appHeaderViewHolder.setAppName(charSequence);
            AppHeaderViewHolder appHeaderViewHolder2 = AppHeaderController.this.viewHolder;
            (appHeaderViewHolder2 != null ? appHeaderViewHolder2 : null).appIconImageView.setImageBitmap(bitmap);
            if (AppHeaderController.this.desktopState.canEnterDesktopMode()) {
                AppHeaderController appHeaderController2 = AppHeaderController.this;
                if (appHeaderController2.isEducationOrHandleReportingEnabled) {
                    appHeaderController2.notifyCaptionStateChanged();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.caption.AppHeaderController$createHandleMenu$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08801 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $minimumInstancesFound;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08801(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$minimumInstancesFound = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHeaderController.this.new C08801(this.$minimumInstancesFound, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object appToWebIntent;
            boolean z;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppHeaderController appHeaderController = AppHeaderController.this;
                ComponentName componentName = appHeaderController.taskInfo.baseActivity;
                boolean zIsBrowserApp = componentName != null ? AppToWebUtils.isBrowserApp(appHeaderController.userContext, componentName.getPackageName(), appHeaderController.userContext.getUserId()) : false;
                AppHeaderController appHeaderController2 = AppHeaderController.this;
                appHeaderController2.displayController.mDisplayManager.getDisplay(appHeaderController2.taskInfo.displayId);
                AppHeaderController appHeaderController3 = AppHeaderController.this;
                DesktopState desktopState = appHeaderController3.desktopState;
                Intent intent = AppToWebUtils.GenericBrowserIntent;
                AppToWebRepository appToWebRepository = appHeaderController3.appToWebRepository;
                ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderController3.taskInfo;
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
            AppHeaderController appHeaderController4 = AppHeaderController.this;
            boolean z3 = this.$minimumInstancesFound;
            DesktopState desktopState2 = appHeaderController4.desktopState;
            DisplayController displayController = appHeaderController4.displayController;
            MultiInstanceHelper multiInstanceHelper = appHeaderController4.multiInstanceHelper;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = appHeaderController4.taskInfo;
            boolean z4 = multiInstanceHelper.supportsMultiInstanceSplit(runningTaskInfo2.userId, runningTaskInfo2.baseActivity) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MULTI_INSTANCE_FEATURES.isTrue();
            boolean z5 = z4 && z3;
            ActivityManager.RunningTaskInfo runningTaskInfo3 = appHeaderController4.taskInfo;
            boolean z6 = runningTaskInfo3.appCompatTaskInfo.eligibleForUserAspectRatioButton() && runningTaskInfo3.getWindowingMode() == 1;
            boolean zIsRestartMenuEnabledForDisplayMove = appHeaderController4.taskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
            AppHeaderViewHolder appHeaderViewHolder = appHeaderController4.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            appHeaderViewHolder.getClass();
            HandleMenu.HandleMenuFactory handleMenuFactory = appHeaderController4.handleMenuFactory;
            CoroutineScope coroutineScope = appHeaderController4.mainScope;
            Context context = appHeaderController4.decorWindowContext;
            ActivityManager.RunningTaskInfo runningTaskInfo4 = appHeaderController4.taskInfo;
            SurfaceControl surfaceControl = appHeaderController4.decorationSurface;
            Display display = displayController.mDisplayManager.getDisplay(runningTaskInfo4.displayId);
            WindowManagerWrapper windowManagerWrapper = appHeaderController4.windowManagerWrapper;
            WindowDecorationActions windowDecorationActions = appHeaderController4.windowDecorationActions;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = appHeaderController4.taskResourceLoader;
            SplitScreenController splitScreenController = appHeaderController4.splitScreenController;
            boolean zCanEnterDesktopModeOrShowAppHandle = desktopState2.canEnterDesktopModeOrShowAppHandle();
            boolean zIsDesktopModeSupportedOnDisplay = desktopState2.isDesktopModeSupportedOnDisplay(displayController.mDisplayManager.getDisplay(appHeaderController4.taskInfo.displayId));
            DesktopModeUiEventLogger desktopModeUiEventLogger = appHeaderController4.desktopModeUiEventLogger;
            AppHeaderViewHolder appHeaderViewHolder2 = appHeaderController4.viewHolder;
            if (appHeaderViewHolder2 == null) {
                appHeaderViewHolder2 = null;
            }
            View view = appHeaderViewHolder2.rootView;
            CaptionController.CaptionRelayoutResult captionRelayoutResult = appHeaderController4.captionLayoutResult;
            int i2 = (captionRelayoutResult != null ? captionRelayoutResult : null).captionWidth;
            int i3 = (captionRelayoutResult != null ? captionRelayoutResult : null).captionHeight;
            int i4 = (captionRelayoutResult != null ? captionRelayoutResult : null).captionX;
            (captionRelayoutResult != null ? captionRelayoutResult : null).getClass();
            if (captionRelayoutResult == null) {
                captionRelayoutResult = null;
            }
            HandleMenu handleMenuCreate$default = HandleMenu.HandleMenuFactory.create$default(handleMenuFactory, coroutineScope, context, runningTaskInfo4, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, R.layout.desktop_mode_app_header, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, z4, z5, z6, zIsDesktopModeSupportedOnDisplay, zIsRestartMenuEnabledForDisplayMove, z, intent2, desktopModeUiEventLogger, view, i2, i3, i4, captionRelayoutResult.captionTopPadding);
            AppHeaderController$$ExternalSyntheticLambda0 appHeaderController$$ExternalSyntheticLambda0 = new AppHeaderController$$ExternalSyntheticLambda0(1);
            appHeaderController$$ExternalSyntheticLambda0.f$0 = appHeaderController4;
            VarHandle.storeStoreFence();
            AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda1 = new AppHeaderController$$ExternalSyntheticLambda1(2);
            appHeaderController$$ExternalSyntheticLambda1.f$0 = appHeaderController4;
            VarHandle.storeStoreFence();
            AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda12 = new AppHeaderController$$ExternalSyntheticLambda1(3);
            appHeaderController$$ExternalSyntheticLambda12.f$0 = appHeaderController4;
            VarHandle.storeStoreFence();
            AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda13 = new AppHeaderController$$ExternalSyntheticLambda1(4);
            appHeaderController$$ExternalSyntheticLambda13.f$0 = appHeaderController4;
            VarHandle.storeStoreFence();
            AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda14 = new AppHeaderController$$ExternalSyntheticLambda1(5);
            appHeaderController$$ExternalSyntheticLambda14.f$0 = appHeaderController4;
            VarHandle.storeStoreFence();
            handleMenuCreate$default.show(appHeaderController$$ExternalSyntheticLambda0, appHeaderController$$ExternalSyntheticLambda1, appHeaderController$$ExternalSyntheticLambda12, appHeaderController$$ExternalSyntheticLambda13, appHeaderController$$ExternalSyntheticLambda14, appHeaderController4.getInFullImmersive$1());
            appHeaderController4.handleMenu = handleMenuCreate$default;
            appHeaderController4.notifyCaptionStateChanged();
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final Rect calculateValidDragArea() {
        Resources resources = this.context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.desktop_mode_app_details_width_minus_text);
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        int width = appHeaderViewHolder.appNameTextView.getWidth() + dimensionPixelSize;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.freeform_required_visible_empty_space_in_header);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.desktop_mode_right_edge_buttons_width);
        int iWidth = this.taskInfo.configuration.windowConfiguration.getBounds().width();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.taskInfo.displayId);
        if (displayLayout == null) {
            return new Rect();
        }
        int i = displayLayout.mWidth;
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        int i2 = width + dimensionPixelSize3 + dimensionPixelSize2;
        return new Rect(i2 > iWidth ? 0 : dimensionPixelSize3 + (-iWidth) + dimensionPixelSize2, rect.top, i2 > iWidth ? i - iWidth : (i - dimensionPixelSize2) - width, rect.bottom - dimensionPixelSize2);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final boolean close(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        boolean z = this.isEducationOrHandleReportingEnabled;
        DesktopState desktopState = this.desktopState;
        StandaloneCoroutine standaloneCoroutine = this.loadAppInfoJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        closeHandleMenu$2();
        DesktopHeaderManageWindowsMenu desktopHeaderManageWindowsMenu = this.manageWindowsMenu;
        if (desktopHeaderManageWindowsMenu != null) {
            desktopHeaderManageWindowsMenu.animateClose();
        }
        this.manageWindowsMenu = null;
        closeMaximizeMenu$1();
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        (appHeaderViewHolder != null ? appHeaderViewHolder : null).close();
        if (desktopState.canEnterDesktopMode() && z && desktopState.canEnterDesktopMode() && z) {
            this.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(this.taskInfo.taskId));
        }
        return super.close(windowContainerTransaction, transaction);
    }

    public final void closeHandleMenu$2() {
        if (isHandleMenuActive()) {
            AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            appHeaderViewHolder.getClass();
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.close();
            }
            this.handleMenu = null;
            if (this.desktopState.canEnterDesktopMode() && this.isEducationOrHandleReportingEnabled) {
                notifyCaptionStateChanged();
            }
        }
    }

    public final void closeMaximizeMenu$1() {
        MaximizeMenu maximizeMenu = this.maximizeMenu;
        if (maximizeMenu != null) {
            AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda1 = new AppHeaderController$$ExternalSyntheticLambda1(1);
            appHeaderController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            maximizeMenu.close(appHeaderController$$ExternalSyntheticLambda1);
        }
        this.maximizeMenu = null;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final WindowDecorationViewHolder createCaptionView() {
        AppHeaderViewHolder.Factory factory = this.appHeaderViewHolderFactory;
        Context context = this.decorWindowContext;
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        View.OnTouchListener onTouchListener = this.onCaptionTouchListener;
        View.OnClickListener onClickListener = this.onCaptionButtonClickListener;
        View.OnLongClickListener onLongClickListener = this.onLongClickListener;
        View.OnGenericMotionListener onGenericMotionListener = this.onCaptionGenericMotionListener;
        AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda1 = new AppHeaderController$$ExternalSyntheticLambda1(8);
        appHeaderController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        factory.getClass();
        AppHeaderViewHolder appHeaderViewHolderCreate = AppHeaderViewHolder.Factory.create(null, context, windowDecorationActions, onTouchListener, onClickListener, onLongClickListener, onGenericMotionListener, appHeaderController$$ExternalSyntheticLambda1, desktopModeUiEventLogger);
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
        this.viewHolder = appHeaderViewHolderCreate;
        return appHeaderViewHolderCreate;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public final void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        BuildersKt.launch$default(this.mainScope, null, null, new C08801(z, null), 3);
    }

    @Override // com.android.wm.shell.windowdecor.ManageWindowsMenuController
    public final void createManageWindowsMenu(ArrayList arrayList) {
        Rect bounds = this.taskInfo.configuration.windowConfiguration.getBounds();
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        int i = bounds.left;
        CaptionController.CaptionRelayoutResult captionRelayoutResult = this.captionLayoutResult;
        int i2 = i + (captionRelayoutResult != null ? captionRelayoutResult : null).captionX;
        int i3 = bounds.top;
        (captionRelayoutResult != null ? captionRelayoutResult : null).getClass();
        if (captionRelayoutResult == null) {
            captionRelayoutResult = null;
        }
        int i4 = captionRelayoutResult.captionTopPadding + i3;
        DisplayController displayController = this.displayController;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        Context context = this.context;
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        AppHeaderController$sam$java_util_function_Supplier$0 appHeaderController$sam$java_util_function_Supplier$0 = new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlBuilderSupplier);
        AppHeaderController$sam$java_util_function_Supplier$0 appHeaderController$sam$java_util_function_Supplier$02 = new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier);
        int i5 = 0;
        AppHeaderController$$ExternalSyntheticLambda0 appHeaderController$$ExternalSyntheticLambda0 = new AppHeaderController$$ExternalSyntheticLambda0(i5);
        appHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda1 = new AppHeaderController$$ExternalSyntheticLambda1(i5);
        appHeaderController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageWindowsMenu = new DesktopHeaderManageWindowsMenu(runningTaskInfo, i2, i4, displayController, rootTaskDisplayAreaOrganizer, context, desktopUserRepositories, appHeaderController$sam$java_util_function_Supplier$0, appHeaderController$sam$java_util_function_Supplier$02, arrayList, appHeaderController$$ExternalSyntheticLambda0, appHeaderController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void createMaximizeMenu() {
        if (isMaximizeMenuActive()) {
            return;
        }
        this.desktopModeUiEventLogger.log(this.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU);
        DefaultMaximizeMenuFactory defaultMaximizeMenuFactory = this.maximizeMenuFactory;
        SyncTransactionQueue syncTransactionQueue = this.syncQueue;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        DisplayController displayController = this.displayController;
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        Context context = this.decorWindowContext;
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2();
        appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$sam$java_util_function_Supplier$0 appHeaderController$sam$java_util_function_Supplier$0 = new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier);
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        defaultMaximizeMenuFactory.getClass();
        MaximizeMenu maximizeMenuCreate = DefaultMaximizeMenuFactory.create(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, runningTaskInfo, context, appHeaderController$$ExternalSyntheticLambda2, appHeaderController$sam$java_util_function_Supplier$0, desktopModeUiEventLogger);
        boolean inFullImmersive$1 = getInFullImmersive$1();
        boolean z = DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue() && TaskInfoKt.getRequestingImmersive(this.taskInfo);
        boolean z2 = this.taskInfo.isResizeable;
        AppHeaderController$$ExternalSyntheticLambda0 appHeaderController$$ExternalSyntheticLambda0 = new AppHeaderController$$ExternalSyntheticLambda0(2);
        appHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda1 = new AppHeaderController$$ExternalSyntheticLambda1(6);
        appHeaderController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda12 = new AppHeaderController$$ExternalSyntheticLambda1(7);
        appHeaderController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        maximizeMenuCreate.show(inFullImmersive$1, z, z2, appHeaderController$$ExternalSyntheticLambda0, appHeaderController$$ExternalSyntheticLambda1, appHeaderController$$ExternalSyntheticLambda12);
        this.maximizeMenu = maximizeMenuCreate;
    }

    public final void createOpenByDefaultDialog$1() {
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
        AppHeaderController$sam$java_util_function_Supplier$0 appHeaderController$sam$java_util_function_Supplier$0 = new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier);
        CoroutineScope coroutineScope = this.mainScope;
        AppHeaderController$createOpenByDefaultDialog$1 appHeaderController$createOpenByDefaultDialog$1 = new AppHeaderController$createOpenByDefaultDialog$1();
        appHeaderController$createOpenByDefaultDialog$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.openByDefaultDialog = new OpenByDefaultDialog(context, context2, transitions, runningTaskInfo, surfaceControl, displayController, windowDecorTaskResourceLoader, appHeaderController$sam$java_util_function_Supplier$0, coroutineScope, appHeaderController$createOpenByDefaultDialog$1, this.desktopModeUiEventLogger);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final int getCaptionHeight() {
        return getCaptionTopPadding() + this.context.getResources().getDimensionPixelSize(SystemBarUtils.getDesktopViewAppHeaderHeightId());
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final int getCaptionTopPadding() {
        if (!getInFullImmersive$1()) {
            return 0;
        }
        InsetsState insetsState = this.displayController.getInsetsState(this.taskInfo.displayId);
        Rect bounds = this.taskInfo.configuration.windowConfiguration.getBounds();
        return insetsState.calculateInsets(bounds, bounds, WindowInsets.Type.systemBars() & (~WindowInsets.Type.captionBar()), false).top;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final CaptionController.CaptionType getCaptionType() {
        return this.captionType;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final int getCaptionWidth() {
        return this.taskInfo.getConfiguration().windowConfiguration.getBounds().width();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final HandleMenuController getHandleMenuController() {
        return this.handleMenuController;
    }

    public final boolean getInFullImmersive$1() {
        return this.desktopUserRepositories.getProfile(this.taskInfo.userId).isTaskInFullImmersiveState(this.taskInfo.taskId);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final ManageWindowsMenuController getManageWindowsMenuController() {
        return this.manageWindowsMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final MaximizeMenuController getMaximizeMenuController() {
        return this.maximizeMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final List getOccludingElements() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        return appHeaderViewHolder.getOccludingElements();
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public final boolean isHandleMenuActive() {
        return this.handleMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final boolean isMaximizeMenuActive() {
        return this.maximizeMenu != null;
    }

    public final void notifyCaptionStateChanged() {
        boolean z = this.isEducationOrHandleReportingEnabled;
        DesktopState desktopState = this.desktopState;
        if (desktopState.canEnterDesktopMode() && z) {
            if (!this.isCaptionVisible || !this.hasGlobalFocus) {
                if (desktopState.canEnterDesktopMode() && z) {
                    this.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(this.taskInfo.taskId));
                    return;
                }
                return;
            }
            AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            AppHeaderController$$ExternalSyntheticLambda1 appHeaderController$$ExternalSyntheticLambda1 = new AppHeaderController$$ExternalSyntheticLambda1(9);
            appHeaderController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            View view = appHeaderViewHolder.openMenuButton;
            AppHeaderViewHolder$runOnAppChipGlobalLayout$1 appHeaderViewHolder$runOnAppChipGlobalLayout$1 = new AppHeaderViewHolder$runOnAppChipGlobalLayout$1(0);
            appHeaderViewHolder$runOnAppChipGlobalLayout$1.$runnable = appHeaderController$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            view.post(appHeaderViewHolder$runOnAppChipGlobalLayout$1);
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public final void onAnimatingTaskRepositioningOrResize(boolean z) {
        updateViewHolder(this.hasGlobalFocus, z);
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void onMaximizeButtonHoverEnter() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        appHeaderViewHolder.onMaximizeWindowHoverEnter();
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void onMaximizeButtonHoverExit() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        appHeaderViewHolder.maximizeButtonView.cancelHoverAnimation();
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void onMaximizeHoverStateChanged() {
        AppHeaderController$closeMaximizeWindowRunnable$1 appHeaderController$closeMaximizeWindowRunnable$1 = this.closeMaximizeWindowRunnable;
        Handler handler = this.mainHandler;
        if (this.isMaximizeMenuHovered || this.isAppHeaderMaximizeButtonHovered) {
            handler.removeCallbacks(appHeaderController$closeMaximizeWindowRunnable$1);
        } else if (isMaximizeMenuActive()) {
            handler.postDelayed(appHeaderController$closeMaximizeWindowRunnable$1, 150L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:5:0x000d, B:7:0x0014, B:9:0x0018, B:12:0x0023, B:16:0x003b, B:18:0x0043, B:20:0x0050, B:26:0x005a, B:27:0x005d, B:31:0x006a, B:33:0x0076, B:36:0x007d, B:38:0x0085, B:39:0x0089, B:41:0x008d, B:42:0x0090, B:44:0x0095, B:46:0x009c, B:47:0x009f, B:48:0x00a5, B:28:0x0061, B:30:0x0065), top: B:55:0x000d }] */
    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.wm.shell.windowdecor.caption.CaptionController.CaptionRelayoutResult relayout(com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams r8, android.view.SurfaceControl r9, android.view.Display r10, android.content.Context r11, android.view.SurfaceControl.Transaction r12, android.view.SurfaceControl.Transaction r13, android.window.WindowContainerTransaction r14) {
        /*
            r7 = this;
            r1 = 32
            boolean r3 = android.os.Trace.isTagEnabled(r1)
            if (r3 == 0) goto Ld
            java.lang.String r0 = "AppHeaderController#relayout"
            android.os.Trace.traceBegin(r1, r0)
        Ld:
            android.app.ActivityManager$RunningTaskInfo r0 = r7.taskInfo     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r0.isFocused     // Catch: java.lang.Throwable -> L1f
            r4 = 0
            if (r0 != 0) goto L23
            boolean r0 = r7.isAppHeaderMaximizeButtonHovered     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L23
            r7.setAppHeaderMaximizeButtonHovered(r4)     // Catch: java.lang.Throwable -> L1f
            r7.onMaximizeButtonHoverExit()     // Catch: java.lang.Throwable -> L1f
            goto L23
        L1f:
            r0 = move-exception
            r7 = r0
            goto Lae
        L23:
            android.app.ActivityManager$RunningTaskInfo r0 = r7.taskInfo     // Catch: java.lang.Throwable -> L1f
            android.content.res.Configuration r0 = r0.configuration     // Catch: java.lang.Throwable -> L1f
            android.app.ActivityManager$RunningTaskInfo r5 = r8.runningTaskInfo     // Catch: java.lang.Throwable -> L1f
            boolean r6 = r8.hasGlobalFocus     // Catch: java.lang.Throwable -> L1f
            android.content.res.Configuration r5 = r5.configuration     // Catch: java.lang.Throwable -> L1f
            int r0 = r5.diff(r0)     // Catch: java.lang.Throwable -> L1f
            r5 = 1073742340(0x40000204, float:2.000123)
            r0 = r0 & r5
            r5 = 1
            if (r0 == 0) goto L3a
            r0 = r5
            goto L3b
        L3a:
            r0 = r4
        L3b:
            com.android.wm.shell.windowdecor.caption.CaptionController$CaptionRelayoutResult r8 = super.relayout(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L1f
            com.android.wm.shell.windowdecor.HandleMenu r9 = r7.handleMenu     // Catch: java.lang.Throwable -> L1f
            if (r9 == 0) goto L4e
            android.app.ActivityManager$RunningTaskInfo r10 = r7.taskInfo     // Catch: java.lang.Throwable -> L1f
            android.content.res.Configuration r10 = r10.configuration     // Catch: java.lang.Throwable -> L1f
            int r11 = r8.captionX     // Catch: java.lang.Throwable -> L1f
            int r13 = r8.captionTopPadding     // Catch: java.lang.Throwable -> L1f
            r9.relayout(r12, r10, r11, r13)     // Catch: java.lang.Throwable -> L1f
        L4e:
            if (r0 == 0) goto L61
            com.android.wm.shell.apptoweb.OpenByDefaultDialog r9 = r7.openByDefaultDialog     // Catch: java.lang.Throwable -> L1f
            if (r9 == 0) goto L55
            goto L56
        L55:
            r5 = r4
        L56:
            if (r5 == 0) goto L61
            if (r9 == 0) goto L5d
            r9.closeMenu()     // Catch: java.lang.Throwable -> L1f
        L5d:
            r7.createOpenByDefaultDialog$1()     // Catch: java.lang.Throwable -> L1f
            goto L6a
        L61:
            com.android.wm.shell.apptoweb.OpenByDefaultDialog r9 = r7.openByDefaultDialog     // Catch: java.lang.Throwable -> L1f
            if (r9 == 0) goto L6a
            android.app.ActivityManager$RunningTaskInfo r10 = r7.taskInfo     // Catch: java.lang.Throwable -> L1f
            r9.relayout(r10)     // Catch: java.lang.Throwable -> L1f
        L6a:
            android.app.ActivityManager$RunningTaskInfo r9 = r7.taskInfo     // Catch: java.lang.Throwable -> L1f
            boolean r10 = r7.getInFullImmersive$1()     // Catch: java.lang.Throwable -> L1f
            boolean r9 = com.android.wm.shell.windowdecor.extension.TaskInfoKt.isDragResizable(r9, r10)     // Catch: java.lang.Throwable -> L1f
            if (r9 == 0) goto L90
            boolean r9 = r7.isMaximizeMenuActive()     // Catch: java.lang.Throwable -> L1f
            if (r9 != 0) goto L7d
            goto L90
        L7d:
            android.app.ActivityManager$RunningTaskInfo r9 = r7.taskInfo     // Catch: java.lang.Throwable -> L1f
            boolean r9 = r9.isVisible()     // Catch: java.lang.Throwable -> L1f
            if (r9 != 0) goto L89
            r7.closeMaximizeMenu$1()     // Catch: java.lang.Throwable -> L1f
            goto L90
        L89:
            com.android.wm.shell.windowdecor.MaximizeMenu r9 = r7.maximizeMenu     // Catch: java.lang.Throwable -> L1f
            if (r9 == 0) goto L90
            r9.positionMenu(r12)     // Catch: java.lang.Throwable -> L1f
        L90:
            r7.updateViewHolder(r6, r4)     // Catch: java.lang.Throwable -> L1f
            if (r6 != 0) goto La5
            r7.closeHandleMenu$2()     // Catch: java.lang.Throwable -> L1f
            com.android.wm.shell.windowdecor.DesktopHeaderManageWindowsMenu r9 = r7.manageWindowsMenu     // Catch: java.lang.Throwable -> L1f
            if (r9 == 0) goto L9f
            r9.animateClose()     // Catch: java.lang.Throwable -> L1f
        L9f:
            r9 = 0
            r7.manageWindowsMenu = r9     // Catch: java.lang.Throwable -> L1f
            r7.closeMaximizeMenu$1()     // Catch: java.lang.Throwable -> L1f
        La5:
            r7.notifyCaptionStateChanged()     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto Lad
            android.os.Trace.traceEnd(r1)
        Lad:
            return r8
        Lae:
            if (r3 == 0) goto Lb3
            android.os.Trace.traceEnd(r1)
        Lb3:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.caption.AppHeaderController.relayout(com.android.wm.shell.windowdecor.WindowDecoration2$RelayoutParams, android.view.SurfaceControl, android.view.Display, android.content.Context, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.window.WindowContainerTransaction):com.android.wm.shell.windowdecor.caption.CaptionController$CaptionRelayoutResult");
    }

    @Override // com.android.wm.shell.windowdecor.MaximizeMenuController
    public final void setAppHeaderMaximizeButtonHovered(boolean z) {
        this.isAppHeaderMaximizeButtonHovered = z;
        onMaximizeHoverStateChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateViewHolder(boolean r13, boolean r14) {
        /*
            r12 = this;
            r1 = 4096(0x1000, double:2.0237E-320)
            boolean r3 = android.os.Trace.isTagEnabled(r1)
            if (r3 == 0) goto Ld
            java.lang.String r0 = "AppHeaderController#updateViewHolder"
            android.os.Trace.traceBegin(r1, r0)
        Ld:
            android.app.ActivityManager$RunningTaskInfo r0 = r12.taskInfo     // Catch: java.lang.Throwable -> L5e
            int r0 = r0.displayId     // Catch: java.lang.Throwable -> L5e
            com.android.wm.shell.common.DisplayController r4 = r12.displayController     // Catch: java.lang.Throwable -> L5e
            com.android.wm.shell.common.DisplayLayout r0 = r4.getDisplayLayout(r0)     // Catch: java.lang.Throwable -> L5e
            if (r0 != 0) goto L1a
            goto L58
        L1a:
            com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder r4 = r12.viewHolder     // Catch: java.lang.Throwable -> L5e
            if (r4 != 0) goto L1f
            r4 = 0
        L1f:
            com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$HeaderData r5 = new com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$HeaderData     // Catch: java.lang.Throwable -> L5e
            android.app.ActivityManager$RunningTaskInfo r6 = r12.taskInfo     // Catch: java.lang.Throwable -> L5e
            boolean r7 = com.android.wm.shell.desktopmode.DesktopModeUtils.isTaskMaximized(r6, r0)     // Catch: java.lang.Throwable -> L5e
            boolean r8 = r12.getInFullImmersive$1()     // Catch: java.lang.Throwable -> L5e
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP     // Catch: java.lang.Throwable -> L5e
            boolean r0 = r0.isTrue()     // Catch: java.lang.Throwable -> L5e
            r9 = 0
            r10 = 1
            if (r0 != 0) goto L3a
            if (r14 != 0) goto L38
            goto L4f
        L38:
            r10 = r9
            goto L4f
        L3a:
            boolean r0 = r12.getInFullImmersive$1()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L4a
            android.app.ActivityManager$RunningTaskInfo r0 = r12.taskInfo     // Catch: java.lang.Throwable -> L5e
            boolean r0 = com.android.wm.shell.windowdecor.extension.TaskInfoKt.getRequestingImmersive(r0)     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L4a
            r0 = r10
            goto L4b
        L4a:
            r0 = r9
        L4b:
            if (r14 != 0) goto L38
            if (r0 != 0) goto L38
        L4f:
            boolean r11 = r12.isCaptionVisible     // Catch: java.lang.Throwable -> L5e
            r9 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L5e
            r4.bindData(r5)     // Catch: java.lang.Throwable -> L5e
        L58:
            if (r3 == 0) goto L5d
            android.os.Trace.traceEnd(r1)
        L5d:
            return
        L5e:
            r0 = move-exception
            r12 = r0
            if (r3 == 0) goto L65
            android.os.Trace.traceEnd(r1)
        L65:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.caption.AppHeaderController.updateViewHolder(boolean, boolean):void");
    }
}
