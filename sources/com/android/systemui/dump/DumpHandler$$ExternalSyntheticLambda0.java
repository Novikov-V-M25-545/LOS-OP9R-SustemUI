package com.android.systemui.dump;

import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DumpHandler$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DumpHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) obj;
                if (ArraysKt.contains(DumpHandlerKt.PRIORITY_OPTIONS, str)) {
                    return str;
                }
                throw new IllegalArgumentException();
            default:
                return Boolean.valueOf(((DumpsysEntry.DumpableEntry) obj).dumpable instanceof CurrentTilesInteractor);
        }
    }
}
