package com.android.systemui.communal.ui.viewmodel;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor$$ExternalSyntheticLambda1;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseCommunalViewModel {
    public final StateFlowImpl _isNestedScrolling;
    public final StateFlowImpl _isTouchConsumed;
    public final CommunalInteractor communalInteractor;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final ReadonlyStateFlow currentScene;
    public int currentScrollIndex;
    public int currentScrollOffset;
    public final Flow glanceableTouchAvailable;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isEmptyState;
    public final StateFlowImpl isFocusable;
    public final ReadonlyStateFlow isNestedScrolling;
    public final ReadonlyStateFlow isTouchConsumed;
    public final MediaCarouselController mediaCarouselController;
    public final MediaHost mediaHost;
    public final StateFlowImpl reorderingWidgets;
    public final ReadonlyStateFlow selectedKey;

    public BaseCommunalViewModel(CommunalSceneInteractor communalSceneInteractor, CommunalInteractor communalInteractor, MediaHost mediaHost, MediaCarouselController mediaCarouselController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14, Lazy lazy) {
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalInteractor = communalInteractor;
        this.mediaHost = mediaHost;
        this.mediaCarouselController = mediaCarouselController;
        this.currentScene = communalSceneInteractor.currentScene;
        Boolean bool = Boolean.FALSE;
        StateFlowKt.MutableStateFlow(bool);
        this.isFocusable = StateFlowKt.MutableStateFlow(bool);
        this.reorderingWidgets = StateFlowKt.MutableStateFlow(bool);
        this.selectedKey = communalInteractor.selectedKey;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isTouchConsumed = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.isTouchConsumed = readonlyStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isNestedScrolling = stateFlowImplMutableStateFlow2;
        ReadonlyStateFlow readonlyStateFlow2 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        this.isNestedScrolling = readonlyStateFlow2;
        this.glanceableTouchAvailable = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{BooleanFlowOperators.not(readonlyStateFlow), readonlyStateFlow2}));
        FlowKt.flowOf(bool);
        FlowKt.flowOf(null);
        this.isEmptyState = FlowKt.flowOf(bool);
    }

    public static void changeScene$default(BaseCommunalViewModel baseCommunalViewModel, SceneKey sceneKey, String str, TransitionKey transitionKey, int i) {
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        baseCommunalViewModel.communalSceneInteractor.changeScene(sceneKey, str, transitionKey, null);
    }

    public abstract FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 getCommunalContent();

    public StateFlowImpl getReorderingWidgets() {
        return this.reorderingWidgets;
    }

    public abstract Flow getShouldShowEditModeLayout();

    public abstract FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isCommunalContentVisible();

    public boolean isEditMode() {
        return false;
    }

    public Flow isEmptyState() {
        return this.isEmptyState;
    }

    public Flow isFocusable() {
        return this.isFocusable;
    }

    public final void onResetTouchState() {
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImpl = this._isTouchConsumed;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        StateFlowImpl stateFlowImpl2 = this._isNestedScrolling;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
    }

    public void onScrollPositionUpdated(int i, int i2) {
        this.currentScrollIndex = i;
        this.currentScrollOffset = i2;
    }

    public final void persistScrollPosition(String str) {
        int i = this.currentScrollIndex;
        int i2 = this.currentScrollOffset;
        CommunalInteractor communalInteractor = this.communalInteractor;
        Logger logger = communalInteractor.logger;
        CommunalInteractor$$ExternalSyntheticLambda1 communalInteractor$$ExternalSyntheticLambda1 = new CommunalInteractor$$ExternalSyntheticLambda1(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, communalInteractor$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        communalInteractor._firstVisibleItemIndex = i;
        communalInteractor._firstVisibleItemOffset = i2;
    }

    public final void setSelectedKey(String str) {
        this.communalInteractor._selectedKey.setValue(str);
    }

    public void onDismissCtaTile() {
    }

    public void onLongClick() {
    }

    public void onOpenEnableWorkProfileDialog() {
    }

    public void onOpenWidgetEditor(boolean z) {
    }

    public void onReorderWidgetCancel() {
    }

    public void onReorderWidgetEnd() {
    }

    public void onReorderWidgetStart(String str) {
    }

    public void onReorderWidgets(Map map) {
    }

    public void onShowNextMedia() {
    }

    public void onShowPreviousMedia() {
    }

    public void onTapWidget(int i, ComponentName componentName) {
    }

    public void onAddWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
    }

    public void onDeleteWidget(int i, String str, ComponentName componentName, int i2) {
    }

    public void onResizeWidget(int i, int i2, Map map, ComponentName componentName, int i3) {
    }
}
