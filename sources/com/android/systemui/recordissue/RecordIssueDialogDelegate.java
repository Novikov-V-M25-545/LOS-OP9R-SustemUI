package com.android.systemui.recordissue;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.Switch;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueDialogDelegate implements SystemUIDialog.Delegate {
    public Executor bgExecutor;
    public Lazy devicePolicyResolver;
    public SystemUIDialog.Factory factory;
    public Button issueTypeButton;
    public Executor mainExecutor;
    public MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    public Runnable onStarted;
    public ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate;
    public Switch screenRecordSwitch;
    public IssueRecordingState state;
    public UserTracker userTracker;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.record_issue_dialog, (ViewGroup) null));
        systemUIDialog.setTitle(systemUIDialog.getContext().getString(R.string.qs_record_issue_label));
        systemUIDialog.setIcon(R.drawable.qs_record_issue_icon_off);
        systemUIDialog.setNegativeButton(R.string.cancel, RecordIssueDialogDelegate$beforeCreate$1$1.INSTANCE, true);
        RecordIssueDialogDelegate$beforeCreate$1$2 recordIssueDialogDelegate$beforeCreate$1$2 = new RecordIssueDialogDelegate$beforeCreate$1$2();
        recordIssueDialogDelegate$beforeCreate$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setPositiveButton(R.string.qs_record_issue_start, recordIssueDialogDelegate$beforeCreate$1$2);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.factory;
        return factory.create(factory.mContext, this);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        IssueRecordingState issueRecordingState = this.state;
        Window window = systemUIDialog.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
            window.setGravity(17);
        }
        Switch r0 = (Switch) systemUIDialog.requireViewById(R.id.screenrecord_switch);
        r0.setChecked(issueRecordingState.getPrefs().getBoolean("key_recordScreen", false));
        RecordIssueDialogDelegate$onCreate$1$2$1 recordIssueDialogDelegate$onCreate$1$2$1 = new RecordIssueDialogDelegate$onCreate$1$2$1(0);
        recordIssueDialogDelegate$onCreate$1$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        r0.setOnCheckedChangeListener(recordIssueDialogDelegate$onCreate$1$2$1);
        this.screenRecordSwitch = r0;
        Switch r02 = (Switch) systemUIDialog.requireViewById(R.id.bugreport_switch);
        r02.setChecked(issueRecordingState.getPrefs().getBoolean("key_takeBugReport", false));
        RecordIssueDialogDelegate$onCreate$1$2$1 recordIssueDialogDelegate$onCreate$1$2$12 = new RecordIssueDialogDelegate$onCreate$1$2$1(1);
        recordIssueDialogDelegate$onCreate$1$2$12.this$0 = this;
        VarHandle.storeStoreFence();
        r02.setOnCheckedChangeListener(recordIssueDialogDelegate$onCreate$1$2$12);
        Button button = (Button) systemUIDialog.requireViewById(R.id.issue_type_button);
        Button button2 = systemUIDialog.getButton(-1);
        if (issueRecordingState.getIssueTypeRes() != -1) {
            button.setText(issueRecordingState.getIssueTypeRes());
        } else {
            button2.setEnabled(false);
        }
        RecordIssueDialogDelegate$onCreate$1$4$1 recordIssueDialogDelegate$onCreate$1$4$1 = new RecordIssueDialogDelegate$onCreate$1$4$1();
        recordIssueDialogDelegate$onCreate$1$4$1.this$0 = this;
        recordIssueDialogDelegate$onCreate$1$4$1.$this_apply = button;
        recordIssueDialogDelegate$onCreate$1$4$1.$startButton = button2;
        VarHandle.storeStoreFence();
        button.setOnClickListener(recordIssueDialogDelegate$onCreate$1$4$1);
        this.issueTypeButton = button;
    }
}
