package com.android.systemui.log.table;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.internal.BuildScopeImpl$observeSync$1$scope$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ State f$0;
    public /* synthetic */ TableLogBuffer f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State state = this.f$0;
        TableLogBuffer tableLogBuffer = this.f$1;
        TableLogBufferImpl tableLogBufferImpl = (TableLogBufferImpl) tableLogBuffer;
        tableLogBufferImpl.logDiffs(this.f$2, (Diffable) ((BuildScopeImpl$observeSync$1$scope$1) obj).$$delegate_0.sample(state), (Diffable) obj2);
        return Unit.INSTANCE;
    }
}
