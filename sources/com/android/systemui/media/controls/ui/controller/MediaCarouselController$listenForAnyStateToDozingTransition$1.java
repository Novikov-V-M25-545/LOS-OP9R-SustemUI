package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaCarouselController$listenForAnyStateToDozingTransition$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaCarouselController this$0;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$listenForAnyStateToDozingTransition$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaCarouselController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    MediaCarouselController mediaCarouselController = this.this$0;
                    if (!mediaCarouselController.allowMediaPlayerOnLockScreen) {
                        mediaCarouselController.updateHostVisibility.invoke();
                    }
                    break;
                case 1:
                    ((Boolean) obj).getClass();
                    MediaCarouselController mediaCarouselController2 = this.this$0;
                    mediaCarouselController2.mediaCarousel.setVisibility(0);
                    mediaCarouselController2.updateHostVisibility.invoke();
                    break;
                default:
                    MediaCarouselController mediaCarouselController3 = this.this$0;
                    if (!mediaCarouselController3.allowMediaPlayerOnLockScreen) {
                        mediaCarouselController3.updateHostVisibility.invoke();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCarouselController$listenForAnyStateToDozingTransition$1(MediaCarouselController mediaCarouselController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaCarouselController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaCarouselController$listenForAnyStateToDozingTransition$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaCarouselController$listenForAnyStateToDozingTransition$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.keyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, KeyguardState.DOZING, 1));
        MediaCarouselController mediaCarouselController = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = mediaCarouselController;
        VarHandle.storeStoreFence();
        this.label = 1;
        MediaCarouselController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2 mediaCarouselController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2 = new MediaCarouselController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2();
        mediaCarouselController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass2;
        VarHandle.storeStoreFence();
        Object objCollect = flowTransition.collect(mediaCarouselController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
