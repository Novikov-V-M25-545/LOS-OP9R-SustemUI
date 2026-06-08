package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.util.settings.SettingsProxyExt;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaPipelineRepository$listenForLockscreenSettingChanges$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaPipelineRepository this$0;

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.data.repository.MediaPipelineRepository$listenForLockscreenSettingChanges$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.data.repository.MediaPipelineRepository$listenForLockscreenSettingChanges$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ MediaPipelineRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MediaPipelineRepository mediaPipelineRepository, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mediaPipelineRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.this$0.mutableAllowMediaPlayerOnLockscreen, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPipelineRepository$listenForLockscreenSettingChanges$1(MediaPipelineRepository mediaPipelineRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaPipelineRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaPipelineRepository$listenForLockscreenSettingChanges$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaPipelineRepository$listenForLockscreenSettingChanges$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(this.this$0.secureSettings, -1, "media_controls_lock_screen"), new AnonymousClass1(2, null));
            MediaPipelineRepository mediaPipelineRepository = this.this$0;
            MediaPipelineRepository$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1 mediaPipelineRepository$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1 = new MediaPipelineRepository$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1();
            mediaPipelineRepository$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
            mediaPipelineRepository$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1.this$0 = mediaPipelineRepository;
            VarHandle.storeStoreFence();
            Flow flowFlowOn = FlowKt.flowOn(FlowKt.distinctUntilChanged(mediaPipelineRepository$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1), this.this$0.backgroundDispatcher);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowFlowOn, anonymousClass3, this) == coroutineSingletons) {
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
