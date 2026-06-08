package com.android.systemui.keyguard.data.repository;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardPreviewRepository$previewClock$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ClockSettings $settings;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardPreviewRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardPreviewRepository$previewClock$1$1(KeyguardPreviewRepository keyguardPreviewRepository, ClockSettings clockSettings, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardPreviewRepository;
        this.$settings = clockSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardPreviewRepository$previewClock$1$1 keyguardPreviewRepository$previewClock$1$1 = new KeyguardPreviewRepository$previewClock$1$1(this.this$0, this.$settings, continuation);
        keyguardPreviewRepository$previewClock$1$1.L$0 = obj;
        return keyguardPreviewRepository$previewClock$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardPreviewRepository$previewClock$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r0.emit(r9, r8) != r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L30
            if (r2 == r5) goto L28
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            kotlin.ResultKt.throwOnFailure(r9)
            goto L64
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L20:
            java.lang.Object r0 = r8.L$1
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L28:
            java.lang.Object r0 = r8.L$1
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L48
        L30:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository r9 = r8.this$0
            com.android.systemui.shared.clocks.ClockRegistry r2 = r9.clockRegistry
            android.content.Context r9 = r9.previewContext
            com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings r7 = r8.$settings
            r8.L$0 = r6
            r8.L$1 = r0
            r8.label = r5
            java.lang.Object r9 = r2.createPreviewClockAsync(r9, r7, r8)
            if (r9 != r1) goto L48
            goto L63
        L48:
            kotlinx.coroutines.Deferred r9 = (kotlinx.coroutines.Deferred) r9
            r8.L$0 = r6
            r8.L$1 = r0
            r8.label = r4
            java.lang.Object r9 = r9.await(r8)
            if (r9 != r1) goto L57
            goto L63
        L57:
            r8.L$0 = r6
            r8.L$1 = r6
            r8.label = r3
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository$previewClock$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
