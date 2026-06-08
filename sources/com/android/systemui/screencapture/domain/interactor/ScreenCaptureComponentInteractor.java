package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractList.IteratorImpl;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureComponentInteractor {
    public final DaggerReferenceGlobalRootComponent.ScreenCaptureComponentBuilder componentBuilder;
    public final CoroutineContext dispatcherContext;
    public final ScreenCaptureComponentRepository repository;
    public final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    public final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CapturingContext {
        public boolean isCapturing;
        public ScreenCaptureUiState uiState;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CapturingContext)) {
                return false;
            }
            CapturingContext capturingContext = (CapturingContext) obj;
            return Intrinsics.areEqual(this.uiState, capturingContext.uiState) && this.isCapturing == capturingContext.isCapturing;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isCapturing) + (this.uiState.hashCode() * 31);
        }

        public final String toString() {
            return "CapturingContext(uiState=" + this.uiState + ", isCapturing=" + this.isCapturing + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor$initialize$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor$initialize$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ScreenCaptureType $type;
            int label;
            final /* synthetic */ ScreenCaptureComponentInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureType screenCaptureType, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureComponentInteractor;
                this.$type = screenCaptureType;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$type, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Flow flowFlowOf;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                int i2 = 1;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                ScreenCaptureComponentInteractor screenCaptureComponentInteractor = this.this$0;
                ScreenCaptureType screenCaptureType = this.$type;
                this.label = 1;
                FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(new ReadonlyStateFlow(screenCaptureComponentInteractor.screenCaptureUiInteractor.repository.obtainState(screenCaptureType)), new ScreenCaptureComponentInteractor$initializeForType$2(screenCaptureComponentInteractor, screenCaptureType, null));
                int iOrdinal = screenCaptureType.ordinal();
                if (iOrdinal == 0) {
                    flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
                } else if (iOrdinal == 1) {
                    StateFlow stateFlow = screenCaptureComponentInteractor.screenRecordingServiceInteractor.status;
                    ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1 screenCaptureComponentInteractor$initializeForType$$inlined$map$1 = new ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1(i2);
                    screenCaptureComponentInteractor$initializeForType$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                    VarHandle.storeStoreFence();
                    flowFlowOf = screenCaptureComponentInteractor$initializeForType$$inlined$map$1;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
                }
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, flowFlowOf, new ScreenCaptureComponentInteractor$initializeForType$3(3, null));
                ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1 screenCaptureComponentInteractor$initializeForType$$inlined$map$12 = new ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1(0);
                screenCaptureComponentInteractor$initializeForType$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(screenCaptureComponentInteractor$initializeForType$$inlined$map$12);
                ScreenCaptureComponentInteractor$initializeForType$5 screenCaptureComponentInteractor$initializeForType$5 = new ScreenCaptureComponentInteractor$initializeForType$5();
                screenCaptureComponentInteractor$initializeForType$5.this$0 = screenCaptureComponentInteractor;
                screenCaptureComponentInteractor$initializeForType$5.$type = screenCaptureType;
                VarHandle.storeStoreFence();
                Object objCollect = flowDistinctUntilChanged.collect(screenCaptureComponentInteractor$initializeForType$5, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ScreenCaptureComponentInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AbstractList abstractList = (AbstractList) ScreenCaptureType.$ENTRIES;
            abstractList.getClass();
            AbstractList.IteratorImpl iteratorImpl = abstractList.new IteratorImpl();
            while (iteratorImpl.hasNext()) {
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(ScreenCaptureComponentInteractor.this, (ScreenCaptureType) iteratorImpl.next(), null), 3);
            }
            return Unit.INSTANCE;
        }
    }

    public ScreenCaptureComponentInteractor(CoroutineContext coroutineContext, ScreenCaptureComponentRepository screenCaptureComponentRepository, DaggerReferenceGlobalRootComponent.ScreenCaptureComponentBuilder screenCaptureComponentBuilder, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor) {
        this.dispatcherContext = coroutineContext;
        this.repository = screenCaptureComponentRepository;
        this.componentBuilder = screenCaptureComponentBuilder;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
    }

    public final Object initialize(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
