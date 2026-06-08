package com.android.systemui.utils;

import android.app.IUriGrantsManager;
import android.content.Context;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SafeIconLoader {
    public IUriGrantsManager iUriGrantsManager;
    public String packageName;
    public Context serviceContext;
    public int serviceUid;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        SafeIconLoader create(int i, String str, int i2);
    }
}
