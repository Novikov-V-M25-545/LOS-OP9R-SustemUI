package com.android.systemui.keyboard.backlight.ui;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog;
import com.android.systemui.keyboard.backlight.ui.viewmodel.BacklightDialogContentViewModel;
import com.android.systemui.keyboard.backlight.ui.viewmodel.BacklightDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardBacklightDialogCoordinator {
    public final CoroutineScope applicationScope;
    public final KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 createDialog;
    public KeyboardBacklightDialog dialog;
    public final BacklightDialogViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.backlight.ui.KeyboardBacklightDialogCoordinator$startListening$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.backlight.ui.KeyboardBacklightDialogCoordinator$startListening$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01381 implements FlowCollector {
            public /* synthetic */ KeyboardBacklightDialogCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                BacklightDialogContentViewModel backlightDialogContentViewModel = (BacklightDialogContentViewModel) obj;
                KeyboardBacklightDialogCoordinator keyboardBacklightDialogCoordinator = this.this$0;
                if (backlightDialogContentViewModel != null) {
                    int i = backlightDialogContentViewModel.maxValue;
                    int i2 = backlightDialogContentViewModel.currentValue;
                    KeyboardBacklightDialog keyboardBacklightDialog = keyboardBacklightDialogCoordinator.dialog;
                    if (keyboardBacklightDialog == null) {
                        keyboardBacklightDialogCoordinator.dialog = (KeyboardBacklightDialog) keyboardBacklightDialogCoordinator.createDialog.invoke(Integer.valueOf(i2), Integer.valueOf(i));
                    } else {
                        int[] iArr = KeyboardBacklightDialog.LEFT_CORNERS_INDICES;
                        keyboardBacklightDialog.updateState(i2, i, false);
                    }
                    KeyboardBacklightDialog keyboardBacklightDialog2 = keyboardBacklightDialogCoordinator.dialog;
                    if (keyboardBacklightDialog2 != null) {
                        keyboardBacklightDialog2.show();
                    }
                } else {
                    KeyboardBacklightDialog keyboardBacklightDialog3 = keyboardBacklightDialogCoordinator.dialog;
                    if (keyboardBacklightDialog3 != null) {
                        keyboardBacklightDialog3.dismiss();
                    }
                    keyboardBacklightDialogCoordinator.dialog = null;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardBacklightDialogCoordinator.this.new AnonymousClass1(continuation);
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
                KeyboardBacklightDialogCoordinator keyboardBacklightDialogCoordinator = KeyboardBacklightDialogCoordinator.this;
                ChannelFlowTransformLatest channelFlowTransformLatest = keyboardBacklightDialogCoordinator.viewModel.dialogContent;
                C01381 c01381 = new C01381();
                c01381.this$0 = keyboardBacklightDialogCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (channelFlowTransformLatest.collect(c01381, this) == coroutineSingletons) {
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

    public KeyboardBacklightDialogCoordinator(CoroutineScope coroutineScope, Context context, BacklightDialogViewModel backlightDialogViewModel) {
        KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 keyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 = new KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0();
        keyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.applicationScope = coroutineScope;
        this.viewModel = backlightDialogViewModel;
        this.createDialog = keyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0;
    }

    public final void startListening() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
