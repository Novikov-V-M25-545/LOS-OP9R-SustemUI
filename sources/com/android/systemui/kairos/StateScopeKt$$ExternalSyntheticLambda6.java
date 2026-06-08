package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                StateScope stateScope = (StateScope) obj;
                Map map = (Map) stateScope.sample((IncrementalInit) state);
                MapBuilder mapBuilder = new MapBuilder();
                for (Map.Entry entry : map.entrySet()) {
                    Maybe maybe = (Maybe) stateScope.sample((State) entry.getValue());
                    if (maybe instanceof Maybe.Present) {
                        mapBuilder.put(entry.getKey(), ((Maybe.Present) maybe).value);
                    }
                }
                return mapBuilder.build();
            default:
                TransactionScope transactionScope = (TransactionScope) obj;
                return transactionScope.sample((Transactional) transactionScope.sample((StateInit) state));
        }
    }
}
