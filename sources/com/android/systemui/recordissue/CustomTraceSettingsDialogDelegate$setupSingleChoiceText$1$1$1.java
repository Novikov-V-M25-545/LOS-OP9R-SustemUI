package com.android.systemui.recordissue;

import android.content.DialogInterface;
import android.widget.TextView;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ int $alertTitleRes;
    public /* synthetic */ String[] $names;
    public /* synthetic */ Consumer $onChosen;
    public /* synthetic */ TextView $this_setupSingleChoiceText;
    public /* synthetic */ List $values;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        TextView textView = this.$this_setupSingleChoiceText;
        textView.setText(textView.getResources().getString(this.$alertTitleRes) + "\n" + this.$names[i]);
        this.$onChosen.accept(this.$values.get(i));
        dialogInterface.dismiss();
    }
}
