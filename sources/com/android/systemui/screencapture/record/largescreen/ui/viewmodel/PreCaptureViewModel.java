package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModelImpl;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureFeaturesInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PreCaptureViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Context applicationContext;
    public final CoroutineScope backgroundScope;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 captureRegion$delegate;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 captureRegionButtonViewModels$delegate;
    public final StateFlowImpl captureRegionSource;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 captureType$delegate;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 captureTypeButtonViewModels$delegate;
    public final StateFlowImpl captureTypeSource;
    public final int displayId;
    public final DrawableLoaderViewModelImpl drawableLoaderViewModelImpl;
    public final LargeScreenCaptureFeaturesInteractor featuresInteractor;
    public final ScreenCaptureIconProvider iconProvider;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 icons$delegate;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 isShowingUi$delegate;
    public final StateFlowImpl isShowingUiFlow;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 regionBox$delegate;
    public final StateFlowImpl regionBoxSource;
    public final ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel;
    public final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    public final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    public final ScreenshotInteractor screenshotInteractor;
    public final StateFlowImpl toolbarBoundsSource;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 toolbarOpacity$delegate;
    public final StateFlowImpl toolbarOpacitySource;
    public final UiEventLogger uiEventLogger;
    public final WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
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
                ScreenCaptureIconProvider screenCaptureIconProvider = this.this$0.iconProvider;
                this.label = 1;
                screenCaptureIconProvider.getClass();
                Object objCollect = FlowKt.flow(new ScreenCaptureIconProvider$collectIcons$2(screenCaptureIconProvider, null)).collect(screenCaptureIconProvider._icons, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03072 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03072(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03072(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C03072) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel = this.this$0.screenCaptureRecordParametersViewModel;
                this.label = 1;
                screenCaptureRecordParametersViewModel.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2);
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
                PreCaptureViewModel preCaptureViewModel = this.this$0;
                StateFlowImpl stateFlowImpl = preCaptureViewModel.regionBoxSource;
                if (stateFlowImpl.getValue() == null) {
                    Rect bounds = preCaptureViewModel.windowManager.getCurrentWindowMetrics().getBounds();
                    Rect rect = new Rect(bounds);
                    rect.inset(bounds.width() / 4, bounds.height() / 4);
                    stateFlowImpl.updateState(null, rect);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = PreCaptureViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(PreCaptureViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C03072(PreCaptureViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(PreCaptureViewModel.this, null), 3);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreCaptureViewModel.class, "icons", "getIcons()Lcom/android/systemui/screencapture/record/largescreen/ui/viewmodel/ScreenCaptureIcons;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, new PropertyReference1Impl(PreCaptureViewModel.class, "isShowingUi", "isShowingUi()Z", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "captureType", "getCaptureType()Lcom/android/systemui/screencapture/record/largescreen/shared/model/ScreenCaptureType;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "captureRegion", "getCaptureRegion()Lcom/android/systemui/screencapture/record/largescreen/shared/model/ScreenCaptureRegion;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "regionBox", "getRegionBox()Landroid/graphics/Rect;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "toolbarOpacity", "getToolbarOpacity()F", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "captureTypeButtonViewModels", "getCaptureTypeButtonViewModels()Ljava/util/List;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "captureRegionButtonViewModels", "getCaptureRegionButtonViewModels()Ljava/util/List;", 0)};
    }

    public PreCaptureViewModel(int i, Context context, CoroutineScope coroutineScope, WindowManager windowManager, ScreenCaptureIconProvider screenCaptureIconProvider, ScreenshotInteractor screenshotInteractor, LargeScreenCaptureFeaturesInteractor largeScreenCaptureFeaturesInteractor, DrawableLoaderViewModelImpl drawableLoaderViewModelImpl, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, UiEventLogger uiEventLogger, ScreenCaptureUiParameters screenCaptureUiParameters, DaggerReferenceGlobalRootComponent.ScreenCaptureRecordUiComponentImpl.SwitchingProvider.AnonymousClass3 anonymousClass3) {
        super(false);
        this.displayId = i;
        this.applicationContext = context;
        this.backgroundScope = coroutineScope;
        this.windowManager = windowManager;
        this.iconProvider = screenCaptureIconProvider;
        this.screenshotInteractor = screenshotInteractor;
        this.featuresInteractor = largeScreenCaptureFeaturesInteractor;
        this.drawableLoaderViewModelImpl = drawableLoaderViewModelImpl;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.uiEventLogger = uiEventLogger;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.isShowingUiFlow = stateFlowImplMutableStateFlow;
        screenCaptureUiParameters.getClass();
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(ScreenCaptureType.SCREENSHOT);
        this.captureTypeSource = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(ScreenCaptureRegion.FULLSCREEN);
        this.captureRegionSource = stateFlowImplMutableStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this.regionBoxSource = stateFlowImplMutableStateFlow4;
        this.toolbarBoundsSource = StateFlowKt.MutableStateFlow(new Rect());
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this.toolbarOpacitySource = stateFlowImplMutableStateFlow5;
        this.screenCaptureRecordParametersViewModel = anonymousClass3.create();
        StateFlow stateFlow = screenCaptureIconProvider.icons;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(stateFlow);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.icons$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(kPropertyArr[0]);
        this.isShowingUi$delegate = hydratedStateOf(stateFlowImplMutableStateFlow).provideDelegate(kPropertyArr[1]);
        this.captureType$delegate = hydratedStateOf(stateFlowImplMutableStateFlow2).provideDelegate(kPropertyArr[2]);
        this.captureRegion$delegate = hydratedStateOf(stateFlowImplMutableStateFlow3).provideDelegate(kPropertyArr[3]);
        this.regionBox$delegate = hydratedStateOf(stateFlowImplMutableStateFlow4).provideDelegate(kPropertyArr[4]);
        this.toolbarOpacity$delegate = hydratedStateOf(stateFlowImplMutableStateFlow5).provideDelegate(kPropertyArr[5]);
        largeScreenCaptureFeaturesInteractor.getClass();
        this.captureTypeButtonViewModels$delegate = hydratedStateOf(FlowKt.flowCombine(stateFlowImplMutableStateFlow2, stateFlow, new PreCaptureViewModel$captureTypeButtonViewModels$2(this, null)), generateCaptureTypeButtonViewModels((ScreenCaptureType) stateFlowImplMutableStateFlow2.getValue(), null)).provideDelegate(kPropertyArr[6]);
        this.captureRegionButtonViewModels$delegate = hydratedStateOf(FlowKt.combine(stateFlowImplMutableStateFlow3, stateFlowImplMutableStateFlow2, stateFlow, new PreCaptureViewModel$captureRegionButtonViewModels$2(this, null)), generateCaptureRegionButtonViewModels((ScreenCaptureRegion) stateFlowImplMutableStateFlow3.getValue(), (ScreenCaptureType) stateFlowImplMutableStateFlow2.getValue(), null)).provideDelegate(kPropertyArr[7]);
    }

    public final void beginCapture() {
        StateFlowImpl stateFlowImpl = this.captureTypeSource;
        int iOrdinal = ((ScreenCaptureType) stateFlowImpl.getValue()).ordinal();
        CoroutineScope coroutineScope = this.backgroundScope;
        ScreenCaptureUiInteractor screenCaptureUiInteractor = this.screenCaptureUiInteractor;
        StateFlowImpl stateFlowImpl2 = this.isShowingUiFlow;
        StateFlowImpl stateFlowImpl3 = this.captureRegionSource;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            int iOrdinal2 = ((ScreenCaptureRegion) stateFlowImpl3.getValue()).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            } else {
                if (stateFlowImpl.getValue() != ScreenCaptureType.RECORDING) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (stateFlowImpl3.getValue() != ScreenCaptureRegion.FULLSCREEN) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Boolean bool = Boolean.FALSE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool);
                screenCaptureUiInteractor.hide(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType.RECORD);
                BuildersKt.launch$default(coroutineScope, null, null, new PreCaptureViewModel$startFullscreenRecording$1(this, null), 3);
                return;
            }
        }
        int iOrdinal3 = ((ScreenCaptureRegion) stateFlowImpl3.getValue()).ordinal();
        if (iOrdinal3 == 0) {
            Boolean bool2 = Boolean.FALSE;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool2);
            BuildersKt.launch$default(coroutineScope, null, null, new PreCaptureViewModel$beginFullscreenScreenshot$1(this, null), 3);
            screenCaptureUiInteractor.hide(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType.RECORD);
            return;
        }
        if (iOrdinal3 != 1) {
            if (iOrdinal3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        Object value = this.regionBoxSource.getValue();
        if (value == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Boolean bool3 = Boolean.FALSE;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool3);
        BuildersKt.launch$default(coroutineScope, null, null, new PreCaptureViewModel$beginPartialScreenshot$1(this, (Rect) value, null), 3);
        screenCaptureUiInteractor.hide(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType.RECORD);
    }

    public final ListBuilder generateCaptureRegionButtonViewModels(ScreenCaptureRegion screenCaptureRegion, ScreenCaptureType screenCaptureType, ScreenCaptureIcons screenCaptureIcons) {
        int i;
        int i2;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        this.featuresInteractor.getClass();
        Icon icon = screenCaptureIcons != null ? screenCaptureIcons.region : null;
        int i3 = 0;
        int i4 = 1;
        boolean z = screenCaptureRegion == ScreenCaptureRegion.PARTIAL;
        PreCaptureViewModel$$ExternalSyntheticLambda0 preCaptureViewModel$$ExternalSyntheticLambda0 = new PreCaptureViewModel$$ExternalSyntheticLambda0(i3);
        preCaptureViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Context context = this.applicationContext;
        int iOrdinal = screenCaptureType.ordinal();
        if (iOrdinal == 0) {
            i = R.string.screen_capture_toolbar_region_button_screenshot_a11y;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.screen_capture_toolbar_region_button_record_a11y;
        }
        listBuilderCreateListBuilder.add(new RadioButtonGroupItemViewModel((String) null, icon, z, preCaptureViewModel$$ExternalSyntheticLambda0, context.getString(i), 1));
        Icon icon2 = screenCaptureIcons != null ? screenCaptureIcons.fullscreen : null;
        boolean z2 = screenCaptureRegion == ScreenCaptureRegion.FULLSCREEN;
        PreCaptureViewModel$$ExternalSyntheticLambda0 preCaptureViewModel$$ExternalSyntheticLambda02 = new PreCaptureViewModel$$ExternalSyntheticLambda0(i4);
        preCaptureViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Context context2 = this.applicationContext;
        int iOrdinal2 = screenCaptureType.ordinal();
        if (iOrdinal2 == 0) {
            i2 = R.string.screen_capture_toolbar_fullscreen_button_screenshot_a11y;
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.screen_capture_toolbar_fullscreen_button_record_a11y;
        }
        listBuilderCreateListBuilder.add(new RadioButtonGroupItemViewModel((String) null, icon2, z2, preCaptureViewModel$$ExternalSyntheticLambda02, context2.getString(i2), 1));
        return listBuilderCreateListBuilder.build();
    }

    public final List generateCaptureTypeButtonViewModels(ScreenCaptureType screenCaptureType, ScreenCaptureIcons screenCaptureIcons) {
        Icon icon = screenCaptureIcons != null ? screenCaptureIcons.screenRecord : null;
        String string = this.applicationContext.getString(R.string.screen_capture_toolbar_record_button);
        boolean z = screenCaptureType == ScreenCaptureType.RECORDING;
        PreCaptureViewModel$$ExternalSyntheticLambda0 preCaptureViewModel$$ExternalSyntheticLambda0 = new PreCaptureViewModel$$ExternalSyntheticLambda0(2);
        preCaptureViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        RadioButtonGroupItemViewModel radioButtonGroupItemViewModel = new RadioButtonGroupItemViewModel(string, icon, z, preCaptureViewModel$$ExternalSyntheticLambda0, (String) null, 16);
        Icon icon2 = screenCaptureIcons != null ? screenCaptureIcons.screenshotToolbar : null;
        Icon icon3 = screenCaptureIcons != null ? screenCaptureIcons.screenshotToolbarUnselected : null;
        String string2 = this.applicationContext.getString(R.string.screen_capture_toolbar_screenshot_button);
        boolean z2 = screenCaptureType == ScreenCaptureType.SCREENSHOT;
        PreCaptureViewModel$$ExternalSyntheticLambda0 preCaptureViewModel$$ExternalSyntheticLambda02 = new PreCaptureViewModel$$ExternalSyntheticLambda0(3);
        preCaptureViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return Arrays.asList(radioButtonGroupItemViewModel, new RadioButtonGroupItemViewModel(string2, icon2, icon3, z2, preCaptureViewModel$$ExternalSyntheticLambda02, (String) null));
    }

    public final ScreenCaptureType getCaptureType() {
        KProperty kProperty = $$delegatedProperties[2];
        return (ScreenCaptureType) this.captureType$delegate.$internalState.getValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public final Object loadDrawable(int i, Context context, Continuation continuation) {
        return this.drawableLoaderViewModelImpl.loadDrawable(i, context, continuation);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public final Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void updateToolbarOpacityForRegionBox(Rect rect, boolean z) {
        Float fValueOf = Float.valueOf(1.0f);
        StateFlowImpl stateFlowImpl = this.toolbarOpacitySource;
        if (z) {
            ClockEventController$$ExternalSyntheticOutline0.m(0.0f, stateFlowImpl, (Object) null);
            return;
        }
        if (rect == null) {
            rect = (Rect) this.regionBoxSource.getValue();
        }
        if (rect == null) {
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, fValueOf);
            return;
        }
        Rect rect2 = (Rect) this.toolbarBoundsSource.getValue();
        if (!rect2.isEmpty() && Rect.intersects(rect, rect2)) {
            ClockEventController$$ExternalSyntheticOutline0.m(0.15f, stateFlowImpl, (Object) null);
        } else {
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, fValueOf);
        }
    }
}
