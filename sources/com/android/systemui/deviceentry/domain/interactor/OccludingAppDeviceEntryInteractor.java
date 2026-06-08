package com.android.systemui.deviceentry.domain.interactor;

import android.content.Context;
import android.content.Intent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OccludingAppDeviceEntryInteractor {
    public final Context context;
    public final OccludingAppDeviceEntryInteractor$special$$inlined$map$2 fingerprintLockoutEvents;
    public final OccludingAppDeviceEntryInteractor$special$$inlined$map$2 fingerprintUnlockSuccessEvents;
    public final Flow keyguardOccludedByApp;
    public final ChannelFlowTransformLatest message;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardInteractor $keyguardInteractor;
        final /* synthetic */ PowerInteractor $powerInteractor;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01171 implements FlowCollector {
            public /* synthetic */ KeyguardInteractor $keyguardInteractor;
            public /* synthetic */ PowerInteractor $powerInteractor;
            public /* synthetic */ OccludingAppDeviceEntryInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) this.$powerInteractor.isInteractive.getValue()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) this.$keyguardInteractor.isDreaming.$$delegate_0.getValue()).booleanValue();
                if (zBooleanValue && !zBooleanValue2) {
                    Context context = this.this$0.context;
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.HOME");
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, Continuation continuation) {
            super(2, continuation);
            this.$powerInteractor = powerInteractor;
            this.$keyguardInteractor = keyguardInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OccludingAppDeviceEntryInteractor.this.new AnonymousClass1(this.$powerInteractor, this.$keyguardInteractor, continuation);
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
                OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor = OccludingAppDeviceEntryInteractor.this;
                OccludingAppDeviceEntryInteractor$special$$inlined$map$2 occludingAppDeviceEntryInteractor$special$$inlined$map$2 = occludingAppDeviceEntryInteractor.fingerprintUnlockSuccessEvents;
                PowerInteractor powerInteractor = this.$powerInteractor;
                KeyguardInteractor keyguardInteractor = this.$keyguardInteractor;
                C01171 c01171 = new C01171();
                c01171.$powerInteractor = powerInteractor;
                c01171.$keyguardInteractor = keyguardInteractor;
                c01171.this$0 = occludingAppDeviceEntryInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (occludingAppDeviceEntryInteractor$special$$inlined$map$2.collect(c01171, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityStarter $activityStarter;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ ActivityStarter $activityStarter;
            public /* synthetic */ OccludingAppDeviceEntryInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01181 implements ActivityStarter.OnDismissAction {
                public /* synthetic */ OccludingAppDeviceEntryInteractor this$0;

                @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
                public final boolean onDismiss() {
                    Context context = this.this$0.context;
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.HOME");
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                    return false;
                }

                @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
                public final boolean willRunAnimationOnKeyguard() {
                    return false;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ActivityStarter activityStarter = this.$activityStarter;
                OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor = this.this$0;
                C01181 c01181 = new C01181();
                c01181.this$0 = occludingAppDeviceEntryInteractor;
                VarHandle.storeStoreFence();
                activityStarter.dismissKeyguardThenExecute(c01181, null, false);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ActivityStarter activityStarter, Continuation continuation) {
            super(2, continuation);
            this.$activityStarter = activityStarter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OccludingAppDeviceEntryInteractor.this.new AnonymousClass2(this.$activityStarter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor = OccludingAppDeviceEntryInteractor.this;
                OccludingAppDeviceEntryInteractor$special$$inlined$map$2 occludingAppDeviceEntryInteractor$special$$inlined$map$2 = occludingAppDeviceEntryInteractor.fingerprintLockoutEvents;
                ActivityStarter activityStarter = this.$activityStarter;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$activityStarter = activityStarter;
                anonymousClass1.this$0 = occludingAppDeviceEntryInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (occludingAppDeviceEntryInteractor$special$$inlined$map$2.collect(anonymousClass1, this) == coroutineSingletons) {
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

    public OccludingAppDeviceEntryInteractor(BiometricMessageInteractor biometricMessageInteractor, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, KeyguardInteractor keyguardInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, CoroutineScope coroutineScope, Context context, ActivityStarter activityStarter, PowerInteractor powerInteractor, CommunalSceneInteractor communalSceneInteractor) {
        this.context = context;
        Flow[] flowArr = {keyguardInteractor.isKeyguardOccluded, keyguardInteractor.isKeyguardShowing, primaryBouncerInteractor.isShowing, alternateBouncerInteractor.isVisible, keyguardInteractor.isDozing, communalSceneInteractor.isIdleOnCommunal};
        int i = 1;
        OccludingAppDeviceEntryInteractor$special$$inlined$map$2 occludingAppDeviceEntryInteractor$special$$inlined$map$2 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$2(i);
        occludingAppDeviceEntryInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(occludingAppDeviceEntryInteractor$special$$inlined$map$2);
        this.keyguardOccludedByApp = flowDistinctUntilChanged;
        DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = (DeviceEntryFingerprintAuthRepositoryImpl) deviceEntryFingerprintAuthRepository;
        Flow authenticationStatus = deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus();
        EmptyFlow emptyFlow = EmptyFlow.INSTANCE;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(flowDistinctUntilChanged, new OccludingAppDeviceEntryInteractor$ifKeyguardOccludedByApp$$inlined$flatMapLatest$1(null, authenticationStatus, emptyFlow));
        int i2 = 0;
        OccludingAppDeviceEntryInteractor$special$$inlined$filter$1 occludingAppDeviceEntryInteractor$special$$inlined$filter$1 = new OccludingAppDeviceEntryInteractor$special$$inlined$filter$1(i2);
        occludingAppDeviceEntryInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        OccludingAppDeviceEntryInteractor$special$$inlined$map$2 occludingAppDeviceEntryInteractor$special$$inlined$map$22 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$2(i2);
        occludingAppDeviceEntryInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = occludingAppDeviceEntryInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.fingerprintUnlockSuccessEvents = occludingAppDeviceEntryInteractor$special$$inlined$map$22;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(flowDistinctUntilChanged, new OccludingAppDeviceEntryInteractor$ifKeyguardOccludedByApp$$inlined$flatMapLatest$1(null, deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus(), emptyFlow));
        OccludingAppDeviceEntryInteractor$special$$inlined$filter$1 occludingAppDeviceEntryInteractor$special$$inlined$filter$12 = new OccludingAppDeviceEntryInteractor$special$$inlined$filter$1(i);
        occludingAppDeviceEntryInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest2;
        VarHandle.storeStoreFence();
        OccludingAppDeviceEntryInteractor$special$$inlined$map$2 occludingAppDeviceEntryInteractor$special$$inlined$map$23 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$2(3);
        occludingAppDeviceEntryInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = occludingAppDeviceEntryInteractor$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.fingerprintLockoutEvents = occludingAppDeviceEntryInteractor$special$$inlined$map$23;
        ChannelLimitedFlowMerge channelLimitedFlowMerge = biometricMessageInteractor.fingerprintMessage;
        OccludingAppDeviceEntryInteractor$special$$inlined$map$2 occludingAppDeviceEntryInteractor$special$$inlined$map$24 = new OccludingAppDeviceEntryInteractor$special$$inlined$map$2(2);
        occludingAppDeviceEntryInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = channelLimitedFlowMerge;
        VarHandle.storeStoreFence();
        this.message = FlowKt.transformLatest(flowDistinctUntilChanged, new OccludingAppDeviceEntryInteractor$ifKeyguardOccludedByApp$$inlined$flatMapLatest$1(null, occludingAppDeviceEntryInteractor$special$$inlined$map$24, FlowKt.flowOf(null)));
        if (context.getResources().getBoolean(R.bool.config_goToHomeFromOccludedApps)) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(powerInteractor, keyguardInteractor, null), 7);
        }
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(activityStarter, null), 7);
    }
}
