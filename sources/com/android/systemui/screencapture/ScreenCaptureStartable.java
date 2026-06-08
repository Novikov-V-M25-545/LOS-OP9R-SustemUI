package com.android.systemui.screencapture;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.data.repository.ComponentContext;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractList.IteratorImpl;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureStartable implements CoreStartable {
    public final CoroutineScope appScope;
    public final DisplayRepositoryImpl displayRepository;
    public final FocusedDisplayRepository focusedDisplayRepository;
    public final ScreenCaptureComponentInteractor screenCaptureComponentInteractor;
    public final ScreenCaptureUiInteractor screenCaptureUiInteractor;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.ScreenCaptureStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureStartable.this.new AnonymousClass1(continuation);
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
                ScreenCaptureComponentInteractor screenCaptureComponentInteractor = ScreenCaptureStartable.this.screenCaptureComponentInteractor;
                this.label = 1;
                if (screenCaptureComponentInteractor.initialize(this) == coroutineSingletons) {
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

    public ScreenCaptureStartable(CoroutineScope coroutineScope, ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureUiInteractor screenCaptureUiInteractor, FocusedDisplayRepository focusedDisplayRepository, DisplayRepositoryImpl displayRepositoryImpl) {
        this.appScope = coroutineScope;
        this.screenCaptureComponentInteractor = screenCaptureComponentInteractor;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.focusedDisplayRepository = focusedDisplayRepository;
        this.displayRepository = displayRepositoryImpl;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        CoroutineScope coroutineScope = this.appScope;
        BuildersKt.launch$default(coroutineScope, null, null, anonymousClass1, 3);
        AbstractList abstractList = (AbstractList) ScreenCaptureType.$ENTRIES;
        abstractList.getClass();
        AbstractList.IteratorImpl iteratorImpl = abstractList.new IteratorImpl();
        while (iteratorImpl.hasNext()) {
            ScreenCaptureType screenCaptureType = (ScreenCaptureType) iteratorImpl.next();
            FlowKt.launchIn(FlowKt.flowCombine(new ReadonlyStateFlow(this.screenCaptureUiInteractor.repository.obtainState(screenCaptureType)), FlowKt.filterNotNull(FlowExtKt.traceAs("ScreenCaptureComponent_" + screenCaptureType, (StateFlow) new ReadonlyStateFlow(((ComponentContext) MapsKt.getValue(this.screenCaptureComponentInteractor.repository.components, screenCaptureType)).state))), new ScreenCaptureStartable$observeUiState$1(this, screenCaptureType, null)), coroutineScope);
        }
    }
}
