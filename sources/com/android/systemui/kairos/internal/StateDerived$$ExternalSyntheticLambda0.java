package com.android.systemui.kairos.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateDerived$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EvalScope f$0;
    public /* synthetic */ StateDerived f$1;

    public /* synthetic */ StateDerived$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r6 = this;
            int r0 = r6.$r8$classId
            switch(r0) {
                case 0: goto L41;
                default: goto L5;
            }
        L5:
            com.android.systemui.kairos.internal.StateDerived r0 = r6.f$1
            com.android.systemui.kairos.internal.EvalScope r6 = r6.f$0
            kotlin.Pair r6 = r0.recalc(r6)
            if (r6 == 0) goto L33
            java.lang.Object r1 = r6.component1()
            java.lang.Object r6 = r6.component2()
            java.lang.Number r6 = (java.lang.Number) r6
            long r2 = r6.longValue()
            long r4 = r0.validatedEpoch
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L31
            r0.validatedEpoch = r2
            java.lang.Object r6 = r0.cache
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 != 0) goto L31
            r0.cache = r1
            r0.invalidatedEpoch = r2
        L31:
            if (r1 != 0) goto L35
        L33:
            java.lang.Object r1 = r0.cache
        L35:
            long r2 = r0.invalidatedEpoch
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r6)
            return r0
        L41:
            com.android.systemui.kairos.internal.EvalScope r0 = r6.f$0
            com.android.systemui.kairos.internal.StateDerived r6 = r6.f$1
            com.android.systemui.kairos.internal.StateDerived$$ExternalSyntheticLambda0 r1 = new com.android.systemui.kairos.internal.StateDerived$$ExternalSyntheticLambda0
            r2 = 1
            r1.<init>(r2)
            r1.f$1 = r6
            r1.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.Lazy r6 = r0.deferAsync(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.StateDerived$$ExternalSyntheticLambda0.invoke():java.lang.Object");
    }
}
