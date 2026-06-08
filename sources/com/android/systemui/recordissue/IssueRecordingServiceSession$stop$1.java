package com.android.systemui.recordissue;

import android.os.Bundle;
import android.provider.Settings;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.traceur.TraceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingServiceSession$stop$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IssueRecordingServiceSession this$0;

    public /* synthetic */ IssueRecordingServiceSession$stop$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                IssueRecordingServiceSession issueRecordingServiceSession = this.this$0;
                if (issueRecordingServiceSession.traceConfig.longTrace) {
                    Settings.Global.putInt(((UserTrackerImpl) issueRecordingServiceSession.userContextProvider).getUserContext().getContentResolver(), "should_notify_trace_session_ended", 0);
                }
                TraceurConnection.sendMessage$default(this.this$0.traceurConnection, 1, null, null, 6);
                IssueRecordingState issueRecordingState = this.this$0.issueRecordingState;
                GlobalSettings globalSettings = issueRecordingState.globalSettings;
                Settings.Global.putString(((GlobalSettingsImpl) globalSettings).mContentResolver, "issueRecordingOngoing", String.valueOf(0));
                issueRecordingState.isRecording = false;
                break;
            default:
                IssueRecordingServiceSession issueRecordingServiceSession2 = this.this$0;
                TraceurConnection traceurConnection = issueRecordingServiceSession2.traceurConnection;
                TraceConfig traceConfig = issueRecordingServiceSession2.traceConfig;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.android.traceur.trace_type", traceConfig);
                TraceurConnection.sendMessage$default(traceurConnection, 0, bundle, null, 4);
                IssueRecordingState issueRecordingState2 = this.this$0.issueRecordingState;
                GlobalSettings globalSettings2 = issueRecordingState2.globalSettings;
                Settings.Global.putString(((GlobalSettingsImpl) globalSettings2).mContentResolver, "issueRecordingOngoing", String.valueOf(1));
                issueRecordingState2.isRecording = true;
                break;
        }
    }
}
