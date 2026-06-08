package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.NoValue;
import com.android.systemui.kairos.internal.store.StoreEntry;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$2 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NoValue noValue = NoValue.INSTANCE;
        PullNodesKt$special$$inlined$EventsImplCheap$1 pullNodesKt$special$$inlined$EventsImplCheap$1 = PullNodesKt.neverImpl;
        return pullNodesKt$special$$inlined$EventsImplCheap$1 == noValue ? EmptySet.INSTANCE : Collections.singleton(new StoreEntry(Unit.INSTANCE, pullNodesKt$special$$inlined$EventsImplCheap$1));
    }
}
