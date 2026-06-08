package com.android.systemui.controls.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.service.controls.actions.ControlAction;
import android.widget.EditText;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeDialogs$createPinDialog$2$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ControlViewHolder $cvh;
    public /* synthetic */ ControlAction $lastAction;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ChallengeDialogs$createPinDialog$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                if (dialogInterface instanceof Dialog) {
                    Dialog dialog = (Dialog) dialogInterface;
                    dialog.requireViewById(R.id.controls_pin_input);
                    this.$cvh.action(ChallengeDialogs.access$addChallengeValue(this.$lastAction, ((EditText) dialog.requireViewById(R.id.controls_pin_input)).getText().toString()));
                    dialog.dismiss();
                }
                break;
            default:
                this.$cvh.action(ChallengeDialogs.access$addChallengeValue(this.$lastAction, "true"));
                dialogInterface.dismiss();
                break;
        }
    }
}
