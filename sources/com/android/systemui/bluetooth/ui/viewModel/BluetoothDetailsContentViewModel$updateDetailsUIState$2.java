package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceFetchTrigger;
import com.android.systemui.bluetooth.qsdialog.DeviceItemClick;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothDetailsContentViewModel$updateDetailsUIState$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
    final /* synthetic */ SystemUIDialog $dialog;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ BluetoothDetailsContentViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$context, continuation);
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
                DeviceItemInteractor deviceItemInteractor = this.this$0.deviceItemInteractor;
                Context context = this.$context;
                DeviceFetchTrigger deviceFetchTrigger = DeviceFetchTrigger.FIRST_LOAD;
                this.label = 1;
                if (deviceItemInteractor.updateDeviceItems$frameworks__base__packages__SystemUI__android_common__SystemUI_core(context, deviceFetchTrigger, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass10 extends SuspendLambda implements Function2 {
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, Continuation continuation) {
            super(2, continuation);
            this.$detailsUIState = detailsUIState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(this.$detailsUIState, continuation);
            anonymousClass10.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass10;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass10 anonymousClass10 = (AnonymousClass10) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass10.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StateFlowImpl stateFlowImpl = this.$detailsUIState.bluetoothAutoOn;
            int i = z ? R.string.turn_on_bluetooth_auto_info_enabled : R.string.turn_on_bluetooth_auto_info_disabled;
            BluetoothDetailsContentViewModel.BluetoothAutoOn bluetoothAutoOn = new BluetoothDetailsContentViewModel.BluetoothAutoOn();
            bluetoothAutoOn.isEnabled = z;
            bluetoothAutoOn.infoResId = i;
            VarHandle.storeStoreFence();
            stateFlowImpl.updateState(null, bluetoothAutoOn);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass11 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(this.this$0, continuation);
            anonymousClass11.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass11;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass11) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothAutoOnInteractor bluetoothAutoOnInteractor = this.this$0.bluetoothAutoOnInteractor;
                this.Z$0 = z;
                this.label = 1;
                if (bluetoothAutoOnInteractor.setEnabled(z, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        /* synthetic */ boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(3, continuation);
            this.$detailsUIState = detailsUIState;
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$detailsUIState, this.this$0, (Continuation) obj3);
            anonymousClass2.L$0 = (List) obj;
            anonymousClass2.Z$0 = zBooleanValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            List list = (List) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$detailsUIState.shouldAnimateProgressBar.updateState(null, Boolean.FALSE);
                StateFlowImpl stateFlowImpl = this.$detailsUIState.deviceItem;
                BluetoothStateInteractor bluetoothStateInteractor = this.this$0.bluetoothStateInteractor;
                this.L$0 = null;
                this.L$1 = stateFlowImpl;
                this.L$2 = list;
                this.Z$0 = z;
                this.Z$1 = z;
                this.label = 1;
                Object objIsBluetoothEnabled = bluetoothStateInteractor.isBluetoothEnabled(this);
                if (objIsBluetoothEnabled == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objIsBluetoothEnabled;
                mutableStateFlow = stateFlowImpl;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$1;
                list = (List) this.L$2;
                mutableStateFlow = (MutableStateFlow) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            BluetoothDetailsContentViewModel.DeviceItem deviceItem = new BluetoothDetailsContentViewModel.DeviceItem();
            deviceItem.deviceItem = list;
            deviceItem.showSeeAll = z;
            deviceItem.showPairNewDevice = zBooleanValue;
            VarHandle.storeStoreFence();
            mutableStateFlow.setValue(deviceItem);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$coroutineScope;
        final /* synthetic */ Context $context;
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        final /* synthetic */ Ref$ObjectRef $updateDeviceItemJob;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ BluetoothDetailsContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentViewModel;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$context, continuation);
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
                    DeviceItemInteractor deviceItemInteractor = this.this$0.deviceItemInteractor;
                    Context context = this.$context;
                    DeviceFetchTrigger deviceFetchTrigger = DeviceFetchTrigger.BLUETOOTH_CALLBACK_RECEIVED;
                    this.label = 1;
                    if (deviceItemInteractor.updateDeviceItems$frameworks__base__packages__SystemUI__android_common__SystemUI_core(context, deviceFetchTrigger, this) == coroutineSingletons) {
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
        public AnonymousClass3(Context context, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope) {
            super(2, continuation);
            this.$detailsUIState = detailsUIState;
            this.$updateDeviceItemJob = ref$ObjectRef;
            this.$$this$coroutineScope = coroutineScope;
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            BluetoothDetailsContentViewModel.DetailsUIState detailsUIState = this.$detailsUIState;
            Ref$ObjectRef ref$ObjectRef = this.$updateDeviceItemJob;
            CoroutineScope coroutineScope = this.$$this$coroutineScope;
            return new AnonymousClass3(this.$context, detailsUIState, this.this$0, continuation, ref$ObjectRef, coroutineScope);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create(obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$detailsUIState.shouldAnimateProgressBar.updateState(null, Boolean.TRUE);
            Job job = (Job) this.$updateDeviceItemJob.element;
            if (job != null) {
                job.cancel(null);
            }
            this.$updateDeviceItemJob.element = CoroutineTracingKt.launchTraced$default(this.$$this$coroutineScope, null, null, null, new AnonymousClass1(this.this$0, this.$context, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingInteractor audioSharingInteractor = this.this$0.audioSharingInteractor;
                this.label = 1;
                if (audioSharingInteractor.handleAudioSourceWhenReady(this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$coroutineScope;
        final /* synthetic */ Context $context;
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        final /* synthetic */ Ref$ObjectRef $updateDeviceItemJob;
        Object L$0;
        /* synthetic */ boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ BluetoothDetailsContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentViewModel;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$context, continuation);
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
                    DeviceItemInteractor deviceItemInteractor = this.this$0.deviceItemInteractor;
                    Context context = this.$context;
                    DeviceFetchTrigger deviceFetchTrigger = DeviceFetchTrigger.BLUETOOTH_STATE_CHANGE_RECEIVED;
                    this.label = 1;
                    if (deviceItemInteractor.updateDeviceItems$frameworks__base__packages__SystemUI__android_common__SystemUI_core(context, deviceFetchTrigger, this) == coroutineSingletons) {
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
        public AnonymousClass6(Context context, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$context = context;
            this.$detailsUIState = detailsUIState;
            this.$updateDeviceItemJob = ref$ObjectRef;
            this.$$this$coroutineScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$context, this.$detailsUIState, this.this$0, continuation, this.$updateDeviceItemJob, this.$$this$coroutineScope);
            anonymousClass6.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass6) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BluetoothDetailsContentViewModel.UiProperties.Companion companion;
            boolean z;
            boolean z2 = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = this.this$0;
                companion = BluetoothDetailsContentViewModel.UiProperties.Companion;
                this.L$0 = companion;
                this.Z$0 = z2;
                this.Z$1 = z2;
                this.label = 1;
                obj = bluetoothDetailsContentViewModel.bluetoothAutoOnInteractor.isAutoOnSupported(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z = z2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$1;
                companion = (BluetoothDetailsContentViewModel.UiProperties.Companion) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            companion.getClass();
            BluetoothDetailsContentViewModel.UiProperties uiPropertiesBuild$frameworks__base__packages__SystemUI__android_common__SystemUI_core = BluetoothDetailsContentViewModel.UiProperties.Companion.build$frameworks__base__packages__SystemUI__android_common__SystemUI_core(z, zBooleanValue);
            BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel2 = this.this$0;
            bluetoothDetailsContentViewModel2.subTitle$delegate.setValue(this.$context.getString(uiPropertiesBuild$frameworks__base__packages__SystemUI__android_common__SystemUI_core.subTitleResId));
            StateFlowImpl stateFlowImpl = this.$detailsUIState.bluetoothState;
            BluetoothDetailsContentViewModel.BluetoothState bluetoothState = new BluetoothDetailsContentViewModel.BluetoothState();
            bluetoothState.isEnabled = z2;
            bluetoothState.uiProperties = uiPropertiesBuild$frameworks__base__packages__SystemUI__android_common__SystemUI_core;
            VarHandle.storeStoreFence();
            stateFlowImpl.updateState(null, bluetoothState);
            Job job = (Job) this.$updateDeviceItemJob.element;
            if (job != null) {
                job.cancel(null);
            }
            this.$updateDeviceItemJob.element = CoroutineTracingKt.launchTraced$default(this.$$this$coroutineScope, null, null, null, new AnonymousClass1(this.this$0, this.$context, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.$detailsUIState = detailsUIState;
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$detailsUIState, this.this$0, continuation);
            anonymousClass7.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass7) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$detailsUIState.shouldAnimateProgressBar.updateState(null, Boolean.TRUE);
                BluetoothStateInteractor bluetoothStateInteractor = this.this$0.bluetoothStateInteractor;
                this.Z$0 = z;
                this.label = 1;
                if (bluetoothStateInteractor.setBluetoothEnabled(z, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ SystemUIDialog $dialog;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, SystemUIDialog systemUIDialog, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
            this.$dialog = systemUIDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.this$0, this.$dialog, continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((DeviceItemClick) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (r5.onActionIconClick(r2, r6, r7) == r1) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r8.onClick(r2, r4, r7) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                com.android.systemui.bluetooth.qsdialog.DeviceItemClick r0 = (com.android.systemui.bluetooth.qsdialog.DeviceItemClick) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L22
                if (r2 == r5) goto L1e
                if (r2 != r4) goto L16
                kotlin.ResultKt.throwOnFailure(r8)
                goto L94
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L63
            L22:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.bluetooth.qsdialog.DeviceItemClick$Target r8 = r0.target
                com.android.systemui.bluetooth.qsdialog.DeviceItem r2 = r0.deviceItem
                int r8 = r8.ordinal()
                if (r8 == 0) goto L52
                if (r8 != r5) goto L4c
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r8 = r7.this$0
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor r5 = r8.deviceItemActionInteractor
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$8$$ExternalSyntheticLambda0 r6 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$8$$ExternalSyntheticLambda0
                r6.<init>()
                r6.f$0 = r8
                r6.f$1 = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r7.L$0 = r3
                r7.label = r4
                java.lang.Object r7 = r5.onActionIconClick(r2, r6, r7)
                if (r7 != r1) goto L94
                goto L62
            L4c:
                kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                r7.<init>()
                throw r7
            L52:
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r8 = r7.this$0
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor r8 = r8.deviceItemActionInteractor
                com.android.systemui.statusbar.phone.SystemUIDialog r4 = r7.$dialog
                r7.L$0 = r0
                r7.label = r5
                java.lang.Object r8 = r8.onClick(r2, r4, r7)
                if (r8 != r1) goto L63
            L62:
                return r1
            L63:
                com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r7 = r7.this$0
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger r7 = r7.logger
                com.android.systemui.bluetooth.qsdialog.DeviceItem r8 = r0.deviceItem
                com.android.settingslib.bluetooth.CachedBluetoothDevice r8 = r8.cachedBluetoothDevice
                android.bluetooth.BluetoothDevice r8 = r8.mDevice
                java.lang.String r8 = r8.getAddress()
                com.android.systemui.bluetooth.qsdialog.DeviceItem r0 = r0.deviceItem
                com.android.systemui.bluetooth.qsdialog.DeviceItemType r0 = r0.type
                com.android.systemui.log.LogBuffer r7 = r7.logBuffer
                com.android.systemui.log.core.LogLevel r1 = com.android.systemui.log.core.LogLevel.DEBUG
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger$$ExternalSyntheticLambda0 r2 = new com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger$$ExternalSyntheticLambda0
                r4 = 12
                r2.<init>(r4)
                java.lang.String r4 = "BluetoothTileDialogLog"
                com.android.systemui.log.core.LogMessage r1 = r7.obtain(r4, r1, r2, r3)
                r2 = r1
                com.android.systemui.log.LogMessageImpl r2 = (com.android.systemui.log.LogMessageImpl) r2
                r2.str1 = r8
                java.lang.String r8 = r0.toString()
                r2.str2 = r8
                r7.commit(r1)
            L94:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2.AnonymousClass8.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass9 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;
        final /* synthetic */ BluetoothDetailsContentViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2$9$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $it;
            int label;
            final /* synthetic */ BluetoothDetailsContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, int i, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bluetoothDetailsContentViewModel;
                this.$it = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.sharedPreferences.edit().putInt("BluetoothTileDialogContentHeight", this.$it).apply();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bluetoothDetailsContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.this$0, continuation);
            anonymousClass9.I$0 = ((Number) obj).intValue();
            return anonymousClass9;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass9) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = this.this$0;
                CoroutineDispatcher coroutineDispatcher = bluetoothDetailsContentViewModel.backgroundDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(bluetoothDetailsContentViewModel, i, null);
                this.I$0 = i;
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentViewModel$updateDetailsUIState$2(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, Context context, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, SystemUIDialog systemUIDialog, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothDetailsContentViewModel;
        this.$context = context;
        this.$detailsUIState = detailsUIState;
        this.$dialog = systemUIDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentViewModel$updateDetailsUIState$2 bluetoothDetailsContentViewModel$updateDetailsUIState$2 = new BluetoothDetailsContentViewModel$updateDetailsUIState$2(this.this$0, this.$context, this.$detailsUIState, this.$dialog, continuation);
        bluetoothDetailsContentViewModel$updateDetailsUIState$2.L$0 = obj;
        return bluetoothDetailsContentViewModel$updateDetailsUIState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDetailsContentViewModel$updateDetailsUIState$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00fa, code lost:
    
        if (r14 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x015c, code lost:
    
        if (r14 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x022e, code lost:
    
        if (r14 != r0) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0206  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$updateDetailsUIState$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
