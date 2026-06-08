package com.android.systemui.qs.tiles.impl.notes.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotesTileUserActionInteractor implements QSTileUserActionInteractor {
    public Intent longClickIntent;
    public NoteTaskController noteTaskController;
    public PanelInteractor panelInteractor;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserInputHandler;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            NoteTaskController noteTaskController = this.noteTaskController;
            NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.QS_NOTES_TILE;
            if (noteTaskController.isEnabled) {
                noteTaskController.showNoteTaskAsUser(noteTaskEntryPoint, noteTaskController.getUserForHandlingNotesTaking(noteTaskEntryPoint));
            }
            ((PanelInteractorImpl) this.panelInteractor).collapsePanels();
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            Expandable expandable = ((QSTileUserAction.LongClick) qSTileUserAction).expandable;
            this.qsTileIntentUserInputHandler.activityStarter.postStartActivityDismissingKeyguard(this.longClickIntent, 0, null != null ? expandable.activityTransitionController(32, null, null, true) : null);
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
