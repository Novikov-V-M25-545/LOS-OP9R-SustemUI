package com.android.systemui.communal;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.data.repository.CommunalMediaRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalSmartspaceRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalSmartspaceRepositoryImpl$stopListening$1;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalOngoingContentStartable implements CoreStartable {
    public final CoroutineScope bgScope;
    public final CommunalInteractor communalInteractor;
    public final CommunalMediaRepositoryImpl communalMediaRepository;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final CommunalSmartspaceRepositoryImpl communalSmartspaceRepository;
    public final boolean showUmoOnHub;

    /* JADX INFO: renamed from: com.android.systemui.communal.CommunalOngoingContentStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.communal.CommunalOngoingContentStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00971 implements FlowCollector {
            public /* synthetic */ CommunalOngoingContentStartable this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CommunalOngoingContentStartable communalOngoingContentStartable = this.this$0;
                if (zBooleanValue) {
                    if (communalOngoingContentStartable.showUmoOnHub) {
                        CommunalMediaRepositoryImpl communalMediaRepositoryImpl = communalOngoingContentStartable.communalMediaRepository;
                        communalMediaRepositoryImpl.mediaDataManager.addListener(communalMediaRepositoryImpl);
                    }
                    CommunalSmartspaceRepositoryImpl communalSmartspaceRepositoryImpl = communalOngoingContentStartable.communalSmartspaceRepository;
                    Executor executor = communalSmartspaceRepositoryImpl.uiExecutor;
                    CommunalSmartspaceRepositoryImpl$stopListening$1 communalSmartspaceRepositoryImpl$stopListening$1 = new CommunalSmartspaceRepositoryImpl$stopListening$1(1);
                    communalSmartspaceRepositoryImpl$stopListening$1.this$0 = communalSmartspaceRepositoryImpl;
                    VarHandle.storeStoreFence();
                    executor.execute(communalSmartspaceRepositoryImpl$stopListening$1);
                } else {
                    if (communalOngoingContentStartable.showUmoOnHub) {
                        CommunalMediaRepositoryImpl communalMediaRepositoryImpl2 = communalOngoingContentStartable.communalMediaRepository;
                        communalMediaRepositoryImpl2.mediaDataManager.removeListener(communalMediaRepositoryImpl2);
                    }
                    CommunalSmartspaceRepositoryImpl communalSmartspaceRepositoryImpl2 = communalOngoingContentStartable.communalSmartspaceRepository;
                    Executor executor2 = communalSmartspaceRepositoryImpl2.uiExecutor;
                    CommunalSmartspaceRepositoryImpl$stopListening$1 communalSmartspaceRepositoryImpl$stopListening$12 = new CommunalSmartspaceRepositoryImpl$stopListening$1(0);
                    communalSmartspaceRepositoryImpl$stopListening$12.this$0 = communalSmartspaceRepositoryImpl2;
                    VarHandle.storeStoreFence();
                    executor2.execute(communalSmartspaceRepositoryImpl$stopListening$12);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalOngoingContentStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunalOngoingContentStartable communalOngoingContentStartable = CommunalOngoingContentStartable.this;
                ReadonlyStateFlow readonlyStateFlow = communalOngoingContentStartable.communalInteractor.isCommunalEnabled;
                C00971 c00971 = new C00971();
                c00971.this$0 = communalOngoingContentStartable;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c00971, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public CommunalOngoingContentStartable(CoroutineScope coroutineScope, CommunalInteractor communalInteractor, CommunalMediaRepositoryImpl communalMediaRepositoryImpl, CommunalSettingsInteractor communalSettingsInteractor, CommunalSmartspaceRepositoryImpl communalSmartspaceRepositoryImpl, boolean z) {
        this.bgScope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalMediaRepository = communalMediaRepositoryImpl;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSmartspaceRepository = communalSmartspaceRepositoryImpl;
        this.showUmoOnHub = z;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
        }
    }
}
