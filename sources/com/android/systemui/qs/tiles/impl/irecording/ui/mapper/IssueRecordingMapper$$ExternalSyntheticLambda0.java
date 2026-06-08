package com.android.systemui.qs.tiles.impl.irecording.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class IssueRecordingMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ IssueRecordingMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Icon.Loaded loaded;
        boolean z = this.f$0;
        IssueRecordingMapper issueRecordingMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            builder.secondaryLabel = issueRecordingMapper.resources.getString(R.string.qs_record_issue_stop);
            loaded = new Icon.Loaded(issueRecordingMapper.resources.getDrawable(R.drawable.qs_record_issue_icon_on, issueRecordingMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_record_issue_icon_on), 8);
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = issueRecordingMapper.resources.getString(R.string.qs_record_issue_start);
            loaded = new Icon.Loaded(issueRecordingMapper.resources.getDrawable(R.drawable.qs_record_issue_icon_off, issueRecordingMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_record_issue_icon_off), 8);
        }
        builder.icon = loaded;
        builder.supportedActions = Collections.singleton(QSTileState.UserAction.CLICK);
        builder.contentDescription = ((Object) builder.label) + ", " + ((Object) builder.secondaryLabel);
        return Unit.INSTANCE;
    }
}
