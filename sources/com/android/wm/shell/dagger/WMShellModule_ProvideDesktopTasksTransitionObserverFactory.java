package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopTasksTransitionObserverFactory implements Provider {
    public static Optional provideDesktopTasksTransitionObserver(Optional optional, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Optional optional2, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DesktopState desktopState, ShellInit shellInit) {
        WMShellModule$$ExternalSyntheticLambda2 wMShellModule$$ExternalSyntheticLambda2 = new WMShellModule$$ExternalSyntheticLambda2(1);
        wMShellModule$$ExternalSyntheticLambda2.f$3 = transitions;
        wMShellModule$$ExternalSyntheticLambda2.f$1 = shellTaskOrganizer;
        wMShellModule$$ExternalSyntheticLambda2.f$0 = optional2;
        wMShellModule$$ExternalSyntheticLambda2.f$2 = desktopWallpaperActivityTokenProvider;
        wMShellModule$$ExternalSyntheticLambda2.f$4 = desktopState;
        wMShellModule$$ExternalSyntheticLambda2.f$5 = shellInit;
        VarHandle.storeStoreFence();
        Optional optionalFlatMap = optional.flatMap(wMShellModule$$ExternalSyntheticLambda2);
        optionalFlatMap.getClass();
        return optionalFlatMap;
    }
}
