package com.android.wm.shell.dagger;

import android.util.ArrayMap;
import android.util.ArraySet;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager$rootTaskDisplayAreaListener$1;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopFirstListenerManagerFactory implements Provider {
    public static Optional provideDesktopFirstListenerManager(DesktopState desktopState, ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopMode() && DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_LISTENER.isTrue()) {
            DesktopFirstListenerManager desktopFirstListenerManager = new DesktopFirstListenerManager();
            desktopFirstListenerManager.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
            desktopFirstListenerManager.displayController = displayController;
            desktopFirstListenerManager.notifiedIsDesktopFirstByDisplayId = new ArrayMap();
            desktopFirstListenerManager.listeners = new ArraySet();
            DesktopFirstListenerManager$rootTaskDisplayAreaListener$1 desktopFirstListenerManager$rootTaskDisplayAreaListener$1 = new DesktopFirstListenerManager$rootTaskDisplayAreaListener$1();
            desktopFirstListenerManager$rootTaskDisplayAreaListener$1.this$0 = desktopFirstListenerManager;
            VarHandle.storeStoreFence();
            desktopFirstListenerManager.rootTaskDisplayAreaListener = desktopFirstListenerManager$rootTaskDisplayAreaListener$1;
            DesktopFirstListenerManager.AnonymousClass1 anonymousClass1 = new DesktopFirstListenerManager.AnonymousClass1();
            anonymousClass1.this$0 = desktopFirstListenerManager;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, desktopFirstListenerManager);
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopFirstListenerManager);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
