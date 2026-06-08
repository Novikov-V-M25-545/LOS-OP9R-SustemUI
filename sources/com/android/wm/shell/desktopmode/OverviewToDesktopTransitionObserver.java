package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;
import com.android.wm.shell.transition.Transitions;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OverviewToDesktopTransitionObserver implements Transitions.TransitionObserver {
    public Map transitionToCallback;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.OverviewToDesktopTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ OverviewToDesktopTransitionObserver $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver = this.$tmp0;
            overviewToDesktopTransitionObserver.transitions.registerObserver(overviewToDesktopTransitionObserver);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        try {
            IMoveToDesktopCallback iMoveToDesktopCallback = (IMoveToDesktopCallback) this.transitionToCallback.get(iBinder);
            if (iMoveToDesktopCallback != null) {
                IMoveToDesktopCallback$Stub$Proxy iMoveToDesktopCallback$Stub$Proxy = (IMoveToDesktopCallback$Stub$Proxy) iMoveToDesktopCallback;
                Parcel parcelObtain = Parcel.obtain(iMoveToDesktopCallback$Stub$Proxy.mRemote);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IMoveToDesktopCallback");
                    iMoveToDesktopCallback$Stub$Proxy.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
            this.transitionToCallback.clear();
        } catch (RemoteException e) {
            Slog.e("OverviewToDesktopTransitionObserver", "onTransitionFinished: Error calling onTaskMovedToDesktop", e);
        }
    }
}
