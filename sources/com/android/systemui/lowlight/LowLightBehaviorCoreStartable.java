package com.android.systemui.lowlight;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.dreams.domain.interactor.DreamSettingsInteractor;
import com.android.systemui.dreams.domain.interactor.DreamSettingsInteractor$special$$inlined$map$1;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lowlight.domain.interactor.AmbientLowLightMonitorInteractor;
import com.android.systemui.lowlight.domain.interactor.LowLightInteractor;
import com.android.systemui.lowlight.domain.interactor.LowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1;
import com.android.systemui.lowlight.domain.interactor.LowLightSettingsInteractor;
import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import com.android.systemui.lowlight.shared.model.ScreenState;
import com.android.systemui.lowlight.shell.LowLightBehaviorShellCommand;
import com.android.systemui.lowlight.shell.LowLightBehaviorShellCommand$$ExternalSyntheticLambda0;
import com.android.systemui.lowlight.shell.LowLightShellCommand;
import com.android.systemui.lowlight.shell.LowLightShellCommand$$ExternalSyntheticLambda0;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.BooleanFlowOperators$not$$inlined$map$1;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightBehaviorCoreStartable implements CoreStartable {
    public final Flow activeLowLightAction;
    public final LowLightBehaviorCoreStartable$special$$inlined$map$2 anyDoze;
    public final DreamSettingsInteractor dreamSettingsInteractor;
    public final LowLightBehaviorCoreStartable$special$$inlined$map$1 forcedLowLightAction;
    public final Flow isDeviceIdleAndNotDozing;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isLowLight;
    public final Flow isPluggedIn;
    public final Flow isScreenOn;
    public final LowLightBehaviorShellCommand lowLightBehaviorShellCommand;
    public final LowLightInteractor lowLightInteractor;
    public final LowLightSettingsInteractor lowLightSettingsInteractor;
    public final LowLightShellCommand lowLightShellCommand;
    public final CoroutineScope scope;
    public final UiEventLogger uiEventLogger;
    public final UserLockedInteractor userLockedInteractor;

    /* JADX INFO: renamed from: com.android.systemui.lowlight.LowLightBehaviorCoreStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.lowlight.LowLightBehaviorCoreStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02501 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LowLightBehaviorCoreStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02501(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = lowLightBehaviorCoreStartable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02501 c02501 = new C02501(this.this$0, continuation);
                c02501.L$0 = obj;
                return c02501;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02501) create((LowLightActionEntry) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                LowLightActionEntry lowLightActionEntry = (LowLightActionEntry) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (lowLightActionEntry == null) {
                    return FlowKt.flowOf(null);
                }
                LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable = this.this$0;
                LowLightDisplayBehavior lowLightDisplayBehavior = lowLightActionEntry.behavior;
                DreamSettingsInteractor$special$$inlined$map$1 dreamSettingsInteractor$special$$inlined$map$1 = lowLightBehaviorCoreStartable.dreamSettingsInteractor.dreamingEnabled;
                Flow flow = lowLightBehaviorCoreStartable.isPluggedIn;
                Flow flow2 = lowLightBehaviorCoreStartable.isScreenOn;
                Flow flowAllOf = BooleanFlowOperators.allOf(flow2, lowLightBehaviorCoreStartable.isDeviceIdleAndNotDozing);
                BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1Not = BooleanFlowOperators.not(flow2);
                ScreenState[] screenStateArr = ScreenState.$VALUES;
                int i = 1;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(BooleanFlowOperators.allOf(dreamSettingsInteractor$special$$inlined$map$1, flow, BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{flowAllOf, BooleanFlowOperators.allOf(booleanFlowOperators$not$$inlined$map$1Not, FlowKt.flowOf(Boolean.valueOf(lowLightDisplayBehavior == LowLightDisplayBehavior.SCREEN_OFF)))}))), new LowLightBehaviorCoreStartable$shouldTrackLowLight$1(lowLightBehaviorCoreStartable, null)));
                LowLightBehaviorCoreStartable$special$$inlined$map$1 lowLightBehaviorCoreStartable$special$$inlined$map$1 = new LowLightBehaviorCoreStartable$special$$inlined$map$1(i);
                lowLightBehaviorCoreStartable$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
                lowLightBehaviorCoreStartable$special$$inlined$map$1.this$0 = lowLightActionEntry;
                VarHandle.storeStoreFence();
                return lowLightBehaviorCoreStartable$special$$inlined$map$1;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.lowlight.LowLightBehaviorCoreStartable$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((ExclusiveActivatable) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ExclusiveActivatable exclusiveActivatable = (ExclusiveActivatable) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                if (exclusiveActivatable == null) {
                    return Unit.INSTANCE;
                }
                this.L$0 = null;
                this.label = 1;
                exclusiveActivatable.activate(this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LowLightBehaviorCoreStartable.this.new AnonymousClass1(continuation);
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
                LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable = LowLightBehaviorCoreStartable.this;
                Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(lowLightBehaviorCoreStartable.activeLowLightAction, new C02501(lowLightBehaviorCoreStartable, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowFlatMapLatestConflated, anonymousClass2, this) == coroutineSingletons) {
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

    public LowLightBehaviorCoreStartable(DreamSettingsInteractor dreamSettingsInteractor, DisplayStateInteractor displayStateInteractor, LowLightInteractor lowLightInteractor, LowLightSettingsInteractor lowLightSettingsInteractor, CoroutineScope coroutineScope, UserLockedInteractor userLockedInteractor, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, AmbientLowLightMonitorInteractor ambientLowLightMonitorInteractor, UiEventLogger uiEventLogger, LowLightBehaviorShellCommand lowLightBehaviorShellCommand, LowLightShellCommand lowLightShellCommand, BatteryInteractor batteryInteractor) {
        this.dreamSettingsInteractor = dreamSettingsInteractor;
        this.lowLightInteractor = lowLightInteractor;
        this.lowLightSettingsInteractor = lowLightSettingsInteractor;
        this.scope = coroutineScope;
        this.userLockedInteractor = userLockedInteractor;
        this.uiEventLogger = uiEventLogger;
        this.lowLightBehaviorShellCommand = lowLightBehaviorShellCommand;
        this.lowLightShellCommand = lowLightShellCommand;
        this.isScreenOn = FlowKt.distinctUntilChanged(BooleanFlowOperators.not(((DisplayStateInteractorImpl) displayStateInteractor).isDefaultDisplayOff));
        this.isPluggedIn = FlowKt.distinctUntilChanged(batteryInteractor.isPluggedIn);
        this.isLowLight = FlowKt.flowCombine(lowLightShellCommand.forcedLowLight, LatestConflatedKt.flatMapLatestConflated(ambientLowLightMonitorInteractor.currentMonitor, new LowLightBehaviorCoreStartable$isLowLightFromSensor$1(this, null)), new LowLightBehaviorCoreStartable$isLowLight$1(3, null));
        StateFlowImpl stateFlowImpl = lowLightBehaviorShellCommand.forcedBehavior;
        LowLightBehaviorCoreStartable$special$$inlined$map$1 lowLightBehaviorCoreStartable$special$$inlined$map$1 = new LowLightBehaviorCoreStartable$special$$inlined$map$1(0);
        lowLightBehaviorCoreStartable$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
        lowLightBehaviorCoreStartable$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.forcedLowLightAction = lowLightBehaviorCoreStartable$special$$inlined$map$1;
        Flow flow = lowLightInteractor.lowLightSettingsInteractor.lowLightDisplayBehavior;
        LowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1 lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1 = new LowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1();
        lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1.this$0 = lowLightInteractor;
        VarHandle.storeStoreFence();
        this.activeLowLightAction = FlowKt.distinctUntilChanged(FlowKt.flowCombine(lowLightBehaviorCoreStartable$special$$inlined$map$1, FlowKt.flowOn(lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1, lowLightInteractor.bgDispatcher), new LowLightBehaviorCoreStartable$activeLowLightAction$1(3, null)));
        Flow flow2 = keyguardInteractor.dozeTransitionModel;
        LowLightBehaviorCoreStartable$special$$inlined$map$2 lowLightBehaviorCoreStartable$special$$inlined$map$2 = new LowLightBehaviorCoreStartable$special$$inlined$map$2();
        lowLightBehaviorCoreStartable$special$$inlined$map$2.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        this.anyDoze = lowLightBehaviorCoreStartable$special$$inlined$map$2;
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1Not = BooleanFlowOperators.not(lowLightBehaviorCoreStartable$special$$inlined$map$2);
        ReadonlyStateFlow readonlyStateFlow = keyguardInteractor.isDreaming;
        int i = Duration.$r8$clinit;
        this.isDeviceIdleAndNotDozing = BooleanFlowOperators.allOf(booleanFlowOperators$not$$inlined$map$1Not, BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{FlowKt.debounce(readonlyStateFlow, DelayKt.m2669toDelayMillisLRDsOJo(DurationKt.toDuration(100, DurationUnit.MILLISECONDS))), keyguardInteractor.isKeyguardShowing, powerInteractor.isAsleep})));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        LowLightShellCommand lowLightShellCommand = this.lowLightShellCommand;
        CommandRegistry commandRegistry = lowLightShellCommand.commandRegistry;
        if (!lowLightShellCommand.enabled) {
            lowLightShellCommand.enabled = true;
            LowLightShellCommand$$ExternalSyntheticLambda0 lowLightShellCommand$$ExternalSyntheticLambda0 = new LowLightShellCommand$$ExternalSyntheticLambda0();
            lowLightShellCommand$$ExternalSyntheticLambda0.f$0 = lowLightShellCommand;
            VarHandle.storeStoreFence();
            commandRegistry.registerCommand("low-light", lowLightShellCommand$$ExternalSyntheticLambda0);
        }
        LowLightBehaviorShellCommand lowLightBehaviorShellCommand = this.lowLightBehaviorShellCommand;
        CommandRegistry commandRegistry2 = lowLightBehaviorShellCommand.commandRegistry;
        if (!lowLightBehaviorShellCommand.enabled) {
            lowLightBehaviorShellCommand.enabled = true;
            LowLightBehaviorShellCommand$$ExternalSyntheticLambda0 lowLightBehaviorShellCommand$$ExternalSyntheticLambda0 = new LowLightBehaviorShellCommand$$ExternalSyntheticLambda0();
            lowLightBehaviorShellCommand$$ExternalSyntheticLambda0.f$0 = lowLightBehaviorShellCommand;
            VarHandle.storeStoreFence();
            commandRegistry2.registerCommand("low-light-behavior", lowLightBehaviorShellCommand$$ExternalSyntheticLambda0);
        }
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
