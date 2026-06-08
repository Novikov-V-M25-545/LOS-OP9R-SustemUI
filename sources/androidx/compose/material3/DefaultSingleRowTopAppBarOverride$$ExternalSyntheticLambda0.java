package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DrawScope drawScope = (DrawScope) obj;
        long j = ((Color) this.f$0.getValue()).value;
        if (!ULong.m2651equalsimpl0(j, Color.Unspecified)) {
            DrawScope.m498drawRectnJ9OG0$default(drawScope, j, 0L, 0L, 0.0f, null, 0, 126);
        }
        return Unit.INSTANCE;
    }
}
