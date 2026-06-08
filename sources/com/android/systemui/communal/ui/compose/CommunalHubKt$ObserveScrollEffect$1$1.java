package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalHubKt$ObserveScrollEffect$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BaseCommunalViewModel $communalViewModel;
    final /* synthetic */ LazyGridState $gridState;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$ObserveScrollEffect$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ BaseCommunalViewModel $communalViewModel;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            this.$communalViewModel.onScrollPositionUpdated(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$ObserveScrollEffect$1$1(LazyGridState lazyGridState, BaseCommunalViewModel baseCommunalViewModel, Continuation continuation) {
        super(2, continuation);
        this.$gridState = lazyGridState;
        this.$communalViewModel = baseCommunalViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalHubKt$ObserveScrollEffect$1$1(this.$gridState, this.$communalViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalHubKt$ObserveScrollEffect$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyGridState lazyGridState = this.$gridState;
            CommunalHubKt$$ExternalSyntheticLambda26 communalHubKt$$ExternalSyntheticLambda26 = new CommunalHubKt$$ExternalSyntheticLambda26(2);
            communalHubKt$$ExternalSyntheticLambda26.f$0 = lazyGridState;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(communalHubKt$$ExternalSyntheticLambda26);
            BaseCommunalViewModel baseCommunalViewModel = this.$communalViewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$communalViewModel = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (safeFlowSnapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
