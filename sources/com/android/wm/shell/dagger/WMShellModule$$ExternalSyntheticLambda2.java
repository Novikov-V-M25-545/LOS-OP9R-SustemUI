package com.android.wm.shell.dagger;

import android.app.ActivityManager;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShellModule$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Optional f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Transitions f$3;
    public /* synthetic */ DesktopState f$4;
    public /* synthetic */ ShellInit f$5;

    public /* synthetic */ WMShellModule$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Optional optional = this.f$0;
                Optional optional2 = (Optional) this.f$1;
                DesksOrganizer desksOrganizer = (DesksOrganizer) this.f$2;
                Transitions transitions = this.f$3;
                DesktopState desktopState = this.f$4;
                ShellInit shellInit = this.f$5;
                DesktopMixedTransitionHandler desktopMixedTransitionHandler = (DesktopMixedTransitionHandler) optional.get();
                BackAnimationController backAnimationController = (BackAnimationController) optional2.get();
                DesktopBackNavTransitionObserver desktopBackNavTransitionObserver = new DesktopBackNavTransitionObserver();
                desktopBackNavTransitionObserver.desktopUserRepositories = (DesktopUserRepositories) obj;
                desktopBackNavTransitionObserver.desktopMixedTransitionHandler = desktopMixedTransitionHandler;
                desktopBackNavTransitionObserver.backAnimationController = backAnimationController;
                desktopBackNavTransitionObserver.desksOrganizer = desksOrganizer;
                desktopBackNavTransitionObserver.transitions = transitions;
                if (desktopState.canEnterDesktopMode()) {
                    DesktopBackNavTransitionObserver.AnonymousClass1 anonymousClass1 = new DesktopBackNavTransitionObserver.AnonymousClass1();
                    VarHandle.storeStoreFence();
                    shellInit.addInitCallback(anonymousClass1, desktopBackNavTransitionObserver);
                }
                VarHandle.storeStoreFence();
                return Optional.of(desktopBackNavTransitionObserver);
            default:
                Transitions transitions2 = this.f$3;
                ShellTaskOrganizer shellTaskOrganizer = (ShellTaskOrganizer) this.f$1;
                Optional optional3 = this.f$0;
                DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider = (DesktopWallpaperActivityTokenProvider) this.f$2;
                DesktopState desktopState2 = this.f$4;
                ShellInit shellInit2 = this.f$5;
                DesktopMixedTransitionHandler desktopMixedTransitionHandler2 = (DesktopMixedTransitionHandler) optional3.get();
                DesktopTasksTransitionObserver desktopTasksTransitionObserver = new DesktopTasksTransitionObserver();
                desktopTasksTransitionObserver.desktopUserRepositories = (DesktopUserRepositories) obj;
                desktopTasksTransitionObserver.transitions = transitions2;
                desktopTasksTransitionObserver.shellTaskOrganizer = shellTaskOrganizer;
                desktopTasksTransitionObserver.desktopMixedTransitionHandler = desktopMixedTransitionHandler2;
                desktopTasksTransitionObserver.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
                desktopTasksTransitionObserver.closingTransitionToTransitionInfo = new HashMap();
                if (desktopState2.canEnterDesktopMode()) {
                    DesktopTasksTransitionObserver.AnonymousClass1 anonymousClass12 = new DesktopTasksTransitionObserver.AnonymousClass1();
                    anonymousClass12.$tmp0 = desktopTasksTransitionObserver;
                    VarHandle.storeStoreFence();
                    shellInit2.addInitCallback(anonymousClass12, desktopTasksTransitionObserver);
                }
                ActivityManager.getCurrentUser();
                VarHandle.storeStoreFence();
                return Optional.of(desktopTasksTransitionObserver);
        }
    }
}
