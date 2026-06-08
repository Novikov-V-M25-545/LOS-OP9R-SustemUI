package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.notes.domain.model.NotesTileModel;
import com.android.systemui.qs.tiles.impl.notes.ui.mapper.NotesTileMapper;
import com.android.systemui.qs.tiles.impl.notes.ui.mapper.NotesTileMapper$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotesTile extends QSTileImpl {
    public final ActivityStarter activityStarter;
    public final QSTileConfig config;
    public final NotesTileDataInteractor dataInteractor;
    public final FalsingManager falsingManager;
    public final StatusBarStateController statusBarStateController;
    public final NotesTileMapper tileMapper;
    public QSTileState tileState;
    public final NotesTileUserActionInteractor userActionInteractor;

    public NotesTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, NotesTileDataInteractor notesTileDataInteractor, NotesTileMapper notesTileMapper, NotesTileUserActionInteractor notesTileUserActionInteractor) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.falsingManager = falsingManager;
        this.statusBarStateController = statusBarStateController;
        this.activityStarter = activityStarter;
        this.dataInteractor = notesTileDataInteractor;
        this.tileMapper = notesTileMapper;
        this.userActionInteractor = notesTileUserActionInteractor;
        this.config = qSTileConfigProviderImpl.getConfig("notes");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return this.userActionInteractor.longClickIntent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(this.config.uiConfig.getLabelRes());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        NotesTileUserActionInteractor notesTileUserActionInteractor = this.userActionInteractor;
        NoteTaskController noteTaskController = notesTileUserActionInteractor.noteTaskController;
        NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.QS_NOTES_TILE;
        if (noteTaskController.isEnabled) {
            noteTaskController.showNoteTaskAsUser(noteTaskEntryPoint, noteTaskController.getUserForHandlingNotesTaking(noteTaskEntryPoint));
        }
        ((PanelInteractorImpl) notesTileUserActionInteractor.panelInteractor).collapsePanels();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        if (!(obj instanceof NotesTileModel)) {
            this.dataInteractor.getClass();
        }
        NotesTileMapper notesTileMapper = this.tileMapper;
        Resources resources = notesTileMapper.resources;
        Resources.Theme theme = notesTileMapper.theme;
        QSTileUIConfig qSTileUIConfig = this.config.uiConfig;
        NotesTileMapper$$ExternalSyntheticLambda0 notesTileMapper$$ExternalSyntheticLambda0 = new NotesTileMapper$$ExternalSyntheticLambda0();
        notesTileMapper$$ExternalSyntheticLambda0.f$0 = notesTileMapper;
        VarHandle.storeStoreFence();
        QSTileState qSTileStateBuild = QSTileState.Companion.build(resources, theme, qSTileUIConfig, notesTileMapper$$ExternalSyntheticLambda0);
        this.tileState = qSTileStateBuild;
        if (state != null) {
            state.state = qSTileStateBuild.activationState.getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Integer num = ((Icon.Loaded) qSTileState.icon).resId;
            state.icon = QSTileImpl.maybeLoadResourceIcon(num != null ? num.intValue() : R.drawable.ic_qs_notes, this.mContext);
            QSTileState qSTileState2 = this.tileState;
            state.label = (qSTileState2 == null ? null : qSTileState2).label;
            state.contentDescription = (qSTileState2 == null ? null : qSTileState2).contentDescription;
            state.expandedAccessibilityClassName = (qSTileState2 != null ? qSTileState2 : null).expandedAccessibilityClassName;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        this.dataInteractor.getClass();
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 1;
        return state;
    }
}
