package com.android.systemui.common.data.datastore;

import com.android.systemui.settings.UserFileManagerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DataStoreWrapperFactoryImpl f$0;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DataStoreWrapperFactoryImpl dataStoreWrapperFactoryImpl = this.f$0;
        return ((UserFileManagerImpl) dataStoreWrapperFactoryImpl.userFileManager).getFile(this.f$2, "dual_shade_education.preferences_pb");
    }
}
