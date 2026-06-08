package com.android.systemui.user;

import com.android.settingslib.users.CreateUserDialogController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UserModule_ProvideCreateUserDialogControllerFactory implements Provider {
    public static CreateUserDialogController provideCreateUserDialogController() {
        return new CreateUserDialogController("com.android.systemui.fileprovider");
    }
}
