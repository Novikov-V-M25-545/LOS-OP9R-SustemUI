package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.os.IBinder;
import android.os.Parcel;
import com.android.wm.shell.shared.GroupedTaskInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IRecentTasksListener$Stub$Proxy implements IRecentTasksListener {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onRecentTasksChanged() {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onRunningTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            parcelObtain.writeTypedObject(runningTaskInfo, 0);
            this.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onRunningTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            parcelObtain.writeTypedObject(runningTaskInfo, 0);
            this.mRemote.transact(4, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onRunningTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            parcelObtain.writeTypedObject(runningTaskInfo, 0);
            this.mRemote.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            parcelObtain.writeTypedObject(runningTaskInfo, 0);
            this.mRemote.transact(6, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onTaskMovedToFront(GroupedTaskInfo groupedTaskInfo) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            parcelObtain.writeTypedObject(groupedTaskInfo, 0);
            this.mRemote.transact(5, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.wm.shell.recents.IRecentTasksListener
    public final void onVisibleTasksChanged(GroupedTaskInfo[] groupedTaskInfoArr) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentTasksListener");
            parcelObtain.writeTypedArray(groupedTaskInfoArr, 0);
            this.mRemote.transact(7, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
