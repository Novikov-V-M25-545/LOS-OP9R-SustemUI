package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.NetworkScope;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EventsKt$defer$$inlined$deferInline$2 implements Function1 {
    public /* synthetic */ DeferredValue $this_defer$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return (EventsImpl) EventsKt.getInit((Events) this.$this_defer$inlined.unwrapped.getValue()).connect((NetworkScope) obj);
    }
}
