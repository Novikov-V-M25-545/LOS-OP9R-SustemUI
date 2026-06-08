package androidx.window.embedding;

import android.app.Activity;
import android.os.IBinder;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.EmbeddedActivityWindowInfo;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.extensions.embedding.SplitPinRule;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SafeActivityEmbeddingComponentProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException {
        boolean zIsPublic;
        Class clsUnsafeConsumerClass;
        int i = this.$r8$classId;
        SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider = this.f$0;
        switch (i) {
            case 0:
                Method method = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("updateSplitAttributes", IBinder.class, androidx.window.extensions.embedding.SplitAttributes.class);
                method.getClass();
                zIsPublic = Modifier.isPublic(method.getModifiers());
                break;
            case 1:
                Method method2 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setEmbeddedActivityWindowInfoCallback", Executor.class, Consumer.class);
                method2.getClass();
                zIsPublic = Modifier.isPublic(method2.getModifiers());
                break;
            case 2:
                boolean z = false;
                Class[] clsArr = new Class[0];
                Method method3 = SplitPinRule.class.getMethod("isSticky", null);
                Class activityEmbeddingComponentClass = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass();
                Class<?> cls = Integer.TYPE;
                Method method4 = activityEmbeddingComponentClass.getMethod("pinTopActivityStack", cls, SplitPinRule.class);
                Method method5 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("unpinTopActivityStack", cls);
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method3)) {
                    Class cls2 = Boolean.TYPE;
                    if (method3.getReturnType().equals(cls2) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method4) && method4.getReturnType().equals(cls2) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method5)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                Class[] clsArr2 = new Class[0];
                Method method6 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("clearEmbeddedActivityWindowInfoCallback", null);
                method6.getClass();
                zIsPublic = Modifier.isPublic(method6.getModifiers());
                break;
            case 4:
                Method method7 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("getEmbeddedActivityWindowInfo", Activity.class);
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method7) && method7.getReturnType().equals(EmbeddedActivityWindowInfo.class));
            case 5:
                Class[] clsArr3 = new Class[0];
                Method method8 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("clearSplitInfoCallback", null);
                method8.getClass();
                zIsPublic = Modifier.isPublic(method8.getModifiers());
                break;
            case 6:
                Class[] clsArr4 = new Class[0];
                Method method9 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("invalidateTopVisibleSplitAttributes", null);
                method9.getClass();
                zIsPublic = Modifier.isPublic(method9.getModifiers());
                break;
            case 7:
                Method method10 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("isActivityEmbedded", Activity.class);
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method10) && method10.getReturnType().equals(Boolean.TYPE));
            case 8:
                ConsumerAdapter consumerAdapter = safeActivityEmbeddingComponentProvider.consumerAdapter;
                consumerAdapter.getClass();
                try {
                    clsUnsafeConsumerClass = consumerAdapter.unsafeConsumerClass();
                    break;
                } catch (ClassNotFoundException unused) {
                    clsUnsafeConsumerClass = null;
                }
                return Boolean.valueOf(clsUnsafeConsumerClass != null ? SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setSplitInfoCallback", clsUnsafeConsumerClass)) : false);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                Method method11 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setSplitInfoCallback", Consumer.class);
                method11.getClass();
                zIsPublic = Modifier.isPublic(method11.getModifiers());
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                Method method12 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setEmbeddingRules", Set.class);
                method12.getClass();
                zIsPublic = Modifier.isPublic(method12.getModifiers());
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                Class[] clsArr5 = new Class[0];
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("setSplitAttributesCalculator", Function.class)) && SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("clearSplitAttributesCalculator", null)));
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                Method method13 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("updateSplitAttributes", SplitInfo.Token.class, androidx.window.extensions.embedding.SplitAttributes.class);
                method13.getClass();
                zIsPublic = Modifier.isPublic(method13.getModifiers());
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                boolean z2 = false;
                Class[] clsArr6 = new Class[0];
                Method method14 = safeActivityEmbeddingComponentProvider.safeWindowExtensionsProvider.loader.loadClass("androidx.window.extensions.WindowExtensions").getMethod("getActivityEmbeddingComponent", null);
                Class activityEmbeddingComponentClass2 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass();
                if (SafeActivityEmbeddingComponentProvider$$ExternalSyntheticOutline0.m(method14) && method14.getReturnType().equals(activityEmbeddingComponentClass2)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                Method method15 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("registerActivityStackCallback", Executor.class, Consumer.class);
                method15.getClass();
                zIsPublic = Modifier.isPublic(method15.getModifiers());
                break;
            default:
                Method method16 = safeActivityEmbeddingComponentProvider.getActivityEmbeddingComponentClass().getMethod("unregisterActivityStackCallback", Consumer.class);
                method16.getClass();
                zIsPublic = Modifier.isPublic(method16.getModifiers());
                break;
        }
        return Boolean.valueOf(zIsPublic);
    }
}
