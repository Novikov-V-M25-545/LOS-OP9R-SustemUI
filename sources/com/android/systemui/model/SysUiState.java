package com.android.systemui.model;

import com.android.systemui.Dumpable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SysUiState extends Dumpable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SysUiStateCallback {
        void onSystemUiStateChanged(int i, long j);
    }

    void commitUpdate();

    void destroy();

    int getDisplayId();

    long getFlags();

    SysUiState setFlag(long j, boolean z);
}
