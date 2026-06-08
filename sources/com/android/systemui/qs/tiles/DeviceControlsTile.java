package com.android.systemui.qs.tiles;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.ui.ControlsUiController;
import com.android.systemui.controls.ui.ControlsUiControllerImpl;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceControlsTile extends QSTileImpl {
    public final ControlsComponent controlsComponent;
    public final AtomicBoolean hasControlsApps;
    public QSTileImpl.DrawableIconWithRes icon;
    public final DeviceControlsTile$listingCallback$1 listingCallback;
    public final PanelInteractor panelInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.DeviceControlsTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ DeviceControlsTile this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ControlsListingController controlsListingController = (ControlsListingController) obj;
            DeviceControlsTile deviceControlsTile = this.this$0;
            DeviceControlsTile$listingCallback$1 deviceControlsTile$listingCallback$1 = deviceControlsTile.listingCallback;
            controlsListingController.getClass();
            controlsListingController.observe(deviceControlsTile.getLifecycle(), deviceControlsTile$listingCallback$1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.DeviceControlsTile$handleClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07341 implements Runnable {
        public /* synthetic */ ActivityTransitionAnimator.Controller $animationController;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ DeviceControlsTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DeviceControlsTile deviceControlsTile = this.this$0;
            boolean z = deviceControlsTile.mState.state == 2;
            if (((ControlsUiControllerImpl) ((ControlsUiController) deviceControlsTile.controlsComponent.controlsUiController.get())).hidden) {
                this.this$0.mActivityStarter.startActivity(this.$intent, true, this.$animationController, z);
            } else {
                ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
            }
        }
    }

    public DeviceControlsTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ControlsComponent controlsComponent, PanelInteractor panelInteractor) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.controlsComponent = controlsComponent;
        this.panelInteractor = panelInteractor;
        this.hasControlsApps = new AtomicBoolean(false);
        DeviceControlsTile$listingCallback$1 deviceControlsTile$listingCallback$1 = new DeviceControlsTile$listingCallback$1();
        deviceControlsTile$listingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listingCallback = deviceControlsTile$listingCallback$1;
        Optional optional = controlsComponent.controlsListingController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        Context context = this.mContext;
        this.controlsComponent.controlsTileResourceConfiguration.getClass();
        return context.getText(R.string.quick_controls_title);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        if (this.mState.state == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.mContext, (Class<?>) ((ControlsUiControllerImpl) ((ControlsUiController) this.controlsComponent.controlsUiController.get())).resolveActivity()));
        intent.addFlags(335544320);
        intent.putExtra("extra_animate", true);
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = expandable != null ? expandable.activityTransitionController(32, null, null, true) : null;
        RunnableC07341 runnableC07341 = new RunnableC07341();
        runnableC07341.this$0 = this;
        runnableC07341.$intent = intent;
        runnableC07341.$animationController = controllerActivityTransitionController;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(runnableC07341);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        CharSequence tileLabel = getTileLabel();
        state.label = tileLabel;
        state.contentDescription = tileLabel;
        QSTileImpl.DrawableIconWithRes drawableIconWithRes = this.icon;
        ControlsComponent controlsComponent = this.controlsComponent;
        if (drawableIconWithRes == null) {
            controlsComponent.controlsTileResourceConfiguration.getClass();
            this.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.controls_icon, this.mContext);
        }
        state.icon = this.icon;
        if (controlsComponent.featureEnabled && this.hasControlsApps.get()) {
            if (controlsComponent.getVisibility() == ControlsComponent.Visibility.AVAILABLE) {
                SelectedItem preferredSelectedItem = ((ControlsUiControllerImpl) ((ControlsControllerImpl) ((ControlsController) controlsComponent.controlsController.get())).uiController).getPreferredSelectedItem(Favorites.getAllStructures());
                state.state = ((preferredSelectedItem instanceof SelectedItem.StructureItem) && ((SelectedItem.StructureItem) preferredSelectedItem).structure.controls.isEmpty()) ? 1 : 2;
                CharSequence name = preferredSelectedItem.getName();
                if (Intrinsics.areEqual(name, getTileLabel())) {
                    name = null;
                }
                state.secondaryLabel = name;
            } else {
                state.state = 1;
                state.secondaryLabel = this.mContext.getText(R.string.controls_tile_locked);
            }
            state.stateDescription = state.secondaryLabel;
        } else {
            state.state = 0;
        }
        state.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.controlsComponent.controlsController.isPresent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 0;
        state.handlesLongClick = false;
        return state;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
    }
}
