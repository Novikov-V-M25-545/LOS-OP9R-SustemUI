package com.android.systemui.user.domain.interactor;

import com.android.systemui.user.ui.dialog.DialogShowerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserSwitcherInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ UserSwitcherInteractor f$0;
    public /* synthetic */ DialogShowerImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.selectUser(((Integer) obj).intValue(), this.f$1);
        return Unit.INSTANCE;
    }
}
