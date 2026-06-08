package com.android.systemui.people.widget;

import android.app.people.PeopleSpaceTile;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ PeopleSpaceWidgetManager f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PeopleSpaceTile f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = this.f$0;
        int i = this.f$1;
        PeopleSpaceTile peopleSpaceTile = this.f$2;
        Map map = PeopleSpaceWidgetManager.mListeners;
        peopleSpaceWidgetManager.updateAppWidgetOptionsAndView(i, peopleSpaceTile);
    }
}
