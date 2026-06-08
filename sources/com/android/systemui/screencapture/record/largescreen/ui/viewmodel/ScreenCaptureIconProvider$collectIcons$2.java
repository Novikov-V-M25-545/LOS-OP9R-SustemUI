package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureIconProvider$collectIcons$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ScreenCaptureIconProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconProvider$collectIcons$2(ScreenCaptureIconProvider screenCaptureIconProvider, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureIconProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureIconProvider$collectIcons$2 screenCaptureIconProvider$collectIcons$2 = new ScreenCaptureIconProvider$collectIcons$2(this.this$0, continuation);
        screenCaptureIconProvider$collectIcons$2.L$0 = obj;
        return screenCaptureIconProvider$collectIcons$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureIconProvider$collectIcons$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0344, code lost:
    
        if (r12.emit(r13, r14) != r1) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c1 A[PHI: r0 r2 r4 r15
  0x01c1: PHI (r0v9 com.android.systemui.common.shared.model.Icon) = (r0v6 com.android.systemui.common.shared.model.Icon), (r0v11 com.android.systemui.common.shared.model.Icon) binds: [B:26:0x01bd, B:15:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r2v10 com.android.systemui.common.shared.model.Icon) = (r2v6 com.android.systemui.common.shared.model.Icon), (r2v13 com.android.systemui.common.shared.model.Icon) binds: [B:26:0x01bd, B:15:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r4v6 kotlinx.coroutines.flow.FlowCollector) = (r4v4 kotlinx.coroutines.flow.FlowCollector), (r4v9 kotlinx.coroutines.flow.FlowCollector) binds: [B:26:0x01bd, B:15:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r15v9 java.lang.Object) = (r15v8 java.lang.Object), (r15v0 java.lang.Object) binds: [B:26:0x01bd, B:15:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0202 A[PHI: r0 r2 r4 r5 r6 r15
  0x0202: PHI (r0v16 com.android.systemui.common.shared.model.Icon) = (r0v13 com.android.systemui.common.shared.model.Icon), (r0v18 com.android.systemui.common.shared.model.Icon) binds: [B:33:0x01fe, B:13:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x0202: PHI (r2v18 com.android.systemui.common.shared.model.Icon) = (r2v14 com.android.systemui.common.shared.model.Icon), (r2v21 com.android.systemui.common.shared.model.Icon) binds: [B:33:0x01fe, B:13:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x0202: PHI (r4v14 com.android.systemui.common.shared.model.Icon) = (r4v10 com.android.systemui.common.shared.model.Icon), (r4v17 com.android.systemui.common.shared.model.Icon) binds: [B:33:0x01fe, B:13:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x0202: PHI (r5v9 com.android.systemui.common.shared.model.Icon) = (r5v5 com.android.systemui.common.shared.model.Icon), (r5v12 com.android.systemui.common.shared.model.Icon) binds: [B:33:0x01fe, B:13:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x0202: PHI (r6v6 kotlinx.coroutines.flow.FlowCollector) = (r6v4 kotlinx.coroutines.flow.FlowCollector), (r6v9 kotlinx.coroutines.flow.FlowCollector) binds: [B:33:0x01fe, B:13:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x0202: PHI (r15v15 java.lang.Object) = (r15v14 java.lang.Object), (r15v0 java.lang.Object) binds: [B:33:0x01fe, B:13:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x024d A[PHI: r0 r2 r4 r5 r6 r7 r8 r15
  0x024d: PHI (r0v23 com.android.systemui.common.shared.model.Icon) = (r0v20 com.android.systemui.common.shared.model.Icon), (r0v25 com.android.systemui.common.shared.model.Icon) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r2v26 com.android.systemui.common.shared.model.Icon) = (r2v22 com.android.systemui.common.shared.model.Icon), (r2v29 com.android.systemui.common.shared.model.Icon) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r4v22 com.android.systemui.common.shared.model.Icon) = (r4v18 com.android.systemui.common.shared.model.Icon), (r4v25 com.android.systemui.common.shared.model.Icon) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r5v17 com.android.systemui.common.shared.model.Icon) = (r5v13 com.android.systemui.common.shared.model.Icon), (r5v20 com.android.systemui.common.shared.model.Icon) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r6v14 com.android.systemui.common.shared.model.Icon) = (r6v10 com.android.systemui.common.shared.model.Icon), (r6v17 com.android.systemui.common.shared.model.Icon) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r7v9 com.android.systemui.common.shared.model.Icon) = (r7v5 com.android.systemui.common.shared.model.Icon), (r7v12 com.android.systemui.common.shared.model.Icon) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r8v6 kotlinx.coroutines.flow.FlowCollector) = (r8v4 kotlinx.coroutines.flow.FlowCollector), (r8v9 kotlinx.coroutines.flow.FlowCollector) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x024d: PHI (r15v21 java.lang.Object) = (r15v20 java.lang.Object), (r15v0 java.lang.Object) binds: [B:40:0x0249, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02a4 A[PHI: r0 r2 r4 r5 r6 r7 r8 r9 r10 r15
  0x02a4: PHI (r0v30 com.android.systemui.common.shared.model.Icon) = (r0v27 com.android.systemui.common.shared.model.Icon), (r0v32 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r2v34 com.android.systemui.common.shared.model.Icon) = (r2v30 com.android.systemui.common.shared.model.Icon), (r2v37 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r4v30 com.android.systemui.common.shared.model.Icon) = (r4v26 com.android.systemui.common.shared.model.Icon), (r4v33 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r5v25 com.android.systemui.common.shared.model.Icon) = (r5v21 com.android.systemui.common.shared.model.Icon), (r5v28 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r6v22 com.android.systemui.common.shared.model.Icon) = (r6v18 com.android.systemui.common.shared.model.Icon), (r6v25 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r7v17 com.android.systemui.common.shared.model.Icon) = (r7v13 com.android.systemui.common.shared.model.Icon), (r7v20 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r8v14 com.android.systemui.common.shared.model.Icon) = (r8v10 com.android.systemui.common.shared.model.Icon), (r8v17 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r9v9 com.android.systemui.common.shared.model.Icon) = (r9v5 com.android.systemui.common.shared.model.Icon), (r9v12 com.android.systemui.common.shared.model.Icon) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r10v6 kotlinx.coroutines.flow.FlowCollector) = (r10v4 kotlinx.coroutines.flow.FlowCollector), (r10v9 kotlinx.coroutines.flow.FlowCollector) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r15v27 java.lang.Object) = (r15v26 java.lang.Object), (r15v0 java.lang.Object) binds: [B:47:0x02a0, B:9:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0304 A[PHI: r0 r2 r4 r5 r6 r7 r8 r9 r10 r11 r12 r15
  0x0304: PHI (r0v37 com.android.systemui.common.shared.model.Icon) = (r0v34 com.android.systemui.common.shared.model.Icon), (r0v39 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r2v42 com.android.systemui.common.shared.model.Icon) = (r2v38 com.android.systemui.common.shared.model.Icon), (r2v44 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r4v38 com.android.systemui.common.shared.model.Icon) = (r4v34 com.android.systemui.common.shared.model.Icon), (r4v40 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r5v33 com.android.systemui.common.shared.model.Icon) = (r5v29 com.android.systemui.common.shared.model.Icon), (r5v35 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r6v30 com.android.systemui.common.shared.model.Icon) = (r6v26 com.android.systemui.common.shared.model.Icon), (r6v32 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r7v25 com.android.systemui.common.shared.model.Icon) = (r7v21 com.android.systemui.common.shared.model.Icon), (r7v27 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r8v22 com.android.systemui.common.shared.model.Icon) = (r8v18 com.android.systemui.common.shared.model.Icon), (r8v24 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r9v17 com.android.systemui.common.shared.model.Icon) = (r9v13 com.android.systemui.common.shared.model.Icon), (r9v19 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r10v14 com.android.systemui.common.shared.model.Icon) = (r10v10 com.android.systemui.common.shared.model.Icon), (r10v16 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r11v9 com.android.systemui.common.shared.model.Icon) = (r11v5 com.android.systemui.common.shared.model.Icon), (r11v11 com.android.systemui.common.shared.model.Icon) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r12v6 kotlinx.coroutines.flow.FlowCollector) = (r12v4 kotlinx.coroutines.flow.FlowCollector), (r12v8 kotlinx.coroutines.flow.FlowCollector) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0304: PHI (r15v33 java.lang.Object) = (r15v32 java.lang.Object), (r15v0 java.lang.Object) binds: [B:54:0x0301, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$collectIcons$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
