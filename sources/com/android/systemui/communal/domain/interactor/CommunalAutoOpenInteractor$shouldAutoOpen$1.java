package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.shared.model.WhenToStartHub;
import com.android.systemui.dock.DockManagerExtensionsKt;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalAutoOpenInteractor$shouldAutoOpen$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalAutoOpenInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalAutoOpenInteractor$shouldAutoOpen$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ CommunalAutoOpenInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CommunalAutoOpenInteractor communalAutoOpenInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = communalAutoOpenInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return z ? this.this$0.posturingInteractor.postured : FlowKt.flowOf(Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAutoOpenInteractor$shouldAutoOpen$1(CommunalAutoOpenInteractor communalAutoOpenInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalAutoOpenInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAutoOpenInteractor$shouldAutoOpen$1 communalAutoOpenInteractor$shouldAutoOpen$1 = new CommunalAutoOpenInteractor$shouldAutoOpen$1(this.this$0, continuation);
        communalAutoOpenInteractor$shouldAutoOpen$1.L$0 = obj;
        return communalAutoOpenInteractor$shouldAutoOpen$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAutoOpenInteractor$shouldAutoOpen$1) create((WhenToStartHub) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WhenToStartHub whenToStartHub = (WhenToStartHub) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = whenToStartHub.ordinal();
        if (iOrdinal == 0) {
            return FlowKt.flowOf(Boolean.FALSE);
        }
        if (iOrdinal == 1) {
            return this.this$0.isDevicePluggedIn;
        }
        if (iOrdinal == 2) {
            CommunalAutoOpenInteractor communalAutoOpenInteractor = this.this$0;
            return LatestConflatedKt.flatMapLatestConflated(communalAutoOpenInteractor.isDevicePluggedIn, new AnonymousClass1(communalAutoOpenInteractor, null));
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        CommunalAutoOpenInteractor communalAutoOpenInteractor2 = this.this$0;
        return BooleanFlowOperators.allOf(communalAutoOpenInteractor2.isDevicePluggedIn, DockManagerExtensionsKt.retrieveIsDocked(communalAutoOpenInteractor2.dockManager));
    }
}
