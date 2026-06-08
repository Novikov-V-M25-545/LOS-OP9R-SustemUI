package androidx.compose.foundation.text.input.internal;

import android.view.View;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 extends FunctionReferenceImpl implements Function1 {
    public static final LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 INSTANCE = new LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1();

    public LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1() {
        super(1, InputMethodManagerImpl.class, "<init>", "<init>(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = (View) obj;
        InputMethodManagerImpl inputMethodManagerImpl = new InputMethodManagerImpl();
        inputMethodManagerImpl.view = view;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        InputMethodManagerImpl$$ExternalSyntheticLambda0 inputMethodManagerImpl$$ExternalSyntheticLambda0 = new InputMethodManagerImpl$$ExternalSyntheticLambda0();
        inputMethodManagerImpl$$ExternalSyntheticLambda0.f$0 = inputMethodManagerImpl;
        VarHandle.storeStoreFence();
        inputMethodManagerImpl.imm$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, inputMethodManagerImpl$$ExternalSyntheticLambda0);
        new SoftwareKeyboardControllerCompat(view);
        VarHandle.storeStoreFence();
        return inputMethodManagerImpl;
    }
}
