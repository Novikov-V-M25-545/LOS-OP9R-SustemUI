package com.android.systemui.screenrecord;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.plugins.ActivityStarter;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordingService$$ExternalSyntheticLambda1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ RecordingService f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ UserHandle f$2;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        RecordingService recordingService = this.f$0;
        Intent intent = this.f$1;
        UserHandle userHandle = this.f$2;
        int i = RecordingService.$r8$clinit;
        recordingService.startActivity(Intent.createChooser(intent, recordingService.strings().res.getString(R.string.screenrecord_share_label)).setFlags(268435456));
        recordingService.mNotificationManager.cancelAsUser(null, recordingService.mNotificationId, userHandle);
        return false;
    }
}
