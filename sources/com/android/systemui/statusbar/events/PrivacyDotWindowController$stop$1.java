package com.android.systemui.statusbar.events;

import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.events.PrivacyDotWindowController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotWindowController$stop$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyDotWindowController this$0;

    public /* synthetic */ PrivacyDotWindowController$stop$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PrivacyDotWindowController privacyDotWindowController = this.this$0;
                Iterator it = privacyDotWindowController.dotWindowViewsByCorner.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        privacyDotWindowController.windowManager.removeView((View) ((Map.Entry) it.next()).getValue());
                    } catch (IllegalArgumentException unused) {
                        Log.e("PrivacyDotWindowController", "Failed to remove view from window manager.");
                    }
                }
                break;
            default:
                PrivacyDotWindowController privacyDotWindowController2 = this.this$0;
                privacyDotWindowController2.displayRotationOnStartup = privacyDotWindowController2.inflater.getContext().getDisplay().getRotation();
                List providers = privacyDotWindowController2.dotFactory.getProviders();
                PrivacyDotWindowController.DotViewContainer dotViewContainerInflate = privacyDotWindowController2.inflate(providers, PrivacyDotCorner.TopLeft);
                PrivacyDotWindowController.DotViewContainer dotViewContainerInflate2 = privacyDotWindowController2.inflate(providers, PrivacyDotCorner.TopRight);
                PrivacyDotWindowController.DotViewContainer dotViewContainerInflate3 = privacyDotWindowController2.inflate(providers, PrivacyDotCorner.BottomLeft);
                PrivacyDotWindowController.DotViewContainer dotViewContainerInflate4 = privacyDotWindowController2.inflate(providers, PrivacyDotCorner.BottomRight);
                Map mapMapOf = MapsKt.mapOf(new Pair(dotViewContainerInflate.dotView, dotViewContainerInflate), new Pair(dotViewContainerInflate2.dotView, dotViewContainerInflate2), new Pair(dotViewContainerInflate3.dotView, dotViewContainerInflate3), new Pair(dotViewContainerInflate4.dotView, dotViewContainerInflate4));
                PrivacyDotViewController privacyDotViewController = privacyDotWindowController2.privacyDotViewController;
                PrivacyDotWindowController$startOnUiThread$1 privacyDotWindowController$startOnUiThread$1 = new PrivacyDotWindowController$startOnUiThread$1();
                privacyDotWindowController$startOnUiThread$1.$dotViewContainersByView = mapMapOf;
                privacyDotWindowController$startOnUiThread$1.this$0 = privacyDotWindowController2;
                VarHandle.storeStoreFence();
                PrivacyDotViewControllerImpl privacyDotViewControllerImpl = (PrivacyDotViewControllerImpl) privacyDotViewController;
                privacyDotViewControllerImpl.showingListener = privacyDotWindowController$startOnUiThread$1;
                privacyDotViewControllerImpl.initialize(dotViewContainerInflate.dotView, dotViewContainerInflate2.dotView, dotViewContainerInflate3.dotView, dotViewContainerInflate4.dotView);
                break;
        }
    }
}
