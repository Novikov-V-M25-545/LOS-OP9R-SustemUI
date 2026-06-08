package com.android.systemui.keyguard.domain.backup;

import android.app.backup.BackupDataInputStream;
import android.app.backup.SharedPreferencesBackupHelper;
import android.os.Trace;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.backup.BackupHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceBackupHelper extends SharedPreferencesBackupHelper {
    public BackupHelper context;

    @Override // android.app.backup.SharedPreferencesBackupHelper, android.app.backup.BackupHelper
    public final void restoreEntity(BackupDataInputStream backupDataInputStream) {
        String key = backupDataInputStream != null ? backupDataInputStream.getKey() : null;
        Log.d("KeyguardQuickAffordanceBackupHelper", "Starting restore for " + key + " for user " + this.context.getUserId());
        String strM = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("KeyguardQuickAffordanceBackupHelper File restore: ", backupDataInputStream != null ? backupDataInputStream.getKey() : null);
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, strM);
        }
        try {
            super.restoreEntity(backupDataInputStream);
            String key2 = backupDataInputStream != null ? backupDataInputStream.getKey() : null;
            Log.d("KeyguardQuickAffordanceBackupHelper", "Finished restore for " + key2 + " for user " + this.context.getUserId());
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
