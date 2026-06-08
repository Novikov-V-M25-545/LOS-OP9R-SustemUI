package com.android.systemui.qs.tiles.dialog;

import android.content.Intent;
import com.android.systemui.qs.tiles.dialog.InternetAdapter;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ InternetAdapter.InternetViewHolder f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.mInternetDetailsContentController.mActivityStarter.startActivity((Intent) obj, false);
        return null;
    }
}
