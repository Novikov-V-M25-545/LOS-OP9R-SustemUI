package com.android.systemui.recordissue;

import android.content.SharedPreferences;
import android.view.MenuItem;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.traceur.TraceConfig;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1 implements MenuItem.OnMenuItemClickListener {
    public /* synthetic */ RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 $onMenuItemClickListener;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    /* JADX INFO: renamed from: com.android.systemui.recordissue.RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MenuItem $it;
        public /* synthetic */ RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 $onMenuItemClickListener;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onMenuItemClickListener.onMenuItemClick(this.$it);
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        RecordIssueDialogDelegate recordIssueDialogDelegate = this.this$0;
        SystemUIDialog.Factory factory = recordIssueDialogDelegate.factory;
        IssueRecordingState issueRecordingState = recordIssueDialogDelegate.state;
        CustomTraceState customTraceState = issueRecordingState.customTraceState;
        SharedPreferences prefs = issueRecordingState.getPrefs();
        Set<String> set = EmptySet.INSTANCE;
        Set<String> stringSet = prefs.getStringSet("key_tagTitles", set);
        if (stringSet != null) {
            set = stringSet;
        }
        RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 = this.$onMenuItemClickListener;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onMenuItemClickListener = recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1;
        anonymousClass1.$it = menuItem;
        VarHandle.storeStoreFence();
        CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate = new CustomTraceSettingsDialogDelegate();
        customTraceSettingsDialogDelegate.factory = factory;
        customTraceSettingsDialogDelegate.customTraceState = customTraceState;
        customTraceSettingsDialogDelegate.tagTitles = set;
        customTraceSettingsDialogDelegate.onSave = anonymousClass1;
        TraceConfig traceConfig = customTraceState.getTraceConfig();
        int i = traceConfig.bufferSizeKb;
        boolean z = traceConfig.winscope;
        boolean z2 = traceConfig.apps;
        boolean z3 = traceConfig.longTrace;
        boolean z4 = traceConfig.attachToBugreport;
        int i2 = traceConfig.maxLongTraceSizeMb;
        int i3 = traceConfig.maxLongTraceDurationMinutes;
        Set set2 = traceConfig.tags;
        TraceConfig.Builder builder = new TraceConfig.Builder();
        builder.bufferSizeKb = i;
        builder.winscope = z;
        builder.apps = z2;
        builder.longTrace = z3;
        builder.attachToBugreport = z4;
        builder.maxLongTraceSizeMb = i2;
        builder.maxLongTraceDurationMinutes = i3;
        builder.tags = set2;
        customTraceSettingsDialogDelegate.builder = builder;
        VarHandle.storeStoreFence();
        customTraceSettingsDialogDelegate.createDialog().show();
        return true;
    }
}
