package com.android.systemui.lowlight.data.repository;

import android.content.res.Resources;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightSettingsRepositoryImpl {
    public Lazy allowLowLightBehaviorWhenLocked$delegate;
    public CoroutineDispatcher bgDispatcher;
    public Lazy lowLightDisplayBehaviorDefault$delegate;
    public Lazy lowLightDisplayBehaviorEnabledDefault$delegate;
    public Resources resources;
    public UserAwareSecureSettingsRepository secureSettingsRepository;

    /* JADX INFO: renamed from: com.android.systemui.lowlight.data.repository.LowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = LowLightSettingsRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return FlowKt.flowOf(LowLightDisplayBehavior.NONE);
            }
            LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl = LowLightSettingsRepositoryImpl.this;
            Flow flowIntSetting = lowLightSettingsRepositoryImpl.secureSettingsRepository.intSetting(((Number) lowLightSettingsRepositoryImpl.lowLightDisplayBehaviorDefault$delegate.getValue()).intValue(), "low_light_display_behavior");
            LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl2 = LowLightSettingsRepositoryImpl.this;
            LowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1 lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1 = new LowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1();
            lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
            lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1.this$0 = lowLightSettingsRepositoryImpl2;
            VarHandle.storeStoreFence();
            return lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1;
        }
    }

    public final Flow getLowLightDisplayBehavior() {
        Flow flowBoolSetting = this.secureSettingsRepository.boolSetting("low_light_display_behavior_enabled", ((Boolean) this.lowLightDisplayBehaviorEnabledDefault$delegate.getValue()).booleanValue());
        CoroutineDispatcher coroutineDispatcher = this.bgDispatcher;
        return FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(FlowKt.flowOn(flowBoolSetting, coroutineDispatcher), new AnonymousClass1(null)), coroutineDispatcher);
    }
}
