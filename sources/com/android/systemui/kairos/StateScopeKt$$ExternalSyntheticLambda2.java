package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return (State) ((StateScopeKt$$ExternalSyntheticLambda0) obj3).invoke((KairosScope) obj, (Map.Entry) obj2);
            case 1:
                return ((Boolean) obj2).booleanValue() ? Maybe.Present.m2299boximpl(((Map.Entry) obj3).getValue()) : Maybe.Absent.INSTANCE;
            default:
                StateScopeKt$$ExternalSyntheticLambda7 stateScopeKt$$ExternalSyntheticLambda7 = new StateScopeKt$$ExternalSyntheticLambda7(1);
                stateScopeKt$$ExternalSyntheticLambda7.f$0 = (DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43) obj3;
                stateScopeKt$$ExternalSyntheticLambda7.f$1 = obj2;
                VarHandle.storeStoreFence();
                return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda7);
        }
    }
}
