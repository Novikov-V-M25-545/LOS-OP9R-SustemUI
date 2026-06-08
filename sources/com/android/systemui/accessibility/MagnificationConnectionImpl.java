package com.android.systemui.accessibility;

import android.view.accessibility.IMagnificationConnection;
import android.view.accessibility.IMagnificationConnectionCallback;
import android.view.accessibility.IRemoteMagnificationAnimationCallback;
import com.android.systemui.accessibility.MagnificationImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MagnificationConnectionImpl extends IMagnificationConnection.Stub {
    public IMagnificationConnectionCallback mConnectionCallback;
    public MagnificationImpl.AnonymousClass1 mHandler;
    public MagnificationImpl mMagnification;

    public final void disableWindowMagnification(int i, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda8 magnificationConnectionImpl$$ExternalSyntheticLambda8 = new MagnificationConnectionImpl$$ExternalSyntheticLambda8();
        magnificationConnectionImpl$$ExternalSyntheticLambda8.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda8.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda8.f$2 = iRemoteMagnificationAnimationCallback;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda8);
    }

    public final void enableWindowMagnification(int i, float f, float f2, float f3, float f4, float f5, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda9 magnificationConnectionImpl$$ExternalSyntheticLambda9 = new MagnificationConnectionImpl$$ExternalSyntheticLambda9();
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$2 = f;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$3 = f2;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$4 = f3;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$5 = f4;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$6 = f5;
        magnificationConnectionImpl$$ExternalSyntheticLambda9.f$7 = iRemoteMagnificationAnimationCallback;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda9);
    }

    public final void moveWindowMagnifier(int i, float f, float f2) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda4 magnificationConnectionImpl$$ExternalSyntheticLambda4 = new MagnificationConnectionImpl$$ExternalSyntheticLambda4();
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$2 = f;
        magnificationConnectionImpl$$ExternalSyntheticLambda4.f$3 = f2;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda4);
    }

    public final void moveWindowMagnifierToPosition(int i, float f, float f2, IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda5 magnificationConnectionImpl$$ExternalSyntheticLambda5 = new MagnificationConnectionImpl$$ExternalSyntheticLambda5();
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$2 = f;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$3 = f2;
        magnificationConnectionImpl$$ExternalSyntheticLambda5.f$4 = iRemoteMagnificationAnimationCallback;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda5);
    }

    public final void onFullscreenMagnificationActivationChanged(int i, boolean z) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda3 magnificationConnectionImpl$$ExternalSyntheticLambda3 = new MagnificationConnectionImpl$$ExternalSyntheticLambda3();
        magnificationConnectionImpl$$ExternalSyntheticLambda3.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda3.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda3);
    }

    public final void onUserMagnificationScaleChanged(int i, int i2, float f) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda0 magnificationConnectionImpl$$ExternalSyntheticLambda0 = new MagnificationConnectionImpl$$ExternalSyntheticLambda0();
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$2 = i2;
        magnificationConnectionImpl$$ExternalSyntheticLambda0.f$3 = f;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda0);
    }

    public final void removeMagnificationButton(int i) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda1 magnificationConnectionImpl$$ExternalSyntheticLambda1 = new MagnificationConnectionImpl$$ExternalSyntheticLambda1(1);
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda1);
    }

    public final void removeMagnificationSettingsPanel(int i) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda1 magnificationConnectionImpl$$ExternalSyntheticLambda1 = new MagnificationConnectionImpl$$ExternalSyntheticLambda1(0);
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda1);
    }

    public final void setConnectionCallback(IMagnificationConnectionCallback iMagnificationConnectionCallback) {
        this.mConnectionCallback = iMagnificationConnectionCallback;
    }

    public final void setScaleForWindowMagnification(int i, float f) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda2 magnificationConnectionImpl$$ExternalSyntheticLambda2 = new MagnificationConnectionImpl$$ExternalSyntheticLambda2();
        magnificationConnectionImpl$$ExternalSyntheticLambda2.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda2.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda2.f$2 = f;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda2);
    }

    public final void showMagnificationButton(int i, int i2) {
        MagnificationImpl.AnonymousClass1 anonymousClass1 = this.mHandler;
        MagnificationConnectionImpl$$ExternalSyntheticLambda7 magnificationConnectionImpl$$ExternalSyntheticLambda7 = new MagnificationConnectionImpl$$ExternalSyntheticLambda7();
        magnificationConnectionImpl$$ExternalSyntheticLambda7.f$0 = this;
        magnificationConnectionImpl$$ExternalSyntheticLambda7.f$1 = i;
        magnificationConnectionImpl$$ExternalSyntheticLambda7.f$2 = i2;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationConnectionImpl$$ExternalSyntheticLambda7);
    }
}
