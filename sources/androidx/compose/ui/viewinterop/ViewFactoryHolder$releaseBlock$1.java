package androidx.compose.ui.viewinterop;

import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ViewFactoryHolder$releaseBlock$1 extends Lambda implements Function0 {
    final /* synthetic */ ViewFactoryHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewFactoryHolder$releaseBlock$1(ViewFactoryHolder viewFactoryHolder) {
        super(0);
        this.this$0 = viewFactoryHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewFactoryHolder viewFactoryHolder = this.this$0;
        viewFactoryHolder.releaseBlock.invoke(viewFactoryHolder.typedView);
        ViewFactoryHolder viewFactoryHolder2 = this.this$0;
        SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3 = viewFactoryHolder2.savableRegistryEntry;
        if (anonymousClass3 != null) {
            anonymousClass3.unregister();
        }
        viewFactoryHolder2.savableRegistryEntry = null;
        return Unit.INSTANCE;
    }
}
