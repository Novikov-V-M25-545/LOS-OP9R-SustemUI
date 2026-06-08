package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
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

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromDreamingTransitionInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromDreamingTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    DozeStateModel dozeStateModel = ((DozeTransitionModel) obj).to;
                    if (dozeStateModel == DozeStateModel.DOZE) {
                        Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.DOZING, null, null, null, continuation, 14);
                        if (objStartTransitionTo$default == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        }
                    } else if (dozeStateModel == DozeStateModel.DOZE_AOD && (r8 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.AOD, null, null, null, continuation, 14)) == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    }
                    break;
                case 1:
                    ((Boolean) obj).getClass();
                    Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.ALTERNATE_BOUNCER, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    break;
                case 2:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    FromDreamingTransitionInteractor fromDreamingTransitionInteractor = this.this$0;
                    if (zBooleanValue && fromDreamingTransitionInteractor.dreamManager.canStartDreaming(false)) {
                        CommunalSceneInteractor.snapToScene$default(fromDreamingTransitionInteractor.communalSceneInteractor, CommunalScenes.Communal, "from dreaming to hub", null, 12);
                    }
                    break;
                case 3:
                    Object objStartTransitionTo$default3 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.GONE, null, null, null, continuation, 14);
                    if (objStartTransitionTo$default3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    break;
                case 4:
                    Pair pair = (Pair) obj;
                    boolean zBooleanValue2 = ((Boolean) pair.component1()).booleanValue();
                    ((Boolean) pair.component2()).getClass();
                    FromDreamingTransitionInteractor fromDreamingTransitionInteractor2 = this.this$0;
                    if (((Boolean) fromDreamingTransitionInteractor2.keyguardInteractor.isKeyguardDismissible.getValue()).booleanValue() && !((Boolean) fromDreamingTransitionInteractor2.keyguardInteractor.isKeyguardShowing.getValue()).booleanValue()) {
                        Object objStartTransitionTo$default4 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.GONE, null, null, "No longer dreaming; dismissable", continuation, 6);
                        if (objStartTransitionTo$default4 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        }
                    } else if (zBooleanValue2) {
                        Object objStartTransitionTo$default5 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.OCCLUDED, null, null, "Occluded but no longer dreaming", continuation, 6);
                        if (objStartTransitionTo$default5 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        }
                    } else {
                        Object objStartTransitionTo$default6 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.LOCKSCREEN, null, null, "No longer dreaming", continuation, 6);
                        if (objStartTransitionTo$default6 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        }
                    }
                    break;
                default:
                    boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                    TransitionStep transitionStep = (TransitionStep) this.this$0.transitionInteractor.startedKeyguardTransitionStep.getValue();
                    if (!zBooleanValue3 || transitionStep.to != KeyguardState.DREAMING || (r8 = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.PRIMARY_BOUNCER, null, null, null, continuation, 14)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1(FromDreamingTransitionInteractor fromDreamingTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromDreamingTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromDreamingTransitionInteractor fromDreamingTransitionInteractor = this.this$0;
            TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1FilterRelevantKeyguardState = fromDreamingTransitionInteractor.filterRelevantKeyguardState(fromDreamingTransitionInteractor.keyguardInteractor.dozeTransitionModel);
            FromDreamingTransitionInteractor fromDreamingTransitionInteractor2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = fromDreamingTransitionInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1FilterRelevantKeyguardState.collect(anonymousClass1, this) == coroutineSingletons) {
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
