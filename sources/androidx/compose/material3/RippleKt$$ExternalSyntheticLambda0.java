package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RippleKt$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long j = Color.Unspecified;
        RippleConfiguration rippleConfiguration = new RippleConfiguration();
        rippleConfiguration.color = j;
        VarHandle.storeStoreFence();
        return rippleConfiguration;
    }
}
