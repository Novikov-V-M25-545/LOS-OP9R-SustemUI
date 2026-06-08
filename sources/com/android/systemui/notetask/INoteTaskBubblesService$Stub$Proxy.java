package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.os.Parcel;
import android.os.UserHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class INoteTaskBubblesService$Stub$Proxy implements INoteTaskBubblesService {
    public IBinder mRemote;

    @Override // com.android.systemui.notetask.INoteTaskBubblesService
    public final boolean areBubblesAvailable() {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.notetask.INoteTaskBubblesService");
            this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readBoolean();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.notetask.INoteTaskBubblesService
    public final void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.notetask.INoteTaskBubblesService");
            parcelObtain.writeTypedObject(intent, 0);
            parcelObtain.writeTypedObject(userHandle, 0);
            parcelObtain.writeTypedObject(icon, 0);
            parcelObtain.writeTypedObject(noteTaskBubbleExpandBehavior, 0);
            this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
