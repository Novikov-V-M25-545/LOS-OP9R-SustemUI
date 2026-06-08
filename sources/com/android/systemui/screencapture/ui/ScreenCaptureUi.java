package com.android.systemui.screencapture.ui;

import android.content.Context;
import android.view.Display;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.android.systemui.compose.ComposeInitializer;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.ViewLifecycleOwner;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screenshot.ScreenshotWindow;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureUi extends ScreenshotWindow {
    public Map componentBuilders;
    public ComposeView composeRoot;
    public Context context;
    public Lazy defaultBuilder;
    public Display display;
    public ScreenCaptureType type;
    public DaggerReferenceGlobalRootComponent.ScreenCaptureComponentImpl.SwitchingProvider.AnonymousClass2 viewModelFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        ScreenCaptureUi create(Display display, ScreenCaptureType screenCaptureType);
    }

    @Override // com.android.systemui.screenshot.ScreenshotWindow
    public final void onAttach() {
        if (this.composeRoot != null) {
            throw new IllegalArgumentException("The ui is already attached");
        }
        ComposeView composeView = new ComposeView(this.context, null, 0, 6, null);
        ComposeInitializer.onAttachedToWindow$default(ComposeInitializer.INSTANCE, composeView);
        this.window.setContentView(composeView);
        ScreenCaptureUi$$ExternalSyntheticLambda0 screenCaptureUi$$ExternalSyntheticLambda0 = new ScreenCaptureUi$$ExternalSyntheticLambda0();
        screenCaptureUi$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-2045556261, true, screenCaptureUi$$ExternalSyntheticLambda0));
        this.composeRoot = composeView;
    }

    @Override // com.android.systemui.screenshot.ScreenshotWindow
    public final void onDetach() {
        ComposeView composeView = this.composeRoot;
        if (composeView == null) {
            throw new IllegalArgumentException("The ui is already detached");
        }
        ((ViewLifecycleOwner) ViewTreeLifecycleOwner.get(composeView)).onDestroy();
        composeView.setTag(R.id.view_tree_lifecycle_owner, null);
        composeView.setTag(R.id.view_tree_saved_state_registry_owner, null);
        this.composeRoot = null;
    }
}
