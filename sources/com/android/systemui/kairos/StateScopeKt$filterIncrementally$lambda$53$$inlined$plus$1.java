package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateScopeKt$filterIncrementally$lambda$53$$inlined$plus$1 implements Function0 {
    public /* synthetic */ Map.Entry $entry$inlined;
    public /* synthetic */ NameData $this_mapName;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((String) ((FullNameTag) this.$this_mapName).name.getValue()) + "-" + ((Object) ("filter[key=" + this.$entry$inlined.getKey() + "]"));
    }
}
