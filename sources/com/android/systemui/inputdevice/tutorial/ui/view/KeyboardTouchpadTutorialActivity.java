package com.android.systemui.inputdevice.tutorial.ui.view;

import androidx.activity.ComponentActivity;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.lifecycle.ViewModelLazy;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger$$ExternalSyntheticLambda0;
import com.android.systemui.inputdevice.tutorial.KeyboardTouchpadTutorialMetricsLogger;
import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTouchpadTutorialActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final InputDeviceTutorialLogger logger;
    public final KeyboardTouchpadTutorialMetricsLogger metricsLogger;
    public final TutorialSchedulerInteractor schedulerInteractor;
    public final Optional touchpadTutorialScreensProvider;
    public final KeyboardTouchpadTutorialViewModel.Factory.ViewModelFactoryAssistedProvider viewModelFactoryAssistedProvider;
    public final ViewModelLazy vm$delegate;

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01351 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadTutorialActivity this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = this.this$0;
                if (zBooleanValue) {
                    InputDeviceTutorialLogger inputDeviceTutorialLogger = keyboardTouchpadTutorialActivity.logger;
                    InputDeviceTutorialLogger.TutorialContext tutorialContext = InputDeviceTutorialLogger.TutorialContext.KEYBOARD_TOUCHPAD_TUTORIAL;
                    InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(3);
                    LogBuffer logBuffer = inputDeviceTutorialLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
                    ((LogMessageImpl) logMessageObtain).str1 = tutorialContext.getString();
                    logBuffer.commit(logMessageObtain);
                    keyboardTouchpadTutorialActivity.finish();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadTutorialActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = KeyboardTouchpadTutorialActivity.this;
            int i2 = KeyboardTouchpadTutorialActivity.$r8$clinit;
            StateFlowImpl stateFlowImpl = ((KeyboardTouchpadTutorialViewModel) keyboardTouchpadTutorialActivity.vm$delegate.getValue()).closeActivity;
            KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity2 = KeyboardTouchpadTutorialActivity.this;
            C01351 c01351 = new C01351();
            c01351.this$0 = keyboardTouchpadTutorialActivity2;
            VarHandle.storeStoreFence();
            this.label = 1;
            stateFlowImpl.collect(c01351, this);
            return coroutineSingletons;
        }
    }

    public KeyboardTouchpadTutorialActivity(KeyboardTouchpadTutorialViewModel.Factory.ViewModelFactoryAssistedProvider viewModelFactoryAssistedProvider, Optional optional, TutorialSchedulerInteractor tutorialSchedulerInteractor, InputDeviceTutorialLogger inputDeviceTutorialLogger, KeyboardTouchpadTutorialMetricsLogger keyboardTouchpadTutorialMetricsLogger) {
        this.viewModelFactoryAssistedProvider = viewModelFactoryAssistedProvider;
        this.touchpadTutorialScreensProvider = optional;
        this.schedulerInteractor = tutorialSchedulerInteractor;
        this.logger = inputDeviceTutorialLogger;
        this.metricsLogger = keyboardTouchpadTutorialMetricsLogger;
        KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0 keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0 = new KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0();
        keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(KeyboardTouchpadTutorialViewModel.class);
        KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 = new KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2(0);
        keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2.$this_viewModels = this;
        VarHandle.storeStoreFence();
        KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$22 = new KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2(1);
        keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$22.$this_viewModels = this;
        VarHandle.storeStoreFence();
        this.vm$delegate = new ViewModelLazy(orCreateKotlinClass, keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2, keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0, keyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$22);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity.onCreate(android.os.Bundle):void");
    }
}
