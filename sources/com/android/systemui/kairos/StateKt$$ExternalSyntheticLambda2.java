package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.NetworkScope;
import com.android.systemui.kairos.internal.StateImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    public /* synthetic */ StateKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        State state = this.f$0;
        NetworkScope networkScope = (NetworkScope) obj;
        switch (i) {
            case 0:
                return (StateImpl) state.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(networkScope);
            case 1:
                return ((StateImpl) state.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(networkScope)).changes;
            default:
                return (StateImpl) state.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(networkScope);
        }
    }
}
