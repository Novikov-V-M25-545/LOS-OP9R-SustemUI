package com.android.systemui.people;

import android.content.pm.ShortcutInfo;
import android.os.UserManager;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda4 implements Predicate {
    public /* synthetic */ UserManager f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !this.f$0.isQuietModeEnabled(((ShortcutInfo) obj).getUserHandle());
    }
}
