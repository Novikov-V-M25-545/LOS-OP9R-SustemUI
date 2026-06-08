package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$special$$inlined$map$2;
import com.android.systemui.statusbar.VibratorHelper;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryIconViewBinder$bind$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ CoroutineScope $applicationScope;
    final /* synthetic */ MSDLPlayer $msdlPlayer;
    final /* synthetic */ TouchHandlingView $touchHandlingView;
    final /* synthetic */ VibratorHelper $vibratorHelper;
    final /* synthetic */ DeviceEntryIconView $view;
    final /* synthetic */ DeviceEntryIconViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $applicationScope;
        final /* synthetic */ MSDLPlayer $msdlPlayer;
        final /* synthetic */ TouchHandlingView $touchHandlingView;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ DeviceEntryIconView $view;
        final /* synthetic */ DeviceEntryIconViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01711 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingView $touchHandlingView;
            final /* synthetic */ DeviceEntryIconView $view;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01721 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ TouchHandlingView $touchHandlingView;
                public /* synthetic */ DeviceEntryIconView $view;

                public /* synthetic */ C01721(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            this.$touchHandlingView.setVisibility(zBooleanValue ? 0 : 4);
                            this.$view.setClickable(zBooleanValue);
                            break;
                        default:
                            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                            DeviceEntryIconView deviceEntryIconView = this.$view;
                            TouchHandlingView touchHandlingView = this.$touchHandlingView;
                            DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0 deviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0 = zBooleanValue2 ? new DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0(0) : new DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0(1);
                            deviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0.f$0 = deviceEntryIconView;
                            VarHandle.storeStoreFence();
                            touchHandlingView.getInteractionHandler().longPressDuration = deviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0;
                            break;
                    }
                    return unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01711(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$touchHandlingView = touchHandlingView;
                this.$view = deviceEntryIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01711(this.$viewModel, this.$touchHandlingView, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$viewModel.isVisible;
                    TouchHandlingView touchHandlingView = this.$touchHandlingView;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    C01721 c01721 = new C01721(0);
                    c01721.$touchHandlingView = touchHandlingView;
                    c01721.$view = deviceEntryIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c01721, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingView $touchHandlingView;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01731 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ Object $touchHandlingView;

                public /* synthetic */ C01731(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            ((TouchHandlingView) this.$touchHandlingView).getInteractionHandler().isLongPressHandlingEnabled = ((Boolean) obj).booleanValue();
                            break;
                        default:
                            MSDLPlayer mSDLPlayer = (MSDLPlayer) this.$touchHandlingView;
                            MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
                            MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                            mSDLPlayer.playToken(mSDLToken, null);
                            break;
                    }
                    return unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$touchHandlingView = touchHandlingView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$touchHandlingView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.isLongPressEnabled;
                    TouchHandlingView touchHandlingView = this.$touchHandlingView;
                    C01731 c01731 = new C01731(0);
                    c01731.$touchHandlingView = touchHandlingView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c01731, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingView $touchHandlingView;
            final /* synthetic */ DeviceEntryIconView $view;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$touchHandlingView = touchHandlingView;
                this.$view = deviceEntryIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$touchHandlingView, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ReadonlyStateFlow readonlyStateFlow = this.$viewModel.isUdfpsSupported;
                    TouchHandlingView touchHandlingView = this.$touchHandlingView;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    C01711.C01721 c01721 = new C01711.C01721(i2);
                    c01721.$touchHandlingView = touchHandlingView;
                    c01721.$view = deviceEntryIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(c01721, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $applicationScope;
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ DeviceEntryIconView $view;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01741 implements FlowCollector {
                public /* synthetic */ CoroutineScope $applicationScope;
                public /* synthetic */ MSDLPlayer $msdlPlayer;
                public /* synthetic */ VibratorHelper $vibratorHelper;
                public /* synthetic */ DeviceEntryIconView $view;
                public /* synthetic */ DeviceEntryIconViewModel $viewModel;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class ViewOnClickListenerC01751 implements View.OnClickListener {
                    public /* synthetic */ CoroutineScope $applicationScope;
                    public /* synthetic */ DeviceEntryIconView.AccessibilityHintType $hint;
                    public /* synthetic */ MSDLPlayer $msdlPlayer;
                    public /* synthetic */ DeviceEntryIconView $view;
                    public /* synthetic */ DeviceEntryIconViewModel $viewModel;

                    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$4$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class C01761 extends SuspendLambda implements Function2 {
                        final /* synthetic */ DeviceEntryIconView $view;
                        final /* synthetic */ DeviceEntryIconViewModel $viewModel;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C01761(DeviceEntryIconView deviceEntryIconView, DeviceEntryIconViewModel deviceEntryIconViewModel, Continuation continuation) {
                            super(2, continuation);
                            this.$view = deviceEntryIconView;
                            this.$viewModel = deviceEntryIconViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C01761(this.$view, this.$viewModel, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C01761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                this.$view.clearFocus();
                                this.$view.clearAccessibilityFocus();
                                DeviceEntryIconViewModel deviceEntryIconViewModel = this.$viewModel;
                                this.label = 1;
                                if (deviceEntryIconViewModel.onUserInteraction(this) == coroutineSingletons) {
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

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MSDLToken mSDLToken = this.$hint == DeviceEntryIconView.AccessibilityHintType.ENTER ? MSDLToken.UNLOCK : MSDLToken.LONG_PRESS;
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                        mSDLPlayer.playToken(mSDLToken, null);
                        CoroutineTracingKt.launchTraced$default(this.$applicationScope, null, null, null, new C01761(this.$view, this.$viewModel, null), 7);
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    DeviceEntryIconView.AccessibilityHintType accessibilityHintType = (DeviceEntryIconView.AccessibilityHintType) obj;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    deviceEntryIconView.accessibilityHintType = accessibilityHintType;
                    if (accessibilityHintType != DeviceEntryIconView.AccessibilityHintType.NONE) {
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        CoroutineScope coroutineScope = this.$applicationScope;
                        DeviceEntryIconViewModel deviceEntryIconViewModel = this.$viewModel;
                        ViewOnClickListenerC01751 viewOnClickListenerC01751 = new ViewOnClickListenerC01751();
                        viewOnClickListenerC01751.$hint = accessibilityHintType;
                        viewOnClickListenerC01751.$msdlPlayer = mSDLPlayer;
                        viewOnClickListenerC01751.$view = deviceEntryIconView;
                        viewOnClickListenerC01751.$applicationScope = coroutineScope;
                        viewOnClickListenerC01751.$viewModel = deviceEntryIconViewModel;
                        VarHandle.storeStoreFence();
                        deviceEntryIconView.setOnClickListener(viewOnClickListenerC01751);
                    } else {
                        deviceEntryIconView.setOnClickListener(null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(DeviceEntryIconViewModel deviceEntryIconViewModel, DeviceEntryIconView deviceEntryIconView, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$view = deviceEntryIconView;
                this.$msdlPlayer = mSDLPlayer;
                this.$vibratorHelper = vibratorHelper;
                this.$applicationScope = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, continuation);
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
                    DeviceEntryIconViewModel deviceEntryIconViewModel = this.$viewModel;
                    ChannelFlowTransformLatest channelFlowTransformLatest = deviceEntryIconViewModel.accessibilityDelegateHint;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                    VibratorHelper vibratorHelper = this.$vibratorHelper;
                    CoroutineScope coroutineScope = this.$applicationScope;
                    C01741 c01741 = new C01741();
                    c01741.$view = deviceEntryIconView;
                    c01741.$msdlPlayer = mSDLPlayer;
                    c01741.$vibratorHelper = vibratorHelper;
                    c01741.$applicationScope = coroutineScope;
                    c01741.$viewModel = deviceEntryIconViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c01741, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$3$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ DeviceEntryIconViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(DeviceEntryIconViewModel deviceEntryIconViewModel, MSDLPlayer mSDLPlayer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = deviceEntryIconViewModel;
                this.$msdlPlayer = mSDLPlayer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$viewModel, this.$msdlPlayer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceEntryIconViewModel$special$$inlined$map$2 deviceEntryIconViewModel$special$$inlined$map$2 = this.$viewModel.deviceDidNotEnterFromDeviceEntryIcon;
                    MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                    AnonymousClass2.C01731 c01731 = new AnonymousClass2.C01731(i2);
                    c01731.$touchHandlingView = mSDLPlayer;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (deviceEntryIconViewModel$special$$inlined$map$2.collect(c01731, this) == coroutineSingletons) {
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
        public AnonymousClass1(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, CoroutineScope coroutineScope, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = deviceEntryIconViewModel;
            this.$touchHandlingView = touchHandlingView;
            this.$view = deviceEntryIconView;
            this.$msdlPlayer = mSDLPlayer;
            this.$vibratorHelper = vibratorHelper;
            this.$applicationScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$touchHandlingView, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isVisible", null, null, new C01711(this.$viewModel, this.$touchHandlingView, this.$view, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isLongPressEnabled", null, null, new AnonymousClass2(this.$viewModel, this.$touchHandlingView, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isUdfpsSupported", null, null, new AnonymousClass3(this.$viewModel, this.$touchHandlingView, this.$view, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.accessibilityDelegateHint", null, null, new AnonymousClass4(this.$viewModel, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#viewModel.isPrimaryBouncerShowing", null, null, new AnonymousClass5(this.$viewModel, this.$msdlPlayer, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewBinder$bind$3(DeviceEntryIconViewModel deviceEntryIconViewModel, TouchHandlingView touchHandlingView, DeviceEntryIconView deviceEntryIconView, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, CoroutineScope coroutineScope, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = deviceEntryIconViewModel;
        this.$touchHandlingView = touchHandlingView;
        this.$view = deviceEntryIconView;
        this.$msdlPlayer = mSDLPlayer;
        this.$vibratorHelper = vibratorHelper;
        this.$applicationScope = coroutineScope;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryIconViewBinder$bind$3 deviceEntryIconViewBinder$bind$3 = new DeviceEntryIconViewBinder$bind$3(this.$viewModel, this.$touchHandlingView, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, (Continuation) obj3);
        deviceEntryIconViewBinder$bind$3.L$0 = (LifecycleOwner) obj;
        return deviceEntryIconViewBinder$bind$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$touchHandlingView, this.$view, this.$msdlPlayer, this.$vibratorHelper, this.$applicationScope, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
