package com.android.systemui.keyguard.data.quickaffordance;

import com.android.wm.shell.R;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardQuickAffordanceLocalUserSelectionManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String[] stringArray = this.f$0.context.getResources().getStringArray(R.array.config_keyguardQuickAffordanceDefaults);
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(stringArray.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (String str : stringArray) {
            str.getClass();
            List listSplit$default = StringsKt.split$default(str, new String[]{":"}, 6);
            if (listSplit$default.size() != 2) {
                throw new IllegalStateException("Check failed.");
            }
            Pair pair = new Pair((String) listSplit$default.get(0), StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{","}, 6));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
