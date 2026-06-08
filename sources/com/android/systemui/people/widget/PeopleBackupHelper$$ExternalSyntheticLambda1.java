package com.android.systemui.people.widget;

import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleBackupHelper$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ List f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = PeopleBackupHelper.$r8$clinit;
        return this.f$0.contains((String) obj);
    }
}
