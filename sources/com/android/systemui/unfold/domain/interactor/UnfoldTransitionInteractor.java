package com.android.systemui.unfold.domain.interactor;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.unfold.data.repository.UnfoldTransitionRepositoryImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionInteractor {
    public final ConfigurationInteractor configurationInteractor;
    public final UnfoldTransitionRepositoryImpl repository;
    public final Flow unfoldProgress;
    public final Flow unfoldTransitionStatus;

    /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor$unfoldTranslationX$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        final /* synthetic */ boolean $isOnStartSide;
        /* synthetic */ float F$0;
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(4, continuation);
            this.$isOnStartSide = z;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            float fFloatValue = ((Number) obj).floatValue();
            int iIntValue = ((Number) obj2).intValue();
            int iIntValue2 = ((Number) obj3).intValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$isOnStartSide, (Continuation) obj4);
            anonymousClass2.F$0 = fFloatValue;
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.I$1 = iIntValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            int i = this.I$0;
            int i2 = this.I$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Float((1 - f) * i * (this.$isOnStartSide ? 1 : -1) * i2);
        }
    }

    public UnfoldTransitionInteractor(UnfoldTransitionRepositoryImpl unfoldTransitionRepositoryImpl, ConfigurationInteractor configurationInteractor) {
        this.repository = unfoldTransitionRepositoryImpl;
        this.configurationInteractor = configurationInteractor;
        this.unfoldTransitionStatus = unfoldTransitionRepositoryImpl.getTransitionStatus();
        Flow transitionStatus = unfoldTransitionRepositoryImpl.getTransitionStatus();
        UnfoldTransitionInteractor$special$$inlined$map$1 unfoldTransitionInteractor$special$$inlined$map$1 = new UnfoldTransitionInteractor$special$$inlined$map$1(0);
        unfoldTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionStatus;
        VarHandle.storeStoreFence();
        this.unfoldProgress = FlowKt.distinctUntilChanged(FlowKt.onStart(unfoldTransitionInteractor$special$$inlined$map$1, new UnfoldTransitionInteractor$unfoldProgress$2(2, null)));
    }

    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 unfoldTranslationX(boolean z) {
        ConfigurationInteractorImpl configurationInteractorImpl = (ConfigurationInteractorImpl) this.configurationInteractor;
        ChannelFlowTransformLatest channelFlowTransformLatestDimensionPixelSize = configurationInteractorImpl.dimensionPixelSize(R.dimen.notification_side_paddings);
        Flow flow = configurationInteractorImpl.layoutDirection;
        UnfoldTransitionInteractor$special$$inlined$map$1 unfoldTransitionInteractor$special$$inlined$map$1 = new UnfoldTransitionInteractor$special$$inlined$map$1(1);
        unfoldTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return FlowKt.combine(this.unfoldProgress, channelFlowTransformLatestDimensionPixelSize, unfoldTransitionInteractor$special$$inlined$map$1, new AnonymousClass2(z, null));
    }
}
