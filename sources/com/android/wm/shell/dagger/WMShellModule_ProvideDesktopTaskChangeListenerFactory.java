package com.android.wm.shell.dagger;

import android.window.DesktopExperienceFlags;
import com.android.wm.shell.desktopmode.DesktopTaskChangeListener;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopTaskChangeListenerFactory implements Provider {
    public static Optional provideDesktopTaskChangeListener(DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, ShellController shellController) {
        Optional optionalEmpty;
        if (DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue() && desktopState.canEnterDesktopMode()) {
            DesktopTaskChangeListener desktopTaskChangeListener = new DesktopTaskChangeListener();
            desktopTaskChangeListener.desktopUserRepositories = desktopUserRepositories;
            desktopTaskChangeListener.desktopState = desktopState;
            desktopTaskChangeListener.shellController = shellController;
            desktopTaskChangeListener.perceptibleTasks = new LinkedHashSet();
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopTaskChangeListener);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
