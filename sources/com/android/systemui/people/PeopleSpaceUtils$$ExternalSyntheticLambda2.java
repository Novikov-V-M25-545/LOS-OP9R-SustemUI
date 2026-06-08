package com.android.systemui.people;

import android.content.Context;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ Context f$0;
    public /* synthetic */ PeopleSpaceWidgetManager f$1;
    public /* synthetic */ Map f$2;
    public /* synthetic */ int[] f$3;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        PeopleSpaceUtils.getDataFromContacts(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
