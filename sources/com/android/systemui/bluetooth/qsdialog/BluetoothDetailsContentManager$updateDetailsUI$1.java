package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothDetailsContentManager$updateDetailsUI$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
    final /* synthetic */ SystemUIDialog $dialog;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BluetoothDetailsContentManager this$0;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ Ref$ObjectRef $updateDialogUiJob;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00761 extends SuspendLambda implements Function2 {
            final /* synthetic */ BluetoothDetailsContentViewModel.DeviceItem $it;
            int label;
            final /* synthetic */ BluetoothDetailsContentManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00761(BluetoothDetailsContentManager bluetoothDetailsContentManager, BluetoothDetailsContentViewModel.DeviceItem deviceItem, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentManager;
                this.$it = deviceItem;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00761(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                    BluetoothDetailsContentViewModel.DeviceItem deviceItem = this.$it;
                    List list = deviceItem.deviceItem;
                    boolean z = deviceItem.showSeeAll;
                    boolean z2 = deviceItem.showPairNewDevice;
                    this.label = 1;
                    bluetoothDetailsContentManager.showSeeAll = z;
                    Object objWithContext = BuildersKt.withContext(bluetoothDetailsContentManager.mainDispatcher, new BluetoothDetailsContentManager$onDeviceItemUpdated$2(bluetoothDetailsContentManager, list, z, z2, null), this);
                    if (objWithContext != coroutineSingletons) {
                        objWithContext = unit;
                    }
                    if (objWithContext == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.$updateDialogUiJob = ref$ObjectRef;
            this.$$this$launch = coroutineScope;
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$updateDialogUiJob, this.$$this$launch, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((BluetoothDetailsContentViewModel.DeviceItem) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.DeviceItem deviceItem = (BluetoothDetailsContentViewModel.DeviceItem) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Job job = (Job) this.$updateDialogUiJob.element;
            if (job != null) {
                job.cancel(null);
            }
            this.$updateDialogUiJob.element = BuildersKt.launch$default(this.$$this$launch, null, null, new C00761(this.this$0, deviceItem, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                this.Z$0 = z;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(bluetoothDetailsContentManager.mainDispatcher, new BluetoothDetailsContentManager$animateProgressBar$2(z, bluetoothDetailsContentManager, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((BluetoothDetailsContentViewModel.AudioSharingButton) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.AudioSharingButton audioSharingButton = (BluetoothDetailsContentViewModel.AudioSharingButton) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
            int i = audioSharingButton.visibility;
            String str = audioSharingButton.label;
            boolean z = audioSharingButton.isActive;
            Button button = bluetoothDetailsContentManager.audioSharingButton;
            if (button == null) {
                button = null;
            }
            button.setVisibility(i);
            if (str != null) {
                button.setText(str);
            }
            button.setActivated(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) create((BluetoothDetailsContentViewModel.BluetoothState) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.BluetoothState bluetoothState = (BluetoothDetailsContentViewModel.BluetoothState) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
            boolean z = bluetoothState.isEnabled;
            BluetoothDetailsContentViewModel.UiProperties uiProperties = bluetoothState.uiProperties;
            CompoundButton compoundButton = bluetoothDetailsContentManager.bluetoothToggle;
            if (compoundButton == null) {
                compoundButton = null;
            }
            compoundButton.setChecked(z);
            compoundButton.setEnabled(true);
            compoundButton.setAlpha(1.0f);
            TextView textView = bluetoothDetailsContentManager.subtitleTextView;
            if (textView != null) {
                View view = bluetoothDetailsContentManager.contentView;
                if (view == null) {
                    view = null;
                }
                textView.setText(view.getContext().getString(uiProperties.subTitleResId));
            }
            View view2 = bluetoothDetailsContentManager.autoOnToggleLayout;
            (view2 != null ? view2 : null).setVisibility(uiProperties.autoOnToggleVisibility);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass5 anonymousClass5 = (AnonymousClass5) create((BluetoothDetailsContentViewModel.BluetoothAutoOn) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass5.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.BluetoothAutoOn bluetoothAutoOn = (BluetoothDetailsContentViewModel.BluetoothAutoOn) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
            boolean z = bluetoothAutoOn.isEnabled;
            int i = bluetoothAutoOn.infoResId;
            CompoundButton compoundButton = bluetoothDetailsContentManager.autoOnToggle;
            if (compoundButton == null) {
                compoundButton = null;
            }
            compoundButton.setChecked(z);
            TextView textView = bluetoothDetailsContentManager.autoOnToggleInfoTextView;
            if (textView == null) {
                textView = null;
            }
            View view = bluetoothDetailsContentManager.contentView;
            textView.setText((view != null ? view : null).getContext().getString(i));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$updateDetailsUI$1$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ SystemUIDialog $dialog;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(SystemUIDialog systemUIDialog, Continuation continuation) {
            super(2, continuation);
            this.$dialog = systemUIDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$dialog, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SystemUIDialog systemUIDialog = this.$dialog;
                BluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0 bluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0 = new BluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0();
                bluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0.f$0 = systemUIDialog;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, bluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentManager$updateDetailsUI$1(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentManager bluetoothDetailsContentManager, SystemUIDialog systemUIDialog, Continuation continuation) {
        super(2, continuation);
        this.$detailsUIState = detailsUIState;
        this.this$0 = bluetoothDetailsContentManager;
        this.$dialog = systemUIDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentManager$updateDetailsUI$1 bluetoothDetailsContentManager$updateDetailsUI$1 = new BluetoothDetailsContentManager$updateDetailsUI$1(this.$detailsUIState, this.this$0, this.$dialog, continuation);
        bluetoothDetailsContentManager$updateDetailsUI$1.L$0 = obj;
        return bluetoothDetailsContentManager$updateDetailsUI$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BluetoothDetailsContentManager$updateDetailsUI$1 bluetoothDetailsContentManager$updateDetailsUI$1 = (BluetoothDetailsContentManager$updateDetailsUI$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        bluetoothDetailsContentManager$updateDetailsUI$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.deviceItem), new AnonymousClass1(MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj), coroutineScope, this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.shouldAnimateProgressBar), new AnonymousClass2(this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.audioSharingButton), new AnonymousClass3(this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.bluetoothState), new AnonymousClass4(this.this$0, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(this.$detailsUIState.bluetoothAutoOn), new AnonymousClass5(this.this$0, null)), coroutineScope);
        ProduceKt.produce$default(coroutineScope, new AnonymousClass6(this.$dialog, null));
        return Unit.INSTANCE;
    }
}
