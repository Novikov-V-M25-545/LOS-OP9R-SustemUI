package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return obj2;
            case 1:
                Pair pair = new Pair(Unit.INSTANCE, Maybe.Present.m2299boximpl((Function1) obj2));
                return Collections.singletonMap(pair.getFirst(), pair.getSecond());
            case 2:
                Map map = (Map) obj2;
                Object obj3 = map.get(Unit.INSTANCE);
                if (obj3 != null) {
                    return (Maybe) obj3;
                }
                throw new IllegalStateException(("applyLatest: expected result, but none present in: " + map).toString());
            case 3:
                return ((Function1) obj2).invoke(obj);
            default:
                return obj2;
        }
    }
}
