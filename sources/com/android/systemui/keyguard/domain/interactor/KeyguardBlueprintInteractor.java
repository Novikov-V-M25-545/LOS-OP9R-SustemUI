package com.android.systemui.keyguard.domain.interactor;

import android.os.Handler;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.keyguard.data.repository.KeyguardBlueprintRepository;
import com.android.systemui.keyguard.data.repository.KeyguardBlueprintRepository$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.data.repository.KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBlueprintInteractor implements CoreStartable {
    public final CoroutineScope applicationScope;
    public final StateFlowImpl blueprint;
    public final KeyguardBlueprintInteractor$special$$inlined$map$1 blueprintId;
    public final ConfigurationInteractor configurationInteractor;
    public final FingerprintPropertyInteractor fingerprintPropertyInteractor;
    public final KeyguardBlueprintRepository keyguardBlueprintRepository;
    public final SharedFlowImpl refreshTransition;
    public final SmartspaceSection smartspaceSection;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01471 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyguardBlueprintInteractor this$0;

            public /* synthetic */ C01471(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.keyguardBlueprintRepository.applyBlueprint((String) obj);
                        break;
                    default:
                        ((Boolean) obj).getClass();
                        this.this$0.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBlueprintInteractor.this.new AnonymousClass1(continuation);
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
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = KeyguardBlueprintInteractor.this;
                KeyguardBlueprintInteractor$special$$inlined$map$1 keyguardBlueprintInteractor$special$$inlined$map$1 = keyguardBlueprintInteractor.blueprintId;
                C01471 c01471 = new C01471(0);
                c01471.this$0 = keyguardBlueprintInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (keyguardBlueprintInteractor$special$$inlined$map$1.collect(c01471, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBlueprintInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = KeyguardBlueprintInteractor.this;
                Flow flow = keyguardBlueprintInteractor.fingerprintPropertyInteractor.propertiesInitialized;
                AnonymousClass1.C01471 c01471 = new AnonymousClass1.C01471(i2);
                c01471.this$0 = keyguardBlueprintInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                KeyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2 keyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2 = new KeyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2();
                keyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c01471;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(keyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objCollect = unit;
                }
                if (objCollect == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ IntraBlueprintTransition.Config $refreshConfig;
            public /* synthetic */ KeyguardBlueprintInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.refreshBlueprint(this.$refreshConfig);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBlueprintInteractor.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IntraBlueprintTransition.Config config = new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.NoTransition, Collections.singletonList(KeyguardBlueprintInteractor.this.smartspaceSection), 6);
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = KeyguardBlueprintInteractor.this;
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) keyguardBlueprintInteractor.configurationInteractor).onAnyConfigurationChange;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = keyguardBlueprintInteractor;
                anonymousClass1.$refreshConfig = config;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

    public KeyguardBlueprintInteractor(KeyguardBlueprintRepository keyguardBlueprintRepository, CoroutineScope coroutineScope, ShadeModeInteractorImpl shadeModeInteractorImpl, ConfigurationInteractor configurationInteractor, FingerprintPropertyInteractor fingerprintPropertyInteractor, SmartspaceSection smartspaceSection) {
        this.keyguardBlueprintRepository = keyguardBlueprintRepository;
        this.applicationScope = coroutineScope;
        this.configurationInteractor = configurationInteractor;
        this.fingerprintPropertyInteractor = fingerprintPropertyInteractor;
        this.smartspaceSection = smartspaceSection;
        this.blueprint = keyguardBlueprintRepository.blueprint;
        this.refreshTransition = keyguardBlueprintRepository.refreshTransition;
        ReadonlyStateFlow readonlyStateFlow = shadeModeInteractorImpl.shadeMode;
        KeyguardBlueprintInteractor$special$$inlined$map$1 keyguardBlueprintInteractor$special$$inlined$map$1 = new KeyguardBlueprintInteractor$special$$inlined$map$1();
        keyguardBlueprintInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.blueprintId = keyguardBlueprintInteractor$special$$inlined$map$1;
    }

    public final void refreshBlueprint(IntraBlueprintTransition.Type type) {
        refreshBlueprint(new IntraBlueprintTransition.Config(type, null, 14));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass2(null), 7);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass3(null), 7);
    }

    public final void refreshBlueprint(IntraBlueprintTransition.Config config) {
        IntraBlueprintTransition.Type type;
        KeyguardBlueprintRepository keyguardBlueprintRepository = this.keyguardBlueprintRepository;
        keyguardBlueprintRepository.f35assert.getClass();
        Assert.isMainThread();
        IntraBlueprintTransition.Config config2 = keyguardBlueprintRepository.targetTransitionConfig;
        if (((config2 == null || (type = config2.type) == null) ? ConstraintSet.Layout.UNSET_GONE_MARGIN : type.getPriority()) >= config.type.getPriority()) {
            Logger logger = keyguardBlueprintRepository.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new KeyguardBlueprintRepository$$ExternalSyntheticLambda0(1), null);
            logMessageObtain.setStr1(String.valueOf(config));
            logger.getBuffer().commit(logMessageObtain);
            return;
        }
        if (keyguardBlueprintRepository.targetTransitionConfig == null) {
            Handler handler = keyguardBlueprintRepository.handler;
            KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1 keyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1 = new KeyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1();
            keyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1.this$0 = keyguardBlueprintRepository;
            VarHandle.storeStoreFence();
            handler.post(keyguardBlueprintRepository$refreshBlueprint$scheduleCallback$1);
        }
        keyguardBlueprintRepository.targetTransitionConfig = config;
    }
}
