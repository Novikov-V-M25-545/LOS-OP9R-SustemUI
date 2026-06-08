package com.android.systemui.qs.tiles.impl.notes.ui.mapper;

import android.widget.Button;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotesTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NotesTileMapper f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotesTileMapper notesTileMapper = this.f$0;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.icon = new Icon.Loaded(notesTileMapper.resources.getDrawable(R.drawable.ic_qs_notes, notesTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qs_notes), 8);
        builder.contentDescription = builder.label;
        builder.activationState = QSTileState.ActivationState.INACTIVE;
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Button.class);
        return Unit.INSTANCE;
    }
}
