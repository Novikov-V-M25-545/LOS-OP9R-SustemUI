package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardInteractor$keyguardTranslationY$1$3 extends SuspendLambda implements Function4 {
    final /* synthetic */ int $translationDistance;
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$keyguardTranslationY$1$3(int i, Continuation continuation) {
        super(4, continuation);
        this.$translationDistance = i;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        KeyguardInteractor$keyguardTranslationY$1$3 keyguardInteractor$keyguardTranslationY$1$3 = new KeyguardInteractor$keyguardTranslationY$1$3(this.$translationDistance, (Continuation) obj4);
        keyguardInteractor$keyguardTranslationY$1$3.L$0 = (FlowCollector) obj;
        keyguardInteractor$keyguardTranslationY$1$3.F$0 = fFloatValue;
        keyguardInteractor$keyguardTranslationY$1$3.F$1 = fFloatValue2;
        return keyguardInteractor$keyguardTranslationY$1$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r0.emit(r5, r10) == r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r0.emit(r6, r10) == r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            float r1 = r10.F$0
            float r2 = r10.F$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r10.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L21
            if (r4 == r6) goto L1d
            if (r4 != r5) goto L15
            goto L1d
        L15:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L74
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            int r4 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r4 != 0) goto L2d
            goto L31
        L2d:
            int r4 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r4 != 0) goto L33
        L31:
            r4 = r6
            goto L34
        L33:
            r4 = r7
        L34:
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            r9 = 0
            if (r8 != 0) goto L3a
            goto L40
        L3a:
            int r8 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r8 != 0) goto L56
            if (r4 == 0) goto L56
        L40:
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r11)
            r10.L$0 = r9
            r10.F$0 = r1
            r10.F$1 = r2
            r10.I$0 = r4
            r10.label = r6
            java.lang.Object r10 = r0.emit(r5, r10)
            if (r10 != r3) goto L74
            goto L73
        L56:
            if (r4 != 0) goto L74
            int r11 = r10.$translationDistance
            float r11 = android.util.MathUtils.lerp(r11, r7, r1)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r11)
            r10.L$0 = r9
            r10.F$0 = r1
            r10.F$1 = r2
            r10.I$0 = r4
            r10.label = r5
            java.lang.Object r10 = r0.emit(r6, r10)
            if (r10 != r3) goto L74
        L73:
            return r3
        L74:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$keyguardTranslationY$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
