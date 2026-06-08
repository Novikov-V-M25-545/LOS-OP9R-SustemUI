package com.android.systemui.inputdevice.tutorial.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger$$ExternalSyntheticLambda0;
import com.android.systemui.inputdevice.tutorial.domain.interactor.ConnectionState;
import com.android.systemui.inputdevice.tutorial.domain.interactor.KeyboardTouchpadConnectionInteractor;
import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTouchpadTutorialViewModel extends ViewModel implements DefaultLifecycleObserver {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long AUTO_PROCEED_DELAY;
    public StateFlowImpl _closeActivity;
    public StateFlowImpl _screen;
    public StateFlowImpl closeActivity;
    public ConnectionState connectionState;
    public Optional gesturesInteractor;
    public boolean hasTouchpadTutorialScreens;
    public KeyboardTouchpadConnectionInteractor keyboardTouchpadConnectionInteractor;
    public InputDeviceTutorialLogger logger;
    public KeyboardTouchpadTutorialViewModel$special$$inlined$filter$1 screen;
    public SingleScreenOnly screenSequence;
    public ArrayDeque screensBackStack;

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01361 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyboardTouchpadTutorialViewModel this$0;

            public /* synthetic */ C01361(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = this.this$0;
                        InputDeviceTutorialLogger inputDeviceTutorialLogger = keyboardTouchpadTutorialViewModel.logger;
                        ConnectionState connectionState = keyboardTouchpadTutorialViewModel.connectionState;
                        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(0);
                        LogBuffer logBuffer = inputDeviceTutorialLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.bool1 = connectionState.touchpadConnected;
                        logMessageImpl.bool2 = connectionState.keyboardConnected;
                        logBuffer.commit(logMessageObtain);
                        keyboardTouchpadTutorialViewModel.connectionState = (ConnectionState) obj;
                        break;
                    case 1:
                        Pair pair = (Pair) obj;
                        Screen screen = (Screen) pair.component1();
                        Screen screen2 = (Screen) pair.component2();
                        if (screen2 != null) {
                            KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel2 = this.this$0;
                            int i2 = KeyboardTouchpadTutorialViewModel.$r8$clinit;
                            keyboardTouchpadTutorialViewModel2.setupDeviceState(screen, screen2);
                        }
                        break;
                    default:
                        KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel3 = this.this$0;
                        ConstantStringsLoggerImpl constantStringsLoggerImpl = keyboardTouchpadTutorialViewModel3.logger.$$delegate_0;
                        constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.ERROR, "Touchpad is connected but touchpad module is missing, something went wrong", null);
                        StateFlowImpl stateFlowImpl = keyboardTouchpadTutorialViewModel3._closeActivity;
                        Boolean bool = Boolean.TRUE;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, bool);
                        break;
                }
                return unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialViewModel.this.new AnonymousClass1(continuation);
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
                KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = KeyboardTouchpadTutorialViewModel.this;
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = keyboardTouchpadTutorialViewModel.keyboardTouchpadConnectionInteractor.connectionState;
                C01361 c01361 = new C01361(0);
                c01361.this$0 = keyboardTouchpadTutorialViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c01361, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.L$0 = (Pair) obj;
                anonymousClass1.L$1 = (Screen) obj2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                Screen screen = (Screen) this.L$1;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(pair.getSecond(), screen);
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold = FlowKt.runningFold(KeyboardTouchpadTutorialViewModel.this.screen, new Pair(null, null), new AnonymousClass1(3, null));
                KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = KeyboardTouchpadTutorialViewModel.this;
                AnonymousClass1.C01361 c01361 = new AnonymousClass1.C01361(i2);
                c01361.this$0 = keyboardTouchpadTutorialViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold.collect(c01361, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            KeyboardTouchpadTutorialViewModel keyboardTouchpadTutorialViewModel = KeyboardTouchpadTutorialViewModel.this;
            StateFlowImpl stateFlowImpl = keyboardTouchpadTutorialViewModel._screen;
            AnonymousClass1.C01361 c01361 = new AnonymousClass1.C01361(2);
            c01361.this$0 = keyboardTouchpadTutorialViewModel;
            VarHandle.storeStoreFence();
            this.label = 1;
            KeyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2 keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2 = new KeyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2();
            keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2.$this_unsafeFlow = c01361;
            keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2.this$0 = keyboardTouchpadTutorialViewModel;
            VarHandle.storeStoreFence();
            stateFlowImpl.collect(keyboardTouchpadTutorialViewModel$3$invokeSuspend$$inlined$filterNot$1$2, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SingleScreenOnly {
        public final /* synthetic */ int $r8$classId;
        public static final SingleScreenOnly INSTANCE$1 = new SingleScreenOnly(1);
        public static final SingleScreenOnly INSTANCE = new SingleScreenOnly(0);

        public /* synthetic */ SingleScreenOnly(int i) {
            this.$r8$classId = i;
        }

        public final Screen nextScreen(Screen screen) {
            switch (this.$r8$classId) {
                case 0:
                    return null;
                default:
                    int iOrdinal = screen.ordinal();
                    if (iOrdinal == 0) {
                        return Screen.HOME_GESTURE;
                    }
                    if (iOrdinal == 1) {
                        return Screen.ACTION_KEY;
                    }
                    if (iOrdinal == 2) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06611(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyboardTouchpadTutorialViewModel.this.onAutoProceed(this);
        }
    }

    static {
        int i = Duration.$r8$clinit;
        AUTO_PROCEED_DELAY = DurationKt.toDuration(3, DurationUnit.SECONDS);
    }

    public final void clearDeviceStateForScreen(Screen screen) {
        int iOrdinal = screen.getRequiredHardware().ordinal();
        if (iOrdinal == 0) {
            ((TouchpadGesturesInteractor) this.gesturesInteractor.get()).enableGestures();
        } else if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onAutoProceed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.C06611
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1 r0 = (com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.C06611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1 r0 = new com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel$onAutoProceed$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            long r2 = com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.AUTO_PROCEED_DELAY
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r2, r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            r4.progressToNextScreen()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.onAutoProceed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onBack() {
        ArrayDeque arrayDeque = this.screensBackStack;
        if (arrayDeque.size <= 1) {
            StateFlowImpl stateFlowImpl = this._closeActivity;
            Boolean bool = Boolean.TRUE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            return;
        }
        arrayDeque.removeLast();
        InputDeviceTutorialLogger inputDeviceTutorialLogger = this.logger;
        Screen screen = (Screen) arrayDeque.last();
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(7);
        LogBuffer logBuffer = inputDeviceTutorialLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        ((LogMessageImpl) logMessageObtain).str1 = screen.toString();
        logBuffer.commit(logMessageObtain);
        this._screen.setValue(arrayDeque.last());
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        clearDeviceStateForScreen((Screen) this._screen.getValue());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart$1() {
        setupDeviceState(null, (Screen) this._screen.getValue());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop$1() {
        clearDeviceStateForScreen((Screen) this._screen.getValue());
    }

    public final void progressToNextScreen() {
        boolean z;
        InputDeviceTutorialLogger inputDeviceTutorialLogger = this.logger;
        SingleScreenOnly singleScreenOnly = this.screenSequence;
        StateFlowImpl stateFlowImpl = this._screen;
        Screen screenNextScreen = singleScreenOnly.nextScreen((Screen) stateFlowImpl.getValue());
        while (screenNextScreen != null) {
            int iOrdinal = screenNextScreen.getRequiredHardware().ordinal();
            if (iOrdinal == 0) {
                z = this.connectionState.touchpadConnected;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                z = this.connectionState.keyboardConnected;
            }
            if (z) {
                break;
            }
            LogBuffer logBuffer = inputDeviceTutorialLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.WARNING, new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(8), null);
            ((LogMessageImpl) logMessageObtain).str1 = screenNextScreen.toString();
            logBuffer.commit(logMessageObtain);
            screenNextScreen = singleScreenOnly.nextScreen(screenNextScreen);
        }
        if (screenNextScreen == null) {
            ConstantStringsLoggerImpl constantStringsLoggerImpl = inputDeviceTutorialLogger.$$delegate_0;
            constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.DEBUG, "Final screen reached, closing tutorial", null);
            StateFlowImpl stateFlowImpl2 = this._closeActivity;
            Boolean bool = Boolean.TRUE;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool);
            return;
        }
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(9);
        LogBuffer logBuffer2 = inputDeviceTutorialLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        ((LogMessageImpl) logMessageObtain2).str1 = screenNextScreen.toString();
        logBuffer2.commit(logMessageObtain2);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, screenNextScreen);
        this.screensBackStack.addLast(screenNextScreen);
    }

    public final void setupDeviceState(Screen screen, Screen screen2) {
        String string;
        InputDeviceTutorialLogger inputDeviceTutorialLogger = this.logger;
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(2);
        LogBuffer logBuffer = inputDeviceTutorialLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        if (screen == null || (string = screen.toString()) == null) {
            string = "NO_SCREEN";
        }
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = string;
        logMessageImpl.str2 = screen2.toString();
        logBuffer.commit(logMessageObtain);
        if ((screen != null ? screen.getRequiredHardware() : null) == screen2.getRequiredHardware()) {
            return;
        }
        if (screen != null) {
            clearDeviceStateForScreen(screen);
        }
        int iOrdinal = screen2.getRequiredHardware().ordinal();
        if (iOrdinal == 0) {
            ((TouchpadGesturesInteractor) this.gesturesInteractor.get()).disableGestures();
        } else if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
        public Optional gesturesInteractor;
        public boolean hasTouchpadTutorialScreens;
        public KeyboardTouchpadConnectionInteractor keyboardTouchpadConnected;
        public InputDeviceTutorialLogger logger;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public interface ViewModelFactoryAssistedProvider {
            Factory create(boolean z);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.lifecycle.ViewModel create(java.lang.Class r20, androidx.lifecycle.viewmodel.MutableCreationExtras r21) {
            /*
                Method dump skipped, instruction units count: 292
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel.Factory.create(java.lang.Class, androidx.lifecycle.viewmodel.MutableCreationExtras):androidx.lifecycle.ViewModel");
        }

        @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
        public final void onRequery(ViewModel viewModel) {
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls) {
            if (cls.getCanonicalName() != null) {
                throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
