package com.android.systemui.keyguard.ui.binder;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Flow $alpha;
    final /* synthetic */ ImageView $button;
    final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
    final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    final /* synthetic */ Function1 $messageDisplayer;
    final /* synthetic */ Flow $viewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $alpha;
        final /* synthetic */ ImageView $button;
        final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
        final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
        final /* synthetic */ Function1 $messageDisplayer;
        final /* synthetic */ Flow $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02081 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $button;
            final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
            final /* synthetic */ Function1 $messageDisplayer;
            final /* synthetic */ Flow $viewModel;
            int label;
            final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02091 implements FlowCollector {
                public /* synthetic */ ImageView $button;
                public /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
                public /* synthetic */ Function1 $messageDisplayer;
                public /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ColorStateList colorStateListValueOf;
                    KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) obj;
                    KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.this$0;
                    ImageView imageView = this.$button;
                    KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.$hapticsViewModel;
                    Function1 function1 = this.$messageDisplayer;
                    FalsingManager falsingManager = keyguardQuickAffordanceViewBinder.falsingManager;
                    boolean z = keyguardQuickAffordanceViewModel.isActivated;
                    boolean z2 = keyguardQuickAffordanceViewModel.isClickable;
                    Icon icon = keyguardQuickAffordanceViewModel.icon;
                    boolean z3 = keyguardQuickAffordanceViewModel.isSelected;
                    boolean z4 = keyguardQuickAffordanceHapticViewModel.activated;
                    boolean z5 = !z4 && z;
                    boolean z6 = z4 && !z;
                    keyguardQuickAffordanceHapticViewModel.activated = z;
                    MSDLPlayer mSDLPlayer = keyguardQuickAffordanceHapticViewModel.msdlPlayer;
                    if (keyguardQuickAffordanceHapticViewModel.longPressed) {
                        if (z5) {
                            MSDLToken mSDLToken = MSDLToken.SWITCH_ON;
                            MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                            mSDLPlayer.playToken(mSDLToken, null);
                        } else if (z6) {
                            MSDLToken mSDLToken2 = MSDLToken.SWITCH_OFF;
                            MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
                            mSDLPlayer.playToken(mSDLToken2, null);
                        }
                        keyguardQuickAffordanceHapticViewModel.longPressed = false;
                    }
                    LogBuffer logBuffer = keyguardQuickAffordanceViewBinder.logger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("KeyguardQuickAffordancesLogger", LogLevel.DEBUG, new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(1), null);
                    ((LogMessageImpl) logMessageObtain).str1 = keyguardQuickAffordanceViewModel.toString();
                    logBuffer.commit(logMessageObtain);
                    if (keyguardQuickAffordanceViewModel.isVisible) {
                        if (imageView.getVisibility() != 0) {
                            imageView.setVisibility(0);
                        }
                        IconViewBinder.bind(icon, imageView);
                        Object drawable = imageView.getDrawable();
                        Animatable2 animatable2 = drawable instanceof Animatable2 ? (Animatable2) drawable : null;
                        if (animatable2 != null) {
                            Icon.Resource resource = icon instanceof Icon.Resource ? (Icon.Resource) icon : null;
                            if (resource != null) {
                                int i = resource.resId;
                                animatable2.start();
                                if (Intrinsics.areEqual(imageView.getTag(), Integer.valueOf(i))) {
                                    animatable2.stop();
                                } else {
                                    imageView.setTag(Integer.valueOf(i));
                                }
                            }
                        }
                        imageView.setActivated(z);
                        imageView.getDrawable().setTint(imageView.getContext().getColor(z ? R.color.materialColorOnSecondaryFixed : R.color.materialColorOnTertiaryFixed));
                        if (z3) {
                            colorStateListValueOf = null;
                        } else {
                            colorStateListValueOf = ColorStateList.valueOf(imageView.getContext().getColor(z ? R.color.materialColorSecondaryFixedDim : R.color.materialColorTertiaryContainer));
                        }
                        imageView.setBackgroundTintList(colorStateListValueOf);
                        imageView.animate().scaleX(z3 ? 1.23f : 1.0f).scaleY(z3 ? 1.23f : 1.0f).start();
                        imageView.setClickable(z2);
                        if (!z2) {
                            imageView.setOnLongClickListener(null);
                            imageView.setOnClickListener(null);
                            imageView.setOnTouchListener(null);
                        } else if (keyguardQuickAffordanceViewModel.useLongPress) {
                            VibratorHelper vibratorHelper = keyguardQuickAffordanceViewBinder.vibratorHelper;
                            KeyguardQuickAffordanceOnTouchListener keyguardQuickAffordanceOnTouchListener = new KeyguardQuickAffordanceOnTouchListener();
                            keyguardQuickAffordanceOnTouchListener.view = imageView;
                            keyguardQuickAffordanceOnTouchListener.viewModel = keyguardQuickAffordanceViewModel;
                            keyguardQuickAffordanceOnTouchListener.vibratorHelper = vibratorHelper;
                            keyguardQuickAffordanceOnTouchListener.falsingManager = falsingManager;
                            keyguardQuickAffordanceOnTouchListener.longPressDurationMs = ViewConfiguration.get(imageView.getContext()).getLongPressTimeoutMillis();
                            keyguardQuickAffordanceOnTouchListener.downDisplayCoords$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardQuickAffordanceOnTouchListener$$ExternalSyntheticLambda0());
                            VarHandle.storeStoreFence();
                            imageView.setOnTouchListener(keyguardQuickAffordanceOnTouchListener);
                            KeyguardQuickAffordanceViewBinder$updateButton$2 keyguardQuickAffordanceViewBinder$updateButton$2 = new KeyguardQuickAffordanceViewBinder$updateButton$2();
                            keyguardQuickAffordanceViewBinder$updateButton$2.$messageDisplayer = function1;
                            keyguardQuickAffordanceViewBinder$updateButton$2.$view = imageView;
                            keyguardQuickAffordanceViewBinder$updateButton$2.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
                            keyguardQuickAffordanceViewBinder$updateButton$2.this$0 = keyguardQuickAffordanceViewBinder;
                            keyguardQuickAffordanceViewBinder$updateButton$2.$viewModel = keyguardQuickAffordanceViewModel;
                            VarHandle.storeStoreFence();
                            imageView.setOnClickListener(keyguardQuickAffordanceViewBinder$updateButton$2);
                            KeyguardQuickAffordanceViewBinder.OnLongClickListener onLongClickListener = new KeyguardQuickAffordanceViewBinder.OnLongClickListener();
                            onLongClickListener.falsingManager = falsingManager;
                            onLongClickListener.viewModel = keyguardQuickAffordanceViewModel;
                            onLongClickListener.hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
                            onLongClickListener.onTouchListener = keyguardQuickAffordanceOnTouchListener;
                            VarHandle.storeStoreFence();
                            imageView.setOnLongClickListener(onLongClickListener);
                        } else {
                            if (falsingManager == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            KeyguardQuickAffordanceViewBinder.OnClickListener onClickListener = new KeyguardQuickAffordanceViewBinder.OnClickListener();
                            onClickListener.viewModel = keyguardQuickAffordanceViewModel;
                            onClickListener.falsingManager = falsingManager;
                            VarHandle.storeStoreFence();
                            imageView.setOnClickListener(onClickListener);
                            imageView.setOnLongClickListener(null);
                            imageView.setLongClickable(false);
                        }
                        imageView.setSelected(z3);
                    } else {
                        imageView.setVisibility(4);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02081(Flow flow, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = flow;
                this.this$0 = keyguardQuickAffordanceViewBinder;
                this.$button = imageView;
                this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
                this.$messageDisplayer = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02081(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02081) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$viewModel;
                    KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.this$0;
                    ImageView imageView = this.$button;
                    KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.$hapticsViewModel;
                    Function1 function1 = this.$messageDisplayer;
                    C02091 c02091 = new C02091();
                    c02091.this$0 = keyguardQuickAffordanceViewBinder;
                    c02091.$button = imageView;
                    c02091.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
                    c02091.$messageDisplayer = function1;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c02091, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $alpha;
            final /* synthetic */ ImageView $button;
            final /* synthetic */ Flow $viewModel;
            int label;
            final /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, Flow flow, Flow flow2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardQuickAffordanceViewBinder;
                this.$button = imageView;
                this.$viewModel = flow;
                this.$alpha = flow2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, this.$button, this.$viewModel, this.$alpha, continuation);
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
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.this$0;
                ImageView imageView = this.$button;
                Flow flow = this.$viewModel;
                Flow flow2 = this.$alpha;
                this.label = 1;
                keyguardQuickAffordanceViewBinder.getClass();
                KeyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1 keyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1 = new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1();
                keyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1.$this_unsafeTransform$inlined = flow;
                VarHandle.storeStoreFence();
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(keyguardQuickAffordanceViewBinder$updateButtonAlpha$$inlined$map$1, flow2, new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$3(keyguardQuickAffordanceViewBinder, null));
                KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4 keyguardQuickAffordanceViewBinder$updateButtonAlpha$4 = new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4(0);
                keyguardQuickAffordanceViewBinder$updateButtonAlpha$4.$view = imageView;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(keyguardQuickAffordanceViewBinder$updateButtonAlpha$4, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $button;
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(MutableStateFlow mutableStateFlow, ImageView imageView, Continuation continuation) {
                super(2, continuation);
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$button = imageView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$configurationBasedDimensions, this.$button, continuation);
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
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    ImageView imageView = this.$button;
                    KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4 keyguardQuickAffordanceViewBinder$updateButtonAlpha$4 = new KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4(i2);
                    keyguardQuickAffordanceViewBinder$updateButtonAlpha$4.$view = imageView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (mutableStateFlow.collect(keyguardQuickAffordanceViewBinder$updateButtonAlpha$4, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1, Flow flow2, MutableStateFlow mutableStateFlow, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = flow;
            this.this$0 = keyguardQuickAffordanceViewBinder;
            this.$button = imageView;
            this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
            this.$messageDisplayer = function1;
            this.$alpha = flow2;
            this.$configurationBasedDimensions = mutableStateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, this.$alpha, this.$configurationBasedDimensions, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02081(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$button, this.$viewModel, this.$alpha, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$configurationBasedDimensions, this.$button, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1(Flow flow, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1, Flow flow2, MutableStateFlow mutableStateFlow, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = flow;
        this.this$0 = keyguardQuickAffordanceViewBinder;
        this.$button = imageView;
        this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
        this.$messageDisplayer = function1;
        this.$alpha = flow2;
        this.$configurationBasedDimensions = mutableStateFlow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1 keyguardQuickAffordanceViewBinder$bind$disposableHandle$1 = new KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, this.$alpha, this.$configurationBasedDimensions, (Continuation) obj3);
        keyguardQuickAffordanceViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return keyguardQuickAffordanceViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.this$0, this.$button, this.$hapticsViewModel, this.$messageDisplayer, this.$alpha, this.$configurationBasedDimensions, null);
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
