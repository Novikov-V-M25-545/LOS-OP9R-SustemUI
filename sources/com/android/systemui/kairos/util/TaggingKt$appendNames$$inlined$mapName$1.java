package com.android.systemui.kairos.util;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TaggingKt$appendNames$$inlined$mapName$1 implements Function0 {
    public final /* synthetic */ String[] $names$inlined;
    public final /* synthetic */ NameData $this_mapName;

    public TaggingKt$appendNames$$inlined$mapName$1(NameData nameData, String[] strArr) {
        this.$this_mapName = nameData;
        this.$names$inlined = strArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = (String) ((FullNameTag) this.$this_mapName).name.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (String str2 : this.$names$inlined) {
            sb.append("-");
            sb.append(str2);
        }
        return sb.toString();
    }
}
