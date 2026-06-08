package com.android.systemui.statusbar.lockscreen;

import android.view.ContextThemeWrapper;
import android.view.View;
import com.android.settingslib.Utils;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.shared.regionsampling.RegionSampler;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$stateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        BcSmartspaceDataPlugin.SmartspaceView smartspaceView = (BcSmartspaceDataPlugin.SmartspaceView) view;
        smartspaceView.setSplitShadeEnabled(false);
        this.this$0.smartspaceViews.add(smartspaceView);
        this.this$0.connectSession();
        LockscreenSmartspaceController.access$updateTextColorFromWallpaper(this.this$0);
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        lockscreenSmartspaceController.statusBarStateListener.onDozeAmountChanged(0.0f, lockscreenSmartspaceController.statusBarStateController.getDozeAmount());
        LockscreenSmartspaceController lockscreenSmartspaceController2 = this.this$0;
        if (!lockscreenSmartspaceController2.regionSamplingEnabled || lockscreenSmartspaceController2.regionSamplers.containsKey(view)) {
            return;
        }
        LockscreenSmartspaceController lockscreenSmartspaceController3 = this.this$0;
        Executor executor = lockscreenSmartspaceController3.uiExecutor;
        Executor executor2 = lockscreenSmartspaceController3.bgExecutor;
        boolean z = lockscreenSmartspaceController3.regionSamplingEnabled;
        LockscreenSmartspaceController$$ExternalSyntheticLambda0 lockscreenSmartspaceController$$ExternalSyntheticLambda0 = new LockscreenSmartspaceController$$ExternalSyntheticLambda0(1);
        lockscreenSmartspaceController$$ExternalSyntheticLambda0.f$0 = lockscreenSmartspaceController3;
        VarHandle.storeStoreFence();
        RegionSampler regionSampler = new RegionSampler(view, executor, executor2, z, lockscreenSmartspaceController$$ExternalSyntheticLambda0);
        LockscreenSmartspaceController lockscreenSmartspaceController4 = this.this$0;
        int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, new ContextThemeWrapper(lockscreenSmartspaceController4.context, R.style.Theme_SystemUI_LightWallpaper));
        regionSampler.lightForegroundColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, new ContextThemeWrapper(lockscreenSmartspaceController4.context, R.style.Theme_SystemUI));
        regionSampler.darkForegroundColor = colorAttrDefaultColor;
        this.this$0.regionSamplers.put(view, regionSampler);
        regionSampler.startRegionSampler();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        BcSmartspaceDataPlugin.SmartspaceView smartspaceView = (BcSmartspaceDataPlugin.SmartspaceView) view;
        this.this$0.smartspaceViews.remove(smartspaceView);
        RegionSampler regionSampler = (RegionSampler) this.this$0.regionSamplers.get(view);
        if (regionSampler != null) {
            regionSampler.stopRegionSampler();
        }
        this.this$0.regionSamplers.remove(smartspaceView);
        if (this.this$0.smartspaceViews.isEmpty()) {
            this.this$0.disconnect();
        }
    }
}
