package com.android.systemui.assist;

import android.content.Context;
import com.android.internal.app.AssistUtils;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AssistModule_ProvideAssistUtilsFactory implements Provider {
    public static AssistUtils provideAssistUtils(Context context) {
        return new AssistUtils(context);
    }
}
