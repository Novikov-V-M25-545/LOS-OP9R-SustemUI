package com.android.systemui.communal.data.repository;

import com.android.systemui.common.data.repository.PackageChangeRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ PackageChangeRepository $packageChangeRepository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalWidgetRepositoryLocalImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1(Continuation continuation, PackageChangeRepository packageChangeRepository, CommunalWidgetRepositoryLocalImpl communalWidgetRepositoryLocalImpl) {
        super(3, continuation);
        this.$packageChangeRepository$inlined = packageChangeRepository;
        this.this$0 = communalWidgetRepositoryLocalImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1 communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1 = new CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$packageChangeRepository$inlined, this.this$0);
        communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[LOOP:0: B:20:0x0064->B:22:0x006a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r9.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r9.label
            r4 = 1
            if (r3 == 0) goto L1c
            if (r3 != r4) goto L14
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9b
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L2a
            boolean r10 = r1.isEmpty()
            if (r10 == 0) goto L2a
            goto L55
        L2a:
            java.util.Iterator r10 = r1.iterator()
        L2e:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto L55
            java.lang.Object r3 = r10.next()
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$CommunalWidgetEntry r3 = (com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry) r3
            android.appwidget.AppWidgetProviderInfo r3 = r3.providerInfo
            if (r3 != 0) goto L2e
            com.android.systemui.common.data.repository.PackageChangeRepository r10 = r9.$packageChangeRepository$inlined
            com.android.systemui.common.data.repository.PackageChangeRepositoryImpl r10 = (com.android.systemui.common.data.repository.PackageChangeRepositoryImpl) r10
            kotlinx.coroutines.flow.ReadonlyStateFlow r10 = r10.packageInstallSessionsForPrimaryUser
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$communalWidgets$lambda$3$$inlined$map$1 r3 = new com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$communalWidgets$lambda$3$$inlined$map$1
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl r5 = r9.this$0
            r3.<init>()
            r3.$this_unsafeTransform$inlined = r10
            r3.$widgetEntries$inlined = r1
            r3.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L8d
        L55:
            java.util.ArrayList r10 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r1, r3)
            r10.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L89
            java.lang.Object r3 = r1.next()
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$CommunalWidgetEntry r3 = (com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry) r3
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl r5 = r9.this$0
            r5.getClass()
            com.android.systemui.communal.shared.model.CommunalWidgetContentModel$Available r5 = new com.android.systemui.communal.shared.model.CommunalWidgetContentModel$Available
            int r6 = r3.appWidgetId
            android.appwidget.AppWidgetProviderInfo r7 = r3.providerInfo
            r7.getClass()
            int r8 = r3.rank
            int r3 = r3.spanY
            r5.<init>(r6, r7, r8, r3)
            r10.add(r5)
            goto L64
        L89:
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r3 = kotlinx.coroutines.flow.FlowKt.flowOf(r10)
        L8d:
            r10 = 0
            r9.L$0 = r10
            r9.L$1 = r10
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r3, r9)
            if (r9 != r2) goto L9b
            return r2
        L9b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
