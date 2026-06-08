package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl$observeSync$1$scope$1;
import com.android.systemui.log.table.DiffableExtensionsKairosKt$$ExternalSyntheticLambda3;
import kotlin.InitializedLazyImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ((StateFlowImpl) obj3).updateState(null, new DeferredValue(new InitializedLazyImpl(obj2)));
                break;
            default:
                ((DiffableExtensionsKairosKt$$ExternalSyntheticLambda3) obj3).invoke((BuildScopeImpl$observeSync$1$scope$1) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
