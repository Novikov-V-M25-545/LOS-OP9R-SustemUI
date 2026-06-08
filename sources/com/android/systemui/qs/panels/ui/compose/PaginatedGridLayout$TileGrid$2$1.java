package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatedGridViewModel;
import java.lang.invoke.VarHandle;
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
/* JADX INFO: loaded from: classes2.dex */
final class PaginatedGridLayout$TileGrid$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ PaginatedGridViewModel $viewModel;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout$TileGrid$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ PaginatedGridViewModel $viewModel;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$viewModel.inFirstPage$receiver.inFirstPage$receiver.inFirstPage$receiver.inFirstPage = ((Boolean) obj).booleanValue();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaginatedGridLayout$TileGrid$2$1(PagerState pagerState, PaginatedGridViewModel paginatedGridViewModel, Continuation continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$viewModel = paginatedGridViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PaginatedGridLayout$TileGrid$2$1(this.$pagerState, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PaginatedGridLayout$TileGrid$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PagerState pagerState = this.$pagerState;
            PaginatedGridLayout$$ExternalSyntheticLambda3 paginatedGridLayout$$ExternalSyntheticLambda3 = new PaginatedGridLayout$$ExternalSyntheticLambda3(2);
            paginatedGridLayout$$ExternalSyntheticLambda3.f$0 = pagerState;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(paginatedGridLayout$$ExternalSyntheticLambda3);
            PaginatedGridViewModel paginatedGridViewModel = this.$viewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$viewModel = paginatedGridViewModel;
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
