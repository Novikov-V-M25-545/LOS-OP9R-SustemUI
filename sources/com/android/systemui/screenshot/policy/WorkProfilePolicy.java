package com.android.systemui.screenshot.policy;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkProfilePolicy implements CapturePolicy {
    public Context context;
    public ProfileTypeRepositoryImpl profileTypes;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.policy.WorkProfilePolicy$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return WorkProfilePolicy.this.check(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0149 A[PHI: r6 r12
  0x0149: PHI (r6v9 java.util.Iterator) = (r6v3 java.util.Iterator), (r6v10 java.util.Iterator) binds: [B:67:0x0143, B:75:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x0149: PHI (r12v12 int) = (r12v5 int), (r12v13 int) binds: [B:67:0x0143, B:75:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0178 -> B:74:0x017b). Please report as a decompilation issue!!! */
    @Override // com.android.systemui.screenshot.policy.CapturePolicy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object check(com.android.systemui.screenshot.data.model.DisplayContentModel r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.WorkProfilePolicy.check(com.android.systemui.screenshot.data.model.DisplayContentModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
