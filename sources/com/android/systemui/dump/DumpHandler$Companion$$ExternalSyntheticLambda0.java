package com.android.systemui.dump;

import com.android.systemui.dump.DumpsysEntry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DumpHandler$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zEndsWith;
        int i = this.$r8$classId;
        String str = this.f$0;
        switch (i) {
            case 0:
                zEndsWith = ((DumpsysEntry.DumpableEntry) obj).name.endsWith(str);
                break;
            default:
                zEndsWith = ((DumpsysEntry) obj).getName().endsWith(str);
                break;
        }
        return Boolean.valueOf(zEndsWith);
    }
}
