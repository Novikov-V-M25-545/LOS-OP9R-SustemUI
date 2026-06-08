package com.android.systemui.statusbar.pipeline.wifi.domain.interactor;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WifiInteractorImpl$areNetworksAvailable$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ WifiInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiInteractorImpl$areNetworksAvailable$1(WifiInteractorImpl wifiInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wifiInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WifiInteractorImpl$areNetworksAvailable$1 wifiInteractorImpl$areNetworksAvailable$1 = new WifiInteractorImpl$areNetworksAvailable$1(this.this$0, (Continuation) obj3);
        wifiInteractorImpl$areNetworksAvailable$1.L$0 = (WifiNetworkModel) obj;
        wifiInteractorImpl$areNetworksAvailable$1.L$1 = (List) obj2;
        return wifiInteractorImpl$areNetworksAvailable$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel r0 = (com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel) r0
            java.lang.Object r1 = r5.L$1
            java.util.List r1 = (java.util.List) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r5.label
            if (r2 != 0) goto L4c
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r1.isEmpty()
            r2 = 0
            if (r6 == 0) goto L19
            goto L47
        L19:
            boolean r6 = r0 instanceof com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel.Active
            r3 = 1
            if (r6 != 0) goto L20
        L1e:
            r2 = r3
            goto L47
        L20:
            com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl r5 = r5.this$0
            com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel$Active r0 = (com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel.Active) r0
            r5.getClass()
            java.util.Iterator r5 = r1.iterator()
        L2b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L43
            java.lang.Object r6 = r5.next()
            r1 = r6
            com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiScanEntry r1 = (com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiScanEntry) r1
            java.lang.String r1 = r1.ssid
            java.lang.String r4 = r0.ssid
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            goto L44
        L43:
            r6 = 0
        L44:
            if (r6 == 0) goto L47
            goto L1e
        L47:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl$areNetworksAvailable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
