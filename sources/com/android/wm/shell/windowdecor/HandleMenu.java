package com.android.wm.shell.windowdecor;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.UserHandle;
import android.util.Property;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Space;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.InputTransferToken;
import android.window.SurfaceSyncGroup;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.DesktopMenuPositionUtilityKt;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleMenu {
    public final int captionHeight;
    public final View captionView;
    public final int captionWidth;
    public final Context context;
    public final DesktopModeUiEventLogger desktopModeUiEventLogger;
    public final Display display;
    public final Point globalMenuPosition;
    public final PointF handleMenuPosition;
    public HandleMenuView handleMenuView;
    public AdditionalViewContainer handleMenuViewContainer;
    public final boolean isBrowserApp;
    public final int layoutResId;
    public StandaloneCoroutine loadAppInfoJob;
    public final CoroutineScope mainScope;
    public final int marginMenuPadding;
    public final int marginMenuTop;
    public final int menuHeight;
    public final int menuWidth;
    public final Intent openInAppOrBrowserIntent;
    public final DesktopModeWindowDecoration parentDecor;
    public final SurfaceControl parentSurface;
    public final boolean shouldShowChangeAspectRatioButton;
    public final boolean shouldShowDesktopModeButton;
    public final boolean shouldShowManageWindowsButton;
    public final boolean shouldShowNewWindowButton;
    public final boolean shouldShowRestartButton;
    public final boolean shouldShowWindowingPill;
    public final SplitScreenController splitScreenController;
    public final Function0 surfaceControlBuilderSupplier;
    public final Function0 surfaceControlTransactionSupplier;
    public final HandleMenuFactory surfaceControlViewHostFactory;
    public final ActivityManager.RunningTaskInfo taskInfo;
    public final WindowDecorTaskResourceLoader taskResourceLoader;
    public final WindowDecorationActions windowDecorationActions;
    public final WindowManagerWrapper windowManagerWrapper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HandleMenuFactory {
        public static final HandleMenuFactory INSTANCE = new HandleMenuFactory();

        public static HandleMenu create$default(HandleMenuFactory handleMenuFactory, CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Intent intent, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5) {
            HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0 handleMenu$HandleMenuFactory$$ExternalSyntheticLambda0 = new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(2);
            HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0 handleMenu$HandleMenuFactory$$ExternalSyntheticLambda02 = new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(3);
            HandleMenuFactory handleMenuFactory2 = new HandleMenuFactory();
            handleMenuFactory.getClass();
            return new HandleMenu(coroutineScope, context, runningTaskInfo, surfaceControl, display, null, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, intent, desktopModeUiEventLogger, view, i2, i3, i4, i5, handleMenu$HandleMenuFactory$$ExternalSyntheticLambda0, handleMenu$HandleMenuFactory$$ExternalSyntheticLambda02, handleMenuFactory2);
        }
    }

    public HandleMenu(CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Intent intent, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, Function0 function0, Function0 function02, HandleMenuFactory handleMenuFactory) {
        this.mainScope = coroutineScope;
        this.context = context;
        this.taskInfo = runningTaskInfo;
        this.parentSurface = surfaceControl;
        this.display = display;
        this.parentDecor = desktopModeWindowDecoration;
        this.windowManagerWrapper = windowManagerWrapper;
        this.windowDecorationActions = windowDecorationActions;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.layoutResId = i;
        this.splitScreenController = splitScreenController;
        this.shouldShowWindowingPill = z;
        this.shouldShowNewWindowButton = z2;
        this.shouldShowManageWindowsButton = z3;
        this.shouldShowChangeAspectRatioButton = z4;
        this.shouldShowDesktopModeButton = z5;
        this.shouldShowRestartButton = z6;
        this.isBrowserApp = z7;
        this.openInAppOrBrowserIntent = intent;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.captionView = view;
        this.captionWidth = i2;
        this.captionHeight = i3;
        this.surfaceControlBuilderSupplier = function0;
        this.surfaceControlTransactionSupplier = function02;
        this.surfaceControlViewHostFactory = handleMenuFactory;
        int iLoadDimensionPixelSize = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_pill_spacing_margin);
        this.menuWidth = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_width);
        int iLoadDimensionPixelSize2 = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_height);
        int iLoadDimensionPixelSize3 = (z ? iLoadDimensionPixelSize2 : (iLoadDimensionPixelSize2 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_windowing_pill_height)) - iLoadDimensionPixelSize) - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_screenshot_height);
        iLoadDimensionPixelSize3 = z2 ? iLoadDimensionPixelSize3 : iLoadDimensionPixelSize3 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_new_window_height);
        iLoadDimensionPixelSize3 = z3 ? iLoadDimensionPixelSize3 : iLoadDimensionPixelSize3 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_manage_windows_height);
        iLoadDimensionPixelSize3 = z4 ? iLoadDimensionPixelSize3 : iLoadDimensionPixelSize3 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_change_aspect_ratio_height);
        iLoadDimensionPixelSize3 = z6 ? iLoadDimensionPixelSize3 : iLoadDimensionPixelSize3 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_restart_button_height);
        if (!z2 && !z3 && !z4 && !z6) {
            iLoadDimensionPixelSize3 -= iLoadDimensionPixelSize;
        }
        this.menuHeight = intent == null ? (iLoadDimensionPixelSize3 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_open_in_browser_pill_height)) - iLoadDimensionPixelSize : iLoadDimensionPixelSize3;
        this.marginMenuTop = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_margin_top);
        this.marginMenuPadding = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_padding_left_bottom_right);
        this.handleMenuPosition = new PointF();
        this.globalMenuPosition = new Point();
        updateHandleMenuPillPositions(i4, i5);
    }

    public static boolean pointInView(View view, float f, float f2) {
        return view != null && ((float) view.getLeft()) <= f && ((float) view.getRight()) >= f && ((float) view.getTop()) <= f2 && ((float) view.getBottom()) >= f2;
    }

    public final void checkMotionEvent(MotionEvent motionEvent) {
        if (!DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue() || this.taskInfo.isFreeform()) {
            PointF pointF = new PointF(motionEvent.getX() - this.handleMenuPosition.x, motionEvent.getY() - this.handleMenuPosition.y);
            HandleMenuView handleMenuView = this.handleMenuView;
            if (handleMenuView != null) {
                HandleMenuImageButton handleMenuImageButton = handleMenuView.collapseMenuButton;
                float f = pointF.x;
                float f2 = pointF.y;
                boolean z = false;
                boolean z2 = handleMenuImageButton != null && ((float) handleMenuImageButton.getLeft()) <= f && ((float) handleMenuImageButton.getRight()) >= f && ((float) handleMenuImageButton.getTop()) <= f2 && ((float) handleMenuImageButton.getBottom()) >= f2;
                int actionMasked = motionEvent.getActionMasked();
                handleMenuView.collapseMenuButton.setHovered(z2 && actionMasked != 1);
                HandleMenuImageButton handleMenuImageButton2 = handleMenuView.collapseMenuButton;
                if (z2 && actionMasked == 0) {
                    z = true;
                }
                handleMenuImageButton2.setPressed(z);
                if (actionMasked == 1 && z2) {
                    handleMenuView.collapseMenuButton.performClick();
                }
            }
        }
    }

    public final void close() {
        StandaloneCoroutine standaloneCoroutine = this.loadAppInfoJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        HandleMenuView handleMenuView = this.handleMenuView;
        if (handleMenuView != null) {
            HandleMenu$$ExternalSyntheticLambda1 handleMenu$$ExternalSyntheticLambda1 = new HandleMenu$$ExternalSyntheticLambda1();
            handleMenu$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            if (handleMenuView.taskInfo.getWindowingMode() != 1 && !TaskInfoKt.isMultiWindow(handleMenuView.taskInfo)) {
                HandleMenuAnimator handleMenuAnimator = handleMenuView.animator;
                View view = handleMenuView.captionView;
                handleMenuAnimator.getClass();
                if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue() && DesktopExperienceFlags.ENABLE_TALL_APP_HEADERS.isTrue()) {
                    handleMenuAnimator.setupHeaderAnimator(view, false);
                } else {
                    List list = handleMenuAnimator.animators;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(handleMenuAnimator.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.0f);
                    objectAnimatorOfFloat.setStartDelay(20L);
                    objectAnimatorOfFloat.setDuration(50L);
                    list.add(objectAnimatorOfFloat);
                    List list2 = handleMenuAnimator.animators;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(handleMenuAnimator.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.0f);
                    objectAnimatorOfFloat2.setStartDelay(20L);
                    objectAnimatorOfFloat2.setDuration(50L);
                    list2.add(objectAnimatorOfFloat2);
                    handleMenuAnimator.animateAppInfoPillFadeOut();
                    handleMenuAnimator.windowingPillClose();
                    handleMenuAnimator.moreActionsPillClose();
                    handleMenuAnimator.openInAppOrBrowserPillClose();
                }
                handleMenuAnimator.runAnimations(handleMenu$$ExternalSyntheticLambda1);
                return;
            }
            HandleMenuAnimator handleMenuAnimator2 = handleMenuView.animator;
            View view2 = handleMenuView.captionView;
            handleMenuAnimator2.getClass();
            if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
                handleMenuAnimator2.setupHandleAnimator(view2, false);
            } else {
                List list3 = handleMenuAnimator2.animators;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(handleMenuAnimator2.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.6f);
                objectAnimatorOfFloat3.setStartDelay(20L);
                objectAnimatorOfFloat3.setDuration(50L);
                list3.add(objectAnimatorOfFloat3);
                List list4 = handleMenuAnimator2.animators;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(handleMenuAnimator2.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.05f);
                objectAnimatorOfFloat4.setStartDelay(20L);
                objectAnimatorOfFloat4.setDuration(50L);
                list4.add(objectAnimatorOfFloat4);
                float f = (-handleMenuAnimator2.captionHeight) / 2;
                List list5 = handleMenuAnimator2.animators;
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(handleMenuAnimator2.appInfoPill, (Property<ViewGroup, Float>) View.TRANSLATION_Y, f);
                objectAnimatorOfFloat5.setStartDelay(20L);
                objectAnimatorOfFloat5.setDuration(50L);
                list5.add(objectAnimatorOfFloat5);
                handleMenuAnimator2.animateAppInfoPillFadeOut();
                handleMenuAnimator2.windowingPillClose();
                handleMenuAnimator2.moreActionsPillClose();
                handleMenuAnimator2.openInAppOrBrowserPillClose();
            }
            handleMenuAnimator2.runAnimations(handleMenu$$ExternalSyntheticLambda1);
        }
    }

    public final int loadDimensionPixelSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.context.getResources().getDimensionPixelSize(i);
    }

    public final void relayout(SurfaceControl.Transaction transaction, Configuration configuration, int i, int i2) {
        AdditionalViewContainer additionalViewContainer = this.handleMenuViewContainer;
        if (additionalViewContainer != null) {
            updateHandleMenuPillPositions(i, i2);
            PointF pointF = this.handleMenuPosition;
            additionalViewContainer.setPosition(transaction, pointF.x, pointF.y);
            HandleMenuView handleMenuView = this.handleMenuView;
            if (handleMenuView != null) {
                handleMenuView.updateSplitScreenButtonOrientation(configuration);
            }
        }
    }

    public final void show(Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z) {
        float f;
        AdditionalViewContainer additionalViewHostViewContainer;
        int i;
        Pair pair;
        Pair pair2;
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("HandleMenu");
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        Context context = this.context;
        View view = this.captionView;
        final int i2 = 0;
        boolean z2 = this.openInAppOrBrowserIntent != null;
        final HandleMenuView handleMenuView = new HandleMenuView();
        handleMenuView.taskInfo = runningTaskInfo;
        handleMenuView.context = context;
        handleMenuView.windowDecorationActions = this.windowDecorationActions;
        handleMenuView.desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        handleMenuView.captionView = view;
        handleMenuView.shouldShowWindowingPill = this.shouldShowWindowingPill;
        handleMenuView.shouldShowBrowserPill = z2;
        boolean z3 = this.shouldShowNewWindowButton;
        handleMenuView.shouldShowNewWindowButton = z3;
        boolean z4 = this.shouldShowManageWindowsButton;
        handleMenuView.shouldShowManageWindowsButton = z4;
        boolean z5 = this.shouldShowChangeAspectRatioButton;
        handleMenuView.shouldShowChangeAspectRatioButton = z5;
        handleMenuView.shouldShowDesktopModeButton = this.shouldShowDesktopModeButton;
        boolean z6 = this.shouldShowRestartButton;
        handleMenuView.shouldShowRestartButton = z6;
        handleMenuView.isBrowserApp = this.isBrowserApp;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.desktop_mode_window_decor_handle_menu, (ViewGroup) null);
        handleMenuView.rootView = viewGroup;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_inset_shift);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_inset_base);
        final int i3 = 1;
        handleMenuView.iconButtonRippleRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_radius);
        handleMenuView.handleMenuCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_corner_radius);
        handleMenuView.iconButtonDrawableInsetsBase = new DrawableInsets(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        handleMenuView.iconButtonDrawableInsetsLeft = new DrawableInsets(dimensionPixelSize, dimensionPixelSize2, 0, dimensionPixelSize2);
        handleMenuView.iconButtonDrawableInsetsRight = new DrawableInsets(0, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        View viewRequireViewById = viewGroup.requireViewById(R.id.app_info_pill);
        handleMenuView.appInfoPill = viewRequireViewById;
        HandleMenuImageButton handleMenuImageButton = (HandleMenuImageButton) viewRequireViewById.requireViewById(R.id.collapse_menu_button);
        handleMenuView.collapseMenuButton = handleMenuImageButton;
        handleMenuView.appIconView = (ImageView) viewRequireViewById.requireViewById(R.id.application_icon);
        handleMenuView.appNameView = (MarqueedTextView) viewRequireViewById.requireViewById(R.id.application_name);
        View viewRequireViewById2 = viewGroup.requireViewById(R.id.windowing_pill);
        handleMenuView.windowingPill = viewRequireViewById2;
        ImageButton imageButton = (ImageButton) viewRequireViewById2.requireViewById(R.id.fullscreen_button);
        handleMenuView.fullscreenBtn = imageButton;
        ImageButton imageButton2 = (ImageButton) viewRequireViewById2.requireViewById(R.id.split_screen_button);
        handleMenuView.splitscreenBtn = imageButton2;
        handleMenuView.splitscreenBtnSpace = (Space) viewRequireViewById2.requireViewById(R.id.split_screen_button_space);
        ImageButton imageButton3 = (ImageButton) viewRequireViewById2.requireViewById(R.id.floating_button);
        handleMenuView.floatingBtn = imageButton3;
        handleMenuView.floatingBtnSpace = (Space) viewRequireViewById2.requireViewById(R.id.floating_button_space);
        ImageButton imageButton4 = (ImageButton) viewRequireViewById2.requireViewById(R.id.desktop_button);
        handleMenuView.desktopBtn = imageButton4;
        handleMenuView.desktopBtnSpace = (Space) viewRequireViewById2.requireViewById(R.id.desktop_button_space);
        View viewRequireViewById3 = viewGroup.requireViewById(R.id.more_actions_pill);
        handleMenuView.moreActionsPill = viewRequireViewById3;
        handleMenuView.screenshotBtn = (HandleMenuActionButton) viewRequireViewById3.requireViewById(R.id.screenshot_button);
        HandleMenuActionButton handleMenuActionButton = (HandleMenuActionButton) viewRequireViewById3.requireViewById(R.id.new_window_button);
        handleMenuView.newWindowBtn = handleMenuActionButton;
        HandleMenuActionButton handleMenuActionButton2 = (HandleMenuActionButton) viewRequireViewById3.requireViewById(R.id.manage_windows_button);
        handleMenuView.manageWindowBtn = handleMenuActionButton2;
        HandleMenuActionButton handleMenuActionButton3 = (HandleMenuActionButton) viewRequireViewById3.requireViewById(R.id.change_aspect_ratio_button);
        handleMenuView.changeAspectRatioBtn = handleMenuActionButton3;
        View viewRequireViewById4 = viewGroup.requireViewById(R.id.handle_menu_restart_pill);
        handleMenuView.restartPill = viewRequireViewById4;
        HandleMenuActionButton handleMenuActionButton4 = (HandleMenuActionButton) viewRequireViewById4.requireViewById(R.id.handle_menu_restart_button);
        handleMenuView.restartBtn = handleMenuActionButton4;
        View viewRequireViewById5 = viewGroup.requireViewById(R.id.open_in_app_or_browser_pill);
        handleMenuView.openInAppOrBrowserPill = viewRequireViewById5;
        HandleMenuActionButton handleMenuActionButton5 = (HandleMenuActionButton) viewRequireViewById5.requireViewById(R.id.open_in_app_or_browser_button);
        handleMenuView.openInAppOrBrowserBtn = handleMenuActionButton5;
        ImageButton imageButton5 = (ImageButton) viewRequireViewById5.requireViewById(R.id.open_by_default_button);
        handleMenuView.openByDefaultBtn = imageButton5;
        final int i4 = 2;
        int i5 = 3;
        List listAsList = Arrays.asList(imageButton, imageButton2, imageButton4, imageButton3, handleMenuActionButton, handleMenuActionButton3, handleMenuActionButton4, handleMenuActionButton2, handleMenuImageButton, imageButton5, handleMenuActionButton5);
        handleMenuView.decorThemeUtil = new DecorThemeUtil(context);
        float f2 = this.captionHeight;
        HandleMenuAnimator handleMenuAnimator = new HandleMenuAnimator();
        handleMenuAnimator.handleMenu = viewGroup;
        int i6 = this.menuWidth;
        handleMenuAnimator.menuWidth = i6;
        handleMenuAnimator.captionHeight = f2;
        handleMenuAnimator.animators = new ArrayList();
        handleMenuAnimator.argbEvaluator = ArgbEvaluator.getInstance();
        handleMenuAnimator.appInfoPill = (ViewGroup) viewGroup.requireViewById(R.id.app_info_pill);
        handleMenuAnimator.windowingPill = (ViewGroup) viewGroup.requireViewById(R.id.windowing_pill);
        handleMenuAnimator.moreActionsPill = (ViewGroup) viewGroup.requireViewById(R.id.more_actions_pill);
        handleMenuAnimator.openInAppOrBrowserPill = (ViewGroup) viewGroup.requireViewById(R.id.open_in_app_or_browser_pill);
        handleMenuAnimator.windowDecorHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_height);
        handleMenuAnimator.handleHeight = context.getResources().getDimensionPixelSize(R.dimen.app_handle_height);
        handleMenuAnimator.handleWidth = context.getResources().getDimensionPixelSize(R.dimen.app_handle_width);
        handleMenuAnimator.handleMenuWidth = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_width);
        handleMenuAnimator.appInfoPillHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_app_info_pill_height);
        handleMenuAnimator.marginMenuTop = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_margin_top);
        handleMenuAnimator.marginMenuLeftRightPadding = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_padding_left_bottom_right);
        handleMenuAnimator.menuItemElevation = context.getResources().getDimensionPixelSize(R.dimen.app_menu_elevation);
        handleMenuAnimator.menuAppIconHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_radius);
        handleMenuAnimator.headerAppIconHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_caption_icon_radius);
        VarHandle.storeStoreFence();
        handleMenuView.animator = handleMenuAnimator;
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(handleMenuView);
        }
        ViewGroup viewGroup2 = handleMenuView.rootView;
        HandleMenuView.AnonymousClass2 anonymousClass2 = new HandleMenuView.AnonymousClass2();
        anonymousClass2.this$0 = handleMenuView;
        VarHandle.storeStoreFence();
        viewGroup2.setOnTouchListener(anonymousClass2);
        handleMenuView.desktopBtn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.HandleMenu.HandleMenuView.3
            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view2, int i7, Bundle bundle) {
                switch (i2) {
                    case 0:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView2 = handleMenuView;
                            handleMenuView2.desktopModeUiEventLogger.log(handleMenuView2.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_DESKTOP_VIEW);
                        }
                        break;
                    case 1:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView3 = handleMenuView;
                            handleMenuView3.desktopModeUiEventLogger.log(handleMenuView3.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_FULLSCREEN);
                        }
                        break;
                    default:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView4 = handleMenuView;
                            handleMenuView4.desktopModeUiEventLogger.log(handleMenuView4.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_SPLIT_SCREEN);
                        }
                        break;
                }
                return super.performAccessibilityAction(view2, i7, bundle);
            }
        });
        handleMenuView.fullscreenBtn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.HandleMenu.HandleMenuView.3
            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view2, int i7, Bundle bundle) {
                switch (i3) {
                    case 0:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView2 = handleMenuView;
                            handleMenuView2.desktopModeUiEventLogger.log(handleMenuView2.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_DESKTOP_VIEW);
                        }
                        break;
                    case 1:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView3 = handleMenuView;
                            handleMenuView3.desktopModeUiEventLogger.log(handleMenuView3.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_FULLSCREEN);
                        }
                        break;
                    default:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView4 = handleMenuView;
                            handleMenuView4.desktopModeUiEventLogger.log(handleMenuView4.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_SPLIT_SCREEN);
                        }
                        break;
                }
                return super.performAccessibilityAction(view2, i7, bundle);
            }
        });
        handleMenuView.splitscreenBtn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.HandleMenu.HandleMenuView.3
            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view2, int i7, Bundle bundle) {
                switch (i4) {
                    case 0:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView2 = handleMenuView;
                            handleMenuView2.desktopModeUiEventLogger.log(handleMenuView2.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_DESKTOP_VIEW);
                        }
                        break;
                    case 1:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView3 = handleMenuView;
                            handleMenuView3.desktopModeUiEventLogger.log(handleMenuView3.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_FULLSCREEN);
                        }
                        break;
                    default:
                        if (i7 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                            HandleMenuView handleMenuView4 = handleMenuView;
                            handleMenuView4.desktopModeUiEventLogger.log(handleMenuView4.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_SPLIT_SCREEN);
                        }
                        break;
                }
                return super.performAccessibilityAction(view2, i7, bundle);
            }
        });
        Context context2 = handleMenuView.context;
        ImageButton imageButton6 = handleMenuView.fullscreenBtn;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
        ViewCompat.replaceAccessibilityAction(imageButton6, accessibilityActionCompat, context2.getString(R.string.app_handle_menu_accessibility_announce, context2.getString(R.string.fullscreen_text)), null);
        ViewCompat.replaceAccessibilityAction(handleMenuView.desktopBtn, accessibilityActionCompat, context2.getString(R.string.app_handle_menu_accessibility_announce, context2.getString(R.string.desktop_text)), null);
        ViewCompat.replaceAccessibilityAction(handleMenuView.splitscreenBtn, accessibilityActionCompat, context2.getString(R.string.app_handle_menu_accessibility_announce, context2.getString(R.string.split_screen_text)), null);
        VarHandle.storeStoreFence();
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
        boolean z7 = z3 || z4 || z5 || z6;
        handleMenuView.taskInfo = runningTaskInfo2;
        ColorScheme colorScheme = handleMenuView.decorThemeUtil.getColorScheme(runningTaskInfo2);
        int iM445toArgb8_81llA = ColorKt.m445toArgb8_81llA(colorScheme.surfaceBright);
        long j = colorScheme.onSurface;
        int iM445toArgb8_81llA2 = ColorKt.m445toArgb8_81llA(j);
        boolean z8 = z7;
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{ColorKt.m445toArgb8_81llA(j), ColorKt.m445toArgb8_81llA(j), ColorKt.m445toArgb8_81llA(colorScheme.primary), ColorKt.m445toArgb8_81llA(j)});
        HandleMenuView.MenuStyle menuStyle = new HandleMenuView.MenuStyle();
        menuStyle.backgroundColor = iM445toArgb8_81llA;
        menuStyle.textColor = iM445toArgb8_81llA2;
        menuStyle.windowingButtonColor = colorStateList;
        VarHandle.storeStoreFence();
        handleMenuView.style = menuStyle;
        handleMenuView.appInfoPill.getBackground().setTint(iM445toArgb8_81llA);
        HandleMenuImageButton handleMenuImageButton2 = handleMenuView.collapseMenuButton;
        handleMenuImageButton2.setImageTintList(ColorStateList.valueOf(iM445toArgb8_81llA2));
        handleMenuImageButton2.taskInfo = handleMenuView.taskInfo;
        handleMenuImageButton2.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(iM445toArgb8_81llA2, handleMenuView.iconButtonRippleRadius, handleMenuView.iconButtonDrawableInsetsBase));
        handleMenuView.appNameView.setTextColor(iM445toArgb8_81llA2);
        handleMenuView.appNameView.startMarquee();
        if (handleMenuView.shouldShowWindowingPill) {
            HandleMenuView.MenuStyle menuStyle2 = handleMenuView.style;
            if (menuStyle2 == null) {
                menuStyle2 = null;
            }
            Drawable background = handleMenuView.windowingPill.getBackground();
            int i7 = menuStyle2.backgroundColor;
            int i8 = menuStyle2.textColor;
            background.setTint(i7);
            handleMenuView.floatingBtn.setVisibility(8);
            handleMenuView.floatingBtnSpace.setVisibility(8);
            if (!DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() && handleMenuView.taskInfo.displayId != 0) {
                handleMenuView.splitscreenBtn.setVisibility(8);
                handleMenuView.splitscreenBtnSpace.setVisibility(8);
            }
            handleMenuView.fullscreenBtn.setSelected(handleMenuView.taskInfo.getWindowingMode() == 1);
            handleMenuView.fullscreenBtn.setEnabled(!(handleMenuView.taskInfo.getWindowingMode() == 1));
            handleMenuView.fullscreenBtn.setImageTintList(menuStyle2.windowingButtonColor);
            handleMenuView.splitscreenBtn.setSelected(TaskInfoKt.isMultiWindow(handleMenuView.taskInfo));
            handleMenuView.splitscreenBtn.setEnabled(!TaskInfoKt.isMultiWindow(handleMenuView.taskInfo));
            handleMenuView.splitscreenBtn.setImageTintList(menuStyle2.windowingButtonColor);
            handleMenuView.floatingBtn.setSelected(handleMenuView.taskInfo.getWindowingMode() == 2);
            handleMenuView.floatingBtn.setEnabled(!(handleMenuView.taskInfo.getWindowingMode() == 2));
            handleMenuView.floatingBtn.setImageTintList(menuStyle2.windowingButtonColor);
            handleMenuView.desktopBtn.setVisibility(!handleMenuView.shouldShowDesktopModeButton ? 8 : 0);
            handleMenuView.desktopBtnSpace.setVisibility(!handleMenuView.shouldShowDesktopModeButton ? 8 : 0);
            handleMenuView.desktopBtn.setSelected(handleMenuView.taskInfo.isFreeform());
            handleMenuView.desktopBtn.setEnabled(!handleMenuView.taskInfo.isFreeform());
            handleMenuView.desktopBtn.setImageTintList(menuStyle2.windowingButtonColor);
            handleMenuView.fullscreenBtn.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i8, handleMenuView.iconButtonRippleRadius, ContextUtils.isRtl(handleMenuView.context) ? handleMenuView.iconButtonDrawableInsetsRight : handleMenuView.iconButtonDrawableInsetsLeft));
            handleMenuView.splitscreenBtn.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i8, handleMenuView.iconButtonRippleRadius, handleMenuView.iconButtonDrawableInsetsBase));
            handleMenuView.updateSplitScreenButtonOrientation(handleMenuView.taskInfo.configuration);
            handleMenuView.floatingBtn.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i8, handleMenuView.iconButtonRippleRadius, handleMenuView.iconButtonDrawableInsetsBase));
            handleMenuView.desktopBtn.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i8, handleMenuView.iconButtonRippleRadius, ContextUtils.isRtl(handleMenuView.context) ? handleMenuView.iconButtonDrawableInsetsLeft : handleMenuView.iconButtonDrawableInsetsRight));
        }
        handleMenuView.moreActionsPill.setVisibility(!z8 ? 8 : 0);
        if (z8) {
            HandleMenuView.MenuStyle menuStyle3 = handleMenuView.style;
            if (menuStyle3 == null) {
                menuStyle3 = null;
            }
            Drawable background2 = handleMenuView.moreActionsPill.getBackground();
            int i9 = menuStyle3.backgroundColor;
            int i10 = menuStyle3.textColor;
            background2.setTint(i9);
            Pair[] pairArr = {new Pair(handleMenuView.screenshotBtn, Boolean.FALSE), new Pair(handleMenuView.newWindowBtn, Boolean.valueOf(handleMenuView.shouldShowNewWindowButton)), new Pair(handleMenuView.manageWindowBtn, Boolean.valueOf(handleMenuView.shouldShowManageWindowsButton)), new Pair(handleMenuView.changeAspectRatioBtn, Boolean.valueOf(handleMenuView.shouldShowChangeAspectRatioButton)), new Pair(handleMenuView.restartBtn, Boolean.valueOf(handleMenuView.shouldShowRestartButton))};
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    pair = null;
                    break;
                }
                pair = pairArr[i11];
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    break;
                } else {
                    i11++;
                }
            }
            HandleMenuActionButton handleMenuActionButton6 = pair != null ? (HandleMenuActionButton) pair.getFirst() : null;
            int i12 = 4;
            while (true) {
                int i13 = i12 - 1;
                pair2 = pairArr[i12];
                if (((Boolean) pair2.getSecond()).booleanValue()) {
                    break;
                }
                if (i13 < 0) {
                    pair2 = null;
                    break;
                } else {
                    i12 = i13;
                    i5 = 3;
                }
            }
            HandleMenuActionButton handleMenuActionButton7 = pair2 != null ? (HandleMenuActionButton) pair2.getFirst() : null;
            int i14 = 0;
            int i15 = 5;
            while (i14 < i15) {
                Pair pair3 = pairArr[i14];
                HandleMenuActionButton handleMenuActionButton8 = (HandleMenuActionButton) pair3.component1();
                boolean zBooleanValue = ((Boolean) pair3.component2()).booleanValue();
                float f3 = Intrinsics.areEqual(handleMenuActionButton8, handleMenuActionButton6) ? handleMenuView.handleMenuCornerRadius : 0.0f;
                float f4 = Intrinsics.areEqual(handleMenuActionButton8, handleMenuActionButton7) ? handleMenuView.handleMenuCornerRadius : 0.0f;
                handleMenuActionButton8.setVisibility(!zBooleanValue ? 8 : 0);
                MarqueedTextView marqueedTextView = handleMenuActionButton8.textView;
                marqueedTextView.setTextColor(i10);
                marqueedTextView.startMarquee();
                handleMenuActionButton8.iconView.setImageTintList(ColorStateList.valueOf(i10));
                float[] fArr = new float[8];
                fArr[0] = f3;
                fArr[1] = f3;
                fArr[2] = f3;
                fArr[i5] = f3;
                fArr[4] = f4;
                fArr[5] = f4;
                fArr[6] = f4;
                fArr[7] = f4;
                handleMenuActionButton8.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i10, fArr, new DrawableInsets(0, i5, 0)));
                i14++;
                i15 = 5;
                i5 = 3;
            }
            f = 0.0f;
            handleMenuView.restartPill.setVisibility(!handleMenuView.shouldShowRestartButton ? 8 : 0);
        } else {
            f = 0.0f;
        }
        HandleMenuView.MenuStyle menuStyle4 = handleMenuView.style;
        if (menuStyle4 == null) {
            menuStyle4 = null;
        }
        View view2 = handleMenuView.openInAppOrBrowserPill;
        view2.setVisibility(!handleMenuView.shouldShowBrowserPill ? 8 : 0);
        Drawable background3 = view2.getBackground();
        int i16 = menuStyle4.backgroundColor;
        int i17 = menuStyle4.textColor;
        background3.setTint(i16);
        String string = handleMenuView.isBrowserApp ? handleMenuView.context.getResources().getString(R.string.open_in_app_text) : handleMenuView.context.getResources().getString(R.string.open_in_browser_text);
        HandleMenuActionButton handleMenuActionButton9 = handleMenuView.openInAppOrBrowserBtn;
        handleMenuActionButton9.setContentDescription(string);
        handleMenuActionButton9.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i17, handleMenuView.handleMenuCornerRadius, new DrawableInsets(0, 3, 0)));
        MarqueedTextView marqueedTextView2 = handleMenuActionButton9.textView;
        marqueedTextView2.setText(string);
        marqueedTextView2.setTextColor(i17);
        marqueedTextView2.startMarquee();
        handleMenuActionButton9.iconView.setImageTintList(ColorStateList.valueOf(i17));
        ImageButton imageButton7 = handleMenuView.openByDefaultBtn;
        imageButton7.setVisibility(handleMenuView.isBrowserApp ? 8 : 0);
        imageButton7.setImageTintList(ColorStateList.valueOf(i17));
        imageButton7.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i17, handleMenuView.iconButtonRippleRadius, ContextUtils.isRtl(handleMenuView.context) ? handleMenuView.iconButtonDrawableInsetsLeft : handleMenuView.iconButtonDrawableInsetsRight));
        HandleMenu$$ExternalSyntheticLambda0 handleMenu$$ExternalSyntheticLambda0 = new HandleMenu$$ExternalSyntheticLambda0();
        handleMenu$$ExternalSyntheticLambda0.f$0 = function1;
        handleMenu$$ExternalSyntheticLambda0.f$1 = this;
        handleMenu$$ExternalSyntheticLambda0.f$2 = function04;
        VarHandle.storeStoreFence();
        handleMenuView.onOpenInAppOrBrowserClickListener = handleMenu$$ExternalSyntheticLambda0;
        handleMenuView.onOpenByDefaultClickListener = function0;
        handleMenuView.onCloseMenuClickListener = function02;
        handleMenuView.onOutsideTouchListener = function03;
        handleMenuView.onHandleMenuClicked = function04;
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new HandleMenu$createHandleMenu$1(this, handleMenuView, null), 3);
        PointF pointF = this.handleMenuPosition;
        int i18 = (int) pointF.x;
        int i19 = (int) pointF.y;
        boolean zIsFreeform = this.taskInfo.isFreeform();
        int i20 = this.menuHeight;
        int i21 = this.marginMenuPadding;
        if ((!zIsFreeform && DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) || z) {
            additionalViewHostViewContainer = new AdditionalSystemViewContainer(this.windowManagerWrapper, this.taskInfo.taskId, i18, i19, (i21 * 2) + i6, i20 + i21, 262152, z ? WindowInsets.Type.systemBars() : 0, false, handleMenuView.rootView);
        } else if (DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
            ViewGroup viewGroup3 = handleMenuView.rootView;
            int i22 = (i21 * 2) + i6;
            int i23 = i20 + i21;
            SurfaceControl surfaceControlBuild = ((SurfaceControl.Builder) this.surfaceControlBuilderSupplier.invoke()).setName("Handle menu of Task=" + this.taskInfo.taskId).setContainerLayer().setParent(this.parentSurface).setCallsite("HandleMenu.createAdditionalViewHostViewContainer").build();
            transaction.setPosition(surfaceControlBuild, (float) i18, (float) i19).setWindowCrop(surfaceControlBuild, i22, i23).show(surfaceControlBuild);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i22, i23, 2, 262152, -2);
            layoutParams.setTitle("Handle menu of task=" + this.taskInfo.taskId);
            layoutParams.setTrustedOverlay();
            SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(this.context, this.display, new WindowlessWindowManager(this.taskInfo.configuration, surfaceControlBuild, (InputTransferToken) null), "WindowDecoration2");
            surfaceControlViewHost.setView(viewGroup3, layoutParams);
            HandleMenu$sam$java_util_function_Supplier$0 handleMenu$sam$java_util_function_Supplier$0 = new HandleMenu$sam$java_util_function_Supplier$0();
            handleMenu$sam$java_util_function_Supplier$0.function = this.surfaceControlTransactionSupplier;
            VarHandle.storeStoreFence();
            additionalViewHostViewContainer = new AdditionalViewHostViewContainer(surfaceControlBuild, surfaceControlViewHost, handleMenu$sam$java_util_function_Supplier$0);
        } else {
            DesktopModeWindowDecoration desktopModeWindowDecoration = this.parentDecor;
            if (desktopModeWindowDecoration == null) {
                throw new IllegalStateException("Expected non-null parent decoration");
            }
            ViewGroup viewGroup4 = handleMenuView.rootView;
            int i24 = (i21 * 2) + i6;
            int i25 = i20 + i21;
            SurfaceControl surfaceControlBuild2 = ((SurfaceControl.Builder) desktopModeWindowDecoration.mSurfaceControlBuilderSupplier.get()).setName("Handle Menu of Task=" + desktopModeWindowDecoration.mTaskInfo.taskId).setContainerLayer().setParent(desktopModeWindowDecoration.mDecorationContainerSurface).setCallsite("WindowDecoration.addWindow").build();
            transaction.setPosition(surfaceControlBuild2, (float) i18, (float) i19).setWindowCrop(surfaceControlBuild2, i24, i25).show(surfaceControlBuild2);
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i24, i25, 2, 262152, -2);
            layoutParams2.setTitle("Additional window of Task=" + desktopModeWindowDecoration.mTaskInfo.taskId);
            layoutParams2.setTrustedOverlay();
            WindowlessWindowManager windowlessWindowManager = new WindowlessWindowManager(desktopModeWindowDecoration.mTaskInfo.configuration, surfaceControlBuild2, (InputTransferToken) null);
            WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory = desktopModeWindowDecoration.mSurfaceControlViewHostFactory;
            Context context3 = desktopModeWindowDecoration.mDecorWindowContext;
            Display display = desktopModeWindowDecoration.mDisplay;
            surfaceControlViewHostFactory.getClass();
            SurfaceControlViewHost surfaceControlViewHost2 = new SurfaceControlViewHost(context3, display, windowlessWindowManager, "WindowDecoration");
            SurfaceControlViewHost.SurfacePackage surfacePackage = surfaceControlViewHost2.getSurfacePackage();
            WindowDecoration$$ExternalSyntheticLambda4 windowDecoration$$ExternalSyntheticLambda4 = new WindowDecoration$$ExternalSyntheticLambda4();
            windowDecoration$$ExternalSyntheticLambda4.f$0 = surfaceControlViewHost2;
            windowDecoration$$ExternalSyntheticLambda4.f$1 = viewGroup4;
            windowDecoration$$ExternalSyntheticLambda4.f$2 = layoutParams2;
            VarHandle.storeStoreFence();
            surfaceSyncGroup.add(surfacePackage, windowDecoration$$ExternalSyntheticLambda4);
            additionalViewHostViewContainer = new AdditionalViewHostViewContainer(surfaceControlBuild2, surfaceControlViewHost2, desktopModeWindowDecoration.mSurfaceControlTransactionSupplier);
        }
        this.handleMenuViewContainer = additionalViewHostViewContainer;
        this.handleMenuView = handleMenuView;
        surfaceSyncGroup.addTransaction(transaction);
        surfaceSyncGroup.markSyncReady();
        HandleMenuView handleMenuView2 = this.handleMenuView;
        if (handleMenuView2 != null) {
            if (handleMenuView2.taskInfo.getWindowingMode() != 1 && !TaskInfoKt.isMultiWindow(handleMenuView2.taskInfo)) {
                HandleMenuAnimator handleMenuAnimator2 = handleMenuView2.animator;
                View view3 = handleMenuView2.captionView;
                handleMenuAnimator2.getClass();
                if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue() && DesktopExperienceFlags.ENABLE_TALL_APP_HEADERS.isTrue()) {
                    handleMenuAnimator2.setupHeaderAnimator(view3, true);
                } else {
                    handleMenuAnimator2.prepareMenuForAnimation();
                    List list = handleMenuAnimator2.animators;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(handleMenuAnimator2.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
                    objectAnimatorOfFloat.setDuration(217L);
                    list.add(objectAnimatorOfFloat);
                    List list2 = handleMenuAnimator2.animators;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(handleMenuAnimator2.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
                    objectAnimatorOfFloat2.setDuration(217L);
                    list2.add(objectAnimatorOfFloat2);
                    handleMenuAnimator2.animateAppInfoPillOpen();
                    handleMenuAnimator2.animateWindowingPillOpen();
                    handleMenuAnimator2.animateMoreActionsPillOpen();
                    handleMenuAnimator2.animateOpenInAppOrBrowserPill();
                }
                HandleMenuAnimator$$ExternalSyntheticLambda0 handleMenuAnimator$$ExternalSyntheticLambda0 = new HandleMenuAnimator$$ExternalSyntheticLambda0(0);
                handleMenuAnimator$$ExternalSyntheticLambda0.f$0 = handleMenuAnimator2;
                VarHandle.storeStoreFence();
                if (handleMenuAnimator2.handleMenu.isAttachedToWindow()) {
                    handleMenuAnimator2.runAnimations(handleMenuAnimator$$ExternalSyntheticLambda0);
                    return;
                }
                View view4 = handleMenuAnimator2.handleMenu;
                HandleMenuAnimator$animateCaptionHandleExpandToOpen$1 handleMenuAnimator$animateCaptionHandleExpandToOpen$1 = new HandleMenuAnimator$animateCaptionHandleExpandToOpen$1(1);
                handleMenuAnimator$animateCaptionHandleExpandToOpen$1.this$0 = handleMenuAnimator2;
                handleMenuAnimator$animateCaptionHandleExpandToOpen$1.$animationCallback = handleMenuAnimator$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                view4.addOnAttachStateChangeListener(handleMenuAnimator$animateCaptionHandleExpandToOpen$1);
                return;
            }
            HandleMenuAnimator handleMenuAnimator3 = handleMenuView2.animator;
            View view5 = handleMenuView2.captionView;
            handleMenuAnimator3.getClass();
            if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
                i = 1;
                handleMenuAnimator3.setupHandleAnimator(view5, true);
            } else {
                handleMenuAnimator3.prepareMenuForAnimation();
                List list3 = handleMenuAnimator3.animators;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(handleMenuAnimator3.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.6f, 1.0f);
                objectAnimatorOfFloat3.setDuration(150L);
                list3.add(objectAnimatorOfFloat3);
                List list4 = handleMenuAnimator3.animators;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(handleMenuAnimator3.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.05f, 1.0f);
                objectAnimatorOfFloat4.setDuration(150L);
                list4.add(objectAnimatorOfFloat4);
                float f5 = (-handleMenuAnimator3.captionHeight) / 2;
                List list5 = handleMenuAnimator3.animators;
                i = 1;
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(handleMenuAnimator3.handleMenu, (Property<View, Float>) View.TRANSLATION_Y, f5, f);
                objectAnimatorOfFloat5.setDuration(150L);
                list5.add(objectAnimatorOfFloat5);
                handleMenuAnimator3.animateAppInfoPillOpen();
                handleMenuAnimator3.animateWindowingPillOpen();
                handleMenuAnimator3.animateMoreActionsPillOpen();
                handleMenuAnimator3.animateOpenInAppOrBrowserPill();
            }
            HandleMenuAnimator$$ExternalSyntheticLambda0 handleMenuAnimator$$ExternalSyntheticLambda02 = new HandleMenuAnimator$$ExternalSyntheticLambda0(i);
            handleMenuAnimator$$ExternalSyntheticLambda02.f$0 = handleMenuAnimator3;
            VarHandle.storeStoreFence();
            if (handleMenuAnimator3.handleMenu.isAttachedToWindow()) {
                handleMenuAnimator3.runAnimations(handleMenuAnimator$$ExternalSyntheticLambda02);
                return;
            }
            View view6 = handleMenuAnimator3.handleMenu;
            HandleMenuAnimator$animateCaptionHandleExpandToOpen$1 handleMenuAnimator$animateCaptionHandleExpandToOpen$12 = new HandleMenuAnimator$animateCaptionHandleExpandToOpen$1(0);
            handleMenuAnimator$animateCaptionHandleExpandToOpen$12.this$0 = handleMenuAnimator3;
            handleMenuAnimator$animateCaptionHandleExpandToOpen$12.$animationCallback = handleMenuAnimator$$ExternalSyntheticLambda02;
            VarHandle.storeStoreFence();
            view6.addOnAttachStateChangeListener(handleMenuAnimator$animateCaptionHandleExpandToOpen$12);
        }
    }

    public final void updateHandleMenuPillPositions(int i, int i2) {
        int iWidth;
        int i3;
        Rect bounds = this.taskInfo.getConfiguration().windowConfiguration.getBounds();
        int i4 = 0;
        this.globalMenuPosition.set(DesktopMenuPositionUtilityKt.calculateMenuPosition(this.splitScreenController, this.taskInfo, this.marginMenuTop, i, i2, this.captionWidth, this.menuWidth, MenuPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1));
        int i5 = this.layoutResId;
        int i6 = this.marginMenuTop;
        int i7 = this.menuWidth;
        if (i5 == R.layout.desktop_mode_app_header) {
            if (MenuPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1) {
                iWidth = bounds.width();
            }
            i3 = i2 + i6;
            this.handleMenuPosition.set(i4, i3);
        }
        if (DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            Point point = this.globalMenuPosition;
            i4 = point.x;
            i3 = point.y;
            this.handleMenuPosition.set(i4, i3);
        }
        iWidth = bounds.width() / 2;
        i7 /= 2;
        i4 = iWidth - i7;
        i3 = i2 + i6;
        this.handleMenuPosition.set(i4, i3);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HandleMenuView implements View.OnClickListener {
        public HandleMenuAnimator animator;
        public ImageView appIconView;
        public View appInfoPill;
        public MarqueedTextView appNameView;
        public View captionView;
        public HandleMenuActionButton changeAspectRatioBtn;
        public HandleMenuImageButton collapseMenuButton;
        public Context context;
        public DecorThemeUtil decorThemeUtil;
        public ImageButton desktopBtn;
        public Space desktopBtnSpace;
        public DesktopModeUiEventLogger desktopModeUiEventLogger;
        public ImageButton floatingBtn;
        public Space floatingBtnSpace;
        public ImageButton fullscreenBtn;
        public int handleMenuCornerRadius;
        public DrawableInsets iconButtonDrawableInsetsBase;
        public DrawableInsets iconButtonDrawableInsetsLeft;
        public DrawableInsets iconButtonDrawableInsetsRight;
        public int iconButtonRippleRadius;
        public boolean isBrowserApp;
        public HandleMenuActionButton manageWindowBtn;
        public View moreActionsPill;
        public HandleMenuActionButton newWindowBtn;
        public Function0 onCloseMenuClickListener;
        public Function0 onHandleMenuClicked;
        public Function0 onOpenByDefaultClickListener;
        public HandleMenu$$ExternalSyntheticLambda0 onOpenInAppOrBrowserClickListener;
        public Function0 onOutsideTouchListener;
        public ImageButton openByDefaultBtn;
        public HandleMenuActionButton openInAppOrBrowserBtn;
        public View openInAppOrBrowserPill;
        public HandleMenuActionButton restartBtn;
        public View restartPill;
        public ViewGroup rootView;
        public HandleMenuActionButton screenshotBtn;
        public boolean shouldShowBrowserPill;
        public boolean shouldShowChangeAspectRatioButton;
        public boolean shouldShowDesktopModeButton;
        public boolean shouldShowManageWindowsButton;
        public boolean shouldShowNewWindowButton;
        public boolean shouldShowRestartButton;
        public boolean shouldShowWindowingPill;
        public ImageButton splitscreenBtn;
        public Space splitscreenBtnSpace;
        public MenuStyle style;
        public ActivityManager.RunningTaskInfo taskInfo;
        public WindowDecorationActions windowDecorationActions;
        public View windowingPill;

        /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.HandleMenu$HandleMenuView$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements View.OnTouchListener {
            public /* synthetic */ HandleMenuView this$0;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 4) {
                    return true;
                }
                Function0 function0 = this.this$0.onOutsideTouchListener;
                if (function0 == null) {
                    return false;
                }
                function0.invoke();
                return false;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class MenuStyle {
            public int backgroundColor;
            public int textColor;
            public ColorStateList windowingButtonColor;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MenuStyle)) {
                    return false;
                }
                MenuStyle menuStyle = (MenuStyle) obj;
                return this.backgroundColor == menuStyle.backgroundColor && this.textColor == menuStyle.textColor && Intrinsics.areEqual(this.windowingButtonColor, menuStyle.windowingButtonColor);
            }

            public final int hashCode() {
                return this.windowingButtonColor.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.textColor, Integer.hashCode(this.backgroundColor) * 31, 31);
            }

            public final String toString() {
                int i = this.backgroundColor;
                int i2 = this.textColor;
                ColorStateList colorStateList = this.windowingButtonColor;
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "MenuStyle(backgroundColor=", ", textColor=", ", windowingButtonColor=");
                sbM.append(colorStateList);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HandleMenu$$ExternalSyntheticLambda0 handleMenu$$ExternalSyntheticLambda0;
            int captionHeight;
            int id = view.getId();
            if (id == R.id.fullscreen_button) {
                WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
                int i = this.taskInfo.taskId;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions).mViewModel;
                WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(i);
                if (windowDecorationWrapper != null) {
                    SplitScreenController splitScreenController = desktopModeWindowDecorViewModel.mSplitScreenController;
                    if (splitScreenController == null || !splitScreenController.isTaskInSplitScreen$1(i)) {
                        desktopModeWindowDecorViewModel.mDesktopTasksController.moveToFullscreen(i, DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON, null);
                    } else {
                        desktopModeWindowDecorViewModel.mSplitScreenController.moveTaskToFullscreen(i, 12);
                    }
                    desktopModeWindowDecorViewModel.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_FULL_SCREEN);
                }
            } else {
                boolean z = true;
                if (id == R.id.split_screen_button) {
                    WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
                    int i2 = this.taskInfo.taskId;
                    DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel2 = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions2).mViewModel;
                    WindowDecorationWrapper windowDecorationWrapper2 = (WindowDecorationWrapper) desktopModeWindowDecorViewModel2.mWindowDecorByTaskId.get(i2);
                    if (windowDecorationWrapper2 != null) {
                        desktopModeWindowDecorViewModel2.mDesktopTasksController.requestSplit(windowDecorationWrapper2.getTaskInfo(), desktopModeWindowDecorViewModel2.mDisplayController.getDisplayContext(windowDecorationWrapper2.getTaskInfo().displayId).getResources().getConfiguration().orientation == 1);
                        desktopModeWindowDecorViewModel2.mDesktopModeUiEventLogger.log(windowDecorationWrapper2.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_SPLIT_SCREEN);
                    }
                } else if (id == R.id.desktop_button) {
                    WindowDecorationActions windowDecorationActions3 = this.windowDecorationActions;
                    int i3 = this.taskInfo.taskId;
                    Parcelable.Creator creator = DesktopModeTransitionSource.CREATOR;
                    DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel3 = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions3).mViewModel;
                    desktopModeWindowDecorViewModel3.getClass();
                    DesktopModeTransitionSource desktopModeTransitionSource = DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON;
                    Handler handler = desktopModeWindowDecorViewModel3.mMainHandler;
                    WindowDecorationWrapper windowDecorationWrapper3 = (WindowDecorationWrapper) desktopModeWindowDecorViewModel3.mWindowDecorByTaskId.get(i3);
                    if (windowDecorationWrapper3 != null) {
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        if (windowDecorationWrapper3.getTaskInfo().configuration.windowConfiguration.getWindowingMode() == 6) {
                            desktopModeWindowDecorViewModel3.mInteractionJankMonitor.begin(windowDecorationWrapper3.getTaskSurface(), desktopModeWindowDecorViewModel3.mContext, handler, 144);
                        } else {
                            desktopModeWindowDecorViewModel3.mInteractionJankMonitor.begin(windowDecorationWrapper3.getTaskSurface(), desktopModeWindowDecorViewModel3.mContext, handler, 112);
                        }
                        desktopModeWindowDecorViewModel3.mLatencyTracker.onActionStart(31);
                        if (windowDecorationWrapper3.defaultWindowDecor != null) {
                            CaptionController captionController = windowDecorationWrapper3.requireDefaultWindowDecor().captionController;
                            if (captionController != null && (captionHeight = captionController.getCaptionHeight()) != 0 && captionController.isCaptionVisible) {
                                WindowDecorationInsets windowDecorationInsets = new WindowDecorationInsets(captionController.taskInfo.token, captionController.insetsOwner, new Rect(0, 0, 0, captionHeight), null, EmptyList.INSTANCE, 0, true, false);
                                if (!windowDecorationInsets.equals(captionController.windowDecorationInsets)) {
                                    windowDecorationInsets.update(windowContainerTransaction);
                                    captionController.windowDecorationInsets = windowDecorationInsets;
                                }
                            }
                        } else {
                            if (windowDecorationWrapper3.desktopWindowDecor == null) {
                                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                            }
                            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper3.requireDesktopWindowDecor();
                            int captionHeight2 = desktopModeWindowDecorationRequireDesktopWindowDecor.getCaptionHeight(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo.getWindowingMode());
                            if (captionHeight2 != 0 && desktopModeWindowDecorationRequireDesktopWindowDecor.mIsCaptionVisible) {
                                WindowDecorationInsets windowDecorationInsets2 = new WindowDecorationInsets(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo.token, desktopModeWindowDecorationRequireDesktopWindowDecor.mOwner, new Rect(0, 0, 0, captionHeight2), null, Collections.EMPTY_LIST, 0, true, false);
                                if (!windowDecorationInsets2.equals(desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorationInsets)) {
                                    desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorationInsets = windowDecorationInsets2;
                                    windowDecorationInsets2.update(windowContainerTransaction);
                                }
                            }
                        }
                        if (!desktopModeWindowDecorViewModel3.mDesktopTasksController.moveTaskToDefaultDeskAndActivate(i3, windowContainerTransaction, desktopModeTransitionSource, null, null)) {
                            desktopModeWindowDecorViewModel3.mLatencyTracker.onActionCancel(31);
                        }
                        desktopModeWindowDecorViewModel3.mDesktopModeUiEventLogger.log(windowDecorationWrapper3.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_DESKTOP_MODE);
                    }
                } else if (id == R.id.floating_button) {
                    WindowDecorationActions windowDecorationActions4 = this.windowDecorationActions;
                    int i4 = this.taskInfo.taskId;
                    DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel4 = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions4).mViewModel;
                    WindowDecorationWrapper windowDecorationWrapper4 = (WindowDecorationWrapper) desktopModeWindowDecorViewModel4.mWindowDecorByTaskId.get(i4);
                    if (windowDecorationWrapper4 != null) {
                        windowDecorationWrapper4.disposeStatusBarInputLayer();
                        desktopModeWindowDecorViewModel4.mDesktopTasksController.requestFloat(windowDecorationWrapper4.getTaskInfo(), null);
                    }
                } else if (id == R.id.new_window_button) {
                    WindowDecorationActions windowDecorationActions5 = this.windowDecorationActions;
                    int i5 = this.taskInfo.taskId;
                    DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel5 = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions5).mViewModel;
                    WindowDecorationWrapper windowDecorationWrapper5 = (WindowDecorationWrapper) desktopModeWindowDecorViewModel5.mWindowDecorByTaskId.get(i5);
                    if (windowDecorationWrapper5 != null) {
                        DesktopTasksController desktopTasksController = desktopModeWindowDecorViewModel5.mDesktopTasksController;
                        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper5.getTaskInfo();
                        desktopTasksController.getClass();
                        int i6 = taskInfo.userId;
                        ComponentName componentName = taskInfo.baseActivity;
                        if (componentName != null) {
                            UserHandle userHandleOf = UserHandle.of(i6);
                            Intent launchIntentForPackage = desktopTasksController.userProfileContexts.getOrCreate(i6).getPackageManager().getLaunchIntentForPackage(componentName.getPackageName());
                            if (launchIntentForPackage != null) {
                                launchIntentForPackage.setFlags(402653184);
                                PendingIntent activityAsUser = PendingIntent.getActivityAsUser(desktopTasksController.context, 0, launchIntentForPackage, 1140850688, null, userHandleOf);
                                Integer deskIdForTask = desktopTasksController.userRepositories.getProfile(i6).getDeskIdForTask(taskInfo.taskId);
                                if (deskIdForTask != null || (deskIdForTask = desktopTasksController.getOrCreateDefaultDeskId(taskInfo.displayId, i6)) != null) {
                                    int iIntValue = deskIdForTask.intValue();
                                    ActivityOptions activityOptionsCreateNewWindowOptions = desktopTasksController.createNewWindowOptions(taskInfo, iIntValue);
                                    int launchWindowingMode = activityOptionsCreateNewWindowOptions.getLaunchWindowingMode();
                                    if (launchWindowingMode == 5) {
                                        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                                        windowContainerTransaction2.sendPendingIntent(activityAsUser, launchIntentForPackage, activityOptionsCreateNewWindowOptions.toBundle());
                                        DesktopTasksController.startLaunchTransition$default(desktopTasksController, 1, windowContainerTransaction2, null, null, Integer.valueOf(iIntValue), taskInfo.displayId, i6, null, null, 392);
                                    } else if (launchWindowingMode == 6) {
                                        WindowContainerTransaction windowContainerTransaction3 = new WindowContainerTransaction();
                                        windowContainerTransaction3.setWindowingMode(taskInfo.token, 0).setBounds(taskInfo.token, new Rect());
                                        SplitScreenController splitScreenController2 = desktopTasksController.splitScreenController;
                                        if (splitScreenController2 == null) {
                                            splitScreenController2 = null;
                                        }
                                        int iDetermineNewInstancePosition = splitScreenController2.determineNewInstancePosition(taskInfo);
                                        SplitScreenController splitScreenController3 = desktopTasksController.splitScreenController;
                                        SplitScreenController splitScreenController4 = splitScreenController3 == null ? null : splitScreenController3;
                                        int userId = desktopTasksController.context.getUserId();
                                        Bundle bundle = activityOptionsCreateNewWindowOptions.toBundle();
                                        DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue();
                                        splitScreenController4.startIntent(activityAsUser, userId, launchIntentForPackage, iDetermineNewInstancePosition, bundle, null, windowContainerTransaction3, true, -1);
                                    }
                                }
                            }
                        }
                        desktopModeWindowDecorViewModel5.mDesktopModeUiEventLogger.log(windowDecorationWrapper5.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MULTI_INSTANCE_NEW_WINDOW_CLICK);
                    }
                } else if (id == R.id.change_aspect_ratio_button) {
                    CompatUIController.launchUserAspectRatioSettingsNoAnimation(((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) this.windowDecorationActions).mContext, this.taskInfo, null);
                } else if (id == R.id.handle_menu_restart_button) {
                    WindowDecorationActions windowDecorationActions6 = this.windowDecorationActions;
                    int i7 = this.taskInfo.taskId;
                    CompatUIController compatUIController = (CompatUIController) ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions6).mCompatUI;
                    compatUIController.getClass();
                    CompatUIInfo compatUIInfo = (CompatUIInfo) compatUIController.mTaskIdToCompatUIInfoMap.get(i7);
                    if (compatUIInfo != null) {
                        compatUIController.onRestartButtonClicked(new android.util.Pair(compatUIInfo.taskInfo, compatUIInfo.listener));
                    }
                } else if (id == R.id.manage_windows_button) {
                    WindowDecorationActions windowDecorationActions7 = this.windowDecorationActions;
                    int i8 = this.taskInfo.taskId;
                    DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel6 = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions7).mViewModel;
                    WindowDecorationWrapper windowDecorationWrapper6 = (WindowDecorationWrapper) desktopModeWindowDecorViewModel6.mWindowDecorByTaskId.get(i8);
                    ShellExecutor shellExecutor = desktopModeWindowDecorViewModel6.mBgExecutor;
                    DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9(z ? 1 : 0);
                    desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$0 = desktopModeWindowDecorViewModel6;
                    desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$1 = windowDecorationWrapper6;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9);
                } else if (id == R.id.collapse_menu_button) {
                    Function0 function0 = this.onCloseMenuClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else if (id == R.id.open_by_default_button) {
                    Function0 function02 = this.onOpenByDefaultClickListener;
                    if (function02 != null) {
                        function02.invoke();
                    }
                } else if (id == R.id.open_in_app_or_browser_button && (handleMenu$$ExternalSyntheticLambda0 = this.onOpenInAppOrBrowserClickListener) != null) {
                    handleMenu$$ExternalSyntheticLambda0.invoke();
                }
            }
            Function0 function03 = this.onHandleMenuClicked;
            if (function03 != null) {
                function03.invoke();
            }
        }

        public final void updateSplitScreenButtonOrientation(Configuration configuration) {
            this.splitscreenBtn.setRotation(SplitScreenUtils.isLeftRightSplit(this.taskInfo.displayId, configuration, this.context.getResources().getBoolean(android.R.bool.config_lockUiMode)) ? 0.0f : 90.0f);
        }

        public static /* synthetic */ void getAppIconView$annotations() {
        }

        public static /* synthetic */ void getAppNameView$annotations() {
        }
    }

    public static /* synthetic */ void getHandleMenuPosition$annotations() {
    }

    public static /* synthetic */ void getHandleMenuView$annotations() {
    }

    public static /* synthetic */ void getHandleMenuViewContainer$annotations() {
    }
}
