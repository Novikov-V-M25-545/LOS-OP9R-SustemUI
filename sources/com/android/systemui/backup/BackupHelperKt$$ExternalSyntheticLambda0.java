package com.android.systemui.backup;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.android.systemui.controls.controller.AuxiliaryPersistenceWrapper;
import com.android.systemui.settings.UserFileManagerImpl;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Unit;
import kotlin.io.FileAlreadyExistsException;
import kotlin.io.FileSystemException;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.functions.Function0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BackupHelperKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ BackupHelper f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, IOException, InvocationTargetException {
        int i = this.f$0;
        BackupHelper backupHelper = this.f$1;
        File fileCreateFile = UserFileManagerImpl.Companion.createFile(i, "controls_favorites.xml");
        if (fileCreateFile.exists()) {
            File fileCreateFile2 = UserFileManagerImpl.Companion.createFile(i, "aux_controls_favorites.xml");
            if (!fileCreateFile.exists()) {
                throw new NoSuchFileException(fileCreateFile, null, "The source file doesn't exist.");
            }
            if (fileCreateFile2.exists()) {
                throw new FileAlreadyExistsException(fileCreateFile, fileCreateFile2, "The destination file already exists.");
            }
            if (!fileCreateFile.isDirectory()) {
                File parentFile = fileCreateFile2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(fileCreateFile);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateFile2);
                    try {
                        byte[] bArr = new byte[LineageHardwareManager.FEATURE_DISPLAY_MODES];
                        for (int i2 = fileInputStream.read(bArr); i2 >= 0; i2 = fileInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        fileOutputStream.close();
                        fileInputStream.close();
                    } finally {
                    }
                } finally {
                }
            } else if (!fileCreateFile2.mkdirs()) {
                throw new FileSystemException(fileCreateFile, fileCreateFile2, "Failed to create target directory.");
            }
            JobScheduler jobScheduler = (JobScheduler) backupHelper.getSystemService(JobScheduler.class);
            if (jobScheduler != null) {
                int i3 = AuxiliaryPersistenceWrapper.DeletionJobService.$r8$clinit;
                int userId = backupHelper.getUserId() + 1000;
                ComponentName componentName = new ComponentName(backupHelper, (Class<?>) AuxiliaryPersistenceWrapper.DeletionJobService.class);
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putInt("USER", i);
                jobScheduler.schedule(new JobInfo.Builder(userId, componentName).setMinimumLatency(AuxiliaryPersistenceWrapper.DeletionJobService.WEEK_IN_MILLIS).setPersisted(true).setExtras(persistableBundle).build());
            }
        }
        return Unit.INSTANCE;
    }
}
