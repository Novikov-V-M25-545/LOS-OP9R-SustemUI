package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepository$Companion$$ExternalSyntheticLambda0 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        if (((Boolean) obj3).booleanValue()) {
            iIntValue++;
        }
        return Integer.valueOf(iIntValue);
    }
}
