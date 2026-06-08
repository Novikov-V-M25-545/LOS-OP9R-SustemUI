package com.android.wm.shell.dagger;

import android.hardware.input.InputManager;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopModeKeyGestureHandlerFactory implements Provider {
    public static Optional provideDesktopModeKeyGestureHandler(Optional optional, Optional optional2, DesktopUserRepositories desktopUserRepositories, InputManager inputManager, ShellTaskOrganizer shellTaskOrganizer, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor, DisplayController displayController, DesktopState desktopState) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopMode() && (DesktopExperienceFlags.ENABLE_MOVE_TO_NEXT_DISPLAY_SHORTCUT.isTrue() || DesktopModeFlags.ENABLE_TASK_RESIZING_KEYBOARD_SHORTCUTS.isTrue())) {
            DesktopModeKeyGestureHandler desktopModeKeyGestureHandler = new DesktopModeKeyGestureHandler();
            desktopModeKeyGestureHandler.desktopModeWindowDecorViewModel = optional;
            desktopModeKeyGestureHandler.desktopTasksController = optional2;
            desktopModeKeyGestureHandler.desktopUserRepositories = desktopUserRepositories;
            desktopModeKeyGestureHandler.shellTaskOrganizer = shellTaskOrganizer;
            desktopModeKeyGestureHandler.focusTransitionObserver = focusTransitionObserver;
            desktopModeKeyGestureHandler.mainExecutor = shellExecutor;
            desktopModeKeyGestureHandler.displayController = displayController;
            desktopModeKeyGestureHandler.desktopState = desktopState;
            if (optional2.isPresent() && optional.isPresent()) {
                inputManager.registerKeyGestureEventHandler(Arrays.asList(62, 68, 69, 71, 70, 77, 78, 81, 82), desktopModeKeyGestureHandler);
            }
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopModeKeyGestureHandler);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
