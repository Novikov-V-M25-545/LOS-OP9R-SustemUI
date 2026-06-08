package com.android.wm.shell.compatui;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CompatUIStatusManager {
    public int mCurrentValue = -1;
    public final IntConsumer mWriter;

    public CompatUIStatusManager(IntConsumer intConsumer) {
        this.mWriter = intConsumer;
    }
}
