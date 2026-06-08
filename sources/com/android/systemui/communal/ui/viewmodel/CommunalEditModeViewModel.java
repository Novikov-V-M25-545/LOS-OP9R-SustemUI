package com.android.systemui.communal.ui.viewmodel;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.os.Parcelable;
import android.os.UserHandle;
import android.util.Log;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.log.CommunalMetricsLogger;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.communal.widgets.EditWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalEditModeViewModel extends BaseCommunalViewModel {
    public final StateFlowImpl _reorderingWidgets;
    public final CoroutineDispatcher backgroundDispatcher;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 communalContent;
    public final CommunalInteractor communalInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final CommunalEditModeViewModel$special$$inlined$map$1 editModeShowing;
    public final Flow hubTransitionOut;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isCommunalContentVisible;
    public final boolean isEditMode;
    public final ReadonlyStateFlow isIdleOnCommunal;
    public final KeyguardStateController keyguardStateController;
    public final String launcherPackage;
    public final Logger logger;
    public final CommunalMetricsLogger metricsLogger;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 shouldShowEditModeLayout;
    public final Flow showDisclaimer;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel$onOpenWidgetPicker$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Resources $resources;
        final /* synthetic */ Function1 $startActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Resources resources, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$resources = resources;
            this.$startActivity = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalEditModeViewModel.this.new AnonymousClass2(this.$resources, this.$startActivity, continuation);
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
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = CommunalEditModeViewModel.this.communalInteractor.widgetContent;
                this.label = 1;
                obj = FlowKt.first(this, flowKt__ZipKt$combine$$inlined$unsafeFlow$1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof CommunalContentModel.WidgetContent.Widget) {
                    arrayList.add(obj2);
                }
            }
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                arrayList2.add(((CommunalContentModel.WidgetContent.Widget) obj3).providerInfo);
            }
            CommunalEditModeViewModel communalEditModeViewModel = CommunalEditModeViewModel.this;
            Resources resources = this.$resources;
            communalEditModeViewModel.getClass();
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setPackage(communalEditModeViewModel.launcherPackage);
            intent.putExtra("desired_widget_width", resources.getDimensionPixelSize(R.dimen.communal_widget_picker_desired_width));
            intent.putExtra("desired_widget_height", resources.getDimensionPixelSize(R.dimen.communal_widget_picker_desired_height));
            intent.putExtra("categoryFilter", 3);
            intent.putExtra("category_exclusion_filter", -9);
            UserInfo userInfo = (UserInfo) communalEditModeViewModel.communalSettingsInteractor.workProfileUserDisallowedByDevicePolicy.$$delegate_0.getValue();
            if (userInfo != null) {
                intent.putExtra("filtered_user_ids", CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(userInfo.id)));
            }
            intent.putExtra("ui_surface", "widgets_hub");
            intent.putExtra("picker_title", resources.getString(R.string.communal_widget_picker_title));
            intent.putExtra("picker_description", resources.getString(R.string.communal_widget_picker_description));
            intent.putParcelableArrayListExtra("added_app_widgets", arrayList2);
            try {
                this.$startActivity.invoke(intent);
                return Boolean.TRUE;
            } catch (Exception e) {
                Boxing.boxInt(Log.e("CommunalEditModeViewModel", "Failed to launch widget picker activity", e));
                return Boolean.FALSE;
            }
        }
    }

    public CommunalEditModeViewModel(CommunalSceneInteractor communalSceneInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardStateController keyguardStateController, MediaHost mediaHost, UiEventLogger uiEventLogger, LogBuffer logBuffer, CoroutineDispatcher coroutineDispatcher, CommunalMetricsLogger communalMetricsLogger, String str, MediaCarouselController mediaCarouselController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14, Lazy lazy) {
        super(communalSceneInteractor, communalInteractor, mediaHost, mediaCarouselController, anonymousClass14, lazy);
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardStateController = keyguardStateController;
        this.uiEventLogger = uiEventLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        this.metricsLogger = communalMetricsLogger;
        this.launcherPackage = str;
        this.logger = new Logger(logBuffer, "CommunalEditModeViewModel");
        this.isEditMode = true;
        ReadonlyStateFlow readonlyStateFlow = communalSceneInteractor.editModeState;
        CommunalEditModeViewModel$special$$inlined$map$1 communalEditModeViewModel$special$$inlined$map$1 = new CommunalEditModeViewModel$special$$inlined$map$1();
        communalEditModeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.editModeShowing = communalEditModeViewModel$special$$inlined$map$1;
        Boolean bool = Boolean.TRUE;
        this.isCommunalContentVisible = FlowKt.flowOf(bool);
        this.shouldShowEditModeLayout = FlowKt.flowOf(bool);
        this.showDisclaimer = BooleanFlowOperators.allOf(communalEditModeViewModel$special$$inlined$map$1, BooleanFlowOperators.not(communalInteractor.isDisclaimerDismissed));
        SceneKey sceneKey = Scenes.Communal;
        this.hubTransitionOut = BooleanFlowOperators.allOf(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE)), communalInteractor.editModeOpen);
        this.communalContent = FlowKt.onEach(communalInteractor.widgetContent, new CommunalEditModeViewModel$communalContent$1(this, null));
        this._reorderingWidgets = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isIdleOnCommunal = communalInteractor.isIdleOnCommunal;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 getCommunalContent() {
        return this.communalContent;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final StateFlowImpl getReorderingWidgets() {
        return this._reorderingWidgets;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final Flow getShouldShowEditModeLayout() {
        return this.shouldShowEditModeLayout;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isCommunalContentVisible() {
        return this.isCommunalContentVisible;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final boolean isEditMode() {
        return this.isEditMode;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onAddWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        this.communalInteractor.widgetRepository.addWidget(componentName, userHandle, num, widgetConfigurator);
        String strFlattenToString = componentName.flattenToString();
        CommunalMetricsLogger communalMetricsLogger = this.metricsLogger;
        if (communalMetricsLogger.isLoggable(strFlattenToString)) {
            communalMetricsLogger.statsLogProxy.writeCommunalHubWidgetEventReported(strFlattenToString, 1, num != null ? num.intValue() : -1, 0);
        }
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onDeleteWidget(int i, String str, ComponentName componentName, int i2) {
        if (Intrinsics.areEqual(this.selectedKey.$$delegate_0.getValue(), str)) {
            setSelectedKey(null);
        }
        this.communalInteractor.widgetRepository.deleteWidget(i);
        String strFlattenToString = componentName.flattenToString();
        CommunalMetricsLogger communalMetricsLogger = this.metricsLogger;
        if (communalMetricsLogger.isLoggable(strFlattenToString)) {
            communalMetricsLogger.statsLogProxy.writeCommunalHubWidgetEventReported(strFlattenToString, 2, i2, 0);
        }
    }

    public final Object onOpenWidgetPicker(Resources resources, EditWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0 editWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(resources, editWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0, null), continuation);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onReorderWidgetCancel() {
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImpl = this._reorderingWidgets;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_REORDER_WIDGET_CANCEL);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onReorderWidgetEnd() {
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImpl = this._reorderingWidgets;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_REORDER_WIDGET_FINISH);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onReorderWidgetStart(String str) {
        setSelectedKey(str);
        Boolean bool = Boolean.TRUE;
        StateFlowImpl stateFlowImpl = this._reorderingWidgets;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_REORDER_WIDGET_START);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onReorderWidgets(Map map) {
        this.communalInteractor.widgetRepository.updateWidgetOrder(map);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onResizeWidget(int i, int i2, Map map, ComponentName componentName, int i3) {
        this.communalInteractor.widgetRepository.resizeWidget(i, i2, map);
        String strFlattenToString = componentName.flattenToString();
        CommunalMetricsLogger communalMetricsLogger = this.metricsLogger;
        if (communalMetricsLogger.isLoggable(strFlattenToString)) {
            communalMetricsLogger.statsLogProxy.writeCommunalHubWidgetEventReported(strFlattenToString, 4, i3, i2);
        }
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onScrollPositionUpdated(int i, int i2) {
        this.currentScrollIndex = i;
        this.currentScrollOffset = i2;
        if (((Boolean) this._reorderingWidgets.getValue()).booleanValue() || i2 == super.communalInteractor._firstVisibleItemOffset) {
            return;
        }
        setSelectedKey(null);
    }
}
