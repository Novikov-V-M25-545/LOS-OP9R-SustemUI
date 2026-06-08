package com.android.systemui.communal.widgets;

import android.content.Intent;
import com.android.systemui.settings.UserTrackerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EditWidgetsActivity f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditWidgetsActivity editWidgetsActivity = this.f$0;
        editWidgetsActivity.startActivityForResultAsUser((Intent) obj, 200, ((UserTrackerImpl) editWidgetsActivity.userTracker).getUserHandle());
        return Unit.INSTANCE;
    }
}
