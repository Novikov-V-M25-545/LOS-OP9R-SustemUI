package com.android.systemui.volume.panel.component.button.ui.composable;

import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ToggleButtonComponent$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ ToggleButtonComponent f$0;
    public /* synthetic */ ButtonViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.onCheckedChange.invoke(Boolean.valueOf(!this.f$1.isActive));
        return Unit.INSTANCE;
    }
}
