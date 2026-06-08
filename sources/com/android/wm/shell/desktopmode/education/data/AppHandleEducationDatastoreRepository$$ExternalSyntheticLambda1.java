package com.android.wm.shell.desktopmode.education.data;

import android.content.Context;
import androidx.datastore.DataStoreFile;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return DataStoreFile.dataStoreFile(this.f$0, "app_handle_education.pb");
    }
}
