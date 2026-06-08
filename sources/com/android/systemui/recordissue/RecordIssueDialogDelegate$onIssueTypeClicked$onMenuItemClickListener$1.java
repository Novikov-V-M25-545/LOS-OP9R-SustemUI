package com.android.systemui.recordissue;

import android.content.Intent;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.PopupMenu;
import com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 implements PopupMenu.OnMenuItemClickListener {
    public /* synthetic */ RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 $onIssueTypeSelected;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Button button = this.this$0.issueTypeButton;
        if (button == null) {
            button = null;
        }
        button.setText(menuItem.getTitle());
        IssueRecordingState issueRecordingState = this.this$0.state;
        Intent intent = menuItem.getIntent();
        int intExtra = intent != null ? intent.getIntExtra("extra_issueTypeRes", -1) : -1;
        issueRecordingState.getClass();
        issueRecordingState.getPrefs().edit().putInt("key_issueTypeIndex", ArraysKt.indexOf(intExtra, CollectionsKt.toIntArray(IssueRecordingState.ALL_ISSUE_TYPES.keySet()))).apply();
        this.$onIssueTypeSelected.run();
        return true;
    }
}
