package com.android.systemui.user.utils;

import android.content.Context;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserScopedServiceImpl implements UserScopedService {
    public final Context context;
    public final Class serviceType;

    public UserScopedServiceImpl(Context context, Class cls) {
        this.context = context;
        this.serviceType = cls;
    }

    public final Object forUser(UserHandle userHandle) {
        Context contextCreateContextAsUser;
        if (Intrinsics.areEqual(this.context.getUser(), userHandle)) {
            contextCreateContextAsUser = this.context;
        } else {
            contextCreateContextAsUser = this.context.createContextAsUser(userHandle, 0);
            contextCreateContextAsUser.getClass();
        }
        Object systemService = contextCreateContextAsUser.getSystemService((Class<Object>) this.serviceType);
        if (systemService != null) {
            return systemService;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
