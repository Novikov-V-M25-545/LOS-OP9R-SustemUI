package androidx.compose.foundation.layout;

import android.view.View;
import androidx.core.view.ViewCompat;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowInsetsHolder$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WindowInsetsHolder f$0;
    public /* synthetic */ View f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowInsetsHolder windowInsetsHolder = this.f$0;
        View view = this.f$1;
        InsetsListener insetsListener = windowInsetsHolder.insetsListener;
        if (windowInsetsHolder.accessCount == 0) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(insetsListener);
            ViewCompat.setWindowInsetsAnimationCallback(view, insetsListener);
        }
        windowInsetsHolder.accessCount++;
        WindowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1 windowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1 = new WindowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1();
        windowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1.$insets$inlined = windowInsetsHolder;
        windowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1.$view$inlined = view;
        VarHandle.storeStoreFence();
        return windowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1;
    }
}
