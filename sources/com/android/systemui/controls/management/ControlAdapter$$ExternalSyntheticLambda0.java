package com.android.systemui.controls.management;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlAdapter$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ControlAdapter f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ControlAdapter controlAdapter = this.f$0;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ControlsModel controlsModel = controlAdapter.model;
        if (controlsModel != null) {
            controlsModel.changeFavoriteStatus(str, zBooleanValue);
        }
        return Unit.INSTANCE;
    }
}
