package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.store.NoValue;
import com.android.systemui.kairos.internal.store.StoreEntry;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State $this_switchEvents$inlined;

    public /* synthetic */ SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = (EvalScope) obj;
                EventsImpl eventsImpl = (EventsImpl) EventsKt.getInit((Events) ((StateImpl) this.$this_switchEvents$inlined.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(evalScope)).store.getCurrentWithEpoch(evalScope).getFirst()).connect(evalScope);
                return eventsImpl == NoValue.INSTANCE ? EmptySet.INSTANCE : Collections.singleton(new StoreEntry(Unit.INSTANCE, eventsImpl));
            default:
                EvalScope evalScope2 = (EvalScope) obj;
                EventsImpl eventsImpl2 = (EventsImpl) EventsKt.getInit((Events) ((StateImpl) this.$this_switchEvents$inlined.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(evalScope2)).store.getCurrentWithEpoch(evalScope2).getFirst()).connect(evalScope2);
                return eventsImpl2 == NoValue.INSTANCE ? EmptySet.INSTANCE : Collections.singleton(new StoreEntry(Unit.INSTANCE, eventsImpl2));
        }
    }
}
