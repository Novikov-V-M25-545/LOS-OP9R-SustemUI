package com.android.systemui.recordissue;

import android.app.IActivityManager;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.recordissue.TraceurConnection;
import com.android.systemui.screenrecord.RecordingService;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.traceur.PresetTraceConfigs;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingService extends RecordingService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final IssueRecordingServiceSession session;
    public final TraceurConnection traceurConnection;

    public IssueRecordingService(ScreenRecordUxController screenRecordUxController, Executor executor, Handler handler, UiEventLogger uiEventLogger, NotificationManager notificationManager, UserContextProvider userContextProvider, KeyguardDismissUtil keyguardDismissUtil, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, IssueRecordingState issueRecordingState, TraceurConnection.Provider provider, IActivityManager iActivityManager, ScreenRecordingStartTimeStore screenRecordingStartTimeStore) {
        super(screenRecordUxController, executor, handler, uiEventLogger, notificationManager, userContextProvider, keyguardDismissUtil, screenRecordingStartTimeStore);
        TraceurConnection traceurConnectionCreate = provider.create();
        this.traceurConnection = traceurConnectionCreate;
        IssueRecordingServiceSession issueRecordingServiceSession = new IssueRecordingServiceSession();
        issueRecordingServiceSession.bgExecutor = executor;
        issueRecordingServiceSession.dialogTransitionAnimator = dialogTransitionAnimator;
        issueRecordingServiceSession.panelInteractor = panelInteractor;
        issueRecordingServiceSession.traceurConnection = traceurConnectionCreate;
        issueRecordingServiceSession.issueRecordingState = issueRecordingState;
        issueRecordingServiceSession.iActivityManager = iActivityManager;
        issueRecordingServiceSession.notificationManager = notificationManager;
        issueRecordingServiceSession.userContextProvider = userContextProvider;
        issueRecordingServiceSession.startTimeStore = screenRecordingStartTimeStore;
        issueRecordingServiceSession.traceConfig = PresetTraceConfigs.getDefaultConfig();
        VarHandle.storeStoreFence();
        this.session = issueRecordingServiceSession;
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public final String getChannelId() {
        return "issue_record";
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public final String getTag() {
        return "IssueRecordingService";
    }

    @Override // com.android.systemui.screenrecord.RecordingService, android.app.Service
    public final IBinder onBind(Intent intent) {
        this.traceurConnection.doBind();
        return null;
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public final void onRecordingSaved(ScreenMediaRecorder.SavedRecording savedRecording, UserHandle userHandle) {
        IssueRecordingServiceSession issueRecordingServiceSession = this.session;
        if (issueRecordingServiceSession.takeBugReport) {
            issueRecordingServiceSession.share(this.mNotificationId, savedRecording != null ? savedRecording.mUri : null);
        } else {
            super.onRecordingSaved(savedRecording, userHandle);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    @Override // com.android.systemui.screenrecord.RecordingService, android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int onStartCommand(android.content.Intent r7, int r8, int r9) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.recordissue.IssueRecordingService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.traceurConnection.doUnBind();
        return super.onUnbind(intent);
    }

    @Override // com.android.systemui.screenrecord.RecordingService
    public final RecordingServiceStrings provideRecordingServiceStrings() {
        Resources resources = getResources();
        IrsStrings irsStrings = new IrsStrings(resources);
        irsStrings.res = resources;
        VarHandle.storeStoreFence();
        return irsStrings;
    }
}
