package com.android.systemui.kairos;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                BuildScopeKt$$ExternalSyntheticLambda22 buildScopeKt$$ExternalSyntheticLambda22 = new BuildScopeKt$$ExternalSyntheticLambda22(1);
                buildScopeKt$$ExternalSyntheticLambda22.f$0 = function2;
                buildScopeKt$$ExternalSyntheticLambda22.f$1 = obj2;
                VarHandle.storeStoreFence();
                return buildScopeKt$$ExternalSyntheticLambda22;
            default:
                BuildScopeKt$$ExternalSyntheticLambda22 buildScopeKt$$ExternalSyntheticLambda222 = new BuildScopeKt$$ExternalSyntheticLambda22(0);
                buildScopeKt$$ExternalSyntheticLambda222.f$0 = function2;
                buildScopeKt$$ExternalSyntheticLambda222.f$1 = obj2;
                VarHandle.storeStoreFence();
                return buildScopeKt$$ExternalSyntheticLambda222;
        }
    }
}
