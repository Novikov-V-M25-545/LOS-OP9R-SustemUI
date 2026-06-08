package com.android.systemui.statusbar.core;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarInitializerImpl implements StatusBarInitializer {
    public HomeStatusBarComponent component;
    public HomeStatusBarComponent.Factory componentFactory;
    public boolean initialized;
    public Set lifecycleListeners;
    public StatusBarConfigurationController statusBarConfigurationController;
    public StatusBarModePerDisplayRepository statusBarModePerDisplayRepository;
    public StatusBarRootFactory statusBarRootFactory;
    public StatusBarInitializer.OnStatusBarViewUpdatedListener statusBarViewUpdatedListener;
    public StatusBarWindowController statusBarWindowController;

    public final boolean getInitialized() {
        return this.initialized;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.initialized = true;
        StatusBarRootFactory statusBarRootFactory = this.statusBarRootFactory;
        StatusBarWindowControllerImpl statusBarWindowControllerImpl = (StatusBarWindowControllerImpl) this.statusBarWindowController;
        ViewGroup viewGroup = (ViewGroup) statusBarWindowControllerImpl.mStatusBarWindowView.findViewById(R.id.status_bar_container);
        StatusBarInitializerImpl$$ExternalSyntheticLambda0 statusBarInitializerImpl$$ExternalSyntheticLambda0 = new StatusBarInitializerImpl$$ExternalSyntheticLambda0();
        statusBarInitializerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        statusBarRootFactory.getClass();
        ComposeView composeView = new ComposeView(viewGroup.getContext(), null, 0, 6, null);
        StatusBarRootFactory$$ExternalSyntheticLambda0 statusBarRootFactory$$ExternalSyntheticLambda0 = new StatusBarRootFactory$$ExternalSyntheticLambda0(0);
        statusBarRootFactory$$ExternalSyntheticLambda0.f$0 = viewGroup;
        statusBarRootFactory$$ExternalSyntheticLambda0.f$1 = statusBarRootFactory;
        statusBarRootFactory$$ExternalSyntheticLambda0.f$2 = statusBarInitializerImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-2143652422, true, statusBarRootFactory$$ExternalSyntheticLambda0));
        ((ViewGroup) statusBarWindowControllerImpl.mStatusBarWindowView.findViewById(R.id.status_bar_container)).addView(composeView);
    }
}
