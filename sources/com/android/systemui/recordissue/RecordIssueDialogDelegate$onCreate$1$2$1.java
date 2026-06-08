package com.android.systemui.recordissue;

import android.os.UserHandle;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.android.systemui.mediaprojection.SessionCreationSource;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueDialogDelegate$onCreate$1$2$1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    /* JADX INFO: renamed from: com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 1;
            switch (this.$r8$classId) {
                case 0:
                    RecordIssueDialogDelegate recordIssueDialogDelegate = (RecordIssueDialogDelegate) this.this$0;
                    ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver = (ScreenCaptureDevicePolicyResolver) recordIssueDialogDelegate.devicePolicyResolver.get();
                    UserTrackerImpl userTrackerImpl = (UserTrackerImpl) recordIssueDialogDelegate.userTracker;
                    if (!screenCaptureDevicePolicyResolver.isScreenCaptureCompletelyDisabled(UserHandle.of(userTrackerImpl.getUserId()))) {
                        recordIssueDialogDelegate.mediaProjectionMetricsLogger.notifyProjectionInitiated(userTrackerImpl.getUserId(), SessionCreationSource.SYSTEM_UI_SCREEN_RECORDER);
                        if (!recordIssueDialogDelegate.state.getPrefs().getBoolean("HasApprovedScreenRecord", false)) {
                            Executor executor = recordIssueDialogDelegate.mainExecutor;
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
                            anonymousClass1.this$0 = recordIssueDialogDelegate;
                            VarHandle.storeStoreFence();
                            executor.execute(anonymousClass1);
                        }
                    } else {
                        Executor executor2 = recordIssueDialogDelegate.mainExecutor;
                        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
                        anonymousClass12.this$0 = recordIssueDialogDelegate;
                        VarHandle.storeStoreFence();
                        executor2.execute(anonymousClass12);
                    }
                    break;
                case 1:
                    ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate = ((RecordIssueDialogDelegate) this.this$0).screenCaptureDisabledDialogDelegate;
                    SystemUIDialog systemUIDialog = new SystemUIDialog(screenCaptureDisabledDialogDelegate.context);
                    screenCaptureDisabledDialogDelegate.initDialog(systemUIDialog);
                    systemUIDialog.show();
                    Switch r5 = ((RecordIssueDialogDelegate) this.this$0).screenRecordSwitch;
                    if (r5 == null) {
                        r5 = null;
                    }
                    r5.setChecked(false);
                    break;
                case 2:
                    RecordIssueDialogDelegate recordIssueDialogDelegate2 = (RecordIssueDialogDelegate) this.this$0;
                    SystemUIDialog.Factory factory = recordIssueDialogDelegate2.factory;
                    IssueRecordingState issueRecordingState = recordIssueDialogDelegate2.state;
                    ScreenCapturePermissionDialogDelegate screenCapturePermissionDialogDelegate = new ScreenCapturePermissionDialogDelegate();
                    screenCapturePermissionDialogDelegate.dialogFactory = factory;
                    screenCapturePermissionDialogDelegate.state = issueRecordingState;
                    VarHandle.storeStoreFence();
                    SystemUIDialog systemUIDialogCreateDialog = screenCapturePermissionDialogDelegate.createDialog();
                    RecordIssueDialogDelegate recordIssueDialogDelegate3 = (RecordIssueDialogDelegate) this.this$0;
                    RecordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1 recordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1 = new RecordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1();
                    recordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1.this$0 = recordIssueDialogDelegate3;
                    VarHandle.storeStoreFence();
                    systemUIDialogCreateDialog.setOnCancelListener(recordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1);
                    systemUIDialogCreateDialog.show();
                    break;
                default:
                    ((Button) this.this$0).setEnabled(true);
                    break;
            }
        }
    }

    public /* synthetic */ RecordIssueDialogDelegate$onCreate$1$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.state.getPrefs().edit().putBoolean("key_recordScreen", z).apply();
                if (z) {
                    RecordIssueDialogDelegate recordIssueDialogDelegate = this.this$0;
                    Executor executor = recordIssueDialogDelegate.bgExecutor;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = recordIssueDialogDelegate;
                    VarHandle.storeStoreFence();
                    executor.execute(anonymousClass1);
                }
                break;
            default:
                this.this$0.state.getPrefs().edit().putBoolean("key_takeBugReport", z).apply();
                break;
        }
    }
}
