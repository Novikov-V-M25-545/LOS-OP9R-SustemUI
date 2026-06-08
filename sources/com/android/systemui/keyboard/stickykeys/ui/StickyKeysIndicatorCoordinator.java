package com.android.systemui.keyboard.stickykeys.ui;

import android.app.Dialog;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.activity.ComponentDialog;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.stickykeys.StickyKeysLogger;
import com.android.systemui.keyboard.stickykeys.StickyKeysLogger$$ExternalSyntheticLambda0;
import com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicatorKt$$ExternalSyntheticLambda0;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StickyKeysIndicatorCoordinator {
    public final CoroutineScope applicationScope;
    public final Map dialogs = new LinkedHashMap();
    public final DisplayTracker displayTracker;
    public final StickyKeyDialogFactory stickyKeyDialogFactory;
    public final StickyKeysLogger stickyKeysLogger;
    public final StickyKeysIndicatorViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.stickykeys.ui.StickyKeysIndicatorCoordinator$startListening$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.stickykeys.ui.StickyKeysIndicatorCoordinator$startListening$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01431 implements FlowCollector {
            public /* synthetic */ StickyKeysIndicatorCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Map map = (Map) obj;
                StickyKeysIndicatorCoordinator stickyKeysIndicatorCoordinator = this.this$0;
                StickyKeysLogger stickyKeysLogger = stickyKeysIndicatorCoordinator.stickyKeysLogger;
                DisplayTracker displayTracker = stickyKeysIndicatorCoordinator.displayTracker;
                LogBuffer logBuffer = stickyKeysLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("stickyKeys", LogLevel.INFO, new StickyKeysLogger$$ExternalSyntheticLambda0(2), null);
                ((LogMessageImpl) logMessageObtain).str1 = map.toString();
                logBuffer.commit(logMessageObtain);
                int i = 0;
                if (map.isEmpty()) {
                    Display[] displays = ((DisplayTrackerImpl) displayTracker).displayManager.getDisplays();
                    int length = displays.length;
                    while (i < length) {
                        Display display = displays[i];
                        Dialog dialog = (Dialog) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(display.getDisplayId(), stickyKeysIndicatorCoordinator.dialogs);
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        stickyKeysIndicatorCoordinator.dialogs.put(new Integer(display.getDisplayId()), null);
                        i++;
                    }
                } else {
                    Display[] displays2 = ((DisplayTrackerImpl) displayTracker).displayManager.getDisplays();
                    ArrayList arrayList = new ArrayList();
                    for (Display display2 : displays2) {
                        if (AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(display2.getDisplayId(), stickyKeysIndicatorCoordinator.dialogs) == null) {
                            arrayList.add(display2);
                        }
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        Display display3 = (Display) obj2;
                        StickyKeyDialogFactory stickyKeyDialogFactory = stickyKeysIndicatorCoordinator.stickyKeyDialogFactory;
                        StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel = stickyKeysIndicatorCoordinator.viewModel;
                        stickyKeyDialogFactory.getClass();
                        ComponentDialog componentDialog = new ComponentDialog(R.style.Theme_SystemUI_Dialog_StickyKeys, stickyKeyDialogFactory.context.createDisplayContext(display3));
                        Window window = componentDialog.getWindow();
                        if (window != null) {
                            window.requestFeature(1);
                            window.setType(2017);
                            window.addFlags(24);
                            window.clearFlags(2);
                            window.setGravity(8388661);
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                            layoutParams.copyFrom(window.getAttributes());
                            layoutParams.receiveInsetsIgnoringZOrder = true;
                            layoutParams.setFitInsetsTypes(WindowInsets.Type.systemBars());
                            layoutParams.setTitle("StickyKeysIndicator");
                            window.setAttributes(layoutParams);
                        }
                        ComposeView composeView = new ComposeView(componentDialog.getContext(), null, 0, 6, null);
                        StickyKeysIndicatorKt$$ExternalSyntheticLambda0 stickyKeysIndicatorKt$$ExternalSyntheticLambda0 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda0(i);
                        stickyKeysIndicatorKt$$ExternalSyntheticLambda0.f$0 = stickyKeysIndicatorViewModel;
                        VarHandle.storeStoreFence();
                        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(1769291460, true, stickyKeysIndicatorKt$$ExternalSyntheticLambda0));
                        componentDialog.setContentView(composeView);
                        stickyKeysIndicatorCoordinator.dialogs.put(new Integer(display3.getDisplayId()), componentDialog);
                        componentDialog.show();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StickyKeysIndicatorCoordinator.this.new AnonymousClass1(continuation);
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
                StickyKeysIndicatorCoordinator stickyKeysIndicatorCoordinator = StickyKeysIndicatorCoordinator.this;
                ReadonlyStateFlow readonlyStateFlow = stickyKeysIndicatorCoordinator.viewModel.indicatorContent;
                C01431 c01431 = new C01431();
                c01431.this$0 = stickyKeysIndicatorCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c01431, this) == coroutineSingletons) {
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

    public StickyKeysIndicatorCoordinator(CoroutineScope coroutineScope, StickyKeyDialogFactory stickyKeyDialogFactory, StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel, StickyKeysLogger stickyKeysLogger, DisplayTracker displayTracker) {
        this.applicationScope = coroutineScope;
        this.stickyKeyDialogFactory = stickyKeyDialogFactory;
        this.viewModel = stickyKeysIndicatorViewModel;
        this.stickyKeysLogger = stickyKeysLogger;
        this.displayTracker = displayTracker;
    }

    public final void startListening() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
