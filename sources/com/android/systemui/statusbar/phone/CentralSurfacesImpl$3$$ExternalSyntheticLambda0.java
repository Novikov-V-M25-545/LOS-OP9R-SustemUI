package com.android.systemui.statusbar.phone;

import android.os.Trace;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.OverlayPlugin;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$3$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CentralSurfacesImpl$3$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CentralSurfacesImpl.AnonymousClass3 anonymousClass3 = (CentralSurfacesImpl.AnonymousClass3) this.f$0;
                OverlayPlugin overlayPlugin = (OverlayPlugin) this.f$1;
                CentralSurfacesImpl centralSurfacesImpl = anonymousClass3.this$0;
                WindowRootView windowRootView = ((NotificationShadeWindowControllerImpl) centralSurfacesImpl.mNotificationShadeWindowController).mWindowRootView;
                NavigationBarView navigationBarView = centralSurfacesImpl.getNavigationBarView();
                CentralSurfacesImpl.AnonymousClass3.Callback callback = new CentralSurfacesImpl.AnonymousClass3.Callback();
                callback.this$1 = anonymousClass3;
                callback.mPlugin = overlayPlugin;
                VarHandle.storeStoreFence();
                overlayPlugin.setup(windowRootView, navigationBarView, callback, centralSurfacesImpl.mDozeParameters);
                break;
            case 1:
                CentralSurfacesImpl.AnonymousClass3 anonymousClass32 = (CentralSurfacesImpl.AnonymousClass3) this.f$0;
                anonymousClass32.mOverlays.remove((OverlayPlugin) this.f$1);
                ((NotificationShadeWindowControllerImpl) anonymousClass32.this$0.mNotificationShadeWindowController).setForcePluginOpen(anonymousClass32, anonymousClass32.mOverlays.size() != 0);
                break;
            default:
                CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = (CentralSurfacesImpl.AnonymousClass4) this.f$0;
                ActivityTransitionAnimator.Runner runner = (ActivityTransitionAnimator.Runner) this.f$1;
                KeyguardViewMediator keyguardViewMediator = anonymousClass4.this$0.mKeyguardViewMediator;
                if (keyguardViewMediator.mKeyguardDonePendingForUser != -10000) {
                    keyguardViewMediator.mKeyguardExitAnimationRunner = runner;
                    KeyguardViewMediator.AnonymousClass5 anonymousClass5 = keyguardViewMediator.mViewMediatorCallback;
                    anonymousClass5.getClass();
                    Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#readyForKeyguardDone");
                    KeyguardViewMediator keyguardViewMediator2 = anonymousClass5.this$0;
                    int i = keyguardViewMediator2.mKeyguardDonePendingForUser;
                    if (i != -10000) {
                        keyguardViewMediator2.mKeyguardDonePendingForUser = -10000;
                        KeyguardViewMediator.m2317$$Nest$mtryKeyguardDone(keyguardViewMediator2, i);
                    }
                    Trace.endSection();
                    break;
                }
                break;
        }
    }
}
