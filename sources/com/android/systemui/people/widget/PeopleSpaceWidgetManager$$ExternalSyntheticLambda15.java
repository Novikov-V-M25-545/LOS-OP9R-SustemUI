package com.android.systemui.people.widget;

import android.app.people.PeopleSpaceTile;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda15 implements BiConsumer {
    public /* synthetic */ PeopleSpaceWidgetManager f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = this.f$0;
        Optional optional = (Optional) obj2;
        Map map = PeopleSpaceWidgetManager.mListeners;
        peopleSpaceWidgetManager.getClass();
        int iIntValue = ((Integer) obj).intValue();
        if (optional.isPresent()) {
            peopleSpaceWidgetManager.updateAppWidgetOptionsAndView(iIntValue, (PeopleSpaceTile) optional.get());
        }
    }
}
