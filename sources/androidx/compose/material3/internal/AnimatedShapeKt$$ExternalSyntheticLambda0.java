package androidx.compose.material3.internal;

import androidx.compose.foundation.shape.RoundedCornerShape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatedShapeKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Channel f$0;
    public /* synthetic */ RoundedCornerShape f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.mo2676trySendJP2dKIU(this.f$1);
        return Unit.INSTANCE;
    }
}
