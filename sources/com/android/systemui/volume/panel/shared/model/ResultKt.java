package com.android.systemui.volume.panel.shared.model;

import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ResultKt {
    public static final ResultKt$filterData$$inlined$map$1 filterData(ReadonlyStateFlow readonlyStateFlow) {
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1 = new ResultKt$filterData$$inlined$map$1(1);
        resultKt$filterData$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$12 = new ResultKt$filterData$$inlined$map$1(0);
        resultKt$filterData$$inlined$map$12.$this_unsafeTransform$inlined = resultKt$filterData$$inlined$map$1;
        VarHandle.storeStoreFence();
        return resultKt$filterData$$inlined$map$12;
    }
}
