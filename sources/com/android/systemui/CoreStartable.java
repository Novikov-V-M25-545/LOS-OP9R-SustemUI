package com.android.systemui;

import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface CoreStartable extends Dumpable {
    public static final Nop NOP = new Nop();

    default boolean isDumpCritical() {
        return true;
    }

    void start();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Nop implements CoreStartable {
        @Override // com.android.systemui.CoreStartable
        public final void start() {
        }
    }

    default void onBootCompleted() {
    }

    @Override // com.android.systemui.Dumpable
    default void dump(PrintWriter printWriter, String[] strArr) {
    }
}
