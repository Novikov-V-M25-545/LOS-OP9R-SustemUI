package com.android.systemui.qs.panels.ui.compose;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class EditModeKt$EditMode$3$1$1 extends FunctionReferenceImpl implements Function2 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = (com.android.systemui.qs.pipeline.shared.TileSpec) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r7 = r7.receiver
            com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel r7 = (com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel) r7
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor r0 = r7.currentTilesInteractor
            java.util.List r1 = r0.getCurrentTilesSpecs()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            int r1 = r2.indexOf(r8)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r1 == r5) goto L22
            r6 = r4
            goto L23
        L22:
            r6 = r3
        L23:
            if (r1 == r5) goto L2b
            if (r1 != r9) goto L28
            goto L58
        L28:
            r2.remove(r1)
        L2b:
            if (r9 < 0) goto L37
            int r1 = r2.size()
            if (r9 >= r1) goto L37
            r2.add(r9, r8)
            goto L3a
        L37:
            r2.add(r8)
        L3a:
            com.android.internal.logging.UiEventLogger r7 = r7.uiEventLogger
            if (r6 == 0) goto L41
            com.android.systemui.qs.QSEditEvent r1 = com.android.systemui.qs.QSEditEvent.QS_EDIT_MOVE
            goto L43
        L41:
            com.android.systemui.qs.QSEditEvent r1 = com.android.systemui.qs.QSEditEvent.QS_EDIT_ADD
        L43:
            java.lang.String r8 = com.android.systemui.qs.pipeline.shared.TileSpecKt.getMetricSpec(r8)
            if (r6 == 0) goto L50
            if (r9 != r5) goto L50
            int r9 = r2.size()
            int r9 = r9 - r4
        L50:
            r7.logWithPosition(r1, r3, r8, r9)
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r0 = (com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl) r0
            r0.setTiles(r2)
        L58:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.EditModeKt$EditMode$3$1$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
