package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.phone.FoldStateListener;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda17 implements FoldStateListener.OnFoldStateChangeListener, Bubbles.BubbleExpandListener, StatusBarInitializer.OnStatusBarViewUpdatedListener {
    public /* synthetic */ Object f$0;

    @Override // com.android.wm.shell.bubbles.Bubbles.BubbleExpandListener
    public void onBubbleExpandChanged(String str, boolean z) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.f$0;
        Executor mainExecutor = centralSurfacesImpl.mContext.getMainExecutor();
        CentralSurfacesImpl$$ExternalSyntheticLambda32 centralSurfacesImpl$$ExternalSyntheticLambda32 = new CentralSurfacesImpl$$ExternalSyntheticLambda32();
        centralSurfacesImpl$$ExternalSyntheticLambda32.f$0 = centralSurfacesImpl;
        centralSurfacesImpl$$ExternalSyntheticLambda32.f$1 = z;
        centralSurfacesImpl$$ExternalSyntheticLambda32.f$2 = str;
        VarHandle.storeStoreFence();
        mainExecutor.execute(centralSurfacesImpl$$ExternalSyntheticLambda32);
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.OnStatusBarViewUpdatedListener
    public void onStatusBarViewUpdated(PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.f$0;
        centralSurfacesImpl.mPhoneStatusBarViewController = phoneStatusBarViewController;
        centralSurfacesImpl.mStatusBarTransitions = phoneStatusBarTransitions;
        NotificationShadeWindowViewController notificationShadeWindowViewController = centralSurfacesImpl.getNotificationShadeWindowViewController();
        PhoneStatusBarViewController phoneStatusBarViewController2 = centralSurfacesImpl.mPhoneStatusBarViewController;
        notificationShadeWindowViewController.getClass();
        StatusBarConnectedDisplays.assertInLegacyMode();
        notificationShadeWindowViewController.mStatusBarViewController = phoneStatusBarViewController2;
        centralSurfacesImpl.mShadeSurface.updateExpansionAndVisibility();
        centralSurfacesImpl.setBouncerShowingForStatusBarComponents(centralSurfacesImpl.mBouncerShowing);
        centralSurfacesImpl.checkBarModes$1();
    }
}
