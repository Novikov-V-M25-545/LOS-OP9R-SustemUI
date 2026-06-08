package com.android.systemui.communal;

import com.android.systemui.CoreStartable;
import com.android.systemui.communal.data.model.SuppressionReason;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSuppressionStartable implements CoreStartable {
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher bgDispatcher;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final Set suppressionFlows;
    public final TableLogBuffer tableLogBuffer;

    /* JADX INFO: renamed from: com.android.systemui.communal.CommunalSuppressionStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CommunalSuppressionStartable.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((List) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalSuppressionStartable.this.communalSettingsInteractor.repository._suppressionReasons.setValue(list);
            return Unit.INSTANCE;
        }
    }

    public CommunalSuppressionStartable(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Set set, CommunalSettingsInteractor communalSettingsInteractor, TableLogBuffer tableLogBuffer) {
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.suppressionFlows = set;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.tableLogBuffer = tableLogBuffer;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Flow flowFlowOf;
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            Flow[] flowArr = (Flow[]) CollectionsKt.toList(this.suppressionFlows).toArray(new Flow[0]);
            CommunalSuppressionStartable$getSuppressionReasons$$inlined$combine$1 communalSuppressionStartable$getSuppressionReasons$$inlined$combine$1 = new CommunalSuppressionStartable$getSuppressionReasons$$inlined$combine$1();
            communalSuppressionStartable$getSuppressionReasons$$inlined$combine$1.$flowArray$inlined = flowArr;
            VarHandle.storeStoreFence();
            flowFlowOf = communalSuppressionStartable$getSuppressionReasons$$inlined$combine$1;
        } else {
            flowFlowOf = FlowKt.flowOf(Collections.singletonList(SuppressionReason.ReasonFlagDisabled.INSTANCE));
        }
        FlowKt.launchIn(FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.onEach(flowFlowOf, new AnonymousClass1(null)), this.tableLogBuffer, "", "suppressionReasons", EmptyList.INSTANCE), this.bgDispatcher), this.applicationScope);
    }
}
