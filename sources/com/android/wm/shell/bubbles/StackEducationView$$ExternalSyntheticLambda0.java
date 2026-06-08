package com.android.wm.shell.bubbles;

import android.widget.TextView;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackEducationView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackEducationView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StackEducationView stackEducationView = this.f$0;
        switch (i) {
            case 0:
                return stackEducationView.requireViewById(R.id.stack_education_layout);
            case 1:
                return (TextView) stackEducationView.requireViewById(R.id.stack_education_title);
            default:
                return (TextView) stackEducationView.requireViewById(R.id.stack_education_description);
        }
    }
}
