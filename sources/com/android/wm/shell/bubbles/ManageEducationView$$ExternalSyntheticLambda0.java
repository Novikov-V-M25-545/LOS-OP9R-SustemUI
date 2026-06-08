package com.android.wm.shell.bubbles;

import android.view.ViewGroup;
import android.widget.Button;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ManageEducationView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ManageEducationView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ManageEducationView manageEducationView = this.f$0;
        switch (i) {
            case 0:
                return (ViewGroup) manageEducationView.requireViewById(R.id.manage_education_view);
            case 1:
                return (Button) manageEducationView.requireViewById(R.id.manage_button);
            default:
                return (Button) manageEducationView.requireViewById(R.id.got_it);
        }
    }
}
