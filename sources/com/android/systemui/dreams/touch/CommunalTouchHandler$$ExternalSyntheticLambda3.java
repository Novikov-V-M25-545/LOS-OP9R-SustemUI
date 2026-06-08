package com.android.systemui.dreams.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.shade.GlanceableHubContainerController;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalTouchHandler$$ExternalSyntheticLambda3 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ CommunalTouchHandler f$0;
    public /* synthetic */ CentralSurfaces f$1;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$2;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        CentralSurfaces centralSurfaces = this.f$1;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$2;
        MotionEvent motionEvent = (MotionEvent) inputEvent;
        GlanceableHubContainerController glanceableHubContainerController = ((CentralSurfacesImpl) centralSurfaces).mGlanceableHubContainerController;
        if (glanceableHubContainerController != null) {
            glanceableHubContainerController.onTouchEvent(motionEvent);
        }
        if (inputEvent == null || ((MotionEvent) inputEvent).getAction() != 1) {
            return;
        }
        touchSessionImpl.pop();
    }
}
