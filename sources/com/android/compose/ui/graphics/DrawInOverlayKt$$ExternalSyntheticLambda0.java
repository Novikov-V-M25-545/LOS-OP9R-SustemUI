package com.android.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DrawInOverlayKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContainerState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContainerState containerState = this.f$0;
        Modifier.Companion companion = Modifier.Companion;
        ContainerElement containerElement = new ContainerElement();
        containerElement.state = containerState;
        VarHandle.storeStoreFence();
        companion.then(containerElement);
        return containerElement;
    }
}
