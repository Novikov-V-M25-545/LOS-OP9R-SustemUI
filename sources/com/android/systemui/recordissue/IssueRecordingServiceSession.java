package com.android.systemui.recordissue;

import android.app.IActivityManager;
import android.app.NotificationManager;
import android.net.Uri;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.settings.UserContextProvider;
import com.android.traceur.TraceConfig;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingServiceSession {
    public Executor bgExecutor;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public IActivityManager iActivityManager;
    public IssueRecordingState issueRecordingState;
    public NotificationManager notificationManager;
    public PanelInteractor panelInteractor;
    public boolean screenRecord;
    public ScreenRecordingStartTimeStore startTimeStore;
    public boolean takeBugReport;
    public TraceConfig traceConfig;
    public TraceurConnection traceurConnection;
    public UserContextProvider userContextProvider;

    /* JADX INFO: renamed from: com.android.systemui.recordissue.IssueRecordingServiceSession$share$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $notificationId;
        public /* synthetic */ Uri $screenRecording;
        public /* synthetic */ IssueRecordingServiceSession this$0;

        /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 219
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.recordissue.IssueRecordingServiceSession.AnonymousClass1.run():void");
        }
    }

    public final void share(int i, Uri uri) {
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$notificationId = i;
        anonymousClass1.$screenRecording = uri;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        this.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        ((PanelInteractorImpl) this.panelInteractor).collapsePanels();
    }
}
