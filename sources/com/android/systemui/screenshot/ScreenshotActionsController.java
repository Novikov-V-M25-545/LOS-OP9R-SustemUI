package com.android.systemui.screenshot;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotActionsController {
    public ActionExecutor actionExecutor;
    public Map actionProviders;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass169 actionsProviderFactory;
    public UUID currentScreenshotId;
    public ScreenshotViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActionsCallback {
        public UUID screenshotId;
        public /* synthetic */ ScreenshotActionsController this$0;

        public final void provideActionButton(ActionButtonAppearance actionButtonAppearance, Function0 function0) {
            UUID uuid = this.screenshotId;
            ScreenshotActionsController screenshotActionsController = this.this$0;
            if (uuid.equals(screenshotActionsController.currentScreenshotId)) {
                StateFlowImpl stateFlowImpl = screenshotActionsController.viewModel._actions;
                ArrayList arrayList = new ArrayList((Collection) stateFlowImpl.getValue());
                int i = ActionButtonViewModel.nextId;
                ActionButtonViewModel.nextId = i + 1;
                ActionButtonViewModel actionButtonViewModel = new ActionButtonViewModel();
                actionButtonViewModel.appearance = actionButtonAppearance;
                actionButtonViewModel.id = i;
                actionButtonViewModel.onClicked = function0;
                VarHandle.storeStoreFence();
                arrayList.add(actionButtonViewModel);
                stateFlowImpl.updateState(null, arrayList);
            }
        }
    }
}
