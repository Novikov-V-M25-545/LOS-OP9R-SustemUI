package com.android.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import androidx.lifecycle.LifecycleRegistry;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.InternetTileBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.InternetTileViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetTileNewImpl extends QSTileImpl {
    public static final Intent WIFI_SETTINGS = new Intent("android.settings.WIFI_SETTINGS");
    public final AccessPointControllerImpl accessPointController;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass47 internetDetailsViewModelFactory;
    public final InternetDialogManager internetDialogManager;
    public final Handler mainHandler;
    public InternetTileModel model;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.InternetTileNewImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ InternetTileNewImpl this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            InternetTileNewImpl internetTileNewImpl = this.this$0;
            internetTileNewImpl.model = (InternetTileModel) obj;
            internetTileNewImpl.refreshState(null);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.InternetTileNewImpl$handleClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07351 implements Runnable {
        public /* synthetic */ Expandable $expandable;
        public /* synthetic */ InternetTileNewImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            InternetTileNewImpl internetTileNewImpl = this.this$0;
            internetTileNewImpl.internetDialogManager.create(internetTileNewImpl.accessPointController.canConfigMobileData(), this.this$0.accessPointController.canConfigWifi(), this.$expandable);
        }
    }

    public InternetTileNewImpl(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, InternetTileViewModel internetTileViewModel, InternetDialogManager internetDialogManager, AccessPointControllerImpl accessPointControllerImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass47 anonymousClass47) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mainHandler = handler;
        this.internetDialogManager = internetDialogManager;
        this.accessPointController = accessPointControllerImpl;
        this.internetDetailsViewModelFactory = anonymousClass47;
        this.model = (InternetTileModel) internetTileViewModel.tileModel.$$delegate_0.getValue();
        LifecycleRegistry lifecycleRegistry = this.mLifecycle;
        ReadonlyStateFlow readonlyStateFlow = internetTileViewModel.tileModel;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        InternetTileBinder.bind(lifecycleRegistry, readonlyStateFlow, anonymousClass1);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final TileDetailsViewModel getDetailsViewModel() {
        return this.internetDetailsViewModelFactory.create();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return WIFI_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_internet_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        RunnableC07351 runnableC07351 = new RunnableC07351();
        runnableC07351.this$0 = this;
        runnableC07351.$expandable = expandable;
        VarHandle.storeStoreFence();
        this.mainHandler.post(runnableC07351);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        String string;
        String string2;
        String string3;
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        booleanState.label = this.mContext.getResources().getString(R.string.quick_settings_internet_label);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        InternetTileModel internetTileModel = this.model;
        Context context = this.mContext;
        QSTile.Icon iconMaybeLoadResourceIcon = null;
        if (internetTileModel.getSecondaryLabel() != null) {
            Text secondaryLabel = internetTileModel.getSecondaryLabel();
            if (secondaryLabel == null) {
                string3 = null;
            } else if (secondaryLabel instanceof Text.Loaded) {
                string3 = ((Text.Loaded) secondaryLabel).text;
            } else {
                if (!(secondaryLabel instanceof Text.Resource)) {
                    throw new NoWhenBranchMatchedException();
                }
                string3 = context.getString(((Text.Resource) secondaryLabel).res);
            }
            booleanState.secondaryLabel = string3;
        } else {
            booleanState.secondaryLabel = internetTileModel.getSecondaryTitle();
        }
        ContentDescription stateDescription = internetTileModel.getStateDescription();
        if (stateDescription == null) {
            string = null;
        } else if (stateDescription instanceof ContentDescription.Loaded) {
            string = ((ContentDescription.Loaded) stateDescription).description;
        } else {
            if (!(stateDescription instanceof ContentDescription.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(((ContentDescription.Resource) stateDescription).res);
        }
        booleanState.stateDescription = string;
        ContentDescription contentDescription = internetTileModel.getContentDescription();
        if (contentDescription == null) {
            string2 = null;
        } else if (contentDescription instanceof ContentDescription.Loaded) {
            string2 = ((ContentDescription.Loaded) contentDescription).description;
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string2 = context.getString(((ContentDescription.Resource) contentDescription).res);
        }
        booleanState.contentDescription = string2;
        if (internetTileModel.getIcon() instanceof QSTileImpl.ResourceIcon) {
            iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(((QSTileImpl.ResourceIcon) internetTileModel.getIcon()).mResId, context);
        } else if (internetTileModel.getIcon() != null) {
            iconMaybeLoadResourceIcon = internetTileModel.getIcon();
        } else if (internetTileModel.getIconId() != null) {
            Integer iconId = internetTileModel.getIconId();
            iconId.getClass();
            iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(iconId.intValue(), context);
        }
        booleanState.icon = iconMaybeLoadResourceIcon;
        booleanState.state = internetTileModel instanceof InternetTileModel.Active ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.forceExpandIcon = true;
        return booleanState;
    }
}
