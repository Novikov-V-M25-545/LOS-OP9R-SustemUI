package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Parcel;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ AtomicBoolean f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Rect f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ WindowContainerTransaction f$5;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        AtomicBoolean atomicBoolean = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$1;
        int i = this.f$2;
        Rect rect = this.f$3;
        boolean z = this.f$4;
        WindowContainerTransaction windowContainerTransaction = this.f$5;
        ISplitSelectListener$Stub$Proxy iSplitSelectListener$Stub$Proxy = (ISplitSelectListener$Stub$Proxy) obj;
        Parcel parcelObtain = Parcel.obtain(iSplitSelectListener$Stub$Proxy.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.splitscreen.ISplitSelectListener");
            parcelObtain.writeTypedObject(runningTaskInfo, 0);
            parcelObtain.writeInt(i);
            parcelObtain.writeTypedObject(rect, 0);
            parcelObtain.writeBoolean(z);
            parcelObtain.writeTypedObject(windowContainerTransaction, 0);
            iSplitSelectListener$Stub$Proxy.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z2 = parcelObtain2.readBoolean();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            atomicBoolean.set(z2);
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }
}
