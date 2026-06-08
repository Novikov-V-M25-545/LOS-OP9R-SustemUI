package com.android.systemui.qs.footer.ui.compose;

import android.content.Context;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((FooterActionsViewModelKt$$ExternalSyntheticLambda0) this.f$0).invoke(this.f$1, (Expandable) obj);
                break;
            default:
                this.f$0.invoke(this.f$1, (Expandable) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
