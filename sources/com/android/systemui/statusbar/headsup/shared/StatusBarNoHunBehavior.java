package com.android.systemui.statusbar.headsup.shared;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarNoHunBehavior {
    public static final void assertInLegacyMode() {
        throw new IllegalStateException("Legacy code path not supported when com.android.systemui.status_bar_no_hun_behavior is enabled.".toString());
    }
}
