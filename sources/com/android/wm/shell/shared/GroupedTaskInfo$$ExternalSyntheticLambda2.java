package com.android.wm.shell.shared;

import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GroupedTaskInfo$$ExternalSyntheticLambda2 implements IntPredicate {
    public /* synthetic */ List f$0;

    @Override // java.util.function.IntPredicate
    public final boolean test(int i) {
        Stream stream = this.f$0.stream();
        GroupedTaskInfo$$ExternalSyntheticLambda4 groupedTaskInfo$$ExternalSyntheticLambda4 = new GroupedTaskInfo$$ExternalSyntheticLambda4();
        groupedTaskInfo$$ExternalSyntheticLambda4.f$0 = i;
        VarHandle.storeStoreFence();
        return stream.anyMatch(groupedTaskInfo$$ExternalSyntheticLambda4);
    }
}
