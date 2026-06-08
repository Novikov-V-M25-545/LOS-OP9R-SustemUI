package com.android.systemui.controls.ui;

import android.content.DialogInterface;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import com.android.systemui.controls.ui.ChallengeDialogs;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeDialogs$createPinDialog$2$3 implements DialogInterface.OnShowListener {
    public /* synthetic */ int $instructions;
    public /* synthetic */ ChallengeDialogs.AnonymousClass1 $this_apply;
    public /* synthetic */ boolean $useAlphaNumeric;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ChallengeDialogs$createPinDialog$2$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ EditText $editText;
        public /* synthetic */ CheckBox $useAlphaCheckBox;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EditText editText = this.$editText;
            if (this.$useAlphaCheckBox.isChecked()) {
                editText.setInputType(129);
            } else {
                editText.setInputType(18);
            }
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        EditText editText = (EditText) this.$this_apply.requireViewById(R.id.controls_pin_input);
        editText.setHint(this.$instructions);
        CheckBox checkBox = (CheckBox) this.$this_apply.requireViewById(R.id.controls_pin_use_alpha);
        checkBox.setChecked(this.$useAlphaNumeric);
        if (checkBox.isChecked()) {
            editText.setInputType(129);
        } else {
            editText.setInputType(18);
        }
        CheckBox checkBox2 = (CheckBox) this.$this_apply.requireViewById(R.id.controls_pin_use_alpha);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$editText = editText;
        anonymousClass1.$useAlphaCheckBox = checkBox;
        VarHandle.storeStoreFence();
        checkBox2.setOnClickListener(anonymousClass1);
        editText.requestFocus();
    }
}
