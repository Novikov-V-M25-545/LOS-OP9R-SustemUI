package com.android.wm.shell.desktopmode;

import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToDesktopTransitionHandler$requestBubble$controller$1 implements Supplier {
    public static final DragToDesktopTransitionHandler$requestBubble$controller$1 INSTANCE = new DragToDesktopTransitionHandler$requestBubble$controller$1();

    @Override // java.util.function.Supplier
    public final Object get() {
        return new IllegalStateException("BubbleController not set");
    }
}
