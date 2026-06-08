package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.traceur.TraceConfig;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingUserActionInteractor$showPrompt$dialog$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IssueRecordingUserActionInteractor this$0;

    public /* synthetic */ IssueRecordingUserActionInteractor$showPrompt$dialog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws PendingIntent.CanceledException {
        int i = 1;
        int i2 = 2;
        switch (this.$r8$classId) {
            case 0:
                IssueRecordingUserActionInteractor issueRecordingUserActionInteractor = this.this$0;
                ScreenRecordUxController screenRecordUxController = issueRecordingUserActionInteractor.screenRecordUxController;
                IssueRecordingUserActionInteractor$showPrompt$dialog$1 issueRecordingUserActionInteractor$showPrompt$dialog$1 = new IssueRecordingUserActionInteractor$showPrompt$dialog$1(i);
                issueRecordingUserActionInteractor$showPrompt$dialog$1.this$0 = issueRecordingUserActionInteractor;
                VarHandle.storeStoreFence();
                IssueRecordingUserActionInteractor$showPrompt$dialog$1 issueRecordingUserActionInteractor$showPrompt$dialog$12 = new IssueRecordingUserActionInteractor$showPrompt$dialog$1(i2);
                issueRecordingUserActionInteractor$showPrompt$dialog$12.this$0 = issueRecordingUserActionInteractor;
                VarHandle.storeStoreFence();
                screenRecordUxController.startCountdown(0L, 1000L, issueRecordingUserActionInteractor$showPrompt$dialog$1, issueRecordingUserActionInteractor$showPrompt$dialog$12);
                this.this$0.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
                break;
            case 1:
                IssueRecordingUserActionInteractor issueRecordingUserActionInteractor2 = this.this$0;
                issueRecordingUserActionInteractor2.getClass();
                int i3 = IssueRecordingService.$r8$clinit;
                UserContextProvider userContextProvider = issueRecordingUserActionInteractor2.userContextProvider;
                Context userContext = ((UserTrackerImpl) userContextProvider).getUserContext();
                IssueRecordingState issueRecordingState = issueRecordingUserActionInteractor2.state;
                TraceConfig traceConfig = (TraceConfig) IssueRecordingState.ALL_ISSUE_TYPES.get(Integer.valueOf(issueRecordingState.getIssueTypeRes()));
                if (traceConfig == null) {
                    traceConfig = issueRecordingState.customTraceState.getTraceConfig();
                }
                boolean z = issueRecordingState.getPrefs().getBoolean("key_recordScreen", false);
                PendingIntent service = PendingIntent.getService(((UserTrackerImpl) userContextProvider).getUserContext(), 2, new Intent(userContext, (Class<?>) IssueRecordingService.class).setAction("com.android.systemui.screenrecord.START").putExtra("com.android.traceur.trace_type", traceConfig).putExtra("extra_screenRecord", z).putExtra("extra_bugReport", issueRecordingState.getPrefs().getBoolean("key_takeBugReport", false)), 201326592);
                BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
                broadcastOptionsMakeBasic.setInteractive(true);
                service.send(broadcastOptionsMakeBasic.toBundle());
                break;
            default:
                this.this$0.sendStopIntent();
                break;
        }
    }
}
