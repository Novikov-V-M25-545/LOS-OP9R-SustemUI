package com.android.systemui.inputdevice.tutorial.domain.backup;

import android.app.QueuedWork;
import android.app.backup.AbsoluteFileBackupHelper;
import android.app.backup.BackupDataOutput;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialSchedulerBackupHelper extends AbsoluteFileBackupHelper {
    public final void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
        QueuedWork.waitToFinish();
        super.performBackup(parcelFileDescriptor, backupDataOutput, parcelFileDescriptor2);
    }
}
