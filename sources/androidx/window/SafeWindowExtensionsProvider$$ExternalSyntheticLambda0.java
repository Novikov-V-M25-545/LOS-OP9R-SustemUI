package androidx.window;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SafeWindowExtensionsProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SafeWindowExtensionsProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        SafeWindowExtensionsProvider safeWindowExtensionsProvider = this.f$0;
        boolean z = false;
        Class[] clsArr = new Class[0];
        Method declaredMethod = safeWindowExtensionsProvider.loader.loadClass("androidx.window.extensions.WindowExtensionsProvider").getDeclaredMethod("getWindowExtensions", null);
        Class<?> clsLoadClass = safeWindowExtensionsProvider.loader.loadClass("androidx.window.extensions.WindowExtensions");
        declaredMethod.getClass();
        if (declaredMethod.getReturnType().equals(clsLoadClass) && Modifier.isPublic(declaredMethod.getModifiers())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
