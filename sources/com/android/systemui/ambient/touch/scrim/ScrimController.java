package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.shade.ShadeExpansionChangeEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ScrimController {
    void expand(ShadeExpansionChangeEvent shadeExpansionChangeEvent);

    default void reset$1() {
    }

    default void show(boolean z) {
    }
}
