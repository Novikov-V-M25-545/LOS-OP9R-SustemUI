package com.android.systemui.volume.panel.component.spatial.ui.viewmodel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.domain.SpatialAudioAvailabilityCriteria;
import com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SpatialAudioViewModel {
    public final Context context;
    public final SpatialAudioComponentInteractor interactor;
    public final ReadonlyStateFlow isAvailable;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow shouldUsePopup;
    public final ReadonlyStateFlow spatialAudioButton;
    public final ReadonlyStateFlow spatialAudioButtons;
    public final Icon.Resource spatialSpeakerIcon = new Icon.Resource(R.drawable.ic_spatial_speaker, null);
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioViewModel$setEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SpatialAudioEnabledModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SpatialAudioEnabledModel spatialAudioEnabledModel, Continuation continuation) {
            super(2, continuation);
            this.$model = spatialAudioEnabledModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatialAudioViewModel.this.new AnonymousClass1(this.$model, continuation);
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
                SpatialAudioComponentInteractor spatialAudioComponentInteractor = SpatialAudioViewModel.this.interactor;
                SpatialAudioEnabledModel spatialAudioEnabledModel = this.$model;
                this.label = 1;
                if (spatialAudioComponentInteractor.setEnabled(spatialAudioEnabledModel, this) == coroutineSingletons) {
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

    public SpatialAudioViewModel(Context context, CoroutineScope coroutineScope, SpatialAudioAvailabilityCriteria spatialAudioAvailabilityCriteria, SpatialAudioComponentInteractor spatialAudioComponentInteractor, UiEventLogger uiEventLogger) {
        this.context = context;
        this.scope = coroutineScope;
        this.interactor = spatialAudioComponentInteractor;
        this.uiEventLogger = uiEventLogger;
        ReadonlyStateFlow readonlyStateFlow = spatialAudioComponentInteractor.isEnabled;
        ReadonlyStateFlow readonlyStateFlow2 = spatialAudioComponentInteractor.isAvailable;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlow, readonlyStateFlow2, new SpatialAudioViewModel$spatialAudioButton$1(this, null));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.spatialAudioButton = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedEagerly, null);
        SpatialAudioViewModel$special$$inlined$map$1 spatialAudioViewModel$special$$inlined$map$1 = new SpatialAudioViewModel$special$$inlined$map$1();
        spatialAudioViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.shouldUsePopup = FlowKt.stateIn(spatialAudioViewModel$special$$inlined$map$1, coroutineScope, startedEagerly, Boolean.FALSE);
        this.isAvailable = FlowKt.stateIn(spatialAudioAvailabilityCriteria.isAvailable(), coroutineScope, startedEagerly, Boolean.TRUE);
        this.spatialAudioButtons = FlowKt.stateIn(FlowKt.flowCombine(spatialAudioComponentInteractor.isEnabled, readonlyStateFlow2, new SpatialAudioViewModel$spatialAudioButtons$1(this, null)), coroutineScope, startedEagerly, EmptyList.INSTANCE);
    }

    public static final ButtonViewModel access$toViewModel(SpatialAudioViewModel spatialAudioViewModel, SpatialAudioEnabledModel spatialAudioEnabledModel, boolean z, boolean z2, boolean z3) {
        Icon.Resource resource = spatialAudioViewModel.spatialSpeakerIcon;
        if (spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.HeadTrackingEnabled) {
            String string = spatialAudioViewModel.context.getString(R.string.volume_panel_spatial_audio_tracking);
            if (z2) {
                resource = new Icon.Resource(R.drawable.ic_head_tracking, null);
            }
            return new ButtonViewModel(resource, string, z, z3 ? string : null);
        }
        if (spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.SpatialAudioEnabled) {
            String string2 = spatialAudioViewModel.context.getString(R.string.volume_panel_spatial_audio_fixed);
            if (z2) {
                resource = new Icon.Resource(R.drawable.ic_spatial_audio, null);
            }
            return new ButtonViewModel(resource, string2, z, z3 ? string2 : null);
        }
        if (!(spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.Disabled)) {
            throw new IllegalStateException(("Unsupported model: " + spatialAudioEnabledModel).toString());
        }
        String string3 = spatialAudioViewModel.context.getString(R.string.volume_panel_spatial_audio_off);
        if (z2) {
            resource = new Icon.Resource(R.drawable.ic_spatial_audio_off, null);
        }
        return new ButtonViewModel(resource, string3, z, z3 ? string3 : null);
    }

    public final void setEnabled(SpatialAudioEnabledModel spatialAudioEnabledModel) {
        this.uiEventLogger.logWithPosition(VolumePanelUiEvent.VOLUME_PANEL_SPATIAL_AUDIO_TOGGLE_CLICKED, 0, (String) null, Intrinsics.areEqual(spatialAudioEnabledModel, SpatialAudioEnabledModel.Disabled.INSTANCE) ? 0 : Intrinsics.areEqual(spatialAudioEnabledModel, SpatialAudioEnabledModel.SpatialAudioEnabled.Companion.$$INSTANCE) ? 1 : Intrinsics.areEqual(spatialAudioEnabledModel, SpatialAudioEnabledModel.HeadTrackingEnabled.INSTANCE) ? 2 : -1);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(spatialAudioEnabledModel, null), 7);
    }
}
