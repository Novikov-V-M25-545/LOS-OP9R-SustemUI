package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return obj2;
            case 1:
                Map map = (Map) ((DeferredValue) obj2).unwrapped.getValue();
                Unit unit = Unit.INSTANCE;
                if (map.containsKey(unit)) {
                    return map.getOrDefault(unit, BuildScopeKt$applyLatestSpec$outInit$1$2.INSTANCE);
                }
                throw new IllegalStateException(("applyLatest: expected initial result, but none present in: " + map).toString());
            case 2:
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                return ((Function1) buildScopeImpl.sample((StateInit) obj2)).invoke(buildScopeImpl);
            default:
                ((CompletableDeferredImpl) obj2).cancel(null);
                return Unit.INSTANCE;
        }
    }
}
