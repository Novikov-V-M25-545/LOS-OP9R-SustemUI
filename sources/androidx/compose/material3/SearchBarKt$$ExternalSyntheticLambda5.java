package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.material3.internal.MutableWindowInsets;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ MutableWindowInsets f$0;
    public /* synthetic */ WindowInsets f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableWindowInsets mutableWindowInsets = this.f$0;
        mutableWindowInsets.insets$delegate.setValue(WindowInsetsKt.exclude(this.f$1, (WindowInsets) obj));
        return Unit.INSTANCE;
    }
}
