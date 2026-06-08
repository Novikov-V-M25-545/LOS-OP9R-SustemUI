package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableArrayMapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda13 implements Function3 {
    public /* synthetic */ MutableArrayMapK.Factory f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Init f$2;
    public /* synthetic */ DerivedZipped f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableArrayMapK.Factory factory = this.f$0;
        int i = this.f$1;
        Init init = this.f$2;
        DerivedZipped derivedZipped = this.f$3;
        EvalScope evalScope = (EvalScope) obj;
        MapK mapK = (MapK) obj2;
        ((Integer) obj3).getClass();
        MutableMapK mutableMapKCreate = factory.create(Integer.valueOf(i));
        for (Map.Entry entry : (Iterable) init.connect(evalScope)) {
            Object key = entry.getKey();
            ((MutableArrayMapK) mutableMapKCreate).put(key, mapK.containsKey(key) ? ((PullNode) MapsKt.getValue(mapK, key)).getPushEvent(evalScope) : ((StateImpl) entry.getValue()).store.getCurrentWithEpoch(evalScope).getFirst());
        }
        derivedZipped.getCurrentWithEpoch(evalScope);
        derivedZipped.setCacheFromPush(evalScope.getEpoch(), mutableMapKCreate);
        return mutableMapKCreate;
    }
}
