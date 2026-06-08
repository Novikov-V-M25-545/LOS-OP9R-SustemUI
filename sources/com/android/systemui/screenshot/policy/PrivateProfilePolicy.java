package com.android.systemui.screenshot.policy;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivateProfilePolicy implements CapturePolicy {
    public ProfileTypeRepositoryImpl profileTypes;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.policy.PrivateProfilePolicy$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PrivateProfilePolicy.this.check(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[PHI: r2 r8 r9 r10 r13
  0x00a0: PHI (r2v8 int) = (r2v7 int), (r2v9 int) binds: [B:27:0x008d, B:34:0x00d0] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r8v4 java.util.Iterator) = (r8v3 java.util.Iterator), (r8v5 java.util.Iterator) binds: [B:27:0x008d, B:34:0x00d0] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r9v2 java.util.Iterator) = (r9v0 java.util.Iterator), (r9v3 java.util.Iterator) binds: [B:27:0x008d, B:34:0x00d0] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r10v2 com.android.systemui.screenshot.data.model.DisplayContentModel) = 
  (r10v0 com.android.systemui.screenshot.data.model.DisplayContentModel)
  (r10v3 com.android.systemui.screenshot.data.model.DisplayContentModel)
 binds: [B:27:0x008d, B:34:0x00d0] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r13v12 int) = (r13v10 int), (r13v13 int) binds: [B:27:0x008d, B:34:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008d -> B:28:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00cb -> B:33:0x00ce). Please report as a decompilation issue!!! */
    @Override // com.android.systemui.screenshot.policy.CapturePolicy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object check(com.android.systemui.screenshot.data.model.DisplayContentModel r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.PrivateProfilePolicy.check(com.android.systemui.screenshot.data.model.DisplayContentModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
