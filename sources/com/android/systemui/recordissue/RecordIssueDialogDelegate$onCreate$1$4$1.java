package com.android.systemui.recordissue;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueDialogDelegate$onCreate$1$4$1 implements View.OnClickListener {
    public /* synthetic */ Button $startButton;
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecordIssueDialogDelegate recordIssueDialogDelegate = this.this$0;
        Context context = this.$this_apply.getContext();
        Button button = this.$startButton;
        RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 anonymousClass1 = new RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1(3);
        anonymousClass1.this$0 = button;
        VarHandle.storeStoreFence();
        Button button2 = recordIssueDialogDelegate.issueTypeButton;
        if (button2 == null) {
            button2 = null;
        }
        PopupMenu popupMenu = new PopupMenu(context, button2);
        RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 = new RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1();
        recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1.this$0 = recordIssueDialogDelegate;
        recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1.$onIssueTypeSelected = anonymousClass1;
        VarHandle.storeStoreFence();
        for (Integer num : IssueRecordingState.ALL_ISSUE_TYPES.keySet()) {
            Menu menu = popupMenu.getMenu();
            num.getClass();
            MenuItem menuItemAdd = menu.add(num.intValue());
            menuItemAdd.setIcon(R.drawable.arrow_pointing_down);
            if (num.intValue() != recordIssueDialogDelegate.state.getIssueTypeRes()) {
                menuItemAdd.setIconTintList(ColorStateList.valueOf(0));
            } else {
                menuItemAdd.setContentDescription(context.getString(android.R.string.shortcut_restore_not_supported) + " " + context.getString(num.intValue()));
            }
            menuItemAdd.setIntent(new Intent().putExtra("extra_issueTypeRes", num.intValue()));
            if (num.intValue() == R.string.custom) {
                RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1 recordIssueDialogDelegate$onIssueTypeClicked$1$1$1 = new RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1();
                recordIssueDialogDelegate$onIssueTypeClicked$1$1$1.this$0 = recordIssueDialogDelegate;
                recordIssueDialogDelegate$onIssueTypeClicked$1$1$1.$onMenuItemClickListener = recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1;
                VarHandle.storeStoreFence();
                menuItemAdd.setOnMenuItemClickListener(recordIssueDialogDelegate$onIssueTypeClicked$1$1$1);
            }
        }
        popupMenu.setOnMenuItemClickListener(recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1);
        popupMenu.setForceShowIcon(true);
        popupMenu.show();
    }
}
