package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateImplKt$flattenStateImpl$lambda$15$$inlined$plus$1 implements Function0 {
    public /* synthetic */ StateImpl $newInner$inlined;
    public /* synthetic */ NameData $this_mapName;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((String) ((FullNameTag) this.$this_mapName).name.getValue()) + "-" + ((Object) ("innerChanges[inner=" + this.$newInner$inlined.nameData + "]"));
    }
}
