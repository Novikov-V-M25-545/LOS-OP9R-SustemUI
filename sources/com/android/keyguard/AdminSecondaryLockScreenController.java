package com.android.keyguard;

import android.app.admin.IKeyguardCallback;
import android.app.admin.IKeyguardClient;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AdminSecondaryLockScreenController {
    public AnonymousClass2 mCallback;
    public IKeyguardClient mClient;
    public AnonymousClass1 mConnection;
    public Context mContext;
    public Handler mHandler;
    public KeyguardSecurityContainerController.AnonymousClass3 mKeyguardCallback;
    public AdminSecondaryLockScreenController$$ExternalSyntheticLambda0 mKeyguardClientDeathRecipient;
    public KeyguardSecurityContainer mParent;
    public SelectedUserInteractor mSelectedUserInteractor;
    protected SurfaceHolder.Callback mSurfaceHolderCallback;
    public KeyguardUpdateMonitorCallback mUpdateCallback;
    public KeyguardUpdateMonitor mUpdateMonitor;
    public AdminSecurityView mView;

    /* JADX INFO: renamed from: com.android.keyguard.AdminSecondaryLockScreenController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ServiceConnection {
        public /* synthetic */ AdminSecondaryLockScreenController this$0;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.this$0.mClient = IKeyguardClient.Stub.asInterface(iBinder);
            if (this.this$0.mView.isAttachedToWindow()) {
                AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
                if (adminSecondaryLockScreenController.mClient != null) {
                    AdminSecondaryLockScreenController.m859$$Nest$monSurfaceReady(adminSecondaryLockScreenController);
                    try {
                        iBinder.linkToDeath(this.this$0.mKeyguardClientDeathRecipient, 0);
                    } catch (RemoteException e) {
                        Log.e("AdminSecondaryLockScreenController", "Lost connection to secondary lockscreen service", e);
                        AdminSecondaryLockScreenController adminSecondaryLockScreenController2 = this.this$0;
                        adminSecondaryLockScreenController2.dismiss(adminSecondaryLockScreenController2.mSelectedUserInteractor.getSelectedUserId());
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.this$0.mClient = null;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.AdminSecondaryLockScreenController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends IKeyguardCallback.Stub {
        public AnonymousClass2() {
        }

        public final void onDismiss() {
            Handler handler = AdminSecondaryLockScreenController.this.mHandler;
            AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0(0);
            adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0);
        }

        public final void onRemoteContentReady(SurfaceControlViewHost.SurfacePackage surfacePackage) {
            Handler handler = AdminSecondaryLockScreenController.this.mHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            if (surfacePackage != null) {
                AdminSecondaryLockScreenController.this.mView.setChildSurfacePackage(surfacePackage);
                return;
            }
            Handler handler2 = AdminSecondaryLockScreenController.this.mHandler;
            AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0(1);
            adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler2.post(adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.AdminSecondaryLockScreenController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ AdminSecondaryLockScreenController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSecondaryLockscreenRequirementChanged(int i) {
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
            if (((Intent) adminSecondaryLockScreenController.mUpdateMonitor.mSecondaryLockscreenRequirement.get(Integer.valueOf(i))) == null) {
                adminSecondaryLockScreenController.dismiss(i);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AdminSecurityView extends SurfaceView {
        public SurfaceHolder.Callback mSurfaceHolderCallback;

        @Override // android.view.SurfaceView, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            getHolder().addCallback(this.mSurfaceHolderCallback);
        }

        @Override // android.view.SurfaceView, android.view.View
        public final void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            getHolder().removeCallback(this.mSurfaceHolderCallback);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public Context mContext;
        public Handler mHandler;
        public KeyguardSecurityContainer mParent;
        public SelectedUserInteractor mSelectedUserInteractor;
        public KeyguardUpdateMonitor mUpdateMonitor;
    }

    /* JADX INFO: renamed from: -$$Nest$monSurfaceReady, reason: not valid java name */
    public static void m859$$Nest$monSurfaceReady(AdminSecondaryLockScreenController adminSecondaryLockScreenController) {
        try {
            IBinder hostToken = adminSecondaryLockScreenController.mView.getHostToken();
            if (hostToken != null) {
                adminSecondaryLockScreenController.mClient.onCreateKeyguardSurface(hostToken, adminSecondaryLockScreenController.mCallback);
            } else {
                adminSecondaryLockScreenController.hide();
            }
        } catch (RemoteException e) {
            Log.e("AdminSecondaryLockScreenController", "Error in onCreateKeyguardSurface", e);
            adminSecondaryLockScreenController.dismiss(adminSecondaryLockScreenController.mSelectedUserInteractor.getSelectedUserId());
        }
    }

    public final void dismiss(int i) {
        this.mHandler.removeCallbacksAndMessages(null);
        if (this.mView.isAttachedToWindow() && i == this.mSelectedUserInteractor.getSelectedUserId()) {
            hide();
            KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3 = this.mKeyguardCallback;
            if (anonymousClass3 != null) {
                anonymousClass3.dismiss(true, i, true, KeyguardSecurityModel.SecurityMode.Invalid);
            }
        }
    }

    public final void hide() {
        AdminSecurityView adminSecurityView = this.mView;
        if (adminSecurityView.isAttachedToWindow()) {
            this.mParent.removeView(adminSecurityView);
        }
        IKeyguardClient iKeyguardClient = this.mClient;
        if (iKeyguardClient != null) {
            try {
                iKeyguardClient.asBinder().unlinkToDeath(this.mKeyguardClientDeathRecipient, 0);
            } catch (NoSuchElementException unused) {
                Log.w("AdminSecondaryLockScreenController", "IKeyguardClient death recipient already released");
            }
            this.mContext.unbindService(this.mConnection);
            this.mClient = null;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.AdminSecondaryLockScreenController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements SurfaceHolder.Callback {
        public /* synthetic */ AdminSecondaryLockScreenController this$0;

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            int selectedUserId = this.this$0.mSelectedUserInteractor.getSelectedUserId();
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
            adminSecondaryLockScreenController.mUpdateMonitor.registerCallback(adminSecondaryLockScreenController.mUpdateCallback);
            AdminSecondaryLockScreenController adminSecondaryLockScreenController2 = this.this$0;
            if (adminSecondaryLockScreenController2.mClient != null) {
                AdminSecondaryLockScreenController.m859$$Nest$monSurfaceReady(adminSecondaryLockScreenController2);
            }
            Handler handler = this.this$0.mHandler;
            AdminSecondaryLockScreenController$4$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$4$$ExternalSyntheticLambda0();
            adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0.f$0 = this;
            adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0.f$1 = selectedUserId;
            VarHandle.storeStoreFence();
            handler.postDelayed(adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0, 500L);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
            adminSecondaryLockScreenController.mUpdateMonitor.removeCallback(adminSecondaryLockScreenController.mUpdateCallback);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }
    }
}
