package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialogManager$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((Dialog) obj).getContext().getDisplayId() == this.f$0;
    }
}
