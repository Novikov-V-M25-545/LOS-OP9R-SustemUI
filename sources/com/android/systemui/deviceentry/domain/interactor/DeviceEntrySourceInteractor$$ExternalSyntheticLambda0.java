package com.android.systemui.deviceentry.domain.interactor;

import kotlin.Triple;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceEntrySourceInteractor$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Triple triple = (Triple) obj;
        return Boolean.valueOf(((Boolean) triple.component1()).booleanValue() || !((Boolean) triple.component2()).booleanValue() || ((Boolean) triple.component3()).booleanValue());
    }
}
