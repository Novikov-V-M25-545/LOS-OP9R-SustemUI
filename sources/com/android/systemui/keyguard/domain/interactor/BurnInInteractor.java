package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.doze.util.BurnInHelperKt;
import com.android.systemui.doze.util.BurnInHelperWrapper;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BurnInInteractor {
    public final BurnInHelperWrapper burnInHelperWrapper;
    public final ConfigurationInteractor configurationInteractor;
    public final Context context;
    public final ReadonlyStateFlow deviceEntryIconXOffset;
    public final ReadonlyStateFlow deviceEntryIconYOffset;
    public final KeyguardInteractor keyguardInteractor;
    public final ReadonlyStateFlow udfpsProgress;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.BurnInInteractor$burnIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            AnonymousClass2 anonymousClass2 = BurnInInteractor.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.I$1 = iIntValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            int i2 = this.I$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BurnInHelperWrapper burnInHelperWrapper = BurnInInteractor.this.burnInHelperWrapper;
            return new BurnInModel(i, i2, 8, BurnInHelperKt.zigzag(System.currentTimeMillis() / 60000.0f, 0.2f, 181.0f) + 0.75f);
        }
    }

    public BurnInInteractor(Context context, BurnInHelperWrapper burnInHelperWrapper, CoroutineScope coroutineScope, ConfigurationInteractor configurationInteractor, KeyguardInteractor keyguardInteractor) {
        this.context = context;
        this.burnInHelperWrapper = burnInHelperWrapper;
        this.configurationInteractor = configurationInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.deviceEntryIconXOffset = FlowKt.stateIn(FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).scaleForResolution, new BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1(R.dimen.udfps_burn_in_offset_x, this, null, true)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        this.deviceEntryIconYOffset = FlowKt.stateIn(FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).scaleForResolution, new BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1(R.dimen.udfps_burn_in_offset_y, this, null, false)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        this.udfpsProgress = FlowKt.stateIn(FlowKt.mapLatest(keyguardInteractor.dozeTimeTick, new BurnInInteractor$udfpsProgress$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Float.valueOf(BurnInHelperKt.zigzag(System.currentTimeMillis() / 60000.0f, 1.0f, 89.0f)));
    }

    public final Flow burnIn(int i) {
        ConfigurationInteractor configurationInteractor = this.configurationInteractor;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange, new BurnInInteractor$burnInOffset$$inlined$flatMapLatest$1(R.dimen.burn_in_prevention_offset_x, this, null, true));
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange, new BurnInInteractor$burnInOffset$$inlined$flatMapLatest$1(i, this, null, false));
        BurnInInteractor$burnIn$$inlined$map$1 burnInInteractor$burnIn$$inlined$map$1 = new BurnInInteractor$burnIn$$inlined$map$1();
        burnInInteractor$burnIn$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest2;
        burnInInteractor$burnIn$$inlined$map$1.this$0 = this;
        burnInInteractor$burnIn$$inlined$map$1.$yDimenResourceId$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowCombine(channelFlowTransformLatestTransformLatest, burnInInteractor$burnIn$$inlined$map$1, new AnonymousClass2(null)));
    }
}
