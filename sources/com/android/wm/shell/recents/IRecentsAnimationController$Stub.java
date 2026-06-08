package com.android.wm.shell.recents;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.RemoteAnimationTarget;
import android.window.PictureInPictureSurfaceTransaction;
import android.window.WindowAnimationState;
import com.android.internal.os.IResultReceiver;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class IRecentsAnimationController$Stub extends Binder implements IInterface {
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3 = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.wm.shell.recents.IRecentsAnimationController");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.wm.shell.recents.IRecentsAnimationController");
            return true;
        }
        int i4 = 0;
        switch (i) {
            case 1:
                int i5 = parcel.readInt();
                PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction = (PictureInPictureSurfaceTransaction) parcel.readTypedObject(PictureInPictureSurfaceTransaction.CREATOR);
                parcel.enforceNoDataAvail();
                RecentsTransitionHandler.RecentsController recentsController = (RecentsTransitionHandler.RecentsController) this;
                ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5.f$0 = recentsController;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5.f$1 = i5;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5.f$2 = pictureInPictureSurfaceTransaction;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5);
                parcel2.writeNoException();
                return true;
            case 2:
                boolean z = parcel.readBoolean();
                boolean z2 = parcel.readBoolean();
                IResultReceiver iResultReceiverAsInterface = IResultReceiver.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                RecentsTransitionHandler.RecentsController recentsController2 = (RecentsTransitionHandler.RecentsController) this;
                ShellExecutor shellExecutor2 = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3.f$0 = recentsController2;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3.f$1 = z;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3.f$2 = z2;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3.f$3 = iResultReceiverAsInterface;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean z3 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                RecentsTransitionHandler.RecentsController recentsController3 = (RecentsTransitionHandler.RecentsController) this;
                ShellExecutor shellExecutor3 = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(i4);
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1.f$0 = recentsController3;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1.f$1 = z3;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor3).execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean z4 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                RecentsTransitionHandler.RecentsController recentsController4 = (RecentsTransitionHandler.RecentsController) this;
                ShellExecutor shellExecutor4 = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(i3);
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12.f$0 = recentsController4;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12.f$1 = z4;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor4).execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12);
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.readBoolean();
                parcel.enforceNoDataAvail();
                RecentsTransitionHandler.RecentsController recentsController5 = (RecentsTransitionHandler.RecentsController) this;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, -8743103462975981981L, 1, Long.valueOf(recentsController5.mInstanceId));
                }
                ShellExecutor shellExecutor5 = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(i3);
                recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = recentsController5;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor5).execute(recentsTransitionHandler$$ExternalSyntheticLambda0);
                parcel2.writeNoException();
                return true;
            case 6:
                RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) parcel.createTypedArray(RemoteAnimationTarget.CREATOR);
                WindowAnimationState[] windowAnimationStateArr = (WindowAnimationState[]) parcel.createTypedArray(WindowAnimationState.CREATOR);
                parcel.enforceNoDataAvail();
                RecentsTransitionHandler.RecentsController recentsController6 = (RecentsTransitionHandler.RecentsController) this;
                ShellExecutor shellExecutor6 = RecentsTransitionHandler.this.mExecutor;
                RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2();
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2.f$0 = recentsController6;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2.f$1 = remoteAnimationTargetArr;
                recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2.f$2 = windowAnimationStateArr;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor6).execute(recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2);
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
