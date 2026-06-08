package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IncrementalImplKt$applyPatchCalm$1 implements BiConsumer {
    public /* synthetic */ Map $current;
    public /* synthetic */ Map $filteredPatch;
    public /* synthetic */ Map $new;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Maybe maybe = (Maybe) obj2;
        if (maybe instanceof Maybe.Present) {
            if (this.$current.containsKey(obj) && Intrinsics.areEqual(MapsKt.getValue(this.$current, obj), ((Maybe.Present) maybe).value)) {
                return;
            }
            this.$filteredPatch.put(obj, maybe);
            this.$new.put(obj, ((Maybe.Present) maybe).value);
            return;
        }
        if (!Intrinsics.areEqual(maybe, Maybe.Absent.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.$current.containsKey(obj)) {
            this.$filteredPatch.put(obj, maybe);
            this.$new.remove(obj);
        }
    }
}
