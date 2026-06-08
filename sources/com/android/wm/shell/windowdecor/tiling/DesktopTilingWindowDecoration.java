package com.android.wm.shell.windowdecor.tiling;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.DividerHandleView;
import com.android.wm.shell.common.split.DividerRoundedCorner;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.ResizeVeil;
import com.android.wm.shell.windowdecor.TaskPositioner;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTilingWindowDecoration implements Transitions.TransitionHandler, ShellTaskOrganizer.FocusListener, ShellTaskOrganizer.TaskVanishedListener, DragPositioningCallbackUtility.DragEventListener, Transitions.TransitionObserver, FocusTransitionListener, DisplayController.OnDisplaysChangedListener {
    public Configuration configuration;
    public Context context;
    public int deskId;
    public DesktopModeEventLogger desktopModeEventLogger;
    public DesktopState desktopState;
    public DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public int displayId;
    public Rect dividerBounds;
    public int dividerWidth;
    public Integer explodedViewTopTaskId;
    public FocusTransitionObserver focusTransitionObserver;
    public boolean hiddenByOverviewAnimation;
    public InteractionJankMonitor interactionJankMonitor;
    public boolean isDarkMode;
    public boolean isResizing;
    public boolean isTilingFocused;
    public boolean isTilingManagerInitialised;
    public AppResizingHelper leftTaskResizingHelper;
    public HandlerContext mainDispatcher;
    public ShellExecutor mainExecutor;
    public CoroutineScope mainScope;
    public ReturnToDragStartAnimator returnToDragStartAnimator;
    public AppResizingHelper rightTaskResizingHelper;
    public RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    public ShellController shellController;
    public ShellTaskOrganizer shellTaskOrganizer;
    public WindowDecorTaskResourceLoader taskResourceLoader;
    public ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler;
    public Supplier transactionSupplier;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new SurfaceControl.Transaction();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppResizingHelper {
        public Rect bounds;
        public Context displayContext;
        public DisplayController displayController;
        public boolean isInitialised;
        public HandlerContext mainDispatcher;
        public CoroutineScope mainScope;
        public Rect newBounds;
        public ResizeVeil resizeVeil;
        public ActivityManager.RunningTaskInfo taskInfo;
        public WindowDecorTaskResourceLoader taskResourceLoader;
        public Supplier transactionSupplier;
        public Function0 visibilityCallback;
        public WindowDecorationWrapper windowDecoration;

        public final void initIfNeeded() {
            if (this.isInitialised) {
                return;
            }
            Context context = this.displayContext;
            if (context != null) {
                this.resizeVeil = new ResizeVeil(context, this.displayController, this.taskResourceLoader, this.mainScope, this.windowDecoration.getTaskSurface(), this.transactionSupplier, this.taskInfo);
            }
            this.isInitialised = true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static Rect getDividerBoundsForZombieSession(Rect rect, Rect rect2, Rect rect3, Rect rect4, double d, Context context) {
            int iIntValue;
            Resources resources = context.getResources();
            if (resources != null) {
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
                int iRoundToInt = MathKt.roundToInt(((double) dimensionPixelSize) / d);
                Integer numValueOf = rect2 != null ? Integer.valueOf(rect2.left) : null;
                Integer numValueOf2 = rect != null ? Integer.valueOf(rect.right) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue() - (iRoundToInt / 2);
                } else if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue() + (iRoundToInt / 2);
                }
                int iWidth = (rect3.width() * iIntValue) / rect4.width();
                Rect rect5 = new Rect(rect3);
                int i = iWidth - (dimensionPixelSize / 2);
                rect5.left = i;
                rect5.right = i + dimensionPixelSize;
                return rect5;
            }
            return null;
        }
    }

    public static void logD$2(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTilingWindowDecoration", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final Rect getSnapBounds(DesktopTasksController.SnapPosition snapPosition) {
        int i;
        int i2;
        int i3;
        DisplayController displayController = this.displayController;
        int i4 = this.displayId;
        DisplayLayout displayLayout = displayController.getDisplayLayout(i4);
        if (displayLayout == null) {
            return new Rect();
        }
        Context displayContext = displayController.getDisplayContext(i4);
        if (displayContext == null) {
            return new Rect();
        }
        this.dividerWidth = displayContext.getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width);
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
        int iWidth = rect.width() / 2;
        int iOrdinal = snapPosition.ordinal();
        if (iOrdinal == 0) {
            if (appResizingHelper == null) {
                i = (this.dividerWidth / 2) + (rect.right - iWidth);
            } else {
                i = this.dividerWidth + appResizingHelper.bounds.right;
            }
            return new Rect(i, rect.top, rect.right, rect.bottom);
        }
        if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
        if (appResizingHelper2 == null) {
            i2 = rect.left + iWidth;
            i3 = this.dividerWidth / 2;
        } else {
            i2 = appResizingHelper2.bounds.left;
            i3 = this.dividerWidth;
        }
        return new Rect(rect.left, rect.top, i2 - i3, rect.bottom);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final void hideDividerBar() {
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager == null || !desktopTilingDividerWindowManager.dividerShown) {
            return;
        }
        DesktopTilingDividerWindowManager.logD("Hiding tiling divider bar.", new Object[0]);
        ValueAnimator valueAnimator = desktopTilingDividerWindowManager.runningAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = desktopTilingDividerWindowManager.runningAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        desktopTilingDividerWindowManager.runningAnimator = null;
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) desktopTilingDividerWindowManager.transactionSupplier.get();
        transaction.hide(desktopTilingDividerWindowManager.leash);
        transaction.apply();
        desktopTilingDividerWindowManager.dividerShown = false;
    }

    public final DesktopTilingDividerWindowManager initTilingManagerForDisplay(int i, Configuration configuration) {
        final DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
        WindowDecorationWrapper windowDecorationWrapper;
        final SurfaceControl taskSurface;
        Rect rect;
        DisplayController displayController = this.displayController;
        DisplayLayout displayLayout = displayController.getDisplayLayout(i);
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        this.rootTdaOrganizer.attachToDisplayArea(i, builder);
        SurfaceControl surfaceControlBuild = builder.setName("Tiling Divider").setContainerLayer().build();
        Context displayContext = displayController.getDisplayContext(i);
        if (displayContext != null) {
            logD$2("initialising tiling manager for display=%d", Integer.valueOf(i));
            if (displayLayout != null) {
                Rect rect2 = new Rect();
                displayLayout.getStableBounds(rect2);
                AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
                if (appResizingHelper != null) {
                    int i2 = appResizingHelper.bounds.right;
                    AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
                    rect = appResizingHelper2 != null ? new Rect(i2, rect2.top, appResizingHelper2.bounds.left, rect2.bottom) : new Rect();
                } else {
                    rect = new Rect();
                }
                this.dividerBounds = rect;
                Supplier supplier = this.transactionSupplier;
                Rect rect3 = this.dividerBounds;
                if (rect3 == null) {
                    rect3 = null;
                }
                boolean z = this.isDarkMode;
                InteractionJankMonitor interactionJankMonitor = this.interactionJankMonitor;
                desktopTilingDividerWindowManager = new DesktopTilingDividerWindowManager(configuration, surfaceControlBuild, null);
                desktopTilingDividerWindowManager.windowName = "DesktopTilingWindowDecoration";
                desktopTilingDividerWindowManager.leash = surfaceControlBuild;
                desktopTilingDividerWindowManager.transitionHandler = this;
                desktopTilingDividerWindowManager.transactionSupplier = supplier;
                desktopTilingDividerWindowManager.dividerBounds = rect3;
                desktopTilingDividerWindowManager.displayContext = displayContext;
                desktopTilingDividerWindowManager.isDarkMode = z;
                desktopTilingDividerWindowManager.interactionJankMonitor = interactionJankMonitor;
                desktopTilingDividerWindowManager.handleRegionSize = new Size(displayContext.getResources().getDimensionPixelSize(R.dimen.split_divider_handle_region_height), displayContext.getResources().getDimensionPixelSize(R.dimen.split_divider_handle_region_width));
                desktopTilingDividerWindowManager.setTouchRegion = true;
                desktopTilingDividerWindowManager.maxRoundedCornerRadius = displayContext.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius);
                VarHandle.storeStoreFence();
            } else {
                desktopTilingDividerWindowManager = null;
            }
            AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
            if (appResizingHelper3 != null && (windowDecorationWrapper = appResizingHelper3.windowDecoration) != null && (taskSurface = windowDecorationWrapper.getTaskSurface()) != null) {
                if (desktopTilingDividerWindowManager != null) {
                    ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.add(DesktopTilingDividerWindowManager.TAG);
                    spreadBuilder.addSpread(new Object[0]);
                    ProtoLog.v(shellProtoLogGroup, "%s: Generating tiling view host.", spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
                    Context context = desktopTilingDividerWindowManager.displayContext;
                    SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), desktopTilingDividerWindowManager, "DesktopTilingManager");
                    TilingDividerView tilingDividerView = (TilingDividerView) LayoutInflater.from(desktopTilingDividerWindowManager.displayContext).inflate(R.layout.tiling_split_divider, (ViewGroup) null);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((desktopTilingDividerWindowManager.maxRoundedCornerRadius * 2) + desktopTilingDividerWindowManager.dividerBounds.width(), desktopTilingDividerWindowManager.dividerBounds.height(), 2034, 537133096, -3);
                    layoutParams.token = new Binder();
                    layoutParams.setTitle(desktopTilingDividerWindowManager.windowName);
                    layoutParams.privateFlags |= 536870976;
                    surfaceControlViewHost.setView(tilingDividerView, layoutParams);
                    Rect rect4 = new Rect();
                    rect4.set(desktopTilingDividerWindowManager.dividerBounds);
                    tilingDividerView.setup(desktopTilingDividerWindowManager, rect4, desktopTilingDividerWindowManager.handleRegionSize, desktopTilingDividerWindowManager.isDarkMode);
                    final SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) desktopTilingDividerWindowManager.transactionSupplier.get();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(300L);
                    DesktopTilingDividerWindowManager$showDividerBar$1$1 desktopTilingDividerWindowManager$showDividerBar$1$1 = new DesktopTilingDividerWindowManager$showDividerBar$1$1(1);
                    desktopTilingDividerWindowManager$showDividerBar$1$1.$dividerAnimatorT = transaction;
                    desktopTilingDividerWindowManager$showDividerBar$1$1.this$0 = desktopTilingDividerWindowManager;
                    desktopTilingDividerWindowManager$showDividerBar$1$1.$this_apply = valueAnimatorOfFloat;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addUpdateListener(desktopTilingDividerWindowManager$showDividerBar$1$1);
                    valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager$generateViewHost$1$2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            transaction.setAlpha(desktopTilingDividerWindowManager.leash, 1.0f).apply();
                            desktopTilingDividerWindowManager.runningAnimator = null;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            SurfaceControl.Transaction relativeLayer = transaction.setRelativeLayer(desktopTilingDividerWindowManager.leash, taskSurface, 1);
                            DesktopTilingDividerWindowManager desktopTilingDividerWindowManager2 = desktopTilingDividerWindowManager;
                            SurfaceControl surfaceControl = desktopTilingDividerWindowManager2.leash;
                            Rect rect5 = desktopTilingDividerWindowManager2.dividerBounds;
                            relativeLayer.setPosition(surfaceControl, rect5.left - desktopTilingDividerWindowManager2.maxRoundedCornerRadius, rect5.top).setAlpha(desktopTilingDividerWindowManager.leash, 0.0f).show(desktopTilingDividerWindowManager.leash).apply();
                        }
                    });
                    desktopTilingDividerWindowManager.runningAnimator = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                    desktopTilingDividerWindowManager.dividerShown = true;
                    desktopTilingDividerWindowManager.viewHost = surfaceControlViewHost;
                    desktopTilingDividerWindowManager.tilingDividerView = tilingDividerView;
                    desktopTilingDividerWindowManager.updateTouchRegion();
                    tilingDividerView.addOnLayoutChangeListener(desktopTilingDividerWindowManager);
                }
                return desktopTilingDividerWindowManager;
            }
        }
        return null;
    }

    public final boolean moveTiledPairToFront(int i, boolean z) {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        AppResizingHelper appResizingHelper3;
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
        ActivityManager.RunningTaskInfo runningTaskInfo3;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager2;
        ActivityManager.RunningTaskInfo runningTaskInfo4;
        AppResizingHelper appResizingHelper4;
        AppResizingHelper appResizingHelper5;
        ActivityManager.RunningTaskInfo runningTaskInfo5;
        ActivityManager.RunningTaskInfo runningTaskInfo6;
        if (this.isTilingManagerInitialised && z) {
            DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS;
            if (!desktopExperienceFlags.isTrue() && this.isTilingFocused && (((appResizingHelper4 = this.leftTaskResizingHelper) == null || (runningTaskInfo6 = appResizingHelper4.taskInfo) == null || i != runningTaskInfo6.taskId) && ((appResizingHelper5 = this.rightTaskResizingHelper) == null || (runningTaskInfo5 = appResizingHelper5.taskInfo) == null || i != runningTaskInfo5.taskId))) {
                this.isTilingFocused = false;
                return false;
            }
            logD$2("Moving tiled pair to front.", new Object[0]);
            AppResizingHelper appResizingHelper6 = this.leftTaskResizingHelper;
            if (appResizingHelper6 != null && (appResizingHelper = this.rightTaskResizingHelper) != null) {
                DesktopRepository current = this.desktopUserRepositories.getCurrent();
                if (current.isVisibleTask(appResizingHelper6.taskInfo.taskId) && current.isVisibleTask(appResizingHelper.taskInfo.taskId)) {
                    boolean z2 = i == appResizingHelper6.taskInfo.taskId;
                    AppResizingHelper appResizingHelper7 = this.leftTaskResizingHelper;
                    if ((appResizingHelper7 != null && (runningTaskInfo4 = appResizingHelper7.taskInfo) != null && i == runningTaskInfo4.taskId) || ((appResizingHelper2 = this.rightTaskResizingHelper) != null && (runningTaskInfo = appResizingHelper2.taskInfo) != null && i == runningTaskInfo.taskId)) {
                        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.transactionSupplier.get();
                        if (!desktopExperienceFlags.isTrue()) {
                            this.isTilingFocused = true;
                        }
                        AppResizingHelper appResizingHelper8 = this.leftTaskResizingHelper;
                        if (appResizingHelper8 != null && (runningTaskInfo3 = appResizingHelper8.taskInfo) != null && i == runningTaskInfo3.taskId && (desktopTilingDividerWindowManager2 = this.desktopTilingDividerWindowManager) != null) {
                            transaction.setRelativeLayer(desktopTilingDividerWindowManager2.leash, appResizingHelper6.windowDecoration.getTaskSurface(), 1);
                        }
                        AppResizingHelper appResizingHelper9 = this.rightTaskResizingHelper;
                        if (appResizingHelper9 != null && (runningTaskInfo2 = appResizingHelper9.taskInfo) != null && i == runningTaskInfo2.taskId && (desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager) != null) {
                            transaction.setRelativeLayer(desktopTilingDividerWindowManager.leash, appResizingHelper.windowDecoration.getTaskSurface(), 1);
                        }
                        Transitions transitions = this.transitions;
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        AppResizingHelper appResizingHelper10 = this.leftTaskResizingHelper;
                        if (appResizingHelper10 != null && (appResizingHelper3 = this.rightTaskResizingHelper) != null) {
                            if (z2) {
                                windowContainerTransaction.reorder(appResizingHelper3.taskInfo.token, true);
                                windowContainerTransaction.reorder(appResizingHelper10.taskInfo.token, true);
                            } else {
                                windowContainerTransaction.reorder(appResizingHelper10.taskInfo.token, true);
                                windowContainerTransaction.reorder(appResizingHelper3.taskInfo.token, true);
                            }
                        }
                        transitions.startTransition(3, windowContainerTransaction, null);
                        transaction.apply();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
        TilingDividerView tilingDividerView;
        int dividerColor;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager2;
        TilingDividerView tilingDividerView2;
        if (i != this.displayId) {
            return;
        }
        if (configuration == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(this.deskId, "Expected non null tiling config for desk: ").toString());
        }
        Configuration configuration2 = this.configuration;
        if (configuration2 == null) {
            configuration2 = null;
        }
        int iDiff = configuration.diff(configuration2);
        boolean z = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
        boolean z2 = (configuration.uiMode & 48) == 32;
        try {
            if (z2 != this.isDarkMode && this.isTilingManagerInitialised && (desktopTilingDividerWindowManager2 = this.desktopTilingDividerWindowManager) != null && (tilingDividerView2 = desktopTilingDividerWindowManager2.tilingDividerView) != null) {
                DividerHandleView dividerHandleView = tilingDividerView2.handle;
                if (dividerHandleView == null) {
                    dividerHandleView = null;
                }
                dividerHandleView.mPaint.setColor(tilingDividerView2.getResources().getColor(z2 ? R.color.tiling_handle_background_dark : R.color.tiling_handle_background_light, null));
                dividerHandleView.invalidate();
                tilingDividerView2.paint.setColor(tilingDividerView2.getDividerColor());
                DividerRoundedCorner dividerRoundedCorner = tilingDividerView2.corners;
                if (dividerRoundedCorner == null) {
                    dividerRoundedCorner = null;
                }
                dividerRoundedCorner.mDividerBarBackground.setColor(tilingDividerView2.paint.getColor());
                dividerRoundedCorner.invalidate();
                tilingDividerView2.invalidate();
            }
            if (z && (desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager) != null && (tilingDividerView = desktopTilingDividerWindowManager.tilingDividerView) != null && tilingDividerView.paint.getColor() != (dividerColor = tilingDividerView.getDividerColor())) {
                tilingDividerView.paint.setColor(dividerColor);
                DividerRoundedCorner dividerRoundedCorner2 = tilingDividerView.corners;
                DividerRoundedCorner dividerRoundedCorner3 = dividerRoundedCorner2 != null ? dividerRoundedCorner2 : null;
                dividerRoundedCorner3.mDividerBarBackground.setColor(tilingDividerView.paint.getColor());
                dividerRoundedCorner3.invalidate();
                tilingDividerView.invalidate();
            }
            this.configuration = configuration;
        } finally {
            this.isDarkMode = z2;
        }
    }

    public final boolean onDividerHandleMoved(Rect rect, SurfaceControl.Transaction transaction) {
        AppResizingHelper appResizingHelper;
        SurfaceControl.Transaction transaction2;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return false;
        }
        Rect rect2 = new Rect();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.displayId);
        if (displayLayout != null) {
            displayLayout.getStableBounds(rect2);
        }
        if (rect2.isEmpty()) {
            return false;
        }
        Rect rect3 = appResizingHelper2.bounds;
        Rect rect4 = appResizingHelper.bounds;
        Rect rect5 = new Rect(rect3.left, rect3.top, rect.left, rect3.bottom);
        Rect rect6 = new Rect(rect.right, rect4.top, rect4.right, rect4.bottom);
        DesktopState desktopState = this.desktopState;
        int iWidth = rect5.width();
        int iWidth2 = rect3.width();
        DisplayController displayController = this.displayController;
        AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
        if (DragPositioningCallbackUtility.isExceedingWidthConstraint(iWidth, iWidth2, rect2, displayController, appResizingHelper3 != null ? appResizingHelper3.windowDecoration : null, desktopState.canEnterDesktopMode())) {
            return false;
        }
        int iWidth3 = rect6.width();
        int iWidth4 = rect4.width();
        DisplayController displayController2 = this.displayController;
        AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
        if (DragPositioningCallbackUtility.isExceedingWidthConstraint(iWidth3, iWidth4, rect2, displayController2, appResizingHelper4 != null ? appResizingHelper4.windowDecoration : null, desktopState.canEnterDesktopMode())) {
            return false;
        }
        appResizingHelper2.newBounds.set(rect5);
        appResizingHelper.newBounds.set(rect6);
        if (this.isResizing) {
            transaction2 = transaction;
            ResizeVeil resizeVeil = appResizingHelper2.resizeVeil;
            if (resizeVeil == null) {
                resizeVeil = null;
            }
            Rect rect7 = appResizingHelper2.newBounds;
            if (resizeVeil.isVisible) {
                ValueAnimator valueAnimator = resizeVeil.veilAnimator;
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    valueAnimator.removeAllUpdateListeners();
                    valueAnimator.end();
                }
                resizeVeil.relayout(rect7, transaction2);
            }
            ResizeVeil resizeVeil2 = appResizingHelper.resizeVeil;
            ResizeVeil resizeVeil3 = resizeVeil2 != null ? resizeVeil2 : null;
            Rect rect8 = appResizingHelper.newBounds;
            if (resizeVeil3.isVisible) {
                ValueAnimator valueAnimator2 = resizeVeil3.veilAnimator;
                if (valueAnimator2 != null && valueAnimator2.isStarted()) {
                    valueAnimator2.removeAllUpdateListeners();
                    valueAnimator2.end();
                }
                resizeVeil3.relayout(rect8, transaction2);
            }
        } else {
            ResizeVeil resizeVeil4 = appResizingHelper2.resizeVeil;
            if (resizeVeil4 == null) {
                resizeVeil4 = null;
            }
            resizeVeil4.updateTransactionWithShowVeil(transaction, appResizingHelper2.windowDecoration.getTaskSurface(), appResizingHelper2.bounds, appResizingHelper2.taskInfo, false);
            ResizeVeil resizeVeil5 = appResizingHelper.resizeVeil;
            if (resizeVeil5 == null) {
                resizeVeil5 = null;
            }
            resizeVeil5.updateTransactionWithShowVeil(transaction, appResizingHelper.windowDecoration.getTaskSurface(), appResizingHelper.bounds, appResizingHelper.taskInfo, false);
            transaction2 = transaction;
            this.isResizing = true;
        }
        transaction2.apply();
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
    public final void onDragMove(int i) {
        removeTaskIfTiled(i, false, false);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.FocusListener
    public final void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue() || runningTaskInfo == null) {
            return;
        }
        moveTiledPairToFront(runningTaskInfo.taskId, runningTaskInfo.isFocused);
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
            moveTiledPairToFront(runningTaskInfo.taskId, z);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        removeTaskIfTiled(runningTaskInfo.taskId, true, true);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        AppResizingHelper appResizingHelper;
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        AppResizingHelper appResizingHelper2;
        ActivityManager.RunningTaskInfo runningTaskInfo3;
        ActivityManager.RunningTaskInfo runningTaskInfo4;
        ActivityManager.RunningTaskInfo taskInfo;
        if (transitionInfo.getType() == 1021 && this.isTilingManagerInitialised) {
            this.hiddenByOverviewAnimation = true;
            hideDividerBar();
        }
        boolean z = false;
        boolean z2 = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
            if (taskInfo2 != null) {
                if (taskInfo2.getWindowingMode() != 1) {
                    int mode = change.getMode();
                    int type = transitionInfo.getType();
                    if (mode != 4 || type != 1020) {
                        int type2 = transitionInfo.getType();
                        if (change.getTaskInfo() != null && (taskInfo = change.getTaskInfo()) != null && taskInfo.getWindowingMode() == 2 && (type2 == 1 || type2 == 3 || type2 == 6 || type2 == 10)) {
                            removeTaskIfTiled(taskInfo2.taskId, true, taskInfo2.getWindowingMode() == 1);
                        } else if (!taskInfo2.isFreeform()) {
                            removeTaskIfTiled(taskInfo2.taskId, true, true);
                        } else if (change.getMode() == 3) {
                            int i = taskInfo2.taskId;
                            AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
                            if (appResizingHelper3 == null || (runningTaskInfo4 = appResizingHelper3.taskInfo) == null || i != runningTaskInfo4.taskId) {
                                AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
                                if (appResizingHelper4 != null && (runningTaskInfo = appResizingHelper4.taskInfo) != null && i == runningTaskInfo.taskId) {
                                    Function0 function0 = appResizingHelper4.visibilityCallback;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    appResizingHelper4.visibilityCallback = null;
                                }
                            } else {
                                Function0 function02 = appResizingHelper3.visibilityCallback;
                                if (function02 != null) {
                                    function02.invoke();
                                }
                                appResizingHelper3.visibilityCallback = null;
                            }
                            z = z || !((appResizingHelper2 = this.leftTaskResizingHelper) == null || (runningTaskInfo3 = appResizingHelper2.taskInfo) == null || taskInfo2.taskId != runningTaskInfo3.taskId);
                            z2 = z2 || !((appResizingHelper = this.rightTaskResizingHelper) == null || (runningTaskInfo2 = appResizingHelper.taskInfo) == null || taskInfo2.taskId != runningTaskInfo2.taskId);
                        } else if (taskInfo2.displayId != this.displayId) {
                            removeTaskIfTiled(taskInfo2.taskId, false, false);
                        }
                    }
                }
                removeTaskIfTiled(taskInfo2.taskId, false, taskInfo2.getWindowingMode() == 1);
            }
        }
        if (z && z2) {
            logD$2("Tiled tasks brought to front", new Object[0]);
            DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
            if (desktopTilingDividerWindowManager != null) {
                desktopTilingDividerWindowManager.showDividerBar(this.hiddenByOverviewAnimation);
            }
            this.hiddenByOverviewAnimation = false;
        }
        if (transitionInfo.getType() == 1022) {
            Integer num = this.explodedViewTopTaskId;
            if (num != null) {
                moveTiledPairToFront(num.intValue(), true);
            }
            this.explodedViewTopTaskId = null;
        }
    }

    public final void removeLeftTiledTaskFromDesk() {
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        int i = this.displayId;
        int i2 = this.deskId;
        DesktopRepository.logD("removeLeftTiledTaskFromDesk for displayId=%d", Integer.valueOf(i));
        Desk desk = current.desktopData.getDesk(i2);
        if (desk == null) {
            return;
        }
        desk.leftTiledTaskId = null;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
                current.updatePersistentRepository(i);
            } else {
                current.updatePersistentRepositoryForDesk(i2);
            }
        }
    }

    public final void removeRightTiledTaskFromDesk() {
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        int i = this.displayId;
        int i2 = this.deskId;
        DesktopRepository.logD("removeRightTiledTaskFromDesk for displayId=%d", Integer.valueOf(i));
        Desk desk = current.desktopData.getDesk(i2);
        if (desk == null) {
            return;
        }
        desk.rightTiledTaskId = null;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
                current.updatePersistentRepository(i);
            } else {
                current.updatePersistentRepositoryForDesk(i2);
            }
        }
    }

    public final void removeTask(AppResizingHelper appResizingHelper, boolean z, boolean z2) {
        if (appResizingHelper == null) {
            return;
        }
        WindowDecorationWrapper windowDecorationWrapper = appResizingHelper.windowDecoration;
        if (!z) {
            if (windowDecorationWrapper.defaultWindowDecor != null) {
                TaskPositioner taskPositioner = windowDecorationWrapper.requireDefaultWindowDecor().taskDragResizer;
                if (taskPositioner != null) {
                    taskPositioner.removeDragEventListener(this);
                }
            } else {
                if (windowDecorationWrapper.desktopWindowDecor == null) {
                    throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                }
                windowDecorationWrapper.requireDesktopWindowDecor().mTaskDragResizer.removeDragEventListener(this);
            }
            windowDecorationWrapper.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.NONE, z2);
        }
        if (appResizingHelper.isInitialised) {
            ResizeVeil resizeVeil = appResizingHelper.resizeVeil;
            if (resizeVeil == null) {
                resizeVeil = null;
            }
            resizeVeil.dispose();
        }
    }

    public final void removeTaskIfTiled(int i, boolean z, boolean z2) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        ActivityManager.RunningTaskInfo runningTaskInfo3;
        ActivityManager.RunningTaskInfo runningTaskInfo4;
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        Integer numValueOf = null;
        if (appResizingHelper == null || (runningTaskInfo3 = appResizingHelper.taskInfo) == null || i != runningTaskInfo3.taskId) {
            AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
            if (appResizingHelper2 == null || (runningTaskInfo = appResizingHelper2.taskInfo) == null || i != runningTaskInfo.taskId) {
                return;
            }
            logD$2("Removing right tiled task with id=%d", Integer.valueOf(i));
            removeRightTiledTaskFromDesk();
            removeTask(this.rightTaskResizingHelper, z, z2);
            this.rightTaskResizingHelper = null;
            AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
            if (appResizingHelper3 != null && (runningTaskInfo2 = appResizingHelper3.taskInfo) != null) {
                numValueOf = Integer.valueOf(runningTaskInfo2.taskId);
            }
            DesktopTilingWindowDecoration$$ExternalSyntheticLambda0 desktopTilingWindowDecoration$$ExternalSyntheticLambda0 = new DesktopTilingWindowDecoration$$ExternalSyntheticLambda0(1);
            desktopTilingWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
            desktopTilingWindowDecoration$$ExternalSyntheticLambda0.f$1 = z2;
            VarHandle.storeStoreFence();
            if (numValueOf == null || !current.isVisibleTask(numValueOf.intValue())) {
                AppResizingHelper appResizingHelper4 = this.leftTaskResizingHelper;
                if (appResizingHelper4 != null) {
                    appResizingHelper4.visibilityCallback = desktopTilingWindowDecoration$$ExternalSyntheticLambda0;
                }
            } else {
                desktopTilingWindowDecoration$$ExternalSyntheticLambda0.invoke();
            }
            tearDownTiling();
            return;
        }
        logD$2("Removing left tiled task with id=%d", Integer.valueOf(i));
        String strM = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Stack: ", Log.getStackTraceString(new Throwable()));
        int i2 = 0;
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(strM);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTilingWindowDecoration", new Object[0]);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        removeLeftTiledTaskFromDesk();
        removeTask(this.leftTaskResizingHelper, z, z2);
        this.leftTaskResizingHelper = null;
        AppResizingHelper appResizingHelper5 = this.rightTaskResizingHelper;
        if (appResizingHelper5 != null && (runningTaskInfo4 = appResizingHelper5.taskInfo) != null) {
            numValueOf = Integer.valueOf(runningTaskInfo4.taskId);
        }
        DesktopTilingWindowDecoration$$ExternalSyntheticLambda0 desktopTilingWindowDecoration$$ExternalSyntheticLambda02 = new DesktopTilingWindowDecoration$$ExternalSyntheticLambda0(i2);
        desktopTilingWindowDecoration$$ExternalSyntheticLambda02.f$0 = this;
        desktopTilingWindowDecoration$$ExternalSyntheticLambda02.f$1 = z2;
        VarHandle.storeStoreFence();
        if (numValueOf == null || !current.isVisibleTask(numValueOf.intValue())) {
            AppResizingHelper appResizingHelper6 = this.rightTaskResizingHelper;
            if (appResizingHelper6 != null) {
                appResizingHelper6.visibilityCallback = desktopTilingWindowDecoration$$ExternalSyntheticLambda02;
            }
        } else {
            desktopTilingWindowDecoration$$ExternalSyntheticLambda02.invoke();
        }
        tearDownTiling();
    }

    public final void resetTilingSession(boolean z) {
        logD$2("Resetting tiling session.", new Object[0]);
        if (this.leftTaskResizingHelper != null) {
            if (!z) {
                removeLeftTiledTaskFromDesk();
            }
            removeTask(this.leftTaskResizingHelper, false, true);
            this.leftTaskResizingHelper = null;
        }
        if (this.rightTaskResizingHelper != null) {
            if (!z) {
                removeRightTiledTaskFromDesk();
            }
            removeTask(this.rightTaskResizingHelper, false, true);
            this.rightTaskResizingHelper = null;
        }
        tearDownTiling();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return false;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            Rect endAbsBounds = change.getEndAbsBounds();
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height());
            transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height());
        }
        transaction.apply();
        ResizeVeil resizeVeil = appResizingHelper2.resizeVeil;
        if (resizeVeil == null) {
            resizeVeil = null;
        }
        resizeVeil.hideVeil();
        ResizeVeil resizeVeil2 = appResizingHelper.resizeVeil;
        if (resizeVeil2 == null) {
            resizeVeil2 = null;
        }
        resizeVeil2.hideVeil();
        transitionFinishCallback.onTransitionFinished(null);
        return true;
    }

    public final void tearDownTiling() {
        if (this.isTilingManagerInitialised) {
            DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS;
            if (desktopExperienceFlags.isTrue()) {
                FocusTransitionObserver focusTransitionObserver = this.focusTransitionObserver;
                focusTransitionObserver.getClass();
                if (desktopExperienceFlags.isTrue()) {
                    focusTransitionObserver.mLocalListeners.remove(this);
                }
            } else {
                ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
                synchronized (shellTaskOrganizer.mLock) {
                    shellTaskOrganizer.mFocusListeners.remove(this);
                }
            }
        }
        if (this.leftTaskResizingHelper == null && this.rightTaskResizingHelper == null) {
            ShellTaskOrganizer shellTaskOrganizer2 = this.shellTaskOrganizer;
            synchronized (shellTaskOrganizer2.mLock) {
                shellTaskOrganizer2.mTaskVanishedListeners.remove(this);
            }
            this.displayController.removeDisplayWindowListener(this);
        }
        this.isTilingFocused = false;
        this.isTilingManagerInitialised = false;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.release();
        }
        this.desktopTilingDividerWindowManager = null;
    }

    public static /* synthetic */ void getDesktopTilingDividerWindowManager$annotations() {
    }

    public static /* synthetic */ void isTilingManagerInitialised$annotations() {
    }
}
