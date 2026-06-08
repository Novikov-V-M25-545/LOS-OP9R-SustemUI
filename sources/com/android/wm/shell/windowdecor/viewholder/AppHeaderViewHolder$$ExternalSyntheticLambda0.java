package com.android.wm.shell.windowdecor.viewholder;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHeaderViewHolder$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View.OnClickListener f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        View.OnClickListener onClickListener = this.f$0;
        View view = (View) obj;
        switch (i) {
            case 0:
                onClickListener.onClick(view);
                break;
            case 1:
                onClickListener.onClick(view);
                break;
            default:
                onClickListener.onClick(view);
                break;
        }
        return Unit.INSTANCE;
    }
}
