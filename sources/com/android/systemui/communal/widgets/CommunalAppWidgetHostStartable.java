package com.android.systemui.communal.widgets;

import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetHostStartable implements CoreStartable {
    public Lazy appWidgetHost$delegate;
    public dagger.Lazy appWidgetHostLazy;
    public CoroutineScope bgScope;
    public Lazy communalInteractor$delegate;
    public dagger.Lazy communalInteractorLazy;
    public dagger.Lazy communalSettingsInteractorLazy;
    public Lazy communalWidgetHost$delegate;
    public dagger.Lazy communalWidgetHostLazy;
    public GlanceableHubMultiUserHelper glanceableHubMultiUserHelper;
    public Lazy glanceableHubWidgetManager$delegate;
    public dagger.Lazy glanceableHubWidgetManagerLazy;
    public dagger.Lazy keyguardInteractorLazy;
    public CoroutineDispatcher uiDispatcher;
    public Lazy userTracker$delegate;
    public dagger.Lazy userTrackerLazy;

    public final CommunalInteractor getCommunalInteractor() {
        return (CommunalInteractor) this.communalInteractor$delegate.getValue();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        GlanceableHubMultiUserHelper glanceableHubMultiUserHelper = this.glanceableHubMultiUserHelper;
        glanceableHubMultiUserHelper.getClass();
        if (((GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper).userHandle.isSystem()) {
            FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(FlowKt.onEach(FlowKt.dropWhile(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{getCommunalInteractor().isCommunalVisible, getCommunalInteractor().editModeOpen})), new CommunalAppWidgetHostStartable$onStartInForegroundUser$1(2, null)), new CommunalAppWidgetHostStartable$onStartInForegroundUser$2(this, null)), getCommunalInteractor().communalWidgets, CommunalAppWidgetHostStartable$onStartInForegroundUser$5.INSTANCE), new CommunalAppWidgetHostStartable$onStartInForegroundUser$6(this, null));
            CoroutineScope coroutineScope = this.bgScope;
            FlowKt.launchIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope);
            FlowKt.launchIn(FlowKt.onEach(((CommunalAppWidgetHost) this.appWidgetHost$delegate.getValue()).appWidgetIdToRemove, new CommunalAppWidgetHostStartable$onStartInForegroundUser$7(this, null)), coroutineScope);
        }
    }
}
