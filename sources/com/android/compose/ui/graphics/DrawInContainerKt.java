package com.android.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DrawInContainerKt {
    public static Modifier drawInContainer$default(Modifier.Companion companion, ContainerState containerState, Function0 function0) {
        DrawInContainerElement drawInContainerElement = new DrawInContainerElement();
        drawInContainerElement.state = containerState;
        drawInContainerElement.enabled = function0;
        drawInContainerElement.clipPath = DrawInContainerKt$drawInContainer$2.INSTANCE;
        VarHandle.storeStoreFence();
        companion.getClass();
        return drawInContainerElement;
    }
}
