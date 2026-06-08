package com.android.systemui.qs.panels.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SizedTile {
    Object getTile();

    int getWidth();

    default boolean isIcon() {
        return getWidth() == 1;
    }
}
