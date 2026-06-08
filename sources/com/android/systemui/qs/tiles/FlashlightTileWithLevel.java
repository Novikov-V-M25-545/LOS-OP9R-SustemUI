package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QSTileIconKt;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileDataInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.ui.mapper.FlashlightTileMapper;
import com.android.systemui.qs.tiles.impl.flashlight.ui.mapper.FlashlightTileMapper$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlashlightTileWithLevel extends QSTileImpl {
    public final QSTileConfig config;
    public final FlashlightTileDataInteractor dataInteractor;
    public final FlashlightTileMapper tileMapper;
    public final FlashlightTileUserActionInteractor userActionInteractor;

    public FlashlightTileWithLevel(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, FlashlightTileDataInteractor flashlightTileDataInteractor, FlashlightTileUserActionInteractor flashlightTileUserActionInteractor, FlashlightTileMapper flashlightTileMapper) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.dataInteractor = flashlightTileDataInteractor;
        this.userActionInteractor = flashlightTileUserActionInteractor;
        this.tileMapper = flashlightTileMapper;
        this.config = qSTileConfigProviderImpl.getConfig("flashlight");
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.flashlight_strength to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.flashlight_strength to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects com.android.systemui.flashlight_strength to be enabled.");
        }
        boolean z = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(QSLogger.class).getSimpleName();
        simpleName = simpleName == null ? "" : simpleName;
        if (z) {
            Log.println(3, simpleName, "Instantiating FlashlightTileWithLevel when flag is off");
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final /* bridge */ /* synthetic */ Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(this.config.uiConfig.getLabelRes());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new FlashlightTileWithLevel$handleAction$1(this, new QSTileUserAction.Click(expandable), null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new FlashlightTileWithLevel$handleAction$1(this, new QSTileUserAction.LongClick(expandable), null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new FlashlightTileWithLevel$handleAction$1(this, new QSTileUserAction.ToggleClick(expandable), null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        this.dataInteractor.getClass();
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.flashlight_strength to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.flashlight_strength to be enabled.") : null);
            return false;
        }
        if (!Log.isLoggable("RefactorFlag", 5)) {
            return false;
        }
        Log.w("RefactorFlag", "New code path expects com.android.systemui.flashlight_strength to be enabled.");
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesLongClick = false;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        QSTile.Icon iconMaybeLoadResourceIcon;
        FlashlightModel flashlightModel = obj instanceof FlashlightModel ? (FlashlightModel) obj : this.dataInteractor.currentTileModel;
        FlashlightTileMapper flashlightTileMapper = this.tileMapper;
        Resources resources = flashlightTileMapper.res;
        Resources.Theme theme = flashlightTileMapper.theme;
        QSTileConfig qSTileConfig = this.config;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        FlashlightTileMapper$$ExternalSyntheticLambda0 flashlightTileMapper$$ExternalSyntheticLambda0 = new FlashlightTileMapper$$ExternalSyntheticLambda0();
        flashlightTileMapper$$ExternalSyntheticLambda0.f$0 = flashlightModel;
        flashlightTileMapper$$ExternalSyntheticLambda0.f$1 = flashlightTileMapper;
        VarHandle.storeStoreFence();
        QSTileState qSTileStateBuild = QSTileState.Companion.build(resources, theme, qSTileUIConfig, flashlightTileMapper$$ExternalSyntheticLambda0);
        if (booleanState != null) {
            int legacyState = qSTileStateBuild.activationState.getLegacyState();
            booleanState.state = legacyState;
            boolean z = legacyState == 2;
            booleanState.value = z;
            Icon icon = qSTileStateBuild.icon;
            if (icon != null) {
                iconMaybeLoadResourceIcon = QSTileIconKt.asQSTileIcon(icon);
            } else {
                iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(z ? R.drawable.qs_flashlight_icon_on : R.drawable.qs_flashlight_icon_off, this.mContext);
            }
            booleanState.icon = iconMaybeLoadResourceIcon;
            booleanState.label = this.mContext.getString(qSTileConfig.uiConfig.getLabelRes());
            booleanState.secondaryLabel = qSTileStateBuild.secondaryLabel;
            booleanState.contentDescription = qSTileStateBuild.contentDescription;
            booleanState.expandedAccessibilityClassName = qSTileStateBuild.expandedAccessibilityClassName;
            booleanState.handlesSecondaryClick = qSTileStateBuild.supportedActions.contains(QSTileState.UserAction.TOGGLE_CLICK);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
    }
}
