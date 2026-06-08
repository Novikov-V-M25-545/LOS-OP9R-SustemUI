package com.android.systemui.statusbar;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarState {
    public static String toString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "UNKNOWN: ") : "SHADE_LOCKED" : "KEYGUARD" : "SHADE";
    }
}
