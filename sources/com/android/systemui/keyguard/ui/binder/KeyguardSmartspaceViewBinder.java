package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInLayer;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardSmartspaceViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
        final /* synthetic */ KeyguardClockViewModel $clockViewModel;
        final /* synthetic */ ConstraintLayout $keyguardRootView;
        final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02271 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
            final /* synthetic */ KeyguardClockViewModel $clockViewModel;
            final /* synthetic */ ConstraintLayout $keyguardRootView;
            final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02281 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        Boolean bool2 = (Boolean) obj2;
                        bool2.booleanValue();
                        return new Pair(bool, bool2);
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02281(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                    return new C02281(this.$keyguardRootView, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(this.$smartspaceViewModel.isWeatherVisible, this.$clockViewModel.hasCustomWeatherDataDisplay, AnonymousClass3.INSTANCE);
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass4, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02291 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ((Number) obj).intValue();
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        AodBurnInLayer aodBurnInLayer = (AodBurnInLayer) constraintLayout.findViewById(R.id.burn_in_layer);
                        if (aodBurnInLayer != null) {
                            View viewRequireViewById = constraintLayout.requireViewById(R.id.bc_smartspace_view);
                            if (viewRequireViewById.getVisibility() == 0) {
                                aodBurnInLayer.addView(viewRequireViewById);
                            } else {
                                aodBurnInLayer.removeView(viewRequireViewById);
                            }
                        }
                        AodBurnInLayer aodBurnInLayer2 = keyguardClockViewModel.burnInLayer;
                        if (aodBurnInLayer2 != null) {
                            aodBurnInLayer2.updatePostLayout();
                        }
                        this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                    return new AnonymousClass2(this.$keyguardRootView, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$smartspaceViewModel.bcSmartspaceVisibility;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C02291 c02291 = new C02291();
                        c02291.$keyguardRootView = constraintLayout;
                        c02291.$clockViewModel = keyguardClockViewModel;
                        c02291.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c02291, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ int $smallViewId;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class C02303 extends AdaptedFunctionReference implements Function3 {
                    public static final C02303 INSTANCE = new C02303();

                    public C02303() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        Boolean bool2 = (Boolean) obj2;
                        bool2.booleanValue();
                        return new Pair(bool, bool2);
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$3$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ int $smallViewId;
                    public /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Pair pair = (Pair) obj;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                        if (zBooleanValue && zBooleanValue2) {
                            View viewFindViewById = constraintLayout.findViewById(this.$smallViewId);
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(8);
                            }
                            AodBurnInLayer aodBurnInLayer = (AodBurnInLayer) constraintLayout.findViewById(R.id.burn_in_layer);
                            if (aodBurnInLayer != null && keyguardSmartspaceViewModel.isSmartspaceEnabled && keyguardSmartspaceViewModel.isDateWeatherDecoupled) {
                                aodBurnInLayer.removeView(constraintLayout.requireViewById(R.id.date_smartspace_view));
                            }
                        } else {
                            AodBurnInLayer aodBurnInLayer2 = (AodBurnInLayer) constraintLayout.findViewById(R.id.burn_in_layer);
                            if (aodBurnInLayer2 != null && keyguardSmartspaceViewModel.isSmartspaceEnabled && keyguardSmartspaceViewModel.isDateWeatherDecoupled) {
                                aodBurnInLayer2.addView(constraintLayout.requireViewById(R.id.date_smartspace_view));
                            }
                        }
                        AodBurnInLayer aodBurnInLayer3 = this.$clockViewModel.burnInLayer;
                        if (aodBurnInLayer3 != null) {
                            aodBurnInLayer3.updatePostLayout();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, int i, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$smallViewId = i;
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$clockViewModel, this.$keyguardRootView, this.$smallViewId, this.$smartspaceViewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(keyguardClockViewModel.isLargeClockVisible, keyguardClockViewModel.shouldDateWeatherBeBelowLargeClock, C02303.INSTANCE);
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        int i2 = this.$smallViewId;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        KeyguardClockViewModel keyguardClockViewModel2 = this.$clockViewModel;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$keyguardRootView = constraintLayout;
                        anonymousClass4.$smallViewId = i2;
                        anonymousClass4.$smartspaceViewModel = keyguardSmartspaceViewModel;
                        anonymousClass4.$clockViewModel = keyguardClockViewModel2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass4, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ int $largeViewId;
                final /* synthetic */ int $smallViewId;
                final /* synthetic */ int $yBuffer;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$4$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        Boolean bool2 = (Boolean) obj2;
                        bool2.booleanValue();
                        return new Triple(bool, bool2, VRectF.m2480boximpl(((VRectF) obj3).m2504unboximpl()));
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$4$4, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02314 implements FlowCollector {
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ int $largeViewId;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ int $smallViewId;
                    public /* synthetic */ int $yBuffer;

                    public /* synthetic */ C02314(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        View viewFindViewById;
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                Triple triple = (Triple) obj;
                                ConstraintLayout constraintLayout = this.$keyguardRootView;
                                boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                                long jM2504unboximpl = ((VRectF) triple.component3()).m2504unboximpl();
                                if (zBooleanValue) {
                                    View viewFindViewById2 = constraintLayout.findViewById(this.$smallViewId);
                                    if (viewFindViewById2 != null) {
                                        viewFindViewById2.setVisibility(8);
                                    }
                                    if (zBooleanValue2 && !VRectF.m2490equalsimpl0(jM2504unboximpl, VRectF.Companion.m2508getZEROqtTiCRM())) {
                                        View viewFindViewById3 = constraintLayout.findViewById(R.id.date_smartspace_view_large);
                                        int height = viewFindViewById3 != null ? viewFindViewById3.getHeight() : 0;
                                        View viewFindViewById4 = constraintLayout.findViewById(this.$largeViewId);
                                        if (viewFindViewById4 != null) {
                                            int i2 = this.$yBuffer;
                                            int height2 = viewFindViewById4.getHeight();
                                            viewFindViewById4.setTop((int) (VRectF.m2491getBottomimpl(jM2504unboximpl) + i2 + ((height - height2) / 2)));
                                            viewFindViewById4.setBottom(viewFindViewById4.getTop() + height2);
                                        }
                                    }
                                }
                                break;
                            default:
                                Triple triple2 = (Triple) obj;
                                ConstraintLayout constraintLayout2 = this.$keyguardRootView;
                                boolean zBooleanValue3 = ((Boolean) triple2.component1()).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) triple2.component2()).booleanValue();
                                long jM2504unboximpl2 = ((VRectF) triple2.component3()).m2504unboximpl();
                                if (!zBooleanValue3) {
                                    View viewFindViewById5 = constraintLayout2.findViewById(this.$smallViewId);
                                    if (viewFindViewById5 != null) {
                                        viewFindViewById5.setVisibility(8);
                                    }
                                    if (!zBooleanValue4 && !VRectF.m2490equalsimpl0(jM2504unboximpl2, VRectF.Companion.m2508getZEROqtTiCRM()) && (viewFindViewById = constraintLayout2.findViewById(this.$largeViewId)) != null) {
                                        int i3 = this.$yBuffer;
                                        int width = viewFindViewById.getWidth();
                                        if (!viewFindViewById.isLayoutRtl()) {
                                            viewFindViewById.setLeft((int) (VRectF.m2495getRightimpl(jM2504unboximpl2) + i3));
                                            viewFindViewById.setRight(viewFindViewById.getLeft() + width);
                                        } else {
                                            viewFindViewById.setRight((int) (VRectF.m2494getLeftimpl(jM2504unboximpl2) - i3));
                                            viewFindViewById.setLeft(viewFindViewById.getRight() - width);
                                        }
                                    }
                                }
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, int i, int i2, int i3, Continuation continuation) {
                    super(2, continuation);
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$smallViewId = i;
                    this.$largeViewId = i2;
                    this.$yBuffer = i3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$clockViewModel, this.$keyguardRootView, this.$smallViewId, this.$largeViewId, this.$yBuffer, continuation);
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
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(keyguardClockViewModel.isLargeClockVisible, keyguardClockViewModel.shouldDateWeatherBeBelowLargeClock, keyguardClockViewModel.clockEventController.largeClockBounds, AnonymousClass3.INSTANCE);
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        int i2 = this.$smallViewId;
                        int i3 = this.$largeViewId;
                        int i4 = this.$yBuffer;
                        C02314 c02314 = new C02314(0);
                        c02314.$keyguardRootView = constraintLayout;
                        c02314.$smallViewId = i2;
                        c02314.$largeViewId = i3;
                        c02314.$yBuffer = i4;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine.collect(c02314, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ int $largeViewId;
                final /* synthetic */ int $smallViewId;
                final /* synthetic */ int $xBuffer;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$5$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        Boolean bool2 = (Boolean) obj2;
                        bool2.booleanValue();
                        return new Triple(bool, bool2, VRectF.m2480boximpl(((VRectF) obj3).m2504unboximpl()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, int i, int i2, int i3, Continuation continuation) {
                    super(2, continuation);
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$largeViewId = i;
                    this.$smallViewId = i2;
                    this.$xBuffer = i3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$clockViewModel, this.$keyguardRootView, this.$largeViewId, this.$smallViewId, this.$xBuffer, continuation);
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
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(keyguardClockViewModel.isLargeClockVisible, keyguardClockViewModel.shouldDateWeatherBeBelowSmallClock, keyguardClockViewModel.clockEventController.smallClockBounds, AnonymousClass3.INSTANCE);
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        int i3 = this.$largeViewId;
                        int i4 = this.$smallViewId;
                        int i5 = this.$xBuffer;
                        AnonymousClass4.C02314 c02314 = new AnonymousClass4.C02314(i2);
                        c02314.$keyguardRootView = constraintLayout;
                        c02314.$smallViewId = i3;
                        c02314.$largeViewId = i4;
                        c02314.$yBuffer = i5;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine.collect(c02314, this) == coroutineSingletons) {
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
            public C02271(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                super(2, continuation);
                this.$keyguardRootView = constraintLayout;
                this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                this.$clockViewModel = keyguardClockViewModel;
                this.$blueprintInteractor = keyguardBlueprintInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                ConstraintLayout constraintLayout = this.$keyguardRootView;
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                C02271 c02271 = new C02271(constraintLayout, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, continuation);
                c02271.L$0 = obj;
                return c02271;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02271 c02271 = (C02271) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02271.invokeSuspend(unit);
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
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#clockViewModel.hasCustomWeatherDataDisplay", null, null, new C02281(this.$keyguardRootView, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, null), 6);
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel2 = this.$smartspaceViewModel;
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#smartspaceViewModel.bcSmartspaceVisibility", null, null, new AnonymousClass2(this.$keyguardRootView, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel2, null), 6);
                int dimensionPixelSize = this.$keyguardRootView.getContext().getResources().getDimensionPixelSize(R.dimen.smartspace_padding_horizontal);
                int dimensionPixelSize2 = this.$keyguardRootView.getContext().getResources().getDimensionPixelSize(R.dimen.smartspace_padding_vertical);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#smartspaceViewModel.isLargeClockVisible", null, null, new AnonymousClass3(this.$clockViewModel, this.$keyguardRootView, R.id.date_smartspace_view, this.$smartspaceViewModel, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#clockEventController.largeClockBounds", null, null, new AnonymousClass4(this.$clockViewModel, this.$keyguardRootView, R.id.date_smartspace_view, R.id.date_smartspace_view_large, dimensionPixelSize2, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#clockEventController.smallClockBounds", null, null, new AnonymousClass5(this.$clockViewModel, this.$keyguardRootView, R.id.date_smartspace_view_large, R.id.date_smartspace_view, dimensionPixelSize, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
            super(3, continuation);
            this.$keyguardRootView = constraintLayout;
            this.$smartspaceViewModel = keyguardSmartspaceViewModel;
            this.$clockViewModel = keyguardClockViewModel;
            this.$blueprintInteractor = keyguardBlueprintInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ConstraintLayout constraintLayout = this.$keyguardRootView;
            KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
            KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(constraintLayout, this.$blueprintInteractor, keyguardClockViewModel, keyguardSmartspaceViewModel, (Continuation) obj3);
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
                ConstraintLayout constraintLayout = this.$keyguardRootView;
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                C02271 c02271 = new C02271(constraintLayout, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02271, this) == coroutineSingletons) {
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

    public static final RepeatWhenAttachedKt$repeatWhenAttached$1 bind(ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(constraintLayout, keyguardBlueprintInteractor, keyguardClockViewModel, keyguardSmartspaceViewModel, null), 3);
    }
}
