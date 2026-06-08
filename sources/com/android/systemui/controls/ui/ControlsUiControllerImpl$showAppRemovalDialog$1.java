package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.os.UserHandle;
import android.view.ViewGroup;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.ControlsControllerImpl$removeFavorites$1;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.panels.SelectedComponentRepository$SelectedComponent;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$showAppRemovalDialog$1 implements Consumer {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ControlsController controlsController = (ControlsController) this.this$0.controlsController.get();
            ComponentName componentName = this.$componentName;
            ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) controlsController;
            if (controlsControllerImpl.confirmAvailability()) {
                DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
                ControlsControllerImpl$removeFavorites$1 controlsControllerImpl$removeFavorites$1 = new ControlsControllerImpl$removeFavorites$1(0);
                controlsControllerImpl$removeFavorites$1.$componentName = componentName;
                controlsControllerImpl$removeFavorites$1.this$0 = controlsControllerImpl;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$removeFavorites$1);
                SelectedComponentRepository$SelectedComponent selectedComponent = this.this$0.selectedComponentRepository.getSelectedComponent(UserHandle.CURRENT);
                if (Intrinsics.areEqual(selectedComponent != null ? selectedComponent.componentName : null, this.$componentName)) {
                    this.this$0.selectedComponentRepository.removeSelectedComponent();
                }
                ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
                ((ControlsControllerImpl) ((ControlsController) controlsUiControllerImpl.controlsController.get())).getClass();
                if (Intrinsics.areEqual(controlsUiControllerImpl.getPreferredSelectedItem(Favorites.getAllStructures()), SelectedItem.EMPTY_SELECTION)) {
                    SelectedComponentRepositoryImpl selectedComponentRepositoryImpl = this.this$0.selectedComponentRepository;
                    selectedComponentRepositoryImpl.getSharedPreferencesForUser(((UserTrackerImpl) selectedComponentRepositoryImpl.userTracker).getUserId()).edit().putBoolean("should_add_default_panel", false).apply();
                }
                ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
                ViewGroup viewGroup = controlsUiControllerImpl2.parent;
                ControlsUiControllerImpl.reload$default(controlsUiControllerImpl2, viewGroup != null ? viewGroup : null);
            }
        }
    }
}
