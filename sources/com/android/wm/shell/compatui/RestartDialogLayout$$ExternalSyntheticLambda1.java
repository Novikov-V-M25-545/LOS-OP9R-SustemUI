package com.android.wm.shell.compatui;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RestartDialogLayout$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                int i2 = RestartDialogLayout.$r8$clinit;
                ((CheckBox) obj).performClick();
                break;
            default:
                int i3 = RestartDialogLayout.$r8$clinit;
                ((Runnable) obj).run();
                break;
        }
    }
}
