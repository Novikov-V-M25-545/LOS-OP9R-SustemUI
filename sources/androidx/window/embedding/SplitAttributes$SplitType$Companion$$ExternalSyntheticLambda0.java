package androidx.window.embedding;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SplitAttributes$SplitType$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        ((Float) obj).floatValue();
        double d = f;
        return Boolean.valueOf(0.0d <= d && d <= 1.0d && ArraysKt.indexOf(new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)}, Float.valueOf(f)) < 0);
    }
}
