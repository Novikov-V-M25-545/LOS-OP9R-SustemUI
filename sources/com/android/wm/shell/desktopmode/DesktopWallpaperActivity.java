package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.window.DesktopExperienceFlags;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import androidx.core.view.WindowInsetsControllerCompat$Impl35;
import androidx.fragment.app.FragmentActivity;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.multidesks.animation.DeskWallpaperAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWallpaperActivity extends FragmentActivity {
    public static final ComponentName wallpaperActivityComponent = new ComponentName("com.android.systemui", DesktopWallpaperActivity.class.getName());
    public final int currentUser = ActivityManager.getCurrentUser();
    public DisplayManager displayManager;
    public final DesktopWallpaperActivity$displayRemovedListener$1 displayRemovedListener;
    public Integer initialDisplayId;
    public final DesktopWallpaperActivity$wallpaperAnimationReceiver$1 wallpaperAnimationReceiver;
    public final DesktopWallpaperActivity$wallpaperColorsListener$1 wallpaperColorsListener;
    public WallpaperManager wallpaperManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static boolean isWallpaperTask(TaskInfo taskInfo) {
            ComponentName component = taskInfo.baseIntent.getComponent();
            if (component != null) {
                return component.equals(DesktopWallpaperActivity.wallpaperActivityComponent);
            }
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.android.wm.shell.desktopmode.DesktopWallpaperActivity$wallpaperAnimationReceiver$1] */
    public DesktopWallpaperActivity() {
        DesktopWallpaperActivity$wallpaperColorsListener$1 desktopWallpaperActivity$wallpaperColorsListener$1 = new DesktopWallpaperActivity$wallpaperColorsListener$1();
        desktopWallpaperActivity$wallpaperColorsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperColorsListener = desktopWallpaperActivity$wallpaperColorsListener$1;
        DesktopWallpaperActivity$displayRemovedListener$1 desktopWallpaperActivity$displayRemovedListener$1 = new DesktopWallpaperActivity$displayRemovedListener$1();
        desktopWallpaperActivity$displayRemovedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayRemovedListener = desktopWallpaperActivity$displayRemovedListener$1;
        this.wallpaperAnimationReceiver = new BroadcastReceiver() { // from class: com.android.wm.shell.desktopmode.DesktopWallpaperActivity$wallpaperAnimationReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Integer num;
                Window window;
                View decorView;
                View rootView;
                IBinder windowToken;
                WallpaperManager wallpaperManager;
                if (intent == null) {
                    return;
                }
                DesktopWallpaperActivity desktopWallpaperActivity = this.this$0;
                ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                Log.d("DesktopWallpaperActivity", "handleStartWallpaperAnimationRequest");
                if (Intrinsics.areEqual(intent.getAction(), "com.android.wm.shell.desktop.action.ANIMATE_WALLPAPER")) {
                    int intExtra = intent.getIntExtra("animation_type", 0);
                    int intExtra2 = intent.getIntExtra("display_id", -1);
                    if (intExtra2 == -1 || (num = desktopWallpaperActivity.initialDisplayId) == null || intExtra2 != num.intValue() || (window = desktopWallpaperActivity.getWindow()) == null || (decorView = window.getDecorView()) == null || (rootView = decorView.getRootView()) == null || (windowToken = rootView.getWindowToken()) == null || (wallpaperManager = desktopWallpaperActivity.wallpaperManager) == null) {
                        return;
                    }
                    if (intExtra == 0) {
                        int intExtra3 = intent.getIntExtra("num_of_desks", -1);
                        int intExtra4 = intent.getIntExtra("from_desk_index", -1);
                        if (intExtra3 == -1 || intExtra4 == -1) {
                            return;
                        }
                        DeskWallpaperAnimator.Animation.JumpCutAnimation jumpCutAnimation = new DeskWallpaperAnimator.Animation.JumpCutAnimation();
                        jumpCutAnimation.numberOfDesks = intExtra3;
                        jumpCutAnimation.toDeskIndex = intExtra4;
                        VarHandle.storeStoreFence();
                        new DeskWallpaperAnimator(wallpaperManager, windowToken, jumpCutAnimation).start();
                        return;
                    }
                    if (intExtra != 1) {
                        return;
                    }
                    int intExtra5 = intent.getIntExtra("num_of_desks", -1);
                    int intExtra6 = intent.getIntExtra("from_desk_index", -1);
                    int intExtra7 = intent.getIntExtra("to_desk_index", -1);
                    if (intExtra5 == -1 || intExtra6 == -1 || intExtra7 == -1) {
                        return;
                    }
                    DeskWallpaperAnimator.Animation.SlideAnimation slideAnimation = new DeskWallpaperAnimator.Animation.SlideAnimation();
                    slideAnimation.numberOfDesks = intExtra5;
                    slideAnimation.fromDeskIndex = intExtra6;
                    slideAnimation.toDeskIndex = intExtra7;
                    VarHandle.storeStoreFence();
                    new DeskWallpaperAnimator(wallpaperManager, windowToken, slideAnimation).start();
                }
            }
        };
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("DesktopWallpaperActivity", "onCreate");
        getWindow().addFlags(8);
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() && DesktopExperienceFlags.ENABLE_EMPTY_DESK_ON_MINIMIZE.isTrue()) {
            OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
            final DesktopWallpaperActivity$$ExternalSyntheticLambda0 desktopWallpaperActivity$$ExternalSyntheticLambda0 = new DesktopWallpaperActivity$$ExternalSyntheticLambda0();
            desktopWallpaperActivity$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback() { // from class: androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1
                {
                    super(true);
                }

                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    desktopWallpaperActivity$$ExternalSyntheticLambda0.invoke(this);
                }
            });
        }
        WallpaperManager wallpaperManager = (WallpaperManager) getSystemService(WallpaperManager.class);
        this.wallpaperManager = wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.addOnColorsChangedListener(this.wallpaperColorsListener, getMainThreadHandler());
        }
        DisplayManager displayManager = (DisplayManager) getSystemService(DisplayManager.class);
        this.displayManager = displayManager;
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.displayRemovedListener, getMainThreadHandler());
        }
        WallpaperManager wallpaperManager2 = this.wallpaperManager;
        updateStatusBarIconColors(wallpaperManager2 != null ? wallpaperManager2.getWallpaperColors(1, this.currentUser) : null);
        this.initialDisplayId = Integer.valueOf(getDisplayId());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        WallpaperManager wallpaperManager = this.wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.removeOnColorsChangedListener(this.wallpaperColorsListener);
        }
        DisplayManager displayManager = this.displayManager;
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.displayRemovedListener);
        }
    }

    public final void onMovedToDisplay(int i, Configuration configuration) {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        unregisterReceiver(this.wallpaperAnimationReceiver);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        registerReceiver(this.wallpaperAnimationReceiver, new IntentFilter("com.android.wm.shell.desktop.action.ANIMATE_WALLPAPER"), 2);
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z) {
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("onTopResumedActivityChanged: ", "DesktopWallpaperActivity", z);
            if (z) {
                getWindow().clearFlags(8);
            } else {
                getWindow().addFlags(8);
            }
        }
    }

    public final void updateStatusBarIconColors(WallpaperColors wallpaperColors) {
        if (wallpaperColors != null) {
            int colorHints = wallpaperColors.getColorHints();
            Window window = getWindow();
            new SoftwareKeyboardControllerCompat(getWindow().getDecorView());
            WindowInsetsController insetsController = window.getInsetsController();
            WindowInsetsControllerCompat$Impl35 windowInsetsControllerCompat$Impl35 = new WindowInsetsControllerCompat$Impl35();
            windowInsetsControllerCompat$Impl35.mInsetsController = insetsController;
            windowInsetsControllerCompat$Impl35.mInsetsController.setSystemBarsAppearance((colorHints & 1) != 0 ? 8 : 0, 8);
        }
    }
}
