package androidx.window.embedding;

import android.content.Context;
import android.util.ArrayMap;
import android.util.Log;
import androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0;
import androidx.window.WindowSdkExtensions$Companion;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.PredicateAdapter;
import androidx.window.embedding.EmbeddingCompat;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtensionEmbeddingBackend {
    public static volatile ExtensionEmbeddingBackend globalInstance;
    public static final ReentrantLock globalLock = new ReentrantLock();
    public final Context applicationContext;
    public final EmbeddingCompat embeddingExtension;
    public final CopyOnWriteArrayList splitChangeCallbacks;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static EmbeddingCompat initAndVerifyEmbeddingExtension() {
            ClassLoader classLoader;
            ActivityEmbeddingComponent activityEmbeddingComponent;
            ClassLoader classLoader2;
            int i = WindowSdkExtensions$Companion.getInstance().extensionVersion;
            EmbeddingCompat embeddingCompat = null;
            if (i >= 1) {
                try {
                    if (EmbeddingCompat.Companion.isEmbeddingAvailable() && (classLoader = ExtensionEmbeddingBackend.class.getClassLoader()) != null) {
                        if (!EmbeddingCompat.Companion.isEmbeddingAvailable() || (classLoader2 = EmbeddingCompat.class.getClassLoader()) == null || (activityEmbeddingComponent = new SafeActivityEmbeddingComponentProvider(classLoader2, new ConsumerAdapter(classLoader2), WindowExtensionsProvider.getWindowExtensions()).getActivityEmbeddingComponent()) == null) {
                            activityEmbeddingComponent = (ActivityEmbeddingComponent) Proxy.newProxyInstance(EmbeddingCompat.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new EmbeddingCompat$Companion$$ExternalSyntheticLambda0());
                        }
                        EmbeddingAdapter embeddingAdapter = new EmbeddingAdapter(new PredicateAdapter());
                        ConsumerAdapter consumerAdapter = new ConsumerAdapter(classLoader);
                        if (i >= 8) {
                            new OverlayControllerImpl(activityEmbeddingComponent, embeddingAdapter);
                        }
                        if (i >= 6) {
                            new ReentrantLock();
                            new ArrayMap();
                            WindowSdkExtensions$Companion.getInstance().requireExtensionVersion$window_release(6);
                        }
                        EmbeddingCompat embeddingCompat2 = new EmbeddingCompat();
                        embeddingCompat2.embeddingExtension = activityEmbeddingComponent;
                        embeddingCompat2.adapter = embeddingAdapter;
                        embeddingCompat2.consumerAdapter = consumerAdapter;
                        embeddingCompat2.windowSdkExtensions = WindowSdkExtensions$Companion.getInstance();
                        VarHandle.storeStoreFence();
                        embeddingCompat = embeddingCompat2;
                    }
                } catch (Throwable th) {
                    Log.d("EmbeddingBackend", "Failed to load embedding extension: " + th);
                }
            }
            if (embeddingCompat == null) {
                Log.d("EmbeddingBackend", "No supported embedding extension found");
            }
            return embeddingCompat;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmbeddingCallbackImpl {
        public /* synthetic */ ExtensionEmbeddingBackend this$0;
    }

    public ExtensionEmbeddingBackend(Context context, EmbeddingCompat embeddingCompat) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        this.applicationContext = context;
        this.embeddingExtension = embeddingCompat;
        EmbeddingCallbackImpl embeddingCallbackImpl = new EmbeddingCallbackImpl();
        embeddingCallbackImpl.this$0 = this;
        EmptyList emptyList = EmptyList.INSTANCE;
        VarHandle.storeStoreFence();
        this.splitChangeCallbacks = new CopyOnWriteArrayList();
        if (embeddingCompat != null) {
            int i = embeddingCompat.windowSdkExtensions.extensionVersion;
            if (i == 1) {
                ConsumerAdapter consumerAdapter = embeddingCompat.consumerAdapter;
                ActivityEmbeddingComponent activityEmbeddingComponent = embeddingCompat.embeddingExtension;
                ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                EmbeddingCompat$$ExternalSyntheticLambda0 embeddingCompat$$ExternalSyntheticLambda0 = new EmbeddingCompat$$ExternalSyntheticLambda0();
                embeddingCompat$$ExternalSyntheticLambda0.f$0 = embeddingCallbackImpl;
                embeddingCompat$$ExternalSyntheticLambda0.f$1 = embeddingCompat;
                VarHandle.storeStoreFence();
                consumerAdapter.getClass();
                Method method = activityEmbeddingComponent.getClass().getMethod("setSplitInfoCallback", consumerAdapter.unsafeConsumerClass());
                ConsumerAdapter.ConsumerHandler consumerHandler = new ConsumerAdapter.ConsumerHandler();
                consumerHandler.clazz = orCreateKotlinClass;
                consumerHandler.consumer = embeddingCompat$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                method.invoke(activityEmbeddingComponent, Proxy.newProxyInstance(consumerAdapter.loader, new Class[]{consumerAdapter.unsafeConsumerClass()}, consumerHandler));
            } else if (2 <= i && i < 5) {
                EmbeddingCompat$$ExternalSyntheticLambda1 embeddingCompat$$ExternalSyntheticLambda1 = new EmbeddingCompat$$ExternalSyntheticLambda1();
                embeddingCompat$$ExternalSyntheticLambda1.f$0 = embeddingCallbackImpl;
                embeddingCompat$$ExternalSyntheticLambda1.f$1 = embeddingCompat;
                VarHandle.storeStoreFence();
                embeddingCompat.embeddingExtension.setSplitInfoCallback(embeddingCompat$$ExternalSyntheticLambda1);
            } else if (5 <= i && i <= Integer.MAX_VALUE) {
                EmbeddingCompat$$ExternalSyntheticLambda1 embeddingCompat$$ExternalSyntheticLambda12 = new EmbeddingCompat$$ExternalSyntheticLambda1();
                embeddingCompat$$ExternalSyntheticLambda12.f$0 = embeddingCallbackImpl;
                embeddingCompat$$ExternalSyntheticLambda12.f$1 = embeddingCompat;
                VarHandle.storeStoreFence();
                embeddingCompat.embeddingExtension.setSplitInfoCallback(embeddingCompat$$ExternalSyntheticLambda12);
                ActivityEmbeddingComponent activityEmbeddingComponent2 = embeddingCompat.embeddingExtension;
                ProfileInstallReceiver$$ExternalSyntheticLambda0 profileInstallReceiver$$ExternalSyntheticLambda0 = new ProfileInstallReceiver$$ExternalSyntheticLambda0();
                EmbeddingAdapter embeddingAdapter = embeddingCompat.adapter;
                ActivityStackConsumer activityStackConsumer = new ActivityStackConsumer();
                activityStackConsumer.callback = embeddingCallbackImpl;
                activityStackConsumer.adapter = embeddingAdapter;
                VarHandle.storeStoreFence();
                activityEmbeddingComponent2.registerActivityStackCallback(profileInstallReceiver$$ExternalSyntheticLambda0, activityStackConsumer);
            }
        }
        new HashMap();
        ExtensionEmbeddingBackend$$ExternalSyntheticLambda0 extensionEmbeddingBackend$$ExternalSyntheticLambda0 = new ExtensionEmbeddingBackend$$ExternalSyntheticLambda0();
        extensionEmbeddingBackend$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LazyKt__LazyJVMKt.lazy(extensionEmbeddingBackend$$ExternalSyntheticLambda0);
    }
}
