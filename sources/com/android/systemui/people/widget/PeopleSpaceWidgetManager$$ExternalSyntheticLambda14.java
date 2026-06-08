package com.android.systemui.people.widget;

import android.app.people.PeopleSpaceTile;
import android.util.Log;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda14 implements Function {
    public /* synthetic */ PeopleSpaceWidgetManager f$0;
    public /* synthetic */ Map f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = this.f$0;
        Map map = this.f$1;
        Integer num = (Integer) obj;
        Map map2 = PeopleSpaceWidgetManager.mListeners;
        peopleSpaceWidgetManager.getClass();
        int iIntValue = num.intValue();
        PeopleSpaceTile tileForExistingWidget = peopleSpaceWidgetManager.getTileForExistingWidget(iIntValue);
        if (tileForExistingWidget != null) {
            return Optional.ofNullable(peopleSpaceWidgetManager.augmentTileFromNotifications(tileForExistingWidget, new PeopleTileKey(tileForExistingWidget), peopleSpaceWidgetManager.mSharedPrefs.getString(String.valueOf(iIntValue), null), map, Optional.of(num)));
        }
        Log.w("PeopleSpaceWidgetMgr", "Null tile for existing widget " + iIntValue + ", skipping update.");
        return Optional.empty();
    }
}
