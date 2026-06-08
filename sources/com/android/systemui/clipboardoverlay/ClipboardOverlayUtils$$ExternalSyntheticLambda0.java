package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.content.ComponentName;
import android.text.TextUtils;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayUtils$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        String str = this.f$0;
        ComponentName component = ((RemoteAction) obj).getActionIntent().getIntent().getComponent();
        return (component == null || TextUtils.equals(str, component.getPackageName())) ? false : true;
    }
}
