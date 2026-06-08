package com.android.wm.shell.unfold;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ShellUnfoldProgressProvider {
    public static final AnonymousClass1 NO_PROVIDER = new AnonymousClass1();

    /* JADX INFO: renamed from: com.android.wm.shell.unfold.ShellUnfoldProgressProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ShellUnfoldProgressProvider {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface UnfoldListener {
        void onStateChangeFinished();

        void onStateChangeProgress(float f);

        default void onStateChangeStarted() {
        }

        default void onFoldStateChanged(boolean z) {
        }
    }

    default void addListener(Executor executor, UnfoldListener unfoldListener) {
    }
}
