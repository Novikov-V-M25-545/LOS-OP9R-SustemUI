package com.android.wm.shell.bubbles.storage;

import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleVolatileRepository$removeBubbles$1$1 implements Predicate {
    public /* synthetic */ Object $b;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BubbleVolatileRepository$removeBubbles$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Intrinsics.areEqual(((BubbleEntity) this.$b).key, ((BubbleEntity) obj).key);
            case 1:
                return Intrinsics.areEqual(((BubbleEntity) this.$b).key, ((BubbleEntity) obj).key);
            default:
                return !((List) this.$b).contains(Integer.valueOf(((BubbleEntity) obj).userId));
        }
    }
}
