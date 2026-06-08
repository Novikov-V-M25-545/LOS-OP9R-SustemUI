package com.android.systemui.mediaprojection.permission;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemCastPermissionDialogDelegate extends BaseMediaProjectionPermissionDialogDelegate {
    public MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 onCancelClicked;
    public MediaProjectionPermissionActivity$$ExternalSyntheticLambda1 onStartRecordingClicked;

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.permission.SystemCastPermissionDialogDelegate$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ AlertDialog $dialog;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SystemCastPermissionDialogDelegate this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    SystemCastPermissionDialogDelegate systemCastPermissionDialogDelegate = this.this$0;
                    systemCastPermissionDialogDelegate.onStartRecordingClicked.accept(systemCastPermissionDialogDelegate);
                    this.$dialog.dismiss();
                    break;
                default:
                    this.this$0.onCancelClicked.run();
                    this.$dialog.dismiss();
                    break;
            }
        }
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate
    public final void onCreate(AlertDialog alertDialog) {
        throw null;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        AlertDialog alertDialog = (AlertDialog) dialog;
        super.onCreate(alertDialog);
        setDialogTitle(R.string.media_projection_entry_cast_permission_dialog_title);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$dialog = alertDialog;
        VarHandle.storeStoreFence();
        BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = this.contentManager;
        if (baseMediaProjectionPermissionContentManager == null) {
            baseMediaProjectionPermissionContentManager = null;
        }
        TextView textView = baseMediaProjectionPermissionContentManager.startButton;
        if (textView == null) {
            textView = null;
        }
        BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 = new BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1();
        baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1.this$0 = baseMediaProjectionPermissionContentManager;
        baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1.$listener = anonymousClass1;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        anonymousClass12.$dialog = alertDialog;
        VarHandle.storeStoreFence();
        TextView textView2 = this.cancelButton;
        (textView2 != null ? textView2 : null).setOnClickListener(anonymousClass12);
    }
}
