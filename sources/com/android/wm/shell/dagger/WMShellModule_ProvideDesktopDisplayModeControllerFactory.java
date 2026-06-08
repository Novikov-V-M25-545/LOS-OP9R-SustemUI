package com.android.wm.shell.dagger;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.SystemProperties;
import android.view.IWindowManager;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$inputDeviceListener$1;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopDisplayModeControllerFactory implements Provider {
    public static Optional provideDesktopDisplayModeController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, InputManager inputManager, Handler handler, DesktopState desktopState) {
        Optional optionalOf;
        if (desktopState.canEnterDesktopMode()) {
            DesktopDisplayModeController desktopDisplayModeController = new DesktopDisplayModeController();
            desktopDisplayModeController.context = context;
            desktopDisplayModeController.transitions = transitions;
            desktopDisplayModeController.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
            desktopDisplayModeController.windowManager = iWindowManager;
            desktopDisplayModeController.shellTaskOrganizer = shellTaskOrganizer;
            desktopDisplayModeController.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
            desktopDisplayModeController.inputManager = inputManager;
            desktopDisplayModeController.desktopState = desktopState;
            desktopDisplayModeController.FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY = SystemProperties.getBoolean("persist.wm.debug.force_desktop_first_on_default_display_for_testing", false);
            DesktopDisplayModeController$inputDeviceListener$1 desktopDisplayModeController$inputDeviceListener$1 = new DesktopDisplayModeController$inputDeviceListener$1();
            desktopDisplayModeController$inputDeviceListener$1.this$0 = desktopDisplayModeController;
            VarHandle.storeStoreFence();
            DesktopDisplayModeController.AnonymousClass1 anonymousClass1 = new DesktopDisplayModeController.AnonymousClass1();
            anonymousClass1.$shellCommandHandler = shellCommandHandler;
            anonymousClass1.this$0 = desktopDisplayModeController;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, desktopDisplayModeController);
            if (DesktopExperienceFlags.FORM_FACTOR_BASED_DESKTOP_FIRST_SWITCH.isTrue()) {
                inputManager.registerInputDeviceListener(desktopDisplayModeController$inputDeviceListener$1, handler);
            }
            VarHandle.storeStoreFence();
            optionalOf = Optional.of(desktopDisplayModeController);
        } else {
            optionalOf = Optional.empty();
        }
        optionalOf.getClass();
        return optionalOf;
    }
}
