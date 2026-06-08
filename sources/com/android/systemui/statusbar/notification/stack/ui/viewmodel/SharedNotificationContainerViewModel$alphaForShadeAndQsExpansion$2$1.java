package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ SharedNotificationContainerInteractor.ConfigurationBasedDimensions $configurationBasedDimensions;
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1(SharedNotificationContainerInteractor.ConfigurationBasedDimensions configurationBasedDimensions, Continuation continuation) {
        super(5, continuation);
        this.$configurationBasedDimensions = configurationBasedDimensions;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1 sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1 = new SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1(this.$configurationBasedDimensions, (Continuation) obj5);
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.F$0 = fFloatValue;
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.F$1 = fFloatValue2;
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.Z$0 = zBooleanValue;
        return sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r0.emit(r6, r10) == r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r0.emit(r11, r10) == r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r0.emit(r11, r10) == r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        if (r0.emit(r11, r10) == r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        return r4;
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
            boolean r3 = r10.Z$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r10.label
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r5 == 0) goto L2a
            if (r5 == r9) goto L25
            if (r5 == r8) goto L25
            if (r5 == r7) goto L25
            if (r5 != r6) goto L1d
            goto L25
        L1d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9e
        L2a:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            int r5 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r5 > 0) goto L36
            int r5 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r5 <= 0) goto L9e
        L36:
            r5 = 0
            if (r3 == 0) goto L4f
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r11)
            r10.L$0 = r5
            r10.F$0 = r1
            r10.F$1 = r2
            r10.Z$0 = r3
            r10.label = r9
            java.lang.Object r10 = r0.emit(r6, r10)
            if (r10 != r4) goto L9e
            goto L9d
        L4f:
            com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$ConfigurationBasedDimensions r11 = r10.$configurationBasedDimensions
            boolean r11 = r11.useSplitShade
            r9 = 1065353216(0x3f800000, float:1.0)
            if (r11 == 0) goto L6d
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r9)
            r10.L$0 = r5
            r10.F$0 = r1
            r10.F$1 = r2
            r10.Z$0 = r3
            r10.label = r8
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r4) goto L9e
            goto L9d
        L6d:
            int r11 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r11 != 0) goto L87
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r9)
            r10.L$0 = r5
            r10.F$0 = r1
            r10.F$1 = r2
            r10.Z$0 = r3
            r10.label = r7
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r4) goto L9e
            goto L9d
        L87:
            float r9 = r9 - r2
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r9)
            r10.L$0 = r5
            r10.F$0 = r1
            r10.F$1 = r2
            r10.Z$0 = r3
            r10.label = r6
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r4) goto L9e
        L9d:
            return r4
        L9e:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
