package com.android.systemui.keyguard.ui.binder;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.AuthInteractionProperties;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.view.ViewExtKt$onLayoutChanged$2;
import com.android.systemui.common.ui.view.ViewExtKt$onTouchListener$1;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor;
import com.android.systemui.deviceentry.shared.model.BiometricMessage;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.StateToValue;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.BurnInParameters;
import com.android.systemui.keyguard.ui.viewmodel.BurnInScaleViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludingAppDeviceEntryMessageViewModel;
import com.android.systemui.keyguard.ui.viewmodel.TransitionData;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.temporarydisplay.ViewPriority;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.temporarydisplay.chipbar.ChipbarInfo;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.wm.shell.R;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardRootViewBinder {
    public static final AuthInteractionProperties authInteractionProperties;
    public static final Set authUiIds = null;
    public static final int bcSmartspaceId;
    public static final int deviceEntryIcon;
    public static final int endButton;
    public static final int indicationArea;
    public static final int largeClockDateId;
    public static final int largeClockId;
    public static final int nsslPlaceholderId;
    public static final int startButton;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnLayoutChange implements View.OnLayoutChangeListener {
        public KeyguardBlueprintViewModel blueprintViewModel;
        public StateFlowImpl burnInParams;
        public Map childViews;
        public Logger logger;
        public TransitionData prevTransition;
        public KeyguardSmartspaceViewModel smartspaceViewModel;
        public KeyguardRootViewModel viewModel;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Object value;
            BurnInParameters burnInParameters;
            int iMin;
            int iIntValue = ((Number) this.smartspaceViewModel.bcSmartspaceVisibility.$$delegate_0.getValue()).intValue();
            View view2 = (View) this.childViews.get(Integer.valueOf(KeyguardRootViewBinder.bcSmartspaceId));
            boolean z = iIntValue != (view2 != null ? view2.getVisibility() : 8);
            View view3 = (View) this.childViews.get(Integer.valueOf(KeyguardRootViewBinder.nsslPlaceholderId));
            if (view3 != null) {
                TransitionData transitionData = (TransitionData) this.blueprintViewModel.currentTransition.$$delegate_0.getValue();
                boolean z2 = transitionData != null && transitionData.config.type.getAnimateNotifChanges();
                if (Intrinsics.areEqual(this.prevTransition, transitionData) && z2 && !z) {
                    Logger.w$default(this.logger, "Skipping onNotificationContainerBoundsChanged during transition", null, 2, null);
                    return;
                }
                this.prevTransition = transitionData;
                KeyguardRootViewModel keyguardRootViewModel = this.viewModel;
                float top = view3.getTop();
                float bottom = view3.getBottom();
                boolean z3 = z2 || z;
                KeyguardInteractor keyguardInteractor = keyguardRootViewModel.keyguardInteractor;
                NotificationContainerBounds notificationContainerBounds = new NotificationContainerBounds(top, bottom, z3);
                StateFlowImpl stateFlowImpl = keyguardInteractor._notificationPlaceholderBounds;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, notificationContainerBounds);
            }
            StateFlowImpl stateFlowImpl2 = this.burnInParams;
            do {
                value = stateFlowImpl2.getValue();
                burnInParameters = (BurnInParameters) value;
                iMin = Integer.MAX_VALUE;
                for (Map.Entry entry : this.childViews.entrySet()) {
                    ((Number) entry.getKey()).intValue();
                    View view4 = (View) entry.getValue();
                    int id = view4.getId();
                    int i9 = KeyguardRootViewBinder.largeClockId;
                    iMin = Math.min(iMin, (id == R.id.burn_in_layer || view4.getVisibility() != 0 || view4.getWidth() <= 0 || view4.getHeight() <= 0) ? Integer.MAX_VALUE : view4.getTop());
                }
            } while (!stateFlowImpl2.compareAndSet(value, BurnInParameters.copy$default(burnInParameters, 0, iMin, null, null, 13)));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ FalsingManager $falsingManager;
        public /* synthetic */ KeyguardRootViewModel $viewModel;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            FalsingManager falsingManager = this.$falsingManager;
            if (falsingManager == null || falsingManager.isFalseTap(1)) {
                return false;
            }
            KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            StateFlowImpl stateFlowImpl = keyguardRootViewModel.keyguardInteractor.repository.lastRootViewTapPosition;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, point);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Map $childViews;
        final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
        final /* synthetic */ MSDLPlayer $msdlPlayer;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardRootViewModel $viewModel;
        final /* synthetic */ ViewStateAccessor $viewState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Map $childViews;
            final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardRootViewModel $viewModel;
            final /* synthetic */ ViewStateAccessor $viewState;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02101 extends SuspendLambda implements Function2 {
                final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
                final /* synthetic */ MSDLPlayer $msdlPlayer;
                final /* synthetic */ VibratorHelper $vibratorHelper;
                final /* synthetic */ ViewGroup $view;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02111 implements FlowCollector {
                    public /* synthetic */ MSDLPlayer $msdlPlayer;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02111(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                                if (mSDLPlayer != null) {
                                    mSDLPlayer.playToken(MSDLToken.UNLOCK, KeyguardRootViewBinder.authInteractionProperties);
                                }
                                break;
                            default:
                                MSDLPlayer mSDLPlayer2 = this.$msdlPlayer;
                                if (mSDLPlayer2 != null) {
                                    mSDLPlayer2.playToken(MSDLToken.FAILURE, KeyguardRootViewBinder.authInteractionProperties);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02101(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
                    this.$msdlPlayer = mSDLPlayer;
                    this.$vibratorHelper = vibratorHelper;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02101(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$deviceEntryHapticsInteractor.playSuccessHapticOnDeviceEntry;
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        C02111 c02111 = new C02111(0);
                        c02111.$msdlPlayer = mSDLPlayer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02111, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02122 extends SuspendLambda implements Function2 {
                final /* synthetic */ DeviceEntryHapticsInteractor $deviceEntryHapticsInteractor;
                final /* synthetic */ MSDLPlayer $msdlPlayer;
                final /* synthetic */ VibratorHelper $vibratorHelper;
                final /* synthetic */ ViewGroup $view;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02122(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
                    this.$msdlPlayer = mSDLPlayer;
                    this.$vibratorHelper = vibratorHelper;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02122(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02122) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$deviceEntryHapticsInteractor.playErrorHaptic;
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        C02101.C02111 c02111 = new C02101.C02111(i2);
                        c02111.$msdlPlayer = mSDLPlayer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02111, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$3$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02131 implements FlowCollector {
                    public /* synthetic */ Object $clipBounds;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $view;

                    public /* synthetic */ C02131(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                Integer num = (Integer) obj;
                                if (num != null) {
                                    Rect rect = (Rect) this.$clipBounds;
                                    ViewGroup viewGroup = (ViewGroup) this.$view;
                                    rect.top = num.intValue();
                                    rect.left = viewGroup.getLeft();
                                    rect.right = viewGroup.getRight();
                                    rect.bottom = viewGroup.getBottom();
                                    ((ViewGroup) this.$view).setClipBounds((Rect) this.$clipBounds);
                                } else {
                                    ((ViewGroup) this.$view).setClipBounds(null);
                                }
                                break;
                            case 1:
                                float fFloatValue = ((Number) obj).floatValue();
                                ((ViewGroup) this.$view).setAlpha(fFloatValue);
                                Map map = (Map) this.$clipBounds;
                                int i2 = KeyguardRootViewBinder.largeClockId;
                                View view = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.burn_in_layer, map);
                                if (view != null) {
                                    view.setAlpha(fFloatValue);
                                }
                                View view2 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.keyguard_slice_view, (Map) this.$clipBounds);
                                if (view2 != null) {
                                    view2.setAlpha(fFloatValue);
                                }
                                break;
                            default:
                                if (((TransitionData) obj) == null) {
                                    View view3 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(KeyguardRootViewBinder.nsslPlaceholderId, (Map) this.$view);
                                    if (view3 != null) {
                                        KeyguardRootViewModel keyguardRootViewModel = (KeyguardRootViewModel) this.$clipBounds;
                                        float top = view3.getTop();
                                        float bottom = view3.getBottom();
                                        KeyguardInteractor keyguardInteractor = keyguardRootViewModel.keyguardInteractor;
                                        NotificationContainerBounds notificationContainerBounds = new NotificationContainerBounds(top, bottom, true);
                                        StateFlowImpl stateFlowImpl = keyguardInteractor._notificationPlaceholderBounds;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, notificationContainerBounds);
                                    }
                                }
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardRootViewModel keyguardRootViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$view, continuation);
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
                        Rect rect = new Rect();
                        SafeFlow safeFlow = this.$viewModel.topClippingBounds;
                        ViewGroup viewGroup = this.$view;
                        C02131 c02131 = new C02131(0);
                        c02131.$view = viewGroup;
                        c02131.$clipBounds = rect;
                        VarHandle.storeStoreFence();
                        this.L$0 = null;
                        this.label = 1;
                        if (safeFlow.collect(c02131, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map $childViews;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                final /* synthetic */ ViewStateAccessor $viewState;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardRootViewModel keyguardRootViewModel, ViewStateAccessor viewStateAccessor, ViewGroup viewGroup, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$viewState = viewStateAccessor;
                    this.$view = viewGroup;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$viewState, this.$view, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlowAlpha = this.$viewModel.alpha(this.$viewState);
                        ViewGroup viewGroup = this.$view;
                        Map map = this.$childViews;
                        AnonymousClass3.C02131 c02131 = new AnonymousClass3.C02131(i2);
                        c02131.$view = viewGroup;
                        c02131.$clipBounds = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlowAlpha.collect(c02131, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$6$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02141 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ ViewGroup $view;

                    public /* synthetic */ C02141(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                this.$view.setScaleX(fFloatValue);
                                this.$view.setScaleY(fFloatValue);
                                break;
                            default:
                                this.$view.setVisibility(((Boolean) obj).booleanValue() ? 4 : 0);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(KeyguardRootViewModel keyguardRootViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$view, continuation);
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
                        SafeFlow safeFlow = this.$viewModel.scaleFromZoomOut;
                        ViewGroup viewGroup = this.$view;
                        C02141 c02141 = new C02141(0);
                        c02141.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02141, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$7$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02151 implements FlowCollector {
                    public /* synthetic */ Map $childViews;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02151(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        KeyguardState keyguardState;
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                Map map = this.$childViews;
                                int i2 = KeyguardRootViewBinder.largeClockId;
                                View view = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.burn_in_layer, map);
                                if (view != null) {
                                    view.setTranslationY(fFloatValue);
                                }
                                View view2 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.keyguard_slice_view, this.$childViews);
                                if (view2 != null) {
                                    view2.setTranslationY(fFloatValue);
                                }
                                View view3 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(KeyguardRootViewBinder.largeClockId, this.$childViews);
                                if (view3 != null) {
                                    view3.setTranslationY(fFloatValue);
                                }
                                View view4 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(KeyguardRootViewBinder.largeClockDateId, this.$childViews);
                                if (view4 != null) {
                                    view4.setTranslationY(fFloatValue);
                                }
                                View view5 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.aod_promoted_notification_frame, this.$childViews);
                                if (view5 != null) {
                                    view5.setTranslationY(fFloatValue);
                                }
                                View view6 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.aod_notification_icon_container, this.$childViews);
                                if (view6 != null) {
                                    view6.setTranslationY(fFloatValue);
                                }
                                break;
                            case 1:
                                StateToValue stateToValue = (StateToValue) obj;
                                Float f = stateToValue.value;
                                if (f != null) {
                                    float fFloatValue2 = f.floatValue();
                                    KeyguardState keyguardState2 = KeyguardState.AOD;
                                    KeyguardState keyguardState3 = stateToValue.from;
                                    if (keyguardState3 == keyguardState2 || (keyguardState = stateToValue.to) == keyguardState2) {
                                        Map map2 = this.$childViews;
                                        int i3 = KeyguardRootViewBinder.largeClockId;
                                        View view7 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.burn_in_layer, map2);
                                        if (view7 != null) {
                                            view7.setTranslationX(fFloatValue2);
                                        }
                                        View view8 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.keyguard_slice_view, this.$childViews);
                                        if (view8 != null) {
                                            view8.setTranslationX(fFloatValue2);
                                        }
                                        View view9 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.aod_promoted_notification_frame, this.$childViews);
                                        if (view9 != null) {
                                            view9.setTranslationX(fFloatValue2);
                                        }
                                        View view10 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.aod_notification_icon_container, this.$childViews);
                                        if (view10 != null) {
                                            view10.setTranslationX(fFloatValue2);
                                        }
                                    } else {
                                        KeyguardState keyguardState4 = KeyguardState.GLANCEABLE_HUB;
                                        if (keyguardState3 == keyguardState4 || keyguardState == keyguardState4) {
                                            for (Map.Entry entry : this.$childViews.entrySet()) {
                                                int iIntValue = ((Number) entry.getKey()).intValue();
                                                View view11 = (View) entry.getValue();
                                                if (iIntValue != KeyguardRootViewBinder.indicationArea && iIntValue != KeyguardRootViewBinder.startButton && iIntValue != KeyguardRootViewBinder.endButton && iIntValue != KeyguardRootViewBinder.deviceEntryIcon) {
                                                    view11.setTranslationX(fFloatValue2);
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 2:
                                int iIntValue2 = ((Number) obj).intValue();
                                Map map3 = this.$childViews;
                                int i4 = KeyguardRootViewBinder.largeClockId;
                                View view12 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.burn_in_layer, map3);
                                if (view12 != null) {
                                    view12.setVisibility(iIntValue2);
                                }
                                View view13 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.keyguard_slice_view, this.$childViews);
                                if (view13 != null) {
                                    view13.setVisibility(iIntValue2);
                                }
                                break;
                            default:
                                BurnInScaleViewModel burnInScaleViewModel = (BurnInScaleViewModel) obj;
                                boolean z = burnInScaleViewModel.scaleClockOnly;
                                float f2 = burnInScaleViewModel.scale;
                                if (z) {
                                    View view14 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(KeyguardRootViewBinder.largeClockId, this.$childViews);
                                    if (view14 != null) {
                                        view14.setScaleX(f2);
                                        view14.setScaleY(f2);
                                    }
                                }
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.translationY;
                        Map map = this.$childViews;
                        C02151 c02151 = new C02151(0);
                        c02151.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02151, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$2$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.translationX;
                        Map map = this.$childViews;
                        AnonymousClass7.C02151 c02151 = new AnonymousClass7.C02151(i2);
                        c02151.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02151, this) == coroutineSingletons) {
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
            public AnonymousClass1(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, ViewStateAccessor viewStateAccessor, Map map, Continuation continuation) {
                super(2, continuation);
                this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
                this.$vibratorHelper = vibratorHelper;
                this.$msdlPlayer = mSDLPlayer;
                this.$view = viewGroup;
                this.$viewModel = keyguardRootViewModel;
                this.$viewState = viewStateAccessor;
                this.$childViews = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deviceEntryHapticsInteractor, this.$vibratorHelper, this.$msdlPlayer, this.$view, this.$viewModel, this.$viewState, this.$childViews, continuation);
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
                VibratorHelper vibratorHelper;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DeviceEntryHapticsInteractor deviceEntryHapticsInteractor = this.$deviceEntryHapticsInteractor;
                if (deviceEntryHapticsInteractor != null && (vibratorHelper = this.$vibratorHelper) != null) {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02101(deviceEntryHapticsInteractor, this.$msdlPlayer, vibratorHelper, this.$view, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02122(this.$deviceEntryHapticsInteractor, this.$msdlPlayer, this.$vibratorHelper, this.$view, null), 7);
                }
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#topClippingBounds", null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#alpha", null, null, new AnonymousClass4(this.$viewModel, this.$viewState, this.$view, this.$childViews, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#zoomOut", null, null, new AnonymousClass6(this.$viewModel, this.$view, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#translationY", null, null, new AnonymousClass7(this.$viewModel, this.$childViews, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardRootViewBinder#translationX", null, null, new AnonymousClass8(this.$viewModel, this.$childViews, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, ViewStateAccessor viewStateAccessor, Map map, Continuation continuation) {
            super(3, continuation);
            this.$deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
            this.$vibratorHelper = vibratorHelper;
            this.$msdlPlayer = mSDLPlayer;
            this.$view = viewGroup;
            this.$viewModel = keyguardRootViewModel;
            this.$viewState = viewStateAccessor;
            this.$childViews = map;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$deviceEntryHapticsInteractor, this.$vibratorHelper, this.$msdlPlayer, this.$view, this.$viewModel, this.$viewState, this.$childViews, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deviceEntryHapticsInteractor, this.$vibratorHelper, this.$msdlPlayer, this.$view, this.$viewModel, this.$viewState, this.$childViews, null);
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
        final /* synthetic */ MutableStateFlow $burnInParams;
        final /* synthetic */ Map $childViews;
        final /* synthetic */ ChipbarCoordinator $chipbarCoordinator;
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ OccludingAppDeviceEntryMessageViewModel $occludingAppDeviceEntryMessageViewModel;
        final /* synthetic */ ShadeInteractor $shadeInteractor;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardRootViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
            final /* synthetic */ MutableStateFlow $burnInParams;
            final /* synthetic */ Map $childViews;
            final /* synthetic */ ChipbarCoordinator $chipbarCoordinator;
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ OccludingAppDeviceEntryMessageViewModel $occludingAppDeviceEntryMessageViewModel;
            final /* synthetic */ ShadeInteractor $shadeInteractor;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardRootViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02161 extends SuspendLambda implements Function2 {
                final /* synthetic */ ChipbarCoordinator $chipbarCoordinator;
                final /* synthetic */ OccludingAppDeviceEntryMessageViewModel $occludingAppDeviceEntryMessageViewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02171 implements FlowCollector {
                    public /* synthetic */ Dumpable $chipbarCoordinator;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02171(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                BiometricMessage biometricMessage = (BiometricMessage) obj;
                                ChipbarCoordinator chipbarCoordinator = (ChipbarCoordinator) this.$chipbarCoordinator;
                                if ((biometricMessage != null ? biometricMessage.message : null) == null) {
                                    chipbarCoordinator.getClass();
                                    chipbarCoordinator.removeView("occluding_app_device_entry_unlock_msg", "occludingAppMsgNull");
                                } else {
                                    chipbarCoordinator.getClass();
                                    int i2 = KeyguardRootViewBinder.largeClockId;
                                    chipbarCoordinator.displayView(new ChipbarInfo(new TintedIcon(new Icon.Resource(R.drawable.ic_lock, null), Integer.valueOf(android.R.color.materialColorOnTertiary)), new Text.Loaded(biometricMessage.message), null, null, false, "OccludingAppUnlockMsgChip", "OCCLUDING_APP_UNLOCK_MSG_CHIP", 3500, "occluding_app_device_entry_unlock_msg", ViewPriority.CRITICAL, null));
                                }
                                break;
                            default:
                                BurnInParameters burnInParametersCopy$default = (BurnInParameters) obj;
                                StateFlowImpl stateFlowImpl = ((KeyguardRootViewModel) this.$chipbarCoordinator).aodBurnInViewModel.burnInParams;
                                if (burnInParametersCopy$default.minViewY < burnInParametersCopy$default.topInset) {
                                    Log.w("AodBurnInViewModel", "minViewY is below topInset: " + burnInParametersCopy$default);
                                    burnInParametersCopy$default = BurnInParameters.copy$default(burnInParametersCopy$default, 0, burnInParametersCopy$default.topInset, null, null, 13);
                                }
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, burnInParametersCopy$default);
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02161(OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel, ChipbarCoordinator chipbarCoordinator, Continuation continuation) {
                    super(2, continuation);
                    this.$occludingAppDeviceEntryMessageViewModel = occludingAppDeviceEntryMessageViewModel;
                    this.$chipbarCoordinator = chipbarCoordinator;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02161(this.$occludingAppDeviceEntryMessageViewModel, this.$chipbarCoordinator, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02161) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ChannelFlowTransformLatest channelFlowTransformLatest;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel = this.$occludingAppDeviceEntryMessageViewModel;
                        if (occludingAppDeviceEntryMessageViewModel != null && (channelFlowTransformLatest = occludingAppDeviceEntryMessageViewModel.message) != null) {
                            ChipbarCoordinator chipbarCoordinator = this.$chipbarCoordinator;
                            C02171 c02171 = new C02171(0);
                            c02171.$chipbarCoordinator = chipbarCoordinator;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (channelFlowTransformLatest.collect(c02171, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$childViews, continuation);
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
                        SafeFlow safeFlow = this.$viewModel.burnInLayerVisibility;
                        Map map = this.$childViews;
                        AnonymousClass2.AnonymousClass1.AnonymousClass7.C02151 c02151 = new AnonymousClass2.AnonymousClass1.AnonymousClass7.C02151(2);
                        c02151.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02151, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$3, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02183 extends SuspendLambda implements Function2 {
                final /* synthetic */ Map $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02183(KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02183(this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02183) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.scale;
                        Map map = this.$childViews;
                        AnonymousClass2.AnonymousClass1.AnonymousClass7.C02151 c02151 = new AnonymousClass2.AnonymousClass1.AnonymousClass7.C02151(3);
                        c02151.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02151, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                final /* synthetic */ Map $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$blueprintViewModel = keyguardBlueprintViewModel;
                    this.$childViews = map;
                    this.$viewModel = keyguardRootViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$blueprintViewModel, this.$viewModel, this.$childViews, continuation);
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
                        ReadonlyStateFlow readonlyStateFlow = this.$blueprintViewModel.currentTransition;
                        Map map = this.$childViews;
                        KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
                        AnonymousClass2.AnonymousClass1.AnonymousClass3.C02131 c02131 = new AnonymousClass2.AnonymousClass1.AnonymousClass3.C02131(2);
                        c02131.$view = map;
                        c02131.$clipBounds = keyguardRootViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c02131, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                final /* synthetic */ Map $childViews;
                final /* synthetic */ ConfigurationState $configuration;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$5$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02191 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                    public /* synthetic */ Map $childViews;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02191(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Object obj2;
                        Object obj3;
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                AnimatedValue animatedValue = (AnimatedValue) obj;
                                if (animatedValue instanceof AnimatedValue.Animating) {
                                    obj2 = ((AnimatedValue.Animating) animatedValue).value;
                                } else {
                                    if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    obj2 = ((AnimatedValue.NotAnimating) animatedValue).value;
                                }
                                if (((Boolean) obj2).booleanValue()) {
                                    KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$blueprintViewModel;
                                    keyguardBlueprintViewModel.keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                                }
                                Map map = this.$childViews;
                                int i2 = KeyguardRootViewBinder.largeClockId;
                                View view = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.aod_notification_icon_container, map);
                                if (view != null) {
                                    KeyguardRootViewBinder.setAodNotifIconContainerIsVisible(view, animatedValue);
                                }
                                return unit;
                            default:
                                AnimatedValue animatedValue2 = (AnimatedValue) obj;
                                if (animatedValue2 instanceof AnimatedValue.Animating) {
                                    obj3 = ((AnimatedValue.Animating) animatedValue2).value;
                                } else {
                                    if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    obj3 = ((AnimatedValue.NotAnimating) animatedValue2).value;
                                }
                                if (((Boolean) obj3).booleanValue()) {
                                    KeyguardBlueprintViewModel keyguardBlueprintViewModel2 = this.$blueprintViewModel;
                                    keyguardBlueprintViewModel2.keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                                }
                                Map map2 = this.$childViews;
                                int i3 = KeyguardRootViewBinder.largeClockId;
                                View view2 = (View) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(R.id.aod_promoted_notification_frame, map2);
                                if (view2 != null) {
                                    KeyguardRootViewBinder.setAodPromotedNotifIsVisible(view2, animatedValue2);
                                }
                                return unit;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(ConfigurationState configurationState, KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintViewModel keyguardBlueprintViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$configuration = configurationState;
                    this.$viewModel = keyguardRootViewModel;
                    this.$blueprintViewModel = keyguardBlueprintViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$configuration, this.$viewModel, this.$blueprintViewModel, this.$childViews, continuation);
                    anonymousClass5.L$0 = obj;
                    return anonymousClass5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
                
                    if (r8.$$delegate_0.collect(r0, r7) == r1) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
                    /*
                        r7 = this;
                        java.lang.Object r0 = r7.L$0
                        kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                        kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r2 = r7.label
                        r3 = 2
                        r4 = 1
                        r5 = 0
                        if (r2 == 0) goto L25
                        if (r2 == r4) goto L21
                        if (r2 == r3) goto L19
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L19:
                        java.lang.Object r7 = r7.L$1
                        kotlinx.coroutines.flow.StateFlow r7 = (kotlinx.coroutines.flow.StateFlow) r7
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L64
                    L21:
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L3e
                    L25:
                        kotlin.ResultKt.throwOnFailure(r8)
                        com.android.systemui.common.ui.ConfigurationState r8 = r7.$configuration
                        r2 = 2131168130(0x7f070b82, float:1.7950553E38)
                        com.android.systemui.common.ui.ConfigurationStateImpl r8 = (com.android.systemui.common.ui.ConfigurationStateImpl) r8
                        com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 r8 = r8.getDimensionPixelSize(r2)
                        r7.L$0 = r5
                        r7.label = r4
                        java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.stateIn(r8, r0, r7)
                        if (r8 != r1) goto L3e
                        goto L63
                    L3e:
                        kotlinx.coroutines.flow.StateFlow r8 = (kotlinx.coroutines.flow.StateFlow) r8
                        com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel r8 = r7.$viewModel
                        kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r8.isNotifIconContainerVisible
                        com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$5$1 r0 = new com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$5$1
                        com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel r2 = r7.$blueprintViewModel
                        java.util.Map r4 = r7.$childViews
                        r6 = 0
                        r0.<init>(r6)
                        r0.$blueprintViewModel = r2
                        r0.$childViews = r4
                        java.lang.invoke.VarHandle.storeStoreFence()
                        r7.L$0 = r5
                        r7.L$1 = r5
                        r7.label = r3
                        kotlinx.coroutines.flow.StateFlow r8 = r8.$$delegate_0
                        java.lang.Object r7 = r8.collect(r0, r7)
                        if (r7 != r1) goto L64
                    L63:
                        return r1
                    L64:
                        kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
                        r7.<init>()
                        throw r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder.AnonymousClass3.AnonymousClass1.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintViewModel $blueprintViewModel;
                final /* synthetic */ Map $childViews;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(KeyguardBlueprintViewModel keyguardBlueprintViewModel, KeyguardRootViewModel keyguardRootViewModel, Map map, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardRootViewModel;
                    this.$blueprintViewModel = keyguardBlueprintViewModel;
                    this.$childViews = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$blueprintViewModel, this.$viewModel, this.$childViews, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlow = this.$viewModel.isAodPromotedNotifVisible;
                        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.$blueprintViewModel;
                        Map map = this.$childViews;
                        AnonymousClass5.C02191 c02191 = new AnonymousClass5.C02191(i2);
                        c02191.$blueprintViewModel = keyguardBlueprintViewModel;
                        c02191.$childViews = map;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlow.collect(c02191, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ ShadeInteractor $shadeInteractor;
                final /* synthetic */ ViewGroup $view;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(ShadeInteractor shadeInteractor, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$shadeInteractor = shadeInteractor;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$shadeInteractor, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = ((ShadeInteractorImpl) this.$shadeInteractor).isAnyFullyExpanded;
                        ViewGroup viewGroup = this.$view;
                        AnonymousClass2.AnonymousClass1.AnonymousClass6.C02141 c02141 = new AnonymousClass2.AnonymousClass1.AnonymousClass6.C02141(i2);
                        c02141.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c02141, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$3$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $burnInParams;
                final /* synthetic */ KeyguardRootViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(MutableStateFlow mutableStateFlow, KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$burnInParams = mutableStateFlow;
                    this.$viewModel = keyguardRootViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$burnInParams, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$burnInParams;
                        KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
                        C02161.C02171 c02171 = new C02161.C02171(i2);
                        c02171.$chipbarCoordinator = keyguardRootViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c02171, this) == coroutineSingletons) {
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
            public AnonymousClass1(ViewGroup viewGroup, LifecycleOwner lifecycleOwner, OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel, ChipbarCoordinator chipbarCoordinator, KeyguardRootViewModel keyguardRootViewModel, Map map, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, ShadeInteractor shadeInteractor, MutableStateFlow mutableStateFlow, Continuation continuation) {
                super(2, continuation);
                this.$view = viewGroup;
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$occludingAppDeviceEntryMessageViewModel = occludingAppDeviceEntryMessageViewModel;
                this.$chipbarCoordinator = chipbarCoordinator;
                this.$viewModel = keyguardRootViewModel;
                this.$childViews = map;
                this.$blueprintViewModel = keyguardBlueprintViewModel;
                this.$configuration = configurationState;
                this.$shadeInteractor = shadeInteractor;
                this.$burnInParams = mutableStateFlow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$$this$repeatWhenAttached, this.$occludingAppDeviceEntryMessageViewModel, this.$chipbarCoordinator, this.$viewModel, this.$childViews, this.$blueprintViewModel, this.$configuration, this.$shadeInteractor, this.$burnInParams, continuation);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02161(this.$occludingAppDeviceEntryMessageViewModel, this.$chipbarCoordinator, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02183(this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$blueprintViewModel, this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$configuration, this.$viewModel, this.$blueprintViewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$blueprintViewModel, this.$viewModel, this.$childViews, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$shadeInteractor, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$burnInParams, this.$viewModel, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ViewGroup viewGroup, OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel, ChipbarCoordinator chipbarCoordinator, KeyguardRootViewModel keyguardRootViewModel, Map map, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, ShadeInteractor shadeInteractor, MutableStateFlow mutableStateFlow, Continuation continuation) {
            super(3, continuation);
            this.$view = viewGroup;
            this.$occludingAppDeviceEntryMessageViewModel = occludingAppDeviceEntryMessageViewModel;
            this.$chipbarCoordinator = chipbarCoordinator;
            this.$viewModel = keyguardRootViewModel;
            this.$childViews = map;
            this.$blueprintViewModel = keyguardBlueprintViewModel;
            this.$configuration = configurationState;
            this.$shadeInteractor = shadeInteractor;
            this.$burnInParams = mutableStateFlow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$view, this.$occludingAppDeviceEntryMessageViewModel, this.$chipbarCoordinator, this.$viewModel, this.$childViews, this.$blueprintViewModel, this.$configuration, this.$shadeInteractor, this.$burnInParams, (Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, lifecycleOwner, this.$occludingAppDeviceEntryMessageViewModel, this.$chipbarCoordinator, this.$viewModel, this.$childViews, this.$blueprintViewModel, this.$configuration, this.$shadeInteractor, this.$burnInParams, null);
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements ViewGroup.OnHierarchyChangeListener {
        public /* synthetic */ Map $childViews;
        public /* synthetic */ KeyguardRootViewModel $viewModel;

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            this.$childViews.put(Integer.valueOf(view2.getId()), view2);
            KeyguardRootViewModel keyguardRootViewModel = this.$viewModel;
            int id = view2.getId();
            int i = KeyguardRootViewBinder.largeClockId;
            if (id == R.id.aod_promoted_notification_frame) {
                KeyguardRootViewBinder.setAodPromotedNotifIsVisible(view2, (AnimatedValue) keyguardRootViewModel.isAodPromotedNotifVisible.getValue());
            } else if (id == R.id.aod_notification_icon_container) {
                KeyguardRootViewBinder.setAodNotifIconContainerIsVisible(view2, (AnimatedValue) keyguardRootViewModel.isNotifIconContainerVisible.$$delegate_0.getValue());
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            this.$childViews.remove(Integer.valueOf(view2.getId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements DisposableHandle {
        public /* synthetic */ Map $childViews;
        public /* synthetic */ ViewGroup $view;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.$view.setOnHierarchyChangeListener(null);
            this.$childViews.clear();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$bind$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements View.OnApplyWindowInsetsListener {
        public /* synthetic */ StateFlowImpl $burnInParams;

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            Object value;
            int iSystemBars = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
            StateFlowImpl stateFlowImpl = this.$burnInParams;
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, BurnInParameters.copy$default((BurnInParameters) value, windowInsets.getInsetsIgnoringVisibility(iSystemBars).top, 0, null, null, 14)));
            return windowInsets;
        }
    }

    static {
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        largeClockId = clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE();
        largeClockDateId = R.id.date_smartspace_view_large;
        bcSmartspaceId = R.id.bc_smartspace_view;
        clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL();
        indicationArea = R.id.keyguard_indication_area;
        startButton = R.id.start_button;
        endButton = R.id.end_button;
        deviceEntryIcon = R.id.device_entry_icon_view;
        nsslPlaceholderId = R.id.nssl_placeholder;
        authInteractionProperties = new AuthInteractionProperties();
        ArraysKt.toSet(new Integer[]{Integer.valueOf(R.id.device_entry_icon_view), Integer.valueOf(R.id.keyguard_indication_area)});
    }

    public static final DisposableHandles bind(ViewGroup viewGroup, KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel, ChipbarCoordinator chipbarCoordinator, ShadeInteractor shadeInteractor, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, FalsingManager falsingManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, CoroutineDispatcher coroutineDispatcher, MSDLPlayer mSDLPlayer, LogBuffer logBuffer) {
        Object value;
        KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda1;
        KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda12;
        DisposableHandles disposableHandles = new DisposableHandles();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$falsingManager = falsingManager;
        anonymousClass1.$viewModel = keyguardRootViewModel;
        VarHandle.storeStoreFence();
        viewGroup.setOnTouchListener(anonymousClass1);
        ViewExtKt$onTouchListener$1 viewExtKt$onTouchListener$1 = new ViewExtKt$onTouchListener$1(0);
        viewExtKt$onTouchListener$1.$this_onTouchListener = viewGroup;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(viewExtKt$onTouchListener$1);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new BurnInParameters(0, 0, 15));
        KeyguardRootViewBinder$$ExternalSyntheticLambda1 keyguardRootViewBinder$$ExternalSyntheticLambda13 = new KeyguardRootViewBinder$$ExternalSyntheticLambda1(2);
        keyguardRootViewBinder$$ExternalSyntheticLambda13.f$0 = viewGroup;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new AnonymousClass2(deviceEntryHapticsInteractor, vibratorHelper, mSDLPlayer, viewGroup, keyguardRootViewModel, new ViewStateAccessor(keyguardRootViewBinder$$ExternalSyntheticLambda13), linkedHashMap, null), 2));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass3(viewGroup, occludingAppDeviceEntryMessageViewModel, chipbarCoordinator, keyguardRootViewModel, linkedHashMap, keyguardBlueprintViewModel, configurationState, shadeInteractor, stateFlowImplMutableStateFlow, null), 3));
        do {
            value = stateFlowImplMutableStateFlow.getValue();
            keyguardRootViewBinder$$ExternalSyntheticLambda1 = new KeyguardRootViewBinder$$ExternalSyntheticLambda1(0);
            keyguardRootViewBinder$$ExternalSyntheticLambda1.f$0 = linkedHashMap;
            VarHandle.storeStoreFence();
            keyguardRootViewBinder$$ExternalSyntheticLambda12 = new KeyguardRootViewBinder$$ExternalSyntheticLambda1(1);
            keyguardRootViewBinder$$ExternalSyntheticLambda12.f$0 = linkedHashMap;
            VarHandle.storeStoreFence();
        } while (!stateFlowImplMutableStateFlow.compareAndSet(value, BurnInParameters.copy$default((BurnInParameters) value, 0, 0, keyguardRootViewBinder$$ExternalSyntheticLambda1, keyguardRootViewBinder$$ExternalSyntheticLambda12, 3)));
        Logger logger = new Logger(logBuffer, "KeyguardRootViewBinder");
        OnLayoutChange onLayoutChange = new OnLayoutChange();
        onLayoutChange.viewModel = keyguardRootViewModel;
        onLayoutChange.blueprintViewModel = keyguardBlueprintViewModel;
        onLayoutChange.smartspaceViewModel = keyguardSmartspaceViewModel;
        onLayoutChange.childViews = linkedHashMap;
        onLayoutChange.burnInParams = stateFlowImplMutableStateFlow;
        onLayoutChange.logger = logger;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(onLayoutChange);
        ViewExtKt$onLayoutChanged$2 viewExtKt$onLayoutChanged$2 = new ViewExtKt$onLayoutChanged$2();
        viewExtKt$onLayoutChanged$2.$this_onLayoutChanged = viewGroup;
        viewExtKt$onLayoutChanged$2.$listener = onLayoutChange;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(viewExtKt$onLayoutChanged$2);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$childViews = linkedHashMap;
        anonymousClass5.$viewModel = keyguardRootViewModel;
        VarHandle.storeStoreFence();
        viewGroup.setOnHierarchyChangeListener(anonymousClass5);
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.$view = viewGroup;
        anonymousClass6.$childViews = linkedHashMap;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass6);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.$burnInParams = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        viewGroup.setOnApplyWindowInsetsListener(anonymousClass7);
        ViewExtKt$onTouchListener$1 viewExtKt$onTouchListener$12 = new ViewExtKt$onTouchListener$1(1);
        viewExtKt$onTouchListener$12.$this_onTouchListener = viewGroup;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(viewExtKt$onTouchListener$12);
        return disposableHandles;
    }

    public static void setAodNotifIconContainerIsVisible(View view, AnimatedValue animatedValue) {
        Object obj;
        int i;
        view.animate().cancel();
        KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 = new KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1(animatedValue, 1);
        boolean z = animatedValue instanceof AnimatedValue.Animating;
        if (z) {
            if (((Boolean) ((AnimatedValue.Animating) animatedValue).value).booleanValue()) {
                CrossFadeHelper.fadeIn(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
                return;
            } else {
                CrossFadeHelper.fadeOut(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
                return;
            }
        }
        if (z) {
            obj = ((AnimatedValue.Animating) animatedValue).value;
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                throw new NoWhenBranchMatchedException();
            }
            obj = ((AnimatedValue.NotAnimating) animatedValue).value;
        }
        if (((Boolean) obj).booleanValue()) {
            view.setAlpha(1.0f);
            i = 0;
        } else {
            view.setAlpha(0.0f);
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void setAodPromotedNotifIsVisible(View view, AnimatedValue animatedValue) {
        Object obj;
        view.animate().cancel();
        KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 = new KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1(animatedValue, 0);
        boolean z = animatedValue instanceof AnimatedValue.Animating;
        if (z) {
            if (!((Boolean) ((AnimatedValue.Animating) animatedValue).value).booleanValue()) {
                CrossFadeHelper.fadeOut(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
                return;
            }
            view.setAlpha(0.0f);
            view.setVisibility(0);
            CrossFadeHelper.fadeIn(view, keyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1);
            return;
        }
        if (z) {
            obj = ((AnimatedValue.Animating) animatedValue).value;
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                throw new NoWhenBranchMatchedException();
            }
            obj = ((AnimatedValue.NotAnimating) animatedValue).value;
        }
        if (((Boolean) obj).booleanValue()) {
            view.setAlpha(1.0f);
            view.setVisibility(0);
        } else {
            view.setAlpha(0.0f);
            view.setVisibility(8);
        }
    }
}
