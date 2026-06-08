package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditModeKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ EditModeViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.stopEditing();
        return Unit.INSTANCE;
    }
}
