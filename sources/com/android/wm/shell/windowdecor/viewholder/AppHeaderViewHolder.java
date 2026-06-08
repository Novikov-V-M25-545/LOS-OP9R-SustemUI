package com.android.wm.shell.windowdecor.viewholder;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.internal.util.FrameworkStatsLog;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.windowdecor.MaximizeButtonView;
import com.android.wm.shell.windowdecor.MaximizeButtonView$$ExternalSyntheticLambda3;
import com.android.wm.shell.windowdecor.MaximizeButtonView$startHoverAnimation$1$1;
import com.android.wm.shell.windowdecor.MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.extension.ViewKt;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$HeaderStyle$Background;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions;
import com.android.wm.shell.windowdecor.viewholder.util.DefaultAppHeaderDimensions;
import com.android.wm.shell.windowdecor.viewholder.util.LargeAppHeaderDimensions;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHeaderViewHolder extends WindowDecorationViewHolder {
    public String a11yAnnounceTextClosing;
    public String a11yAnnounceTextFocused;
    public String a11yAnnounceTextMaximize;
    public String a11yAnnounceTextMinimizing;
    public String a11yAnnounceTextRestore;
    public String a11yTextMaximize;
    public String a11yTextRestore;
    public ImageView appIconImageView;
    public TextView appNameTextView;
    public View captionHandle;
    public View captionView;
    public ImageButton closeWindowButton;
    public Context context;
    public ActivityManager.RunningTaskInfo currentTaskInfo;
    public ColorScheme darkColors;
    public DecorThemeUtil decorThemeUtil;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public AppHeaderDimensions dimensions;
    public ImageButton expandMenuButton;
    public ImageView expandMenuErrorImageView;
    public ColorScheme lightColors;
    public MaximizeButtonView maximizeButtonView;
    public ImageButton maximizeWindowButton;
    public ImageButton minimizeWindowButton;
    public View.OnLongClickListener onLongClickListener;
    public View openMenuButton;
    public View rootView;
    public SizeToggleDirection sizeToggleDirection;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public static AppHeaderViewHolder create(View view, Context context, final WindowDecorationActions windowDecorationActions, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger) {
            AppHeaderDimensions defaultAppHeaderDimensions;
            View view2;
            final AppHeaderViewHolder appHeaderViewHolder = new AppHeaderViewHolder();
            appHeaderViewHolder.context = context;
            appHeaderViewHolder.onLongClickListener = onLongClickListener;
            appHeaderViewHolder.desktopModeUiEventLogger = desktopModeUiEventLogger;
            appHeaderViewHolder.decorThemeUtil = new DecorThemeUtil(context);
            appHeaderViewHolder.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
            appHeaderViewHolder.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
            final int i = 0;
            if (DesktopExperienceFlags.ENABLE_TALL_APP_HEADERS.isTrue()) {
                Resources resources = context.getResources();
                DefaultAppHeaderDimensions defaultAppHeaderDimensions2 = new DefaultAppHeaderDimensions(resources);
                LargeAppHeaderDimensions largeAppHeaderDimensions = new LargeAppHeaderDimensions();
                largeAppHeaderDimensions.defaultAppHeaderDimensions = defaultAppHeaderDimensions2;
                largeAppHeaderDimensions.appChipBackgroundInsets = new DrawableInsets(resources.getDimensionPixelSize(R.dimen.desktop_mode_header_app_chip_ripple_inset_vertical_large), 2, 0);
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_minimize_ripple_inset_large);
                largeAppHeaderDimensions.minimizeBackgroundInsets = new DrawableInsets(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_maximize_ripple_inset_large);
                largeAppHeaderDimensions.maximizeBackgroundInsets = new DrawableInsets(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_close_ripple_inset_large);
                largeAppHeaderDimensions.closeBackgroundInsets = new DrawableInsets(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
                largeAppHeaderDimensions.windowControlButtonWidth = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_width_large);
                largeAppHeaderDimensions.windowControlButtonHeight = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_height_large);
                largeAppHeaderDimensions.windowControlButtonPadding = new Rect(resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large), resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large), resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large), resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large));
                VarHandle.storeStoreFence();
                defaultAppHeaderDimensions = largeAppHeaderDimensions;
            } else {
                defaultAppHeaderDimensions = new DefaultAppHeaderDimensions(context.getResources());
            }
            appHeaderViewHolder.dimensions = defaultAppHeaderDimensions;
            if (view != null) {
                view2 = view;
            } else {
                if (!DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
                    throw new IllegalStateException("App Header root view should not be null");
                }
                view2 = (WindowDecorLinearLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_app_header, (ViewGroup) null);
            }
            appHeaderViewHolder.rootView = view2;
            View viewRequireViewById = view2.requireViewById(R.id.desktop_mode_caption);
            appHeaderViewHolder.captionView = viewRequireViewById;
            View viewRequireViewById2 = view2.requireViewById(R.id.caption_handle);
            appHeaderViewHolder.captionHandle = viewRequireViewById2;
            View viewRequireViewById3 = view2.requireViewById(R.id.open_menu_button);
            appHeaderViewHolder.openMenuButton = viewRequireViewById3;
            ImageButton imageButton = (ImageButton) view2.requireViewById(R.id.close_window);
            appHeaderViewHolder.closeWindowButton = imageButton;
            appHeaderViewHolder.expandMenuButton = (ImageButton) view2.requireViewById(R.id.expand_menu_button);
            MaximizeButtonView maximizeButtonView = (MaximizeButtonView) view2.requireViewById(R.id.maximize_button_view);
            appHeaderViewHolder.maximizeButtonView = maximizeButtonView;
            ImageButton imageButton2 = (ImageButton) view2.requireViewById(R.id.maximize_window);
            appHeaderViewHolder.maximizeWindowButton = imageButton2;
            ImageButton imageButton3 = (ImageButton) view2.requireViewById(R.id.minimize_window);
            appHeaderViewHolder.minimizeWindowButton = imageButton3;
            appHeaderViewHolder.appNameTextView = (TextView) view2.requireViewById(R.id.application_name);
            appHeaderViewHolder.appIconImageView = (ImageView) view2.requireViewById(R.id.application_icon);
            appHeaderViewHolder.expandMenuErrorImageView = (ImageView) view2.requireViewById(R.id.expand_menu_error);
            appHeaderViewHolder.a11yAnnounceTextMaximize = context.getString(R.string.app_header_talkback_action_maximize_button_text);
            appHeaderViewHolder.a11yAnnounceTextRestore = context.getString(R.string.app_header_talkback_action_restore_button_text);
            context.getString(R.string.desktop_mode_talkback_state_opening);
            appHeaderViewHolder.a11yAnnounceTextMinimizing = context.getString(R.string.desktop_mode_talkback_state_minimizing);
            appHeaderViewHolder.a11yAnnounceTextClosing = context.getString(R.string.desktop_mode_talkback_state_closing);
            viewRequireViewById.setOnTouchListener(onTouchListener);
            viewRequireViewById2.setOnTouchListener(onTouchListener);
            viewRequireViewById3.setOnClickListener(onClickListener);
            viewRequireViewById3.setOnTouchListener(onTouchListener);
            AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda0 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(0);
            appHeaderViewHolder$$ExternalSyntheticLambda0.f$0 = onClickListener;
            VarHandle.storeStoreFence();
            ViewKt.throttleFirstClicks(imageButton, appHeaderViewHolder$$ExternalSyntheticLambda0);
            final int i2 = 1;
            AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda02 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(1);
            appHeaderViewHolder$$ExternalSyntheticLambda02.f$0 = onClickListener;
            VarHandle.storeStoreFence();
            ViewKt.throttleFirstClicks(imageButton2, appHeaderViewHolder$$ExternalSyntheticLambda02);
            imageButton2.setOnTouchListener(onTouchListener);
            imageButton2.setOnGenericMotionListener(onGenericMotionListener);
            imageButton2.setOnLongClickListener(onLongClickListener);
            imageButton.setOnTouchListener(onTouchListener);
            AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda03 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(2);
            appHeaderViewHolder$$ExternalSyntheticLambda03.f$0 = onClickListener;
            VarHandle.storeStoreFence();
            ViewKt.throttleFirstClicks(imageButton3, appHeaderViewHolder$$ExternalSyntheticLambda03);
            imageButton3.setOnTouchListener(onTouchListener);
            maximizeButtonView.onHoverAnimationFinishedListener = function0;
            ViewGroup.LayoutParams layoutParams = viewRequireViewById3.getLayoutParams();
            layoutParams.height = defaultAppHeaderDimensions.getWindowControlButtonHeight();
            viewRequireViewById3.setLayoutParams(layoutParams);
            for (ImageButton imageButton4 : Arrays.asList(imageButton3, imageButton)) {
                ViewGroup.LayoutParams layoutParams2 = imageButton4.getLayoutParams();
                layoutParams2.width = appHeaderViewHolder.dimensions.getWindowControlButtonWidth();
                layoutParams2.height = appHeaderViewHolder.dimensions.getWindowControlButtonHeight();
                imageButton4.setLayoutParams(layoutParams2);
                imageButton4.setPadding(appHeaderViewHolder.dimensions.getWindowControlButtonPadding().left, appHeaderViewHolder.dimensions.getWindowControlButtonPadding().top, appHeaderViewHolder.dimensions.getWindowControlButtonPadding().right, appHeaderViewHolder.dimensions.getWindowControlButtonPadding().bottom);
            }
            MaximizeButtonView maximizeButtonView2 = appHeaderViewHolder.maximizeButtonView;
            int windowControlButtonWidth = appHeaderViewHolder.dimensions.getWindowControlButtonWidth();
            int windowControlButtonHeight = appHeaderViewHolder.dimensions.getWindowControlButtonHeight();
            Rect rect = new Rect(appHeaderViewHolder.dimensions.getWindowControlButtonPadding().left, appHeaderViewHolder.dimensions.getWindowControlButtonPadding().top, appHeaderViewHolder.dimensions.getWindowControlButtonPadding().right, appHeaderViewHolder.dimensions.getWindowControlButtonPadding().bottom);
            ViewGroup.LayoutParams layoutParams3 = maximizeButtonView2.getLayoutParams();
            layoutParams3.width = windowControlButtonWidth;
            layoutParams3.height = windowControlButtonHeight;
            maximizeButtonView2.setLayoutParams(layoutParams3);
            ImageButton imageButton5 = maximizeButtonView2.maximizeWindow;
            ViewGroup.LayoutParams layoutParams4 = imageButton5.getLayoutParams();
            layoutParams4.width = windowControlButtonWidth;
            layoutParams4.height = windowControlButtonHeight;
            imageButton5.setLayoutParams(layoutParams4);
            maximizeButtonView2.maximizeWindow.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            ViewStub viewStub = maximizeButtonView2.stubProgressBarContainer;
            ViewStub viewStub2 = viewStub == null ? null : viewStub;
            if (viewStub == null) {
                viewStub = null;
            }
            ViewGroup.LayoutParams layoutParams5 = viewStub.getLayoutParams();
            layoutParams5.width = windowControlButtonWidth;
            layoutParams5.height = windowControlButtonHeight;
            viewStub2.setLayoutParams(layoutParams5);
            MaximizeButtonView$$ExternalSyntheticLambda3 maximizeButtonView$$ExternalSyntheticLambda3 = new MaximizeButtonView$$ExternalSyntheticLambda3();
            maximizeButtonView$$ExternalSyntheticLambda3.f$0 = windowControlButtonWidth;
            maximizeButtonView$$ExternalSyntheticLambda3.f$1 = windowControlButtonHeight;
            VarHandle.storeStoreFence();
            maximizeButtonView2.onProgressBarInflated(maximizeButtonView$$ExternalSyntheticLambda3);
            final AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snap_left, appHeaderViewHolder.context.getString(R.string.desktop_mode_a11y_action_snap_left));
            final AccessibilityNodeInfo.AccessibilityAction accessibilityAction2 = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snap_right, appHeaderViewHolder.context.getString(R.string.desktop_mode_a11y_action_snap_right));
            final AccessibilityNodeInfo.AccessibilityAction accessibilityAction3 = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_maximize_restore, appHeaderViewHolder.context.getString(R.string.desktop_mode_a11y_action_maximize_restore));
            final int i3 = 0;
            appHeaderViewHolder.captionHandle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.6
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo accessibilityNodeInfo) {
                    switch (i3) {
                        case 0:
                            super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                            accessibilityNodeInfo.addAction(accessibilityAction);
                            accessibilityNodeInfo.addAction(accessibilityAction2);
                            accessibilityNodeInfo.addAction(accessibilityAction3);
                            accessibilityNodeInfo.setLiveRegion(1);
                            accessibilityNodeInfo.setScreenReaderFocusable(false);
                            break;
                        default:
                            super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                            accessibilityNodeInfo.addAction(accessibilityAction);
                            accessibilityNodeInfo.addAction(accessibilityAction2);
                            accessibilityNodeInfo.addAction(accessibilityAction3);
                            view3.setClickable(true);
                            break;
                    }
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view3, int i4, Bundle bundle) {
                    switch (i3) {
                        case 0:
                            if (i4 == R.id.action_snap_left) {
                                AppHeaderViewHolder appHeaderViewHolder2 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger2 = appHeaderViewHolder2.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder2.currentTaskInfo;
                                if (runningTaskInfo == null) {
                                    runningTaskInfo = null;
                                }
                                desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_LEFT);
                                WindowDecorationActions windowDecorationActions2 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo2 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions2.onLeftSnap((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i4 == R.id.action_snap_right) {
                                AppHeaderViewHolder appHeaderViewHolder3 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger3 = appHeaderViewHolder3.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo3 = appHeaderViewHolder3.currentTaskInfo;
                                if (runningTaskInfo3 == null) {
                                    runningTaskInfo3 = null;
                                }
                                desktopModeUiEventLogger3.log(runningTaskInfo3, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_RIGHT);
                                WindowDecorationActions windowDecorationActions3 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo4 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions3.onRightSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i4 == R.id.action_maximize_restore) {
                                AppHeaderViewHolder appHeaderViewHolder4 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger4 = appHeaderViewHolder4.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo5 = appHeaderViewHolder4.currentTaskInfo;
                                if (runningTaskInfo5 == null) {
                                    runningTaskInfo5 = null;
                                }
                                desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_MAXIMIZE_RESTORE);
                                WindowDecorationActions windowDecorationActions4 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo6 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions4.onMaximizeOrRestore((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            }
                            break;
                        default:
                            if (i4 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                                view3.clearFocus();
                                view3.clearAccessibilityFocus();
                                view3.requestFocus();
                                AppHeaderViewHolder appHeaderViewHolder5 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger5 = appHeaderViewHolder5.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo7 = appHeaderViewHolder5.currentTaskInfo;
                                desktopModeUiEventLogger5.log(runningTaskInfo7 != null ? runningTaskInfo7 : null, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MAXIMIZE_RESTORE_BUTTON);
                                view3.performClick();
                            } else if (i4 == R.id.action_snap_left) {
                                AppHeaderViewHolder appHeaderViewHolder6 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger6 = appHeaderViewHolder6.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo8 = appHeaderViewHolder6.currentTaskInfo;
                                if (runningTaskInfo8 == null) {
                                    runningTaskInfo8 = null;
                                }
                                desktopModeUiEventLogger6.log(runningTaskInfo8, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_LEFT);
                                WindowDecorationActions windowDecorationActions5 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo9 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions5.onLeftSnap((runningTaskInfo9 != null ? runningTaskInfo9 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i4 == R.id.action_snap_right) {
                                AppHeaderViewHolder appHeaderViewHolder7 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger7 = appHeaderViewHolder7.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo10 = appHeaderViewHolder7.currentTaskInfo;
                                if (runningTaskInfo10 == null) {
                                    runningTaskInfo10 = null;
                                }
                                desktopModeUiEventLogger7.log(runningTaskInfo10, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_RIGHT);
                                WindowDecorationActions windowDecorationActions6 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo11 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions6.onRightSnap((runningTaskInfo11 != null ? runningTaskInfo11 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i4 == R.id.action_maximize_restore) {
                                AppHeaderViewHolder appHeaderViewHolder8 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger8 = appHeaderViewHolder8.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo12 = appHeaderViewHolder8.currentTaskInfo;
                                if (runningTaskInfo12 == null) {
                                    runningTaskInfo12 = null;
                                }
                                desktopModeUiEventLogger8.log(runningTaskInfo12, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_MAXIMIZE_RESTORE);
                                WindowDecorationActions windowDecorationActions7 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo13 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions7.onMaximizeOrRestore((runningTaskInfo13 != null ? runningTaskInfo13 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            }
                            break;
                    }
                    return super.performAccessibilityAction(view3, i4, bundle);
                }
            });
            final int i4 = 1;
            appHeaderViewHolder.maximizeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.6
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo accessibilityNodeInfo) {
                    switch (i4) {
                        case 0:
                            super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                            accessibilityNodeInfo.addAction(accessibilityAction);
                            accessibilityNodeInfo.addAction(accessibilityAction2);
                            accessibilityNodeInfo.addAction(accessibilityAction3);
                            accessibilityNodeInfo.setLiveRegion(1);
                            accessibilityNodeInfo.setScreenReaderFocusable(false);
                            break;
                        default:
                            super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                            accessibilityNodeInfo.addAction(accessibilityAction);
                            accessibilityNodeInfo.addAction(accessibilityAction2);
                            accessibilityNodeInfo.addAction(accessibilityAction3);
                            view3.setClickable(true);
                            break;
                    }
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view3, int i42, Bundle bundle) {
                    switch (i4) {
                        case 0:
                            if (i42 == R.id.action_snap_left) {
                                AppHeaderViewHolder appHeaderViewHolder2 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger2 = appHeaderViewHolder2.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder2.currentTaskInfo;
                                if (runningTaskInfo == null) {
                                    runningTaskInfo = null;
                                }
                                desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_LEFT);
                                WindowDecorationActions windowDecorationActions2 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo2 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions2.onLeftSnap((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i42 == R.id.action_snap_right) {
                                AppHeaderViewHolder appHeaderViewHolder3 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger3 = appHeaderViewHolder3.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo3 = appHeaderViewHolder3.currentTaskInfo;
                                if (runningTaskInfo3 == null) {
                                    runningTaskInfo3 = null;
                                }
                                desktopModeUiEventLogger3.log(runningTaskInfo3, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_RIGHT);
                                WindowDecorationActions windowDecorationActions3 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo4 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions3.onRightSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i42 == R.id.action_maximize_restore) {
                                AppHeaderViewHolder appHeaderViewHolder4 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger4 = appHeaderViewHolder4.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo5 = appHeaderViewHolder4.currentTaskInfo;
                                if (runningTaskInfo5 == null) {
                                    runningTaskInfo5 = null;
                                }
                                desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_MAXIMIZE_RESTORE);
                                WindowDecorationActions windowDecorationActions4 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo6 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions4.onMaximizeOrRestore((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            }
                            break;
                        default:
                            if (i42 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                                view3.clearFocus();
                                view3.clearAccessibilityFocus();
                                view3.requestFocus();
                                AppHeaderViewHolder appHeaderViewHolder5 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger5 = appHeaderViewHolder5.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo7 = appHeaderViewHolder5.currentTaskInfo;
                                desktopModeUiEventLogger5.log(runningTaskInfo7 != null ? runningTaskInfo7 : null, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MAXIMIZE_RESTORE_BUTTON);
                                view3.performClick();
                            } else if (i42 == R.id.action_snap_left) {
                                AppHeaderViewHolder appHeaderViewHolder6 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger6 = appHeaderViewHolder6.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo8 = appHeaderViewHolder6.currentTaskInfo;
                                if (runningTaskInfo8 == null) {
                                    runningTaskInfo8 = null;
                                }
                                desktopModeUiEventLogger6.log(runningTaskInfo8, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_LEFT);
                                WindowDecorationActions windowDecorationActions5 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo9 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions5.onLeftSnap((runningTaskInfo9 != null ? runningTaskInfo9 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i42 == R.id.action_snap_right) {
                                AppHeaderViewHolder appHeaderViewHolder7 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger7 = appHeaderViewHolder7.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo10 = appHeaderViewHolder7.currentTaskInfo;
                                if (runningTaskInfo10 == null) {
                                    runningTaskInfo10 = null;
                                }
                                desktopModeUiEventLogger7.log(runningTaskInfo10, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_RIGHT);
                                WindowDecorationActions windowDecorationActions6 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo11 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions6.onRightSnap((runningTaskInfo11 != null ? runningTaskInfo11 : null).taskId, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            } else if (i42 == R.id.action_maximize_restore) {
                                AppHeaderViewHolder appHeaderViewHolder8 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger8 = appHeaderViewHolder8.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo12 = appHeaderViewHolder8.currentTaskInfo;
                                if (runningTaskInfo12 == null) {
                                    runningTaskInfo12 = null;
                                }
                                desktopModeUiEventLogger8.log(runningTaskInfo12, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_MAXIMIZE_RESTORE);
                                WindowDecorationActions windowDecorationActions7 = windowDecorationActions;
                                ActivityManager.RunningTaskInfo runningTaskInfo13 = appHeaderViewHolder.currentTaskInfo;
                                windowDecorationActions7.onMaximizeOrRestore((runningTaskInfo13 != null ? runningTaskInfo13 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger$Companion$InputMethod.ACCESSIBILITY);
                            }
                            break;
                    }
                    return super.performAccessibilityAction(view3, i42, bundle);
                }
            });
            appHeaderViewHolder.closeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.8
                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view3, int i5, Bundle bundle) {
                    switch (i) {
                        case 0:
                            if (i5 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                                AppHeaderViewHolder appHeaderViewHolder2 = appHeaderViewHolder;
                                appHeaderViewHolder2.captionHandle.setStateDescription(appHeaderViewHolder2.a11yAnnounceTextClosing);
                                AppHeaderViewHolder appHeaderViewHolder3 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger2 = appHeaderViewHolder3.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder3.currentTaskInfo;
                                if (runningTaskInfo == null) {
                                    runningTaskInfo = null;
                                }
                                desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_CLOSE_BUTTON);
                            }
                            break;
                        default:
                            if (i5 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                                AppHeaderViewHolder appHeaderViewHolder4 = appHeaderViewHolder;
                                appHeaderViewHolder4.captionHandle.setStateDescription(appHeaderViewHolder4.a11yAnnounceTextMinimizing);
                                AppHeaderViewHolder appHeaderViewHolder5 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger3 = appHeaderViewHolder5.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo2 = appHeaderViewHolder5.currentTaskInfo;
                                if (runningTaskInfo2 == null) {
                                    runningTaskInfo2 = null;
                                }
                                desktopModeUiEventLogger3.log(runningTaskInfo2, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MINIMIZE_BUTTON);
                            }
                            break;
                    }
                    return super.performAccessibilityAction(view3, i5, bundle);
                }
            });
            appHeaderViewHolder.minimizeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.8
                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view3, int i5, Bundle bundle) {
                    switch (i2) {
                        case 0:
                            if (i5 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                                AppHeaderViewHolder appHeaderViewHolder2 = appHeaderViewHolder;
                                appHeaderViewHolder2.captionHandle.setStateDescription(appHeaderViewHolder2.a11yAnnounceTextClosing);
                                AppHeaderViewHolder appHeaderViewHolder3 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger2 = appHeaderViewHolder3.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder3.currentTaskInfo;
                                if (runningTaskInfo == null) {
                                    runningTaskInfo = null;
                                }
                                desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_CLOSE_BUTTON);
                            }
                            break;
                        default:
                            if (i5 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                                AppHeaderViewHolder appHeaderViewHolder4 = appHeaderViewHolder;
                                appHeaderViewHolder4.captionHandle.setStateDescription(appHeaderViewHolder4.a11yAnnounceTextMinimizing);
                                AppHeaderViewHolder appHeaderViewHolder5 = appHeaderViewHolder;
                                DesktopModeUiEventLogger desktopModeUiEventLogger3 = appHeaderViewHolder5.desktopModeUiEventLogger;
                                ActivityManager.RunningTaskInfo runningTaskInfo2 = appHeaderViewHolder5.currentTaskInfo;
                                if (runningTaskInfo2 == null) {
                                    runningTaskInfo2 = null;
                                }
                                desktopModeUiEventLogger3.log(runningTaskInfo2, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MINIMIZE_BUTTON);
                            }
                            break;
                    }
                    return super.performAccessibilityAction(view3, i5, bundle);
                }
            });
            View view3 = appHeaderViewHolder.openMenuButton;
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
            ViewCompat.replaceAccessibilityAction(view3, accessibilityActionCompat, appHeaderViewHolder.context.getString(R.string.app_handle_chip_accessibility_announce), null);
            ViewCompat.replaceAccessibilityAction(appHeaderViewHolder.minimizeWindowButton, accessibilityActionCompat, appHeaderViewHolder.context.getString(R.string.app_header_talkback_action_minimize_button_text), null);
            ViewCompat.replaceAccessibilityAction(appHeaderViewHolder.closeWindowButton, accessibilityActionCompat, appHeaderViewHolder.context.getString(R.string.app_header_talkback_action_close_button_text), null);
            VarHandle.storeStoreFence();
            return appHeaderViewHolder;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Header {
        public Theme appTheme;
        public boolean isAppearanceCaptionLight;
        public boolean isFocused;
        public Type type;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Type {
            public static final /* synthetic */ Type[] $VALUES;
            public static final Type CUSTOM;
            public static final Type DEFAULT;

            static {
                Type type = new Type("DEFAULT", 0);
                DEFAULT = type;
                Type type2 = new Type("CUSTOM", 1);
                CUSTOM = type2;
                Type[] typeArr = {type, type2};
                $VALUES = typeArr;
                EnumEntriesKt.enumEntries(typeArr);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return this.type == header.type && this.appTheme == header.appTheme && this.isFocused == header.isFocused && this.isAppearanceCaptionLight == header.isAppearanceCaptionLight;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isAppearanceCaptionLight) + TransitionData$$ExternalSyntheticOutline0.m((this.appTheme.hashCode() + (this.type.hashCode() * 31)) * 31, 31, this.isFocused);
        }

        public final String toString() {
            Type type = this.type;
            Theme theme = this.appTheme;
            boolean z = this.isFocused;
            boolean z2 = this.isAppearanceCaptionLight;
            StringBuilder sb = new StringBuilder("Header(type=");
            sb.append(type);
            sb.append(", appTheme=");
            sb.append(theme);
            sb.append(", isFocused=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isAppearanceCaptionLight=", ")", sb, z, z2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HeaderData extends WindowDecorationViewHolder.Data {
        public final boolean enableMaximizeLongClick;
        public final boolean hasGlobalFocus;
        public final boolean inFullImmersiveState;
        public final boolean isCaptionVisible;
        public final boolean isTaskMaximized;
        public final ActivityManager.RunningTaskInfo taskInfo;

        public HeaderData(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            this.taskInfo = runningTaskInfo;
            this.isTaskMaximized = z;
            this.inFullImmersiveState = z2;
            this.hasGlobalFocus = z3;
            this.enableMaximizeLongClick = z4;
            this.isCaptionVisible = z5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HeaderData)) {
                return false;
            }
            HeaderData headerData = (HeaderData) obj;
            return Intrinsics.areEqual(this.taskInfo, headerData.taskInfo) && this.isTaskMaximized == headerData.isTaskMaximized && this.inFullImmersiveState == headerData.inFullImmersiveState && this.hasGlobalFocus == headerData.hasGlobalFocus && this.enableMaximizeLongClick == headerData.enableMaximizeLongClick && this.isCaptionVisible == headerData.isCaptionVisible;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isCaptionVisible) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(this.taskInfo.hashCode() * 31, 31, this.isTaskMaximized), 31, this.inFullImmersiveState), 31, this.hasGlobalFocus), 31, this.enableMaximizeLongClick);
        }

        public final String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            StringBuilder sb = new StringBuilder("HeaderData(taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", isTaskMaximized=");
            sb.append(this.isTaskMaximized);
            sb.append(", inFullImmersiveState=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", hasGlobalFocus=", ", enableMaximizeLongClick=", sb, this.inFullImmersiveState, this.hasGlobalFocus);
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isCaptionVisible=", ")", sb, this.enableMaximizeLongClick, this.isCaptionVisible);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SizeToggleDirection {
        public static final /* synthetic */ SizeToggleDirection[] $VALUES;
        public static final SizeToggleDirection MAXIMIZE;
        public static final SizeToggleDirection RESTORE;

        static {
            SizeToggleDirection sizeToggleDirection = new SizeToggleDirection("MAXIMIZE", 0);
            MAXIMIZE = sizeToggleDirection;
            SizeToggleDirection sizeToggleDirection2 = new SizeToggleDirection("RESTORE", 1);
            RESTORE = sizeToggleDirection2;
            SizeToggleDirection[] sizeToggleDirectionArr = {sizeToggleDirection, sizeToggleDirection2};
            $VALUES = sizeToggleDirectionArr;
            EnumEntriesKt.enumEntries(sizeToggleDirectionArr);
        }

        public static SizeToggleDirection valueOf(String str) {
            return (SizeToggleDirection) Enum.valueOf(SizeToggleDirection.class, str);
        }

        public static SizeToggleDirection[] values() {
            return (SizeToggleDirection[]) $VALUES.clone();
        }
    }

    public final void bindData(HeaderData headerData) {
        int color;
        Object opaque;
        AppHeaderViewHolder$HeaderStyle$Foreground appHeaderViewHolder$HeaderStyle$Foreground;
        ActivityManager.RunningTaskInfo runningTaskInfo = headerData.taskInfo;
        boolean z = headerData.isTaskMaximized;
        boolean z2 = headerData.inFullImmersiveState;
        boolean z3 = headerData.hasGlobalFocus;
        boolean z4 = headerData.enableMaximizeLongClick;
        boolean z5 = headerData.isCaptionVisible;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.currentTaskInfo;
        if (!(runningTaskInfo2 != null ? runningTaskInfo2.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove() : false) && runningTaskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove() && runningTaskInfo.isFreeform()) {
            FrameworkStatsLog.write(1134, runningTaskInfo.effectiveUid, 1);
        }
        this.currentTaskInfo = runningTaskInfo;
        if (!DesktopModeFlags.ENABLE_THEMED_APP_HEADERS.isTrue()) {
            int i = 166;
            if (DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue()) {
                this.captionView.setVisibility(z5 ? 0 : 8);
            }
            View view = this.captionView;
            if (TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
                color = 0;
            } else {
                color = this.context.obtainStyledAttributes(null, new int[]{isDarkMode() ? !z3 ? android.R.color.materialColorTertiaryContainer : android.R.color.materialColorTextPrimaryInverse : !z3 ? android.R.color.materialColorTertiaryFixedDim : android.R.color.materialColorSurfaceContainer}, 0, 0).getColor(0, 0);
            }
            view.setBackgroundColor(color);
            Context context = this.context;
            boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo);
            int i2 = android.R.color.materialColorOnSurfaceVariant;
            if ((!zIsTransparentCaptionBarAppearance || !TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo)) && ((TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo) && !TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo)) || isDarkMode())) {
                i2 = 17171128;
            }
            int color2 = context.getColor(i2);
            if (isDarkMode() && !z3) {
                i = 140;
            } else if (isDarkMode() || z3) {
                i = 255;
            }
            if (i != 255) {
                color2 = Color.argb(i, Color.red(color2), Color.green(color2), Color.blue(color2));
            }
            int iAlpha = Color.alpha(color2);
            this.closeWindowButton.setImageTintList(ColorStateList.valueOf(color2));
            this.maximizeWindowButton.setImageTintList(ColorStateList.valueOf(color2));
            this.minimizeWindowButton.setImageTintList(ColorStateList.valueOf(color2));
            this.expandMenuButton.setImageTintList(ColorStateList.valueOf(color2));
            this.appNameTextView.setVisibility(!TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo) ? 0 : 8);
            this.appNameTextView.setTextColor(color2);
            this.appIconImageView.setImageAlpha(iAlpha);
            this.maximizeWindowButton.setImageAlpha(iAlpha);
            this.minimizeWindowButton.setImageAlpha(iAlpha);
            this.closeWindowButton.setImageAlpha(iAlpha);
            this.expandMenuButton.setImageAlpha(iAlpha);
            this.expandMenuErrorImageView.setImageAlpha(iAlpha);
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(null, new int[]{android.R.attr.selectableItemBackground, android.R.attr.selectableItemBackgroundBorderless}, 0, 0);
            this.openMenuButton.setBackground(typedArrayObtainStyledAttributes.getDrawable(0));
            this.maximizeWindowButton.setBackground(typedArrayObtainStyledAttributes.getDrawable(1));
            this.closeWindowButton.setBackground(typedArrayObtainStyledAttributes.getDrawable(1));
            this.minimizeWindowButton.setBackground(typedArrayObtainStyledAttributes.getDrawable(1));
            typedArrayObtainStyledAttributes.recycle();
            MaximizeButtonView maximizeButtonView = this.maximizeButtonView;
            boolean zIsDarkMode = isDarkMode();
            int i3 = MaximizeButtonView.$r8$clinit;
            maximizeButtonView.setAnimationTints(zIsDarkMode, null, null, null);
            this.minimizeWindowButton.setVisibility(!DesktopModeFlags.ENABLE_MINIMIZE_BUTTON.isTrue() ? 8 : 0);
            return;
        }
        Header.Type type = TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo) ? Header.Type.CUSTOM : Header.Type.DEFAULT;
        Theme appTheme = this.decorThemeUtil.getAppTheme(runningTaskInfo);
        boolean zIsLightCaptionBarAppearance = TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo);
        Header header = new Header();
        header.type = type;
        header.appTheme = appTheme;
        header.isFocused = z3;
        header.isAppearanceCaptionLight = zIsLightCaptionBarAppearance;
        VarHandle.storeStoreFence();
        int iOrdinal = type.ordinal();
        AppHeaderViewHolder$HeaderStyle$Background.Transparent transparent = AppHeaderViewHolder$HeaderStyle$Background.Transparent.INSTANCE;
        if (iOrdinal == 0) {
            int iOrdinal2 = appTheme.ordinal();
            if (iOrdinal2 == 0) {
                opaque = z3 ? new AppHeaderViewHolder$HeaderStyle$Background.Opaque(ColorKt.m445toArgb8_81llA(this.lightColors.secondaryContainer)) : new AppHeaderViewHolder$HeaderStyle$Background.Opaque(ColorKt.m445toArgb8_81llA(this.lightColors.surfaceContainerLow));
            } else {
                if (iOrdinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                opaque = z3 ? new AppHeaderViewHolder$HeaderStyle$Background.Opaque(ColorKt.m445toArgb8_81llA(this.darkColors.surfaceContainerHigh)) : new AppHeaderViewHolder$HeaderStyle$Background.Opaque(ColorKt.m445toArgb8_81llA(this.darkColors.surfaceDim));
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            opaque = transparent;
        }
        int iOrdinal3 = type.ordinal();
        if (iOrdinal3 == 0) {
            int iOrdinal4 = appTheme.ordinal();
            if (iOrdinal4 == 0) {
                appHeaderViewHolder$HeaderStyle$Foreground = z3 ? new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.lightColors.onSecondaryContainer), 255) : new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.lightColors.onSecondaryContainer), 166);
            } else {
                if (iOrdinal4 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                appHeaderViewHolder$HeaderStyle$Foreground = z3 ? new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.darkColors.onSurface), 255) : new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.darkColors.onSurface), 140);
            }
        } else {
            if (iOrdinal3 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (zIsLightCaptionBarAppearance && z3) {
                appHeaderViewHolder$HeaderStyle$Foreground = new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.lightColors.onSecondaryContainer), 255);
            } else if (zIsLightCaptionBarAppearance && !z3) {
                appHeaderViewHolder$HeaderStyle$Foreground = new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.lightColors.onSecondaryContainer), 166);
            } else if (!zIsLightCaptionBarAppearance && z3) {
                appHeaderViewHolder$HeaderStyle$Foreground = new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.darkColors.onSurface), 255);
            } else {
                if (zIsLightCaptionBarAppearance || z3) {
                    throw new IllegalStateException(("No other combination expected header=" + header).toString());
                }
                appHeaderViewHolder$HeaderStyle$Foreground = new AppHeaderViewHolder$HeaderStyle$Foreground(ColorKt.m445toArgb8_81llA(this.darkColors.onSurface), 140);
            }
        }
        if (DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue()) {
            this.captionView.setVisibility(z5 ? 0 : 8);
        }
        if (opaque instanceof AppHeaderViewHolder$HeaderStyle$Background.Opaque) {
            this.captionView.setBackgroundColor(((AppHeaderViewHolder$HeaderStyle$Background.Opaque) opaque).color);
        } else {
            if (!opaque.equals(transparent)) {
                throw new NoWhenBranchMatchedException();
            }
            this.captionView.setBackgroundColor(0);
        }
        int i4 = appHeaderViewHolder$HeaderStyle$Foreground.color;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i4);
        int i5 = appHeaderViewHolder$HeaderStyle$Foreground.opacity;
        ColorStateList colorStateListWithAlpha = colorStateListValueOf.withAlpha(i5);
        View view2 = this.openMenuButton;
        ActivityManager.RunningTaskInfo runningTaskInfo3 = this.currentTaskInfo;
        if (runningTaskInfo3 == null) {
            runningTaskInfo3 = null;
        }
        boolean zIsRestartMenuEnabledForDisplayMove = runningTaskInfo3.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        view2.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i4, this.dimensions.getButtonCornerRadius(), this.dimensions.getAppChipBackgroundInsets()));
        this.expandMenuButton.setImageTintList(colorStateListWithAlpha);
        this.expandMenuErrorImageView.setVisibility(zIsRestartMenuEnabledForDisplayMove ? 0 : 8);
        TextView textView = this.appNameTextView;
        textView.setVisibility(type == Header.Type.DEFAULT ? 0 : 8);
        textView.setTextColor(colorStateListWithAlpha);
        textView.setMaxWidth(zIsRestartMenuEnabledForDisplayMove ? (this.dimensions.getAppNameMaxWidth() - this.dimensions.getExpandMenuErrorImageWidth()) - this.dimensions.getExpandMenuErrorImageMargin() : this.dimensions.getAppNameMaxWidth());
        this.appIconImageView.setImageAlpha(i5);
        view2.setDefaultFocusHighlightEnabled(false);
        ImageButton imageButton = this.minimizeWindowButton;
        imageButton.setImageTintList(colorStateListWithAlpha);
        imageButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i4, this.dimensions.getButtonCornerRadius(), this.dimensions.getMinimizeBackgroundInsets()));
        this.minimizeWindowButton.setVisibility(!DesktopModeFlags.ENABLE_MINIMIZE_BUTTON.isTrue() ? 8 : 0);
        MaximizeButtonView maximizeButtonView2 = this.maximizeButtonView;
        maximizeButtonView2.setAnimationTints(appTheme == Theme.DARK, colorStateListWithAlpha, Integer.valueOf(i4), ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i4, this.dimensions.getButtonCornerRadius(), this.dimensions.getMaximizeBackgroundInsets()));
        int i6 = ((DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue() && z2) || z) ? R.drawable.decor_desktop_mode_immersive_or_maximize_exit_button_dark : R.drawable.decor_desktop_mode_maximize_button_dark;
        maximizeButtonView2.maximizeWindow.setImageResource(i6);
        if (i6 == R.drawable.decor_desktop_mode_immersive_or_maximize_exit_button_dark) {
            this.sizeToggleDirection = SizeToggleDirection.RESTORE;
            ViewCompat.replaceAccessibilityAction(this.maximizeWindowButton, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, this.a11yAnnounceTextRestore, null);
        } else if (i6 == R.drawable.decor_desktop_mode_maximize_button_dark) {
            this.sizeToggleDirection = SizeToggleDirection.MAXIMIZE;
            ViewCompat.replaceAccessibilityAction(this.maximizeWindowButton, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, this.a11yAnnounceTextMaximize, null);
        }
        updateMaximizeButtonContentDescription();
        ImageButton imageButton2 = this.closeWindowButton;
        imageButton2.setImageTintList(colorStateListWithAlpha);
        imageButton2.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(i4, this.dimensions.getButtonCornerRadius(), this.dimensions.getCloseBackgroundInsets()));
        if (!z4) {
            this.maximizeButtonView.cancelHoverAnimation();
        }
        this.maximizeButtonView.hoverDisabled = !z4;
        this.maximizeWindowButton.setOnLongClickListener(z4 ? this.onLongClickListener : null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.maximizeWindowButton.cancelLongPress();
    }

    public final Rect getAppChipLocationInWindow() {
        int[] iArr = new int[2];
        this.openMenuButton.getLocationInWindow(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.openMenuButton.getWidth() + i, this.openMenuButton.getHeight() + iArr[1]);
    }

    public final List getOccludingElements() {
        return Arrays.asList(new OccludingElement(this.dimensions.getCustomizableRegionMarginStart(), OccludingElement.Alignment.START), new OccludingElement(this.dimensions.getCustomizableRegionMarginEnd(), OccludingElement.Alignment.END));
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final View getRootView() {
        return this.rootView;
    }

    public final boolean isDarkMode() {
        return (this.context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final void onMaximizeWindowHoverEnter() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        if (runningTaskInfo.isFocused) {
            MaximizeButtonView maximizeButtonView = this.maximizeButtonView;
            if (maximizeButtonView.hoverDisabled) {
                return;
            }
            if (maximizeButtonView.hoverProgressAnimatorSet.isRunning()) {
                maximizeButtonView.cancelHoverAnimation();
            }
            maximizeButtonView.maximizeWindow.getBackground().setAlpha(0);
            AnimatorSet animatorSet = maximizeButtonView.hoverProgressAnimatorSet;
            ValueAnimator duration = ValueAnimator.ofInt(0, 255).setDuration(50L);
            MaximizeButtonView$startHoverAnimation$1$1 maximizeButtonView$startHoverAnimation$1$1 = new MaximizeButtonView$startHoverAnimation$1$1();
            maximizeButtonView$startHoverAnimation$1$1.this$0 = maximizeButtonView;
            maximizeButtonView$startHoverAnimation$1$1.$this_apply = duration;
            VarHandle.storeStoreFence();
            duration.addUpdateListener(maximizeButtonView$startHoverAnimation$1$1);
            Animator duration2 = ObjectAnimator.ofInt(maximizeButtonView.getProgressBar(), "progress", 100).setDuration(350L);
            duration2.getClass();
            MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1 maximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1 = new MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1(1);
            maximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1.this$0 = maximizeButtonView;
            VarHandle.storeStoreFence();
            duration2.addListener(maximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1);
            MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1 maximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$12 = new MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1(0);
            maximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$12.this$0 = maximizeButtonView;
            VarHandle.storeStoreFence();
            duration2.addListener(maximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$12);
            animatorSet.playSequentially(duration, duration2);
            maximizeButtonView.hoverProgressAnimatorSet.start();
        }
    }

    public final void setAppName(CharSequence charSequence) {
        this.appNameTextView.setText(charSequence);
        this.openMenuButton.setContentDescription(this.context.getString(R.string.desktop_mode_app_header_chip_text, charSequence));
        this.closeWindowButton.setContentDescription(this.context.getString(R.string.close_button_text, charSequence));
        this.minimizeWindowButton.setContentDescription(this.context.getString(R.string.minimize_button_text, charSequence));
        this.a11yTextMaximize = this.context.getString(R.string.maximize_button_text, charSequence);
        this.a11yTextRestore = this.context.getString(R.string.restore_button_text, charSequence);
        this.a11yAnnounceTextFocused = this.context.getString(R.string.desktop_mode_talkback_state_focused, charSequence);
        this.context.getString(R.string.desktop_mode_talkback_state_not_focused, charSequence);
        updateMaximizeButtonContentDescription();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final void setTaskFocusState(boolean z) {
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) this.rootView;
        windowDecorLinearLayout.mIsTaskFocused = z;
        windowDecorLinearLayout.refreshDrawableState();
    }

    public final String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("AppHeaderViewHolder(rootView=", HexExtensionsKt.toHexString$default(System.identityHashCode(this.rootView)), ")");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0020 A[PHI: r4
  0x0020: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:22:0x002a, B:16:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateMaximizeButtonContentDescription() {
        /*
            r4 = this;
            java.lang.String r0 = r4.a11yTextRestore
            if (r0 == 0) goto L2f
            java.lang.String r0 = r4.a11yTextMaximize
            if (r0 == 0) goto L2f
            com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$SizeToggleDirection r0 = r4.sizeToggleDirection
            if (r0 == 0) goto L2f
            android.widget.ImageButton r1 = r4.maximizeWindowButton
            r2 = 0
            if (r0 != 0) goto L12
            r0 = r2
        L12:
            int r0 = r0.ordinal()
            if (r0 == 0) goto L28
            r3 = 1
            if (r0 != r3) goto L22
            java.lang.String r4 = r4.a11yTextRestore
            if (r4 != 0) goto L20
            goto L2c
        L20:
            r2 = r4
            goto L2c
        L22:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L28:
            java.lang.String r4 = r4.a11yTextMaximize
            if (r4 != 0) goto L20
        L2c:
            r1.setContentDescription(r2)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.updateMaximizeButtonContentDescription():void");
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final void onHandleMenuClosed() {
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final void onHandleMenuOpened() {
    }
}
