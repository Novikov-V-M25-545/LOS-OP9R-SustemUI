package androidx.window.embedding;

import android.content.Intent;
import androidx.window.extensions.core.util.function.Predicate;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.AnimationParams;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitPairRule;
import androidx.window.extensions.embedding.SplitPlaceholderRule;
import androidx.window.extensions.embedding.SplitRule;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException {
        switch (this.$r8$classId) {
            case 0:
                boolean z = false;
                Constructor declaredConstructor = ActivityRule.Builder.class.getDeclaredConstructor(Predicate.class, Predicate.class);
                Method method = ActivityRule.Builder.class.getMethod("setTag", String.class);
                declaredConstructor.getClass();
                if (Modifier.isPublic(declaredConstructor.getModifiers()) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method) && method.getReturnType().equals(ActivityRule.Builder.class)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                boolean z2 = false;
                Class[] clsArr = new Class[0];
                Method method2 = SplitRule.class.getMethod("getLayoutDirection", null);
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method2) && method2.getReturnType().equals(Integer.TYPE)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 2:
                boolean z3 = false;
                Class[] clsArr2 = new Class[0];
                Method method3 = androidx.window.extensions.embedding.DividerAttributes.class.getMethod("getDividerType", null);
                Class[] clsArr3 = new Class[0];
                Method method4 = androidx.window.extensions.embedding.DividerAttributes.class.getMethod("getWidthDp", null);
                Class[] clsArr4 = new Class[0];
                Method method5 = androidx.window.extensions.embedding.DividerAttributes.class.getMethod("getPrimaryMinRatio", null);
                Class[] clsArr5 = new Class[0];
                Method method6 = androidx.window.extensions.embedding.DividerAttributes.class.getMethod("getPrimaryMaxRatio", null);
                Class[] clsArr6 = new Class[0];
                Method method7 = androidx.window.extensions.embedding.DividerAttributes.class.getMethod("getDividerColor", null);
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method3)) {
                    Class cls = Integer.TYPE;
                    if (method3.getReturnType().equals(cls) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method4) && method4.getReturnType().equals(cls) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method5)) {
                        Class cls2 = Float.TYPE;
                        if (method5.getReturnType().equals(cls2) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method6) && method6.getReturnType().equals(cls2) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method7) && method7.getReturnType().equals(cls)) {
                            z3 = true;
                        }
                    }
                }
                return Boolean.valueOf(z3);
            case 3:
                Method method8 = SplitAttributes.Builder.class.getMethod("setAnimationParams", AnimationParams.class);
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method8) && method8.getReturnType().equals(SplitAttributes.Builder.class));
            case 4:
                boolean z4 = false;
                Class[] clsArr7 = new Class[0];
                Method method9 = SplitPlaceholderRule.class.getMethod("getPlaceholderIntent", null);
                Class[] clsArr8 = new Class[0];
                Method method10 = SplitPlaceholderRule.class.getMethod("isSticky", null);
                Class[] clsArr9 = new Class[0];
                Method method11 = SplitPlaceholderRule.class.getMethod("getFinishPrimaryWithSecondary", null);
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method9) && method9.getReturnType().equals(Intent.class) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method10) && method10.getReturnType().equals(Boolean.TYPE) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method11) && method11.getReturnType().equals(Integer.TYPE)) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 5:
                boolean z5 = false;
                Class[] clsArr10 = new Class[0];
                Method method12 = SplitPairRule.class.getMethod("getFinishPrimaryWithSecondary", null);
                Class[] clsArr11 = new Class[0];
                Method method13 = SplitPairRule.class.getMethod("getFinishSecondaryWithPrimary", null);
                Class[] clsArr12 = new Class[0];
                Method method14 = SplitPairRule.class.getMethod("shouldClearTop", null);
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method12)) {
                    Class cls3 = Integer.TYPE;
                    if (method12.getReturnType().equals(cls3) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method13) && method13.getReturnType().equals(cls3) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method14) && method14.getReturnType().equals(Boolean.TYPE)) {
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            default:
                boolean z6 = false;
                Class[] clsArr13 = new Class[0];
                Method method15 = androidx.window.extensions.embedding.SplitInfo.class.getMethod("getSplitAttributes", null);
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method15) && method15.getReturnType().equals(androidx.window.extensions.embedding.SplitAttributes.class)) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
        }
    }
}
