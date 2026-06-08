package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposerImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ComposerImpl f$0;
    public /* synthetic */ MovableContentStateReference f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ComposerImpl composerImpl = this.f$0;
        MovableContentStateReference movableContentStateReference = this.f$1;
        composerImpl.invokeMovableContentLambda(movableContentStateReference.content, movableContentStateReference.locals, movableContentStateReference.parameter, true);
        return Unit.INSTANCE;
    }
}
