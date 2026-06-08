package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.IHomeTransitionListener$Stub$Proxy;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                IHomeTransitionListener$Stub$Proxy iHomeTransitionListener$Stub$Proxy = (IHomeTransitionListener$Stub$Proxy) this.f$0;
                int i = this.f$1;
                Transitions transitions = (Transitions) obj;
                HomeTransitionObserver homeTransitionObserver = transitions.mHomeTransitionObserver;
                if (homeTransitionObserver.mListener == null) {
                    HomeTransitionObserver$$ExternalSyntheticLambda1 homeTransitionObserver$$ExternalSyntheticLambda1 = new HomeTransitionObserver$$ExternalSyntheticLambda1(0);
                    homeTransitionObserver$$ExternalSyntheticLambda1.f$0 = homeTransitionObserver;
                    homeTransitionObserver$$ExternalSyntheticLambda1.f$1 = transitions;
                    VarHandle.storeStoreFence();
                    HomeTransitionObserver$$ExternalSyntheticLambda1 homeTransitionObserver$$ExternalSyntheticLambda12 = new HomeTransitionObserver$$ExternalSyntheticLambda1(1);
                    homeTransitionObserver$$ExternalSyntheticLambda12.f$0 = homeTransitionObserver;
                    homeTransitionObserver$$ExternalSyntheticLambda12.f$1 = transitions;
                    VarHandle.storeStoreFence();
                    homeTransitionObserver.mListener = new SingleInstanceRemoteListener(homeTransitionObserver, homeTransitionObserver$$ExternalSyntheticLambda1, homeTransitionObserver$$ExternalSyntheticLambda12);
                }
                if (iHomeTransitionListener$Stub$Proxy == null) {
                    homeTransitionObserver.mListener.unregister();
                    homeTransitionObserver.mListenerUserId = -10000;
                } else {
                    homeTransitionObserver.mListenerUserId = i;
                    homeTransitionObserver.mListener.register(iHomeTransitionListener$Stub$Proxy);
                    Boolean bool = (Boolean) homeTransitionObserver.mIsHomeVisibleForUser.get(Integer.valueOf(i));
                    if (bool != null) {
                        homeTransitionObserver.notifyHomeVisibilityChanged(bool.booleanValue());
                    }
                }
                break;
            default:
                ((SurfaceControl[]) this.f$0)[0] = ((Transitions) obj).mOrganizer.getOrCreateOverviewOverlayContainer(this.f$1);
                break;
        }
    }
}
