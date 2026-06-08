package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBlueprintViewBinder {
    public static final KeyguardBlueprintViewBinder INSTANCE = null;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockViewModel $clockViewModel;
        final /* synthetic */ ConstraintLayout $constraintLayout;
        final /* synthetic */ LogBuffer $log;
        final /* synthetic */ Logger $logger;
        final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
        final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01811 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockViewModel $clockViewModel;
            final /* synthetic */ ConstraintLayout $constraintLayout;
            final /* synthetic */ LogBuffer $log;
            final /* synthetic */ Logger $logger;
            final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
            final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01821 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $constraintLayout;
                final /* synthetic */ LogBuffer $log;
                final /* synthetic */ Logger $logger;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01831 implements FlowCollector {
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $constraintLayout;
                    public /* synthetic */ LogBuffer $log;
                    public /* synthetic */ Logger $logger;
                    public /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                    public /* synthetic */ KeyguardBlueprintViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        WithPrev withPrev = (WithPrev) obj;
                        KeyguardBlueprint keyguardBlueprint = (KeyguardBlueprint) withPrev.previousValue;
                        KeyguardBlueprint keyguardBlueprint2 = (KeyguardBlueprint) withPrev.newValue;
                        IntraBlueprintTransition.Config config = IntraBlueprintTransition.Config.DEFAULT;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        IntraBlueprintTransition intraBlueprintTransition = new IntraBlueprintTransition(config, keyguardClockViewModel, this.$log);
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        Logger logger = this.$logger;
                        KeyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0();
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$0 = keyguardBlueprint2;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$1 = constraintLayout;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$2 = keyguardBlueprint;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$3 = config;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$4 = logger;
                        keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$5 = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        keyguardBlueprintViewModel.runTransition(constraintLayout, intraBlueprintTransition, config, keyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01821(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer, ConstraintLayout constraintLayout, Logger logger, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBlueprintViewModel;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$log = logBuffer;
                    this.$constraintLayout = constraintLayout;
                    this.$logger = logger;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01821(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01821) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlowPairwise = FlowKt.pairwise(this.$viewModel.blueprint, null);
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        LogBuffer logBuffer = this.$log;
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        Logger logger = this.$logger;
                        C01831 c01831 = new C01831();
                        c01831.$clockViewModel = keyguardClockViewModel;
                        c01831.$smartspaceViewModel = keyguardSmartspaceViewModel;
                        c01831.$log = logBuffer;
                        c01831.$viewModel = keyguardBlueprintViewModel;
                        c01831.$constraintLayout = constraintLayout;
                        c01831.$logger = logger;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlowPairwise.collect(c01831, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $constraintLayout;
                final /* synthetic */ Logger $logger;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                final /* synthetic */ KeyguardBlueprintViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01841 implements FlowCollector {
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $constraintLayout;
                    public /* synthetic */ Logger $logger;
                    public /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                    public /* synthetic */ KeyguardBlueprintViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        IntraBlueprintTransition.Config configCopy$default;
                        IntraBlueprintTransition.Config config = (IntraBlueprintTransition.Config) obj;
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                        KeyguardBlueprint keyguardBlueprint = (KeyguardBlueprint) keyguardBlueprintViewModel.blueprint.getValue();
                        ConstraintLayout constraintLayout = this.$constraintLayout;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        Logger logger = this.$logger;
                        KeyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0();
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$0 = keyguardBlueprint;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$1 = constraintLayout;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$2 = config;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$3 = logger;
                        keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$4 = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        if (keyguardBlueprintViewModel.keyguardTransitionInteractor.getCurrentState() == KeyguardState.OFF) {
                            IntraBlueprintTransition.Type type = IntraBlueprintTransition.Type.ClockSize;
                            configCopy$default = IntraBlueprintTransition.Config.copy$default(config);
                        } else {
                            configCopy$default = config;
                        }
                        keyguardBlueprintViewModel.runTransition(constraintLayout, new IntraBlueprintTransition(configCopy$default, keyguardClockViewModel, keyguardBlueprintViewModel.blueprintLog), config, keyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Logger logger, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBlueprintViewModel;
                    this.$constraintLayout = constraintLayout;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$logger = logger;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$constraintLayout, this.$clockViewModel, this.$smartspaceViewModel, this.$logger, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                    }
                    ResultKt.throwOnFailure(obj);
                    KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$viewModel;
                    SharedFlowImpl sharedFlowImpl = keyguardBlueprintViewModel.refreshTransition;
                    ConstraintLayout constraintLayout = this.$constraintLayout;
                    KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                    KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                    Logger logger = this.$logger;
                    C01841 c01841 = new C01841();
                    c01841.$viewModel = keyguardBlueprintViewModel;
                    c01841.$constraintLayout = constraintLayout;
                    c01841.$clockViewModel = keyguardClockViewModel;
                    c01841.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    c01841.$logger = logger;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    sharedFlowImpl.collect(c01841, this);
                    return coroutineSingletons;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01811(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer, ConstraintLayout constraintLayout, Logger logger, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBlueprintViewModel;
                this.$clockViewModel = keyguardClockViewModel;
                this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                this.$log = logBuffer;
                this.$constraintLayout = constraintLayout;
                this.$logger = logger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01811 c01811 = new C01811(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, continuation);
                c01811.L$0 = obj;
                return c01811;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C01811 c01811 = (C01811) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c01811.invokeSuspend(unit);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardBlueprintViewBinder#viewModel.blueprint", null, null, new C01821(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardBlueprintViewBinder#viewModel.refreshTransition", null, null, new AnonymousClass2(this.$viewModel, this.$constraintLayout, this.$clockViewModel, this.$smartspaceViewModel, this.$logger, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer, ConstraintLayout constraintLayout, Logger logger, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardBlueprintViewModel;
            this.$clockViewModel = keyguardClockViewModel;
            this.$smartspaceViewModel = keyguardSmartspaceViewModel;
            this.$log = logBuffer;
            this.$constraintLayout = constraintLayout;
            this.$logger = logger;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C01811 c01811 = new C01811(this.$viewModel, this.$clockViewModel, this.$smartspaceViewModel, this.$log, this.$constraintLayout, this.$logger, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01811, this) == coroutineSingletons) {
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

    public static final void access$logConstraintSet(Logger logger, ConstraintSet constraintSet, KeyguardClockViewModel keyguardClockViewModel) {
        ClockController clockController = (ClockController) keyguardClockViewModel.currentClock.$$delegate_0.getValue();
        if (clockController == null) {
            return;
        }
        final int i = 0;
        Function1 function1 = new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i) {
                    case 0:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str12 = logMessage.getStr1();
                        return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("applyCsToLargeClock: vis=", visText2, "; alpha=", str12, "; scale="), logMessage.getStr2(), "; pivotX=", logMessage.getStr3());
                    case 2:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer4 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer5 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer6 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        };
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel, function1, null);
        int lockscreen_clock_view_small = ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL();
        logMessageObtain.setInt1(constraintSet.getVisibility(lockscreen_clock_view_small));
        logMessageObtain.setStr1(String.valueOf(constraintSet.getConstraint(lockscreen_clock_view_small).propertySet.alpha));
        logMessageObtain.setStr2(String.valueOf(constraintSet.getConstraint(lockscreen_clock_view_small).transform.scaleX));
        logger.getBuffer().commit(logMessageObtain);
        final int i2 = 1;
        LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i2) {
                    case 0:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str12 = logMessage.getStr1();
                        return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("applyCsToLargeClock: vis=", visText2, "; alpha=", str12, "; scale="), logMessage.getStr2(), "; pivotX=", logMessage.getStr3());
                    case 2:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer4 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer5 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer6 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        int id = ((View) clockController.getLargeClock().getLayout().getViews().get(0)).getId();
        logMessageObtain2.setInt1(constraintSet.getVisibility(id));
        logMessageObtain2.setStr1(String.valueOf(constraintSet.getConstraint(id).propertySet.alpha));
        logMessageObtain2.setStr2(String.valueOf(constraintSet.getConstraint(id).transform.scaleX));
        logMessageObtain2.setStr3(String.valueOf(constraintSet.getConstraint(id).transform.transformPivotX));
        logger.getBuffer().commit(logMessageObtain2);
        final int i3 = 2;
        LogMessage logMessageObtain3 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i3) {
                    case 0:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str12 = logMessage.getStr1();
                        return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("applyCsToLargeClock: vis=", visText2, "; alpha=", str12, "; scale="), logMessage.getStr2(), "; pivotX=", logMessage.getStr3());
                    case 2:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer4 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer5 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer6 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain3.setInt1(constraintSet.getVisibility(R.id.date_smartspace_view));
        logMessageObtain3.setStr1(String.valueOf(constraintSet.getConstraint(R.id.date_smartspace_view).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain3);
        final int i4 = 3;
        LogMessage logMessageObtain4 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i4) {
                    case 0:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str12 = logMessage.getStr1();
                        return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("applyCsToLargeClock: vis=", visText2, "; alpha=", str12, "; scale="), logMessage.getStr2(), "; pivotX=", logMessage.getStr3());
                    case 2:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer4 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer5 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer6 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain4.setInt1(constraintSet.getVisibility(R.id.weather_smartspace_view));
        logMessageObtain4.setStr1(String.valueOf(constraintSet.getConstraint(R.id.weather_smartspace_view).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain4);
        final int i5 = 4;
        LogMessage logMessageObtain5 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i5) {
                    case 0:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str12 = logMessage.getStr1();
                        return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("applyCsToLargeClock: vis=", visText2, "; alpha=", str12, "; scale="), logMessage.getStr2(), "; pivotX=", logMessage.getStr3());
                    case 2:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer4 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer5 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer6 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain5.setInt1(constraintSet.getVisibility(R.id.date_smartspace_view_large));
        logMessageObtain5.setStr1(String.valueOf(constraintSet.getConstraint(R.id.date_smartspace_view_large).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain5);
        final int i6 = 5;
        LogMessage logMessageObtain6 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i6) {
                    case 0:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("applyCsToSmallClock: vis=", visText, "; alpha=", str1, "; scale=");
                        sbM.append(str2);
                        return sbM.toString();
                    case 1:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                        String str12 = logMessage.getStr1();
                        return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("applyCsToLargeClock: vis=", visText2, "; alpha=", str12, "; scale="), logMessage.getStr2(), "; pivotX=", logMessage.getStr3());
                    case 2:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDate: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 3:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer4 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeather: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    case 4:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer5 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceDateLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                    default:
                        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer6 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                        return TraceContextElement$$ExternalSyntheticOutline0.m("applyCsToSmartspaceWeatherLarge: vis=", ClockLogger.Companion.getVisText(logMessage.getInt1()), "; alpha=", logMessage.getStr1());
                }
            }
        }, null);
        logMessageObtain6.setInt1(constraintSet.getVisibility(R.id.weather_smartspace_view_large));
        logMessageObtain6.setStr1(String.valueOf(constraintSet.getConstraint(R.id.weather_smartspace_view_large).propertySet.alpha));
        logger.getBuffer().commit(logMessageObtain6);
    }

    public static final void access$manuallySetDateWeatherConstraintsOnConstraintLayout(ConstraintSet constraintSet, ConstraintLayout constraintLayout) {
        Iterator it = Arrays.asList(Integer.valueOf(R.id.date_smartspace_view), Integer.valueOf(R.id.date_smartspace_view_large)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View viewById = constraintLayout.getViewById(iIntValue);
            if (viewById != null) {
                viewById.setVisibility(constraintSet.getVisibility(iIntValue));
            }
            View viewById2 = constraintLayout.getViewById(iIntValue);
            if (viewById2 != null) {
                viewById2.setAlpha(constraintSet.getConstraint(iIntValue).propertySet.alpha);
            }
        }
    }

    public static final void bind(ConstraintLayout constraintLayout, KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, LogBuffer logBuffer) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(keyguardBlueprintViewModel, keyguardClockViewModel, keyguardSmartspaceViewModel, logBuffer, constraintLayout, new Logger(logBuffer, "KeyguardBlueprintViewBinder"), null), 3);
    }
}
