package com.android.systemui.statusbar.policy;

import com.android.systemui.CoreStartable;
import com.android.systemui.supervision.data.model.SupervisionModel;
import com.android.systemui.supervision.data.repository.SupervisionRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecurityControllerStartable implements CoreStartable {
    public final CoroutineScope scope;
    public final SecurityController securityController;
    public final SupervisionRepositoryImpl supervisionRepository;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.SecurityControllerStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.SecurityControllerStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04521 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SecurityControllerStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04521(SecurityControllerStartable securityControllerStartable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = securityControllerStartable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04521 c04521 = new C04521(this.this$0, continuation);
                c04521.L$0 = obj;
                return c04521;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C04521 c04521 = (C04521) create((SupervisionModel) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c04521.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SupervisionModel supervisionModel = (SupervisionModel) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((SecurityControllerImpl) this.this$0.securityController).mSupervisionModel = supervisionModel;
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SecurityControllerStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecurityControllerStartable securityControllerStartable = SecurityControllerStartable.this;
                Flow flow = securityControllerStartable.supervisionRepository.supervision;
                C04521 c04521 = new C04521(securityControllerStartable, null);
                this.label = 1;
                if (FlowKt.collectLatest(flow, c04521, this) == coroutineSingletons) {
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

    public SecurityControllerStartable(SecurityController securityController, SupervisionRepositoryImpl supervisionRepositoryImpl, CoroutineScope coroutineScope) {
        this.securityController = securityController;
        this.supervisionRepository = supervisionRepositoryImpl;
        this.scope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
