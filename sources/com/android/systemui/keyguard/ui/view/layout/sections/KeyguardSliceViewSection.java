package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.KeyguardSliceView;
import com.android.keyguard.KeyguardSliceViewController;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSliceViewSection extends KeyguardSection {
    public ActivityStarter activityStarter;
    public AodBurnInViewModel aodBurnInViewModel;
    public Handler bgHandler;
    public ConfigurationController configurationController;
    public Context context;
    public DisplayTracker displayTracker;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 disposableHandle;
    public DumpManager dumpManager;
    public Handler handler;
    public KeyguardInteractor keyguardInteractor;
    public LayoutInflater layoutInflater;
    public PowerInteractor powerInteractor;
    public KeyguardSliceView sliceView;
    public LockscreenSmartspaceController smartspaceController;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        if (this.smartspaceController.isEnabled) {
            return;
        }
        KeyguardSliceView keyguardSliceView = (KeyguardSliceView) this.layoutInflater.inflate(R.layout.keyguard_slice_view, (ViewGroup) null, false);
        this.sliceView = keyguardSliceView;
        constraintLayout.addView(keyguardSliceView != null ? keyguardSliceView : null);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        if (this.smartspaceController.isEnabled) {
            return;
        }
        constraintSet.connect(R.id.keyguard_slice_view, 6, 0, 6, this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + this.context.getResources().getDimensionPixelSize(R$dimen.clock_padding_start));
        constraintSet.connect(R.id.keyguard_slice_view, 7, 0, 7);
        constraintSet.constrainHeight(R.id.keyguard_slice_view, -2);
        constraintSet.connect(R.id.keyguard_slice_view, 3, ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
        constraintSet.createBarrier(R.id.smart_space_barrier_bottom, 3, 0, R.id.keyguard_slice_view);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        if (this.smartspaceController.isEnabled) {
            return;
        }
        Handler handler = this.handler;
        Handler handler2 = this.bgHandler;
        KeyguardSliceView keyguardSliceView = this.sliceView;
        if (keyguardSliceView == null) {
            keyguardSliceView = null;
        }
        ActivityStarter activityStarter = this.activityStarter;
        ConfigurationController configurationController = this.configurationController;
        DumpManager dumpManager = this.dumpManager;
        DisplayTracker displayTracker = this.displayTracker;
        PowerInteractor powerInteractor = this.powerInteractor;
        KeyguardSliceViewController keyguardSliceViewController = new KeyguardSliceViewController(keyguardSliceView);
        KeyguardSliceViewController.AnonymousClass1 anonymousClass1 = new KeyguardSliceViewController.AnonymousClass1();
        anonymousClass1.this$0 = keyguardSliceViewController;
        VarHandle.storeStoreFence();
        keyguardSliceViewController.mConfigurationListener = anonymousClass1;
        KeyguardSliceViewController.AnonymousClass2 anonymousClass2 = new KeyguardSliceViewController.AnonymousClass2();
        anonymousClass2.this$0 = keyguardSliceViewController;
        VarHandle.storeStoreFence();
        keyguardSliceViewController.mObserver = anonymousClass2;
        keyguardSliceViewController.mHandler = handler;
        keyguardSliceViewController.mBgHandler = handler2;
        keyguardSliceViewController.mActivityStarter = activityStarter;
        keyguardSliceViewController.mConfigurationController = configurationController;
        keyguardSliceViewController.mDumpManager = dumpManager;
        keyguardSliceViewController.mDisplayTracker = displayTracker;
        keyguardSliceViewController.mKeyguardInteractor = keyguardInteractor;
        keyguardSliceViewController.mPowerInteractor = powerInteractor;
        VarHandle.storeStoreFence();
        keyguardSliceViewController.setupUri();
        keyguardSliceViewController.init();
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.disposableHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        KeyguardSliceView keyguardSliceView2 = this.sliceView;
        this.disposableHandle = KeyguardSliceViewBinder.bind(keyguardSliceView2 != null ? keyguardSliceView2 : null, keyguardInteractor, keyguardSliceViewController, this.aodBurnInViewModel);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
    }
}
