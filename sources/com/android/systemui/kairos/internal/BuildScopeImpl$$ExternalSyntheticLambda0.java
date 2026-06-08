package com.android.systemui.kairos.internal;

import com.android.systemui.KairosBuilderImpl$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.util.NameData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((BuildScopeKt$$ExternalSyntheticLambda0) this.f$0).invoke((BuildScopeImpl) this.f$1);
            case 1:
                ((KairosBuilderImpl$$ExternalSyntheticLambda0) this.f$0).invoke((BuildScopeImpl) this.f$1);
                return Unit.INSTANCE;
            case 2:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$0;
                NameData nameData = (NameData) this.f$1;
                Object obj = ref$ObjectRef.element;
                if (obj != null) {
                    ((Job) obj).cancel(null);
                    ref$ObjectRef.element = null;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException(("[" + nameData + "] already deactivated").toString());
            default:
                return ((Function1) this.f$0).invoke((BuildScopeImpl) this.f$1);
        }
    }
}
