package com.android.systemui.keyguard.ui.binder;

import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.Utils;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.wm.shell.R;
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
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardIndicationAreaBinder {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConfigurationBasedDimensions {
        public int defaultBurnInPreventionYOffsetPx;
        public int indicationAreaPaddingPx;
        public int indicationTextSizePx;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return this.defaultBurnInPreventionYOffsetPx == configurationBasedDimensions.defaultBurnInPreventionYOffsetPx && this.indicationAreaPaddingPx == configurationBasedDimensions.indicationAreaPaddingPx && this.indicationTextSizePx == configurationBasedDimensions.indicationTextSizePx;
        }

        public final int hashCode() {
            return Integer.hashCode(this.indicationTextSizePx) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.indicationAreaPaddingPx, Integer.hashCode(this.defaultBurnInPreventionYOffsetPx) * 31, 31);
        }

        public final String toString() {
            int i = this.defaultBurnInPreventionYOffsetPx;
            int i2 = this.indicationAreaPaddingPx;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "ConfigurationBasedDimensions(defaultBurnInPreventionYOffsetPx=", ", indicationAreaPaddingPx=", ", indicationTextSizePx="), this.indicationTextSizePx, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ KeyguardIndicationController $indicationController;
        public /* synthetic */ ViewGroup $previous;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            ViewGroup viewGroup = this.$previous;
            if (viewGroup != null) {
                this.$indicationController.setIndicationArea(viewGroup);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
        final /* synthetic */ KeyguardIndicationController $indicationController;
        final /* synthetic */ TextView $indicationText;
        final /* synthetic */ TextView $indicationTextBottom;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            final /* synthetic */ KeyguardIndicationController $indicationController;
            final /* synthetic */ TextView $indicationText;
            final /* synthetic */ TextView $indicationTextBottom;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01941 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01951 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $view;

                    public /* synthetic */ C01951(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((ViewGroup) this.$view).setTranslationX(((Number) obj).floatValue());
                                break;
                            case 1:
                                int iIntValue = ((Number) obj).intValue();
                                ((ViewGroup) this.$view).setPadding(iIntValue, 0, iIntValue, 0);
                                break;
                            case 2:
                                ((ViewGroup) this.$view).setTranslationY(((Number) obj).floatValue());
                                break;
                            default:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                KeyguardIndicationController keyguardIndicationController = (KeyguardIndicationController) this.$view;
                                keyguardIndicationController.mVisible = zBooleanValue;
                                AlarmTimeout alarmTimeout = keyguardIndicationController.mHideTransientMessageHandler;
                                keyguardIndicationController.mIndicationArea.setVisibility(zBooleanValue ? 0 : 8);
                                if (zBooleanValue) {
                                    if (!alarmTimeout.mScheduled && keyguardIndicationController.mTransientIndication != null) {
                                        keyguardIndicationController.mTransientIndication = null;
                                        alarmTimeout.cancel();
                                        keyguardIndicationController.updateTransient();
                                    }
                                    keyguardIndicationController.updateDeviceEntryIndication(false);
                                } else if (keyguardIndicationController.mTransientIndication != null) {
                                    keyguardIndicationController.mTransientIndication = null;
                                    alarmTimeout.cancel();
                                    keyguardIndicationController.updateTransient();
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01941(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardIndicationAreaViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01941(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01941) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.indicationAreaTranslationX;
                        ViewGroup viewGroup = this.$view;
                        C01951 c01951 = new C01951(0);
                        c01951.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c01951, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01962 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C01972 extends SuspendLambda implements Function3 {
                    /* synthetic */ int I$0;
                    /* synthetic */ boolean Z$0;
                    int label;

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int iIntValue = ((Number) obj2).intValue();
                        C01972 c01972 = new C01972(3, (Continuation) obj3);
                        c01972.Z$0 = zBooleanValue;
                        c01972.I$0 = iIntValue;
                        return c01972.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        boolean z = this.Z$0;
                        int i = this.I$0;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (!z) {
                            i = 0;
                        }
                        return new Integer(i);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01962(ViewGroup viewGroup, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, Continuation continuation, MutableStateFlow mutableStateFlow) {
                    super(2, continuation);
                    this.$viewModel = keyguardIndicationAreaViewModel;
                    this.$configurationBasedDimensions = mutableStateFlow;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01962(this.$view, this.$viewModel, continuation, this.$configurationBasedDimensions);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01962) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.isIndicationAreaPadded;
                        MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                        KeyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1 keyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1 = new KeyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1(0);
                        keyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = mutableStateFlow;
                        VarHandle.storeStoreFence();
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flow, keyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1, new C01972(3, null));
                        ViewGroup viewGroup = this.$view;
                        C01941.C01951 c01951 = new C01941.C01951(i2);
                        c01951.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(c01951, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(ViewGroup viewGroup, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, Continuation continuation, MutableStateFlow mutableStateFlow) {
                    super(2, continuation);
                    this.$configurationBasedDimensions = mutableStateFlow;
                    this.$viewModel = keyguardIndicationAreaViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    return new AnonymousClass3(this.$view, this.$viewModel, continuation, mutableStateFlow);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                        KeyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1 keyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1 = new KeyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1(i2);
                        keyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = mutableStateFlow;
                        VarHandle.storeStoreFence();
                        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(keyguardIndicationAreaBinder$bind$2$1$2$invokeSuspend$$inlined$map$1, new KeyguardIndicationAreaBinder$bind$2$1$3$invokeSuspend$$inlined$flatMapLatest$1(null, this.$viewModel));
                        ViewGroup viewGroup = this.$view;
                        C01941.C01951 c01951 = new C01941.C01951(2);
                        c01951.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (channelFlowTransformLatestTransformLatest.collect(c01951, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
                final /* synthetic */ TextView $indicationText;
                final /* synthetic */ TextView $indicationTextBottom;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$4$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01981 implements FlowCollector {
                    public /* synthetic */ TextView $indicationText;
                    public /* synthetic */ TextView $indicationTextBottom;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
                        this.$indicationText.setTextSize(0, configurationBasedDimensions.indicationTextSizePx);
                        this.$indicationTextBottom.setTextSize(0, configurationBasedDimensions.indicationTextSizePx);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(MutableStateFlow mutableStateFlow, TextView textView, TextView textView2, Continuation continuation) {
                    super(2, continuation);
                    this.$configurationBasedDimensions = mutableStateFlow;
                    this.$indicationText = textView;
                    this.$indicationTextBottom = textView2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                        TextView textView = this.$indicationText;
                        TextView textView2 = this.$indicationTextBottom;
                        C01981 c01981 = new C01981();
                        c01981.$indicationText = textView;
                        c01981.$indicationTextBottom = textView2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c01981, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
                final /* synthetic */ KeyguardIndicationController $indicationController;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$5$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01991 implements FlowCollector {
                    public /* synthetic */ MutableStateFlow $configurationBasedDimensions;
                    public /* synthetic */ KeyguardIndicationController $indicationController;
                    public /* synthetic */ ViewGroup $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                        ViewGroup viewGroup = this.$view;
                        int dimensionPixelOffset = viewGroup.getResources().getDimensionPixelOffset(R.dimen.default_burn_in_prevention_offset);
                        int dimensionPixelOffset2 = viewGroup.getResources().getDimensionPixelOffset(R.dimen.keyguard_indication_area_padding);
                        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(android.R.dimen.toast_text_size);
                        ConfigurationBasedDimensions configurationBasedDimensions = new ConfigurationBasedDimensions();
                        configurationBasedDimensions.defaultBurnInPreventionYOffsetPx = dimensionPixelOffset;
                        configurationBasedDimensions.indicationAreaPaddingPx = dimensionPixelOffset2;
                        configurationBasedDimensions.indicationTextSizePx = dimensionPixelSize;
                        VarHandle.storeStoreFence();
                        mutableStateFlow.setValue(configurationBasedDimensions);
                        KeyguardIndicationController keyguardIndicationController = this.$indicationController;
                        keyguardIndicationController.mInitialTextColorState = ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, keyguardIndicationController.mContext));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, MutableStateFlow mutableStateFlow, ViewGroup viewGroup, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardIndicationAreaViewModel;
                    this.$configurationBasedDimensions = mutableStateFlow;
                    this.$view = viewGroup;
                    this.$indicationController = keyguardIndicationController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$configurationBasedDimensions, this.$view, this.$indicationController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this.$viewModel.configurationChange;
                        MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                        ViewGroup viewGroup = this.$view;
                        KeyguardIndicationController keyguardIndicationController = this.$indicationController;
                        C01991 c01991 = new C01991();
                        c01991.$configurationBasedDimensions = mutableStateFlow;
                        c01991.$view = viewGroup;
                        c01991.$indicationController = keyguardIndicationController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(c01991, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$2$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardIndicationController $indicationController;
                final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardIndicationAreaViewModel;
                    this.$indicationController = keyguardIndicationController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$indicationController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.visible;
                        KeyguardIndicationController keyguardIndicationController = this.$indicationController;
                        C01941.C01951 c01951 = new C01941.C01951(3);
                        c01951.$view = keyguardIndicationController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c01951, this) == coroutineSingletons) {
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
            public AnonymousClass1(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, ViewGroup viewGroup, MutableStateFlow mutableStateFlow, TextView textView, TextView textView2, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardIndicationAreaViewModel;
                this.$view = viewGroup;
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$indicationText = textView;
                this.$indicationTextBottom = textView2;
                this.$indicationController = keyguardIndicationController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, this.$indicationController, continuation);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.indicationAreaTranslationX", null, null, new C01941(this.$viewModel, this.$view, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.isIndicationAreaPadded", null, null, new C01962(this.$view, this.$viewModel, null, this.$configurationBasedDimensions), 6);
                MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.indicationAreaTranslationY", null, null, new AnonymousClass3(this.$view, this.$viewModel, null, mutableStateFlow), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#indicationText.setTextSize", null, null, new AnonymousClass4(this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.configurationChange", null, null, new AnonymousClass5(this.$viewModel, this.$configurationBasedDimensions, this.$view, this.$indicationController, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.visible", null, null, new AnonymousClass6(this.$viewModel, this.$indicationController, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, ViewGroup viewGroup, MutableStateFlow mutableStateFlow, TextView textView, TextView textView2, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardIndicationAreaViewModel;
            this.$view = viewGroup;
            this.$configurationBasedDimensions = mutableStateFlow;
            this.$indicationText = textView;
            this.$indicationTextBottom = textView2;
            this.$indicationController = keyguardIndicationController;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$view, this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, this.$indicationController, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, this.$indicationController, null);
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

    public static final DisposableHandles bind(ViewGroup viewGroup, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, KeyguardIndicationController keyguardIndicationController) {
        DisposableHandles disposableHandles = new DisposableHandles();
        ViewGroup viewGroup2 = keyguardIndicationController.mIndicationArea;
        keyguardIndicationController.setIndicationArea(viewGroup);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$previous = viewGroup2;
        anonymousClass1.$indicationController = keyguardIndicationController;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass1);
        TextView textView = (TextView) viewGroup.requireViewById(R.id.keyguard_indication_text);
        TextView textView2 = (TextView) viewGroup.requireViewById(R.id.keyguard_indication_text_bottom);
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        int dimensionPixelOffset = viewGroup.getResources().getDimensionPixelOffset(R.dimen.default_burn_in_prevention_offset);
        int dimensionPixelOffset2 = viewGroup.getResources().getDimensionPixelOffset(R.dimen.keyguard_indication_area_padding);
        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(android.R.dimen.toast_text_size);
        ConfigurationBasedDimensions configurationBasedDimensions = new ConfigurationBasedDimensions();
        configurationBasedDimensions.defaultBurnInPreventionYOffsetPx = dimensionPixelOffset;
        configurationBasedDimensions.indicationAreaPaddingPx = dimensionPixelOffset2;
        configurationBasedDimensions.indicationTextSizePx = dimensionPixelSize;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass2(keyguardIndicationAreaViewModel, viewGroup, StateFlowKt.MutableStateFlow(configurationBasedDimensions), textView, textView2, keyguardIndicationController, null), 3));
        return disposableHandles;
    }
}
