package com.android.wm.shell.windowdecor.viewholder;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Point;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.Property;
import android.view.InsetsFlags;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLog;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleViewHolder extends WindowDecorationViewHolder {
    public AppHandleAnimator animator;
    public ImageButton captionHandle;
    public View captionView;
    public Context context;
    public DecorThemeUtil decorThemeUtil;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public Handler handler;
    public InputManager inputManager;
    public View rootView;
    public boolean shouldAddStatusBarInputLayer;
    public AdditionalSystemViewContainer statusBarInputLayer;
    public boolean statusBarInputLayerExists;
    public ActivityManager.RunningTaskInfo taskInfo;
    public WindowManagerWrapper windowManagerWrapper;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends View.AccessibilityDelegate {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AppHandleViewHolder this$0;

        public /* synthetic */ AnonymousClass1(AppHandleViewHolder appHandleViewHolder, int i) {
            this.$r8$classId = i;
            this.this$0 = appHandleViewHolder;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            switch (this.$r8$classId) {
                case 1:
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                    view.setClickable(true);
                    break;
                default:
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    break;
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            switch (this.$r8$classId) {
                case 1:
                    super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                    if (accessibilityEvent.getEventType() == 32768) {
                        accessibilityEvent.getText().add(this.this$0.captionHandle.getContentDescription());
                    }
                    break;
                default:
                    super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                    break;
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            switch (this.$r8$classId) {
                case 1:
                    if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                        AppHandleViewHolder appHandleViewHolder = this.this$0;
                        DesktopModeUiEventLogger desktopModeUiEventLogger = appHandleViewHolder.desktopModeUiEventLogger;
                        ActivityManager.RunningTaskInfo runningTaskInfo = appHandleViewHolder.taskInfo;
                        if (runningTaskInfo == null) {
                            runningTaskInfo = null;
                        }
                        desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_OPENED);
                        this.this$0.captionHandle.performClick();
                    }
                    break;
            }
            return super.performAccessibilityAction(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            AdditionalSystemViewContainer additionalSystemViewContainer;
            View view2;
            switch (this.$r8$classId) {
                case 0:
                    if ((i == 128 || i == 256) && (additionalSystemViewContainer = this.this$0.statusBarInputLayer) != null && (view2 = additionalSystemViewContainer.view) != null) {
                        view2.sendAccessibilityEvent(i);
                    }
                    break;
                default:
                    super.sendAccessibilityEvent(view, i);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public static AppHandleViewHolder create(View view, Context context, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener, WindowManagerWrapper windowManagerWrapper, Handler handler, DesktopModeUiEventLogger desktopModeUiEventLogger) {
            AppHandleViewHolder appHandleViewHolder = new AppHandleViewHolder();
            appHandleViewHolder.context = context;
            appHandleViewHolder.windowManagerWrapper = windowManagerWrapper;
            appHandleViewHolder.handler = handler;
            appHandleViewHolder.desktopModeUiEventLogger = desktopModeUiEventLogger;
            if (view == null) {
                if (!DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
                    throw new IllegalStateException("App Handle root view should not be null");
                }
                view = (WindowDecorLinearLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_app_handle, (ViewGroup) null);
            }
            appHandleViewHolder.rootView = view;
            View viewRequireViewById = view.requireViewById(R.id.desktop_mode_caption);
            appHandleViewHolder.captionView = viewRequireViewById;
            ImageButton imageButton = (ImageButton) view.requireViewById(R.id.caption_handle);
            appHandleViewHolder.captionHandle = imageButton;
            appHandleViewHolder.inputManager = (InputManager) context.getSystemService(InputManager.class);
            appHandleViewHolder.decorThemeUtil = new DecorThemeUtil(context);
            AppHandleAnimator appHandleAnimator = new AppHandleAnimator();
            appHandleAnimator.captionHandle = imageButton;
            AppHandleAnimator.VisibilityAnimator visibilityAnimator = new AppHandleAnimator.VisibilityAnimator();
            visibilityAnimator.targetView = view;
            AppHandleAnimator.VisibilityAnimator.DoOnEnd doOnEnd = new AppHandleAnimator.VisibilityAnimator.DoOnEnd();
            doOnEnd.this$0 = visibilityAnimator;
            doOnEnd.targetView = view;
            VarHandle.storeStoreFence();
            visibilityAnimator.doOnEnd = doOnEnd;
            VarHandle.storeStoreFence();
            appHandleAnimator.visibilityAnimator = visibilityAnimator;
            AppHandleAnimator.ColorAnimator colorAnimator = new AppHandleAnimator.ColorAnimator();
            colorAnimator.targetView = imageButton;
            VarHandle.storeStoreFence();
            appHandleAnimator.colorAnimator = colorAnimator;
            VarHandle.storeStoreFence();
            appHandleViewHolder.animator = appHandleAnimator;
            int i = 0;
            boolean z = (DesktopExperienceFlags.ENABLE_REMOVE_STATUS_BAR_INPUT_LAYER.isTrue() && context.getResources().getBoolean(R.bool.config_removeStatusBarInputLayer)) ? false : true;
            appHandleViewHolder.shouldAddStatusBarInputLayer = z;
            viewRequireViewById.setOnTouchListener(onTouchListener);
            imageButton.setOnTouchListener(onTouchListener);
            imageButton.setOnClickListener(onClickListener);
            if (z) {
                imageButton.setAccessibilityDelegate(new AnonymousClass1(appHandleViewHolder, i));
            } else {
                ViewCompat.replaceAccessibilityAction(imageButton, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, context.getString(R.string.app_handle_chip_accessibility_announce), null);
            }
            VarHandle.storeStoreFence();
            return appHandleViewHolder;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HandleData extends WindowDecorationViewHolder.Data {
        public final int height;
        public final boolean isCaptionVisible;
        public final Point position;
        public final boolean showInputLayer;
        public final ActivityManager.RunningTaskInfo taskInfo;
        public final int width;

        public HandleData(ActivityManager.RunningTaskInfo runningTaskInfo, Point point, int i, int i2, boolean z, boolean z2) {
            this.taskInfo = runningTaskInfo;
            this.position = point;
            this.width = i;
            this.height = i2;
            this.showInputLayer = z;
            this.isCaptionVisible = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HandleData)) {
                return false;
            }
            HandleData handleData = (HandleData) obj;
            return Intrinsics.areEqual(this.taskInfo, handleData.taskInfo) && Intrinsics.areEqual(this.position, handleData.position) && this.width == handleData.width && this.height == handleData.height && this.showInputLayer == handleData.showInputLayer && this.isCaptionVisible == handleData.isCaptionVisible;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isCaptionVisible) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.height, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.width, (this.position.hashCode() + (this.taskInfo.hashCode() * 31)) * 31, 31), 31), 31, this.showInputLayer);
        }

        public final String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            Point point = this.position;
            StringBuilder sb = new StringBuilder("HandleData(taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", position=");
            sb.append(point);
            sb.append(", width=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.width, ", height=", this.height, ", showInputLayer=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isCaptionVisible=", ")", sb, this.showInputLayer, this.isCaptionVisible);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder$bindData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08831 implements Runnable {
        public /* synthetic */ Point $position;
        public /* synthetic */ AppHandleViewHolder this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AppHandleViewHolder appHandleViewHolder = this.this$0;
            Point point = this.$position;
            AdditionalSystemViewContainer additionalSystemViewContainer = appHandleViewHolder.statusBarInputLayer;
            if (additionalSystemViewContainer != null) {
                additionalSystemViewContainer.setPosition(new SurfaceControl.Transaction(), point.x, point.y);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder$bindData$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ int $height;
        public /* synthetic */ Point $position;
        public /* synthetic */ int $width;
        public /* synthetic */ AppHandleViewHolder this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AppHandleViewHolder appHandleViewHolder = this.this$0;
            Point point = this.$position;
            int i = this.$width;
            int i2 = this.$height;
            appHandleViewHolder.getClass();
            if (DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
                Context context = appHandleViewHolder.context;
                WindowManagerWrapper windowManagerWrapper = appHandleViewHolder.windowManagerWrapper;
                ActivityManager.RunningTaskInfo runningTaskInfo = appHandleViewHolder.taskInfo;
                if (runningTaskInfo == null) {
                    runningTaskInfo = null;
                }
                int i3 = runningTaskInfo.taskId;
                int i4 = point.x;
                int i5 = point.y;
                View view = new View(context);
                AdditionalSystemViewContainer additionalSystemViewContainer = new AdditionalSystemViewContainer(windowManagerWrapper, i3, i4, i5, i, i2, 8, 0, false, view, 128);
                appHandleViewHolder.statusBarInputLayer = additionalSystemViewContainer;
                WindowManager.LayoutParams layoutParams = additionalSystemViewContainer.lp;
                if (layoutParams == null) {
                    throw new IllegalStateException("Unable to find statusBarInputLayer LayoutParams");
                }
                ActivityManager.RunningTaskInfo runningTaskInfo2 = appHandleViewHolder.taskInfo;
                if (runningTaskInfo2 == null) {
                    runningTaskInfo2 = null;
                }
                layoutParams.setTitle("Handle Input Layer of task " + runningTaskInfo2.taskId);
                layoutParams.setTrustedOverlay();
                layoutParams.inputFeatures = 4;
                AppHandleViewHolder$createStatusBarInputLayer$1 appHandleViewHolder$createStatusBarInputLayer$1 = new AppHandleViewHolder$createStatusBarInputLayer$1();
                appHandleViewHolder$createStatusBarInputLayer$1.this$0 = appHandleViewHolder;
                VarHandle.storeStoreFence();
                view.setOnHoverListener(appHandleViewHolder$createStatusBarInputLayer$1);
                AppHandleViewHolder$createStatusBarInputLayer$2 appHandleViewHolder$createStatusBarInputLayer$2 = new AppHandleViewHolder$createStatusBarInputLayer$2();
                appHandleViewHolder$createStatusBarInputLayer$2.this$0 = appHandleViewHolder;
                VarHandle.storeStoreFence();
                view.setOnTouchListener(appHandleViewHolder$createStatusBarInputLayer$2);
                view.setAccessibilityDelegate(new AnonymousClass1(appHandleViewHolder, 1));
                ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, appHandleViewHolder.context.getString(R.string.app_handle_chip_accessibility_announce), null);
                appHandleViewHolder.windowManagerWrapper.windowManager.updateViewLayout(view, layoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder$disposeStatusBarInputLayer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08841 implements Runnable {
        public /* synthetic */ AppHandleViewHolder this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AdditionalSystemViewContainer additionalSystemViewContainer = this.this$0.statusBarInputLayer;
            if (additionalSystemViewContainer != null) {
                additionalSystemViewContainer.releaseView();
            }
            this.this$0.statusBarInputLayer = null;
        }
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "AppHandleViewHolder", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void bindData(HandleData handleData) {
        boolean z;
        Integer num;
        int i;
        ActivityManager.RunningTaskInfo runningTaskInfo = handleData.taskInfo;
        Point point = handleData.position;
        int i2 = handleData.width;
        int i3 = handleData.height;
        boolean z2 = handleData.showInputLayer;
        boolean z3 = handleData.isCaptionVisible;
        if (DesktopExperienceFlags.ENABLE_REENABLE_APP_HANDLE_ANIMATIONS.isTrue()) {
            AppHandleAnimator appHandleAnimator = this.animator;
            appHandleAnimator.cancelCaptionHandleAlphaAnimation();
            AppHandleAnimator.VisibilityAnimator visibilityAnimator = appHandleAnimator.visibilityAnimator;
            visibilityAnimator.getClass();
            AppHandleAnimator.VisibilityAnimator.Target target = z3 ? AppHandleAnimator.VisibilityAnimator.Target.VISIBLE : AppHandleAnimator.VisibilityAnimator.Target.INVISIBLE;
            AppHandleAnimator.VisibilityAnimator.DoOnEnd doOnEnd = visibilityAnimator.doOnEnd;
            AppHandleAnimator.VisibilityAnimator.Target target2 = visibilityAnimator.currentTarget;
            AppHandleAnimator.VisibilityAnimator.logD("animate from=%s to=%s", target2 != null ? target2.name() : null, target.name());
            if (target2 != null) {
                z = z2;
                if (target == target2) {
                    AppHandleAnimator.VisibilityAnimator.logD("skipping animation, already animating to target", new Object[0]);
                } else {
                    AppHandleAnimator.VisibilityAnimator.logD("was animating to opposite target, reversing", new Object[0]);
                    doOnEnd.target = target;
                    ObjectAnimator objectAnimator = visibilityAnimator.currentAnimator;
                    if (objectAnimator != null) {
                        objectAnimator.reverse();
                    }
                    visibilityAnimator.currentTarget = target;
                }
            } else if (visibilityAnimator.targetView.getVisibility() == target.getViewVisibility()) {
                AppHandleAnimator.VisibilityAnimator.logD("skipping animation, already at target", new Object[0]);
                z = z2;
            } else {
                AppHandleAnimator.VisibilityAnimator.logD("animating from start", new Object[0]);
                visibilityAnimator.targetView.setVisibility(0);
                visibilityAnimator.targetView.setAlpha(target.getStart());
                doOnEnd.target = target;
                z = z2;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityAnimator.targetView, (Property<View, Float>) View.ALPHA, target.getEnd());
                objectAnimatorOfFloat.setDuration(target.getDuration());
                objectAnimatorOfFloat.setInterpolator(AppHandleAnimator.APP_HANDLE_FADE_ANIMATION_INTERPOLATOR);
                if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                    i = 1;
                    AppHandleAnimator$ColorAnimator$newAnimator$1$1 appHandleAnimator$ColorAnimator$newAnimator$1$1 = new AppHandleAnimator$ColorAnimator$newAnimator$1$1(1);
                    appHandleAnimator$ColorAnimator$newAnimator$1$1.this$0 = visibilityAnimator;
                    VarHandle.storeStoreFence();
                    objectAnimatorOfFloat.addUpdateListener(appHandleAnimator$ColorAnimator$newAnimator$1$1);
                } else {
                    i = 1;
                }
                AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1 appHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1 = new AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1(i);
                appHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1.this$0 = doOnEnd;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.addListener(appHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1);
                objectAnimatorOfFloat.start();
                visibilityAnimator.currentAnimator = objectAnimatorOfFloat;
                visibilityAnimator.currentTarget = target;
            }
        } else {
            z = z2;
            int i4 = z3 ? 0 : 8;
            if (this.captionView.getVisibility() != i4 && DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue()) {
                this.captionView.setVisibility(i4);
            }
        }
        if (DesktopExperienceFlags.ENABLE_REENABLE_APP_HANDLE_COLOR_ANIMATIONS.isTrue()) {
            AppHandleAnimator appHandleAnimator2 = this.animator;
            int captionHandleBarColor = getCaptionHandleBarColor(runningTaskInfo);
            AppHandleAnimator.ColorAnimator colorAnimator = appHandleAnimator2.colorAnimator;
            Integer num2 = colorAnimator.currentTarget;
            if (num2 != null && captionHandleBarColor == num2.intValue()) {
                AppHandleAnimator.ColorAnimator.logD("skipping animation, already animating to target", new Object[0]);
            } else {
                if (num2 != null) {
                    AppHandleAnimator.ColorAnimator.logD("was animating to other target, cancelling first", new Object[0]);
                    ValueAnimator valueAnimator = colorAnimator.currentAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        valueAnimator.cancel();
                    }
                    num = null;
                    colorAnimator.currentAnimator = null;
                } else {
                    num = null;
                }
                ColorStateList imageTintList = colorAnimator.targetView.getImageTintList();
                Integer numValueOf = imageTintList != null ? Integer.valueOf(imageTintList.getDefaultColor()) : num;
                if (numValueOf != null && numValueOf.intValue() == captionHandleBarColor) {
                    AppHandleAnimator.ColorAnimator.logD("skipping animation, already at target", new Object[0]);
                } else if (numValueOf == null) {
                    AppHandleAnimator.ColorAnimator.logD("skipping animation, no current color to animate from", new Object[0]);
                    colorAnimator.targetView.setImageTintList(ColorStateList.valueOf(captionHandleBarColor));
                } else {
                    AppHandleAnimator.ColorAnimator.logD("animate from=%s to=%s", AppHandleAnimator.ColorAnimator.toArgbString(numValueOf.intValue()), AppHandleAnimator.ColorAnimator.toArgbString(captionHandleBarColor));
                    ValueAnimator duration = ValueAnimator.ofArgb(numValueOf.intValue(), captionHandleBarColor).setDuration(AppHandleAnimator.APP_HANDLE_COLOR_ANIMATION_DURATION_MS);
                    AppHandleAnimator$ColorAnimator$newAnimator$1$1 appHandleAnimator$ColorAnimator$newAnimator$1$12 = new AppHandleAnimator$ColorAnimator$newAnimator$1$1(0);
                    appHandleAnimator$ColorAnimator$newAnimator$1$12.this$0 = colorAnimator;
                    VarHandle.storeStoreFence();
                    duration.addUpdateListener(appHandleAnimator$ColorAnimator$newAnimator$1$12);
                    AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1 appHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$12 = new AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1(0);
                    appHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$12.this$0 = colorAnimator;
                    VarHandle.storeStoreFence();
                    duration.addListener(appHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$12);
                    duration.start();
                    colorAnimator.currentAnimator = duration;
                    colorAnimator.currentTarget = Integer.valueOf(captionHandleBarColor);
                }
            }
        } else {
            this.captionHandle.setImageTintList(ColorStateList.valueOf(getCaptionHandleBarColor(runningTaskInfo)));
        }
        this.taskInfo = runningTaskInfo;
        if (this.shouldAddStatusBarInputLayer || !DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue()) {
            if (point.y >= SystemBarUtils.getStatusBarHeight(this.context) || !z) {
                disposeStatusBarInputLayer();
                return;
            }
            if (this.statusBarInputLayerExists) {
                Handler handler = this.handler;
                RunnableC08831 runnableC08831 = new RunnableC08831();
                runnableC08831.this$0 = this;
                runnableC08831.$position = point;
                VarHandle.storeStoreFence();
                handler.post(runnableC08831);
                return;
            }
            this.statusBarInputLayerExists = true;
            Handler handler2 = this.handler;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            anonymousClass2.$position = point;
            anonymousClass2.$width = i2;
            anonymousClass2.$height = i3;
            VarHandle.storeStoreFence();
            handler2.post(anonymousClass2);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AppHandleAnimator appHandleAnimator = this.animator;
        appHandleAnimator.getClass();
        if (DesktopExperienceFlags.ENABLE_REENABLE_APP_HANDLE_ANIMATIONS.isTrue()) {
            AppHandleAnimator.VisibilityAnimator visibilityAnimator = appHandleAnimator.visibilityAnimator;
            ObjectAnimator objectAnimator = visibilityAnimator.currentAnimator;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
            }
            ObjectAnimator objectAnimator2 = visibilityAnimator.currentAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            visibilityAnimator.currentAnimator = null;
            visibilityAnimator.currentTarget = null;
            AppHandleAnimator.ColorAnimator colorAnimator = appHandleAnimator.colorAnimator;
            ValueAnimator valueAnimator = colorAnimator.currentAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = colorAnimator.currentAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            colorAnimator.currentAnimator = null;
            colorAnimator.currentTarget = null;
        }
        appHandleAnimator.cancelCaptionHandleAlphaAnimation();
    }

    public final void disposeStatusBarInputLayer() {
        View view;
        if (this.statusBarInputLayerExists) {
            if (this.shouldAddStatusBarInputLayer || !DesktopExperienceFlags.ENABLE_APP_HANDLE_POSITION_REPORTING.isTrue()) {
                this.statusBarInputLayerExists = false;
                AdditionalSystemViewContainer additionalSystemViewContainer = this.statusBarInputLayer;
                if (additionalSystemViewContainer != null && (view = additionalSystemViewContainer.view) != null) {
                    view.setOnTouchListener(null);
                }
                Handler handler = this.handler;
                RunnableC08841 runnableC08841 = new RunnableC08841();
                runnableC08841.this$0 = this;
                VarHandle.storeStoreFence();
                handler.post(runnableC08841);
            }
        }
    }

    public final ValueAnimator getAnimator() {
        return this.animator.getAnimator();
    }

    public final int getCaptionHandleBarColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription == null) {
            logD("color calculation: using light color, reason: null description", new Object[0]);
        } else if (taskDescription.getSystemBarsAppearance() == 0) {
            int backgroundColor = taskDescription.getBackgroundColor();
            DecorThemeUtil decorThemeUtil = this.decorThemeUtil;
            decorThemeUtil.getClass();
            int backgroundColor2 = taskDescription.getBackgroundColor();
            int iOrdinal = (backgroundColor2 == 0 ? (decorThemeUtil.context.getResources().getConfiguration().uiMode & 48) == 32 ? Theme.DARK : Theme.LIGHT : ((double) Color.valueOf(backgroundColor2).luminance()) < 0.5d ? Theme.DARK : Theme.LIGHT).ordinal();
            if (iOrdinal == 0) {
                logD("color calculation: using light color, reason: light app theme (bgColor=%s)", Integer.valueOf(backgroundColor));
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                logD("color calculation: using dark color, reason: dark app theme (bgColor=%s)", Integer.valueOf(backgroundColor));
                z = true;
            }
        } else {
            z = (taskDescription.getSystemBarsAppearance() & 8) == 0;
            logD("color calculation: using %s color, reason: systemBarsAppearance=%s", z ? "light" : "dark", ViewDebug.flagsToString(InsetsFlags.class, "appearance", taskDescription.getSystemBarsAppearance()));
        }
        return z ? this.context.getColor(R.color.desktop_mode_caption_handle_bar_light) : this.context.getColor(R.color.desktop_mode_caption_handle_bar_dark);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final View getRootView() {
        return this.rootView;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final void onHandleMenuClosed() {
        this.animator.animateCaptionHandleAlpha(0.0f, 1.0f);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final void onHandleMenuOpened() {
        this.animator.animateCaptionHandleAlpha(1.0f, 0.0f);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public final void setTaskFocusState(boolean z) {
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) this.rootView;
        windowDecorLinearLayout.mIsTaskFocused = z;
        windowDecorLinearLayout.refreshDrawableState();
    }

    public final String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("AppHandleViewHolder(rootView=", HexExtensionsKt.toHexString$default(System.identityHashCode(this.rootView)), ")");
    }
}
