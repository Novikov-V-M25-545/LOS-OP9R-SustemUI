package com.android.wm.shell.transition;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;
import android.view.InsetsState;
import android.window.DesktopModeFlags;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.IHomeTransitionListener$Stub$Proxy;
import com.android.wm.shell.transition.Transitions;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeTransitionObserver implements Transitions.TransitionObserver, RemoteCallable {
    public Context mContext;
    public DisplayInsetsController mDisplayInsetsController;
    public Map mIsHomeVisibleForUser;
    public SingleInstanceRemoteListener mListener;
    public int mListenerUserId;
    public ShellExecutor mMainExecutor;
    public IBinder mPendingStartDragTransition;

    /* JADX INFO: renamed from: com.android.wm.shell.transition.HomeTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayInsetsController.OnInsetsChangedListener {
        public /* synthetic */ HomeTransitionObserver this$0;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.mListener;
            if (singleInstanceRemoteListener == null) {
                return;
            }
            IInterface iInterface = singleInstanceRemoteListener.mListener;
            if (iInterface == null) {
                Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
                return;
            }
            try {
                IHomeTransitionListener$Stub$Proxy iHomeTransitionListener$Stub$Proxy = (IHomeTransitionListener$Stub$Proxy) iInterface;
                Parcel parcelObtain = Parcel.obtain(iHomeTransitionListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.shared.IHomeTransitionListener");
                    parcelObtain.writeTypedObject(insetsState, 0);
                    iHomeTransitionListener$Stub$Proxy.mRemote.transact(2, parcelObtain, null, 1);
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            } catch (RemoteException e) {
                Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
            }
        }
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public final void notifyHomeVisibilityChanged(boolean z) {
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.mListener;
        if (singleInstanceRemoteListener != null) {
            IInterface iInterface = singleInstanceRemoteListener.mListener;
            if (iInterface == null) {
                Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
                return;
            }
            try {
                IHomeTransitionListener$Stub$Proxy iHomeTransitionListener$Stub$Proxy = (IHomeTransitionListener$Stub$Proxy) iInterface;
                Parcel parcelObtain = Parcel.obtain(iHomeTransitionListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.shared.IHomeTransitionListener");
                    parcelObtain.writeBoolean(z);
                    iHomeTransitionListener$Stub$Proxy.mRemote.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            } catch (RemoteException e) {
                Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        IBinder iBinder2;
        if (DesktopModeFlags.ENABLE_DRAG_TO_DESKTOP_INCOMING_TRANSITIONS_BUGFIX.isTrue() && (iBinder2 = this.mPendingStartDragTransition) != null && iBinder2 == iBinder) {
            this.mPendingStartDragTransition = null;
            Boolean bool = (Boolean) this.mIsHomeVisibleForUser.get(Integer.valueOf(this.mListenerUserId));
            if (bool != null) {
                notifyHomeVisibilityChanged(bool.booleanValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTransitionReady(android.os.IBinder r9, android.window.TransitionInfo r10, android.view.SurfaceControl.Transaction r11, android.view.SurfaceControl.Transaction r12) {
        /*
            r8 = this;
            java.util.List r11 = r10.getChanges()
            java.util.Iterator r11 = r11.iterator()
            r12 = 0
            r0 = r12
        La:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L80
            java.lang.Object r1 = r11.next()
            android.window.TransitionInfo$Change r1 = (android.window.TransitionInfo.Change) r1
            android.app.ActivityManager$RunningTaskInfo r2 = r1.getTaskInfo()
            if (r2 == 0) goto La
            int r3 = r2.displayId
            if (r3 != 0) goto La
            int r3 = r2.taskId
            r4 = -1
            if (r3 == r4) goto La
            boolean r3 = r2.isRunning
            if (r3 != 0) goto L2a
            goto La
        L2a:
            int r3 = r1.getMode()
            r4 = 131072(0x20000, float:1.83671E-40)
            boolean r1 = r1.hasFlags(r4)
            int r4 = r2.getActivityType()
            r5 = 2
            if (r4 != r5) goto L6a
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L4b
            int r6 = r10.getType()
            boolean r6 = com.android.wm.shell.shared.TransitionUtil.isClosingType(r6)
            if (r6 == 0) goto L4b
            r6 = r5
            goto L4c
        L4b:
            r6 = r4
        L4c:
            if (r6 != 0) goto L5c
            boolean r7 = com.android.wm.shell.shared.TransitionUtil.isClosingMode(r3)
            if (r7 != 0) goto L5c
            if (r1 != 0) goto L6a
            boolean r1 = com.android.wm.shell.shared.TransitionUtil.isOpeningMode(r3)
            if (r1 == 0) goto L6a
        L5c:
            if (r6 != 0) goto L64
            boolean r1 = com.android.wm.shell.shared.TransitionUtil.isOpeningType(r3)
            if (r1 == 0) goto L65
        L64:
            r4 = r5
        L65:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            goto L6b
        L6a:
            r1 = r12
        L6b:
            if (r1 == 0) goto La
            java.util.Map r3 = r8.mIsHomeVisibleForUser
            int r4 = r2.userId
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.put(r4, r1)
            int r2 = r2.userId
            int r3 = r8.mListenerUserId
            if (r2 != r3) goto La
            r0 = r1
            goto La
        L80:
            int r10 = r10.getType()
            r11 = 1109(0x455, float:1.554E-42)
            if (r10 != r11) goto L96
            if (r0 == 0) goto L96
            android.window.DesktopModeFlags r10 = android.window.DesktopModeFlags.ENABLE_DRAG_TO_DESKTOP_INCOMING_TRANSITIONS_BUGFIX
            boolean r10 = r10.isTrue()
            if (r10 != 0) goto L93
            goto La1
        L93:
            r8.mPendingStartDragTransition = r9
            return
        L96:
            if (r0 == 0) goto La1
            r8.mPendingStartDragTransition = r12
            boolean r9 = r0.booleanValue()
            r8.notifyHomeVisibilityChanged(r9)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.HomeTransitionObserver.onTransitionReady(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction):void");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }
}
