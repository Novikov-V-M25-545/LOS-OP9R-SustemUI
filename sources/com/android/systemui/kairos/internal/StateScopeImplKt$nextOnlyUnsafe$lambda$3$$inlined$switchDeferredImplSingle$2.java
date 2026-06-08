package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.internal.store.NoValue;
import com.android.systemui.kairos.internal.store.StoreEntry;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2 implements Function1 {
    public /* synthetic */ EventsInit $this_nextOnlyUnsafe$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EventsImpl eventsImpl = (EventsImpl) EventsKt.getInit(this.$this_nextOnlyUnsafe$inlined).connect((EvalScope) obj);
        return eventsImpl == NoValue.INSTANCE ? EmptySet.INSTANCE : Collections.singleton(new StoreEntry(Unit.INSTANCE, eventsImpl));
    }
}
