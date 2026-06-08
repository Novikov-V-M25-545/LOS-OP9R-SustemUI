package com.android.app.viewcapture;

import android.view.View;
import com.android.app.viewcapture.ViewCapture;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda2 implements Predicate {
    public /* synthetic */ View f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((ViewCapture.WindowListener) obj).mRoot.equals(this.f$0);
    }
}
