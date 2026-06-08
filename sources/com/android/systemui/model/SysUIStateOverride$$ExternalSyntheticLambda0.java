package com.android.systemui.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SysUIStateOverride$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SysUIStateOverride f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SysUIStateOverride sysUIStateOverride = this.f$0;
        ((Long) obj).longValue();
        if (((Integer) obj2).intValue() == 0) {
            sysUIStateOverride.commitUpdate();
        }
        return Unit.INSTANCE;
    }
}
