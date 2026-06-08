package com.android.systemui.keyboard.docking.binder;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.keyboard.docking.ui.KeyboardDockingIndicationView;
import com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardDockingIndicationViewBinder {
    public final KeyboardDockingIndicationViewBinder$drawCallback$1 drawCallback;
    public final KeyboardDockingIndicationView glowEffectView;
    public final KeyboardDockingIndicationViewBinder$stateChangedCallback$1 stateChangedCallback;
    public final KeyboardDockingIndicationViewModel viewModel;
    public final WindowManager.LayoutParams windowLayoutParams;
    public final WindowManager windowManager;

    public KeyboardDockingIndicationViewBinder(Context context, CoroutineScope coroutineScope, KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel, WindowManager windowManager) {
        this.viewModel = keyboardDockingIndicationViewModel;
        this.windowManager = windowManager;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.type = 2009;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("Edge glow effect");
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        this.windowLayoutParams = layoutParams;
        this.glowEffectView = new KeyboardDockingIndicationView(context, null);
        KeyboardDockingIndicationViewBinder$drawCallback$1 keyboardDockingIndicationViewBinder$drawCallback$1 = new KeyboardDockingIndicationViewBinder$drawCallback$1();
        keyboardDockingIndicationViewBinder$drawCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.drawCallback = keyboardDockingIndicationViewBinder$drawCallback$1;
        KeyboardDockingIndicationViewBinder$stateChangedCallback$1 keyboardDockingIndicationViewBinder$stateChangedCallback$1 = new KeyboardDockingIndicationViewBinder$stateChangedCallback$1();
        keyboardDockingIndicationViewBinder$stateChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateChangedCallback = keyboardDockingIndicationViewBinder$stateChangedCallback$1;
    }
}
