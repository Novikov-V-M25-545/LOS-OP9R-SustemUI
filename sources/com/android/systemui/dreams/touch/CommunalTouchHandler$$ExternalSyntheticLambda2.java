package com.android.systemui.dreams.touch;

import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.dreams.touch.CommunalTouchHandler;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalTouchHandler$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ CommunalTouchHandler f$0;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CommunalTouchHandler communalTouchHandler = this.f$0;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$1;
        CommunalTouchHandler$$ExternalSyntheticLambda3 communalTouchHandler$$ExternalSyntheticLambda3 = new CommunalTouchHandler$$ExternalSyntheticLambda3();
        communalTouchHandler$$ExternalSyntheticLambda3.f$0 = communalTouchHandler;
        communalTouchHandler$$ExternalSyntheticLambda3.f$1 = (CentralSurfaces) obj;
        communalTouchHandler$$ExternalSyntheticLambda3.f$2 = touchSessionImpl;
        VarHandle.storeStoreFence();
        touchSessionImpl.mEventListeners.add(communalTouchHandler$$ExternalSyntheticLambda3);
        touchSessionImpl.mGestureListeners.add(new CommunalTouchHandler.AnonymousClass1());
    }
}
