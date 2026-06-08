package androidx.compose.ui.platform;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewCompositionStrategy_androidKt {
    public static final Function0 access$installForLifecycle(AbstractComposeView abstractComposeView, final Lifecycle lifecycle) {
        if (((LifecycleRegistry) lifecycle).state.compareTo(Lifecycle.State.DESTROYED) > 0) {
            final ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0 viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0 = new ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0();
            viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0.f$0 = abstractComposeView;
            VarHandle.storeStoreFence();
            lifecycle.addObserver(viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0);
            return new Function0() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$installForLifecycle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    lifecycle.removeObserver(viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0);
                    return Unit.INSTANCE;
                }
            };
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + lifecycle + "is already destroyed").toString());
    }
}
