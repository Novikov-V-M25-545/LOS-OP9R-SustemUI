package com.android.systemui.accessibility;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.accessibility.MagnificationModeSwitch;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ModeSwitchesController implements MagnificationModeSwitch.ClickListener {
    public MagnificationImpl$$ExternalSyntheticLambda1 mClickListenerDelegate;
    public final DisplayIdIndexSupplier mSwitchSupplier;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SwitchSupplier extends DisplayIdIndexSupplier {
        public ModeSwitchesController$$ExternalSyntheticLambda0 mClickListener;
        public Context mContext;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2039, null);
            ((WindowManagerProviderImpl) this.mWindowManagerProvider).getClass();
            WindowManager windowManager = WindowManagerUtils.getWindowManager(contextCreateWindowContext);
            ModeSwitchesController$$ExternalSyntheticLambda0 modeSwitchesController$$ExternalSyntheticLambda0 = this.mClickListener;
            ImageView imageView = new ImageView(contextCreateWindowContext);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setFocusable(true);
            imageView.setAlpha(0.0f);
            return new MagnificationModeSwitch(contextCreateWindowContext, windowManager, imageView, new SfVsyncFrameCallbackProvider(), modeSwitchesController$$ExternalSyntheticLambda0);
        }
    }

    public ModeSwitchesController(Context context, DisplayManager displayManager, WindowManagerProvider windowManagerProvider) {
        ModeSwitchesController$$ExternalSyntheticLambda0 modeSwitchesController$$ExternalSyntheticLambda0 = new ModeSwitchesController$$ExternalSyntheticLambda0();
        modeSwitchesController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SwitchSupplier switchSupplier = new SwitchSupplier(displayManager);
        switchSupplier.mContext = context;
        switchSupplier.mClickListener = modeSwitchesController$$ExternalSyntheticLambda0;
        switchSupplier.mWindowManagerProvider = windowManagerProvider;
        VarHandle.storeStoreFence();
        this.mSwitchSupplier = switchSupplier;
    }

    @Override // com.android.systemui.accessibility.MagnificationModeSwitch.ClickListener
    public final void onClick(int i) {
        MagnificationImpl$$ExternalSyntheticLambda1 magnificationImpl$$ExternalSyntheticLambda1 = this.mClickListenerDelegate;
        if (magnificationImpl$$ExternalSyntheticLambda1 != null) {
            magnificationImpl$$ExternalSyntheticLambda1.onClick(i);
        }
    }

    public ModeSwitchesController(DisplayIdIndexSupplier displayIdIndexSupplier) {
        this.mSwitchSupplier = displayIdIndexSupplier;
    }
}
