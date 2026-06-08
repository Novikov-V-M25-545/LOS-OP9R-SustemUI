package com.android.systemui.bouncer.data.repository;

import android.content.BroadcastReceiver;
import android.content.res.Resources;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SimBouncerRepositoryImpl$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Resources f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Resources resources = this.f$0;
        if (((BroadcastReceiver) obj2).getResultCode() != 0) {
            return resources.getString(R.string.error_disable_esim_msg);
        }
        return null;
    }
}
