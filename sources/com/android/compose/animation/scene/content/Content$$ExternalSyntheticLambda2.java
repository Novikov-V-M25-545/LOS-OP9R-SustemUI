package com.android.compose.animation.scene.content;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Content$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ RestrictedLifecycleOwner f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RestrictedLifecycleOwner restrictedLifecycleOwner = this.f$0;
        Content$AlwaysComposedContent$lambda$8$lambda$7$$inlined$onDispose$1 content$AlwaysComposedContent$lambda$8$lambda$7$$inlined$onDispose$1 = new Content$AlwaysComposedContent$lambda$8$lambda$7$$inlined$onDispose$1();
        content$AlwaysComposedContent$lambda$8$lambda$7$$inlined$onDispose$1.$lifecycleOwner$inlined = restrictedLifecycleOwner;
        VarHandle.storeStoreFence();
        return content$AlwaysComposedContent$lambda$8$lambda$7$$inlined$onDispose$1;
    }
}
