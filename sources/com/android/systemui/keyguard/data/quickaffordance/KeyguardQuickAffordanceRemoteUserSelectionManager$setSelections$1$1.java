package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List $affordanceIds;
    final /* synthetic */ CustomizationProviderClient $client;
    final /* synthetic */ String $slotId;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1(CustomizationProviderClient customizationProviderClient, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.$client = customizationProviderClient;
        this.$slotId = str;
        this.$affordanceIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1(this.$client, this.$slotId, this.$affordanceIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (((com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl) r9).deleteAllSelections(r1, r8) == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L29
            int r1 = r8.I$0
            java.lang.Object r4 = r8.L$5
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r8.L$3
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r8.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r8.L$1
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r6 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClient) r6
            java.lang.Object r7 = r8.L$0
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r1
            r1 = r6
            goto L54
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L47
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r9 = r8.$client
            java.lang.String r1 = r8.$slotId
            r8.label = r4
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl r9 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl) r9
            java.lang.Object r9 = r9.deleteAllSelections(r1, r8)
            if (r9 != r0) goto L47
            goto L7b
        L47:
            java.util.List r9 = r8.$affordanceIds
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r1 = r8.$client
            java.lang.String r4 = r8.$slotId
            java.util.Iterator r9 = r9.iterator()
            r5 = r4
            r4 = r9
            r9 = r2
        L54:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L7c
            java.lang.Object r6 = r4.next()
            java.lang.String r6 = (java.lang.String) r6
            r7 = 0
            r8.L$0 = r7
            r8.L$1 = r1
            r8.L$2 = r5
            r8.L$3 = r4
            r8.L$4 = r7
            r8.L$5 = r7
            r8.I$0 = r9
            r8.I$1 = r2
            r8.label = r3
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl r1 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl) r1
            java.lang.Object r6 = r1.insertSelection(r5, r6, r8)
            if (r6 != r0) goto L54
        L7b:
            return r0
        L7c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
