package androidx.window.embedding;

import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.SafeWindowExtensionsProvider$$ExternalSyntheticLambda0;
import androidx.window.WindowSdkExtensions$Companion;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.reflection.ReflectionUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SafeActivityEmbeddingComponentProvider {
    public final ConsumerAdapter consumerAdapter;
    public final ClassLoader loader;
    public final SafeWindowExtensionsProvider safeWindowExtensionsProvider;
    public final WindowExtensions windowExtensions;

    public SafeActivityEmbeddingComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter, WindowExtensions windowExtensions) {
        this.loader = classLoader;
        this.consumerAdapter = consumerAdapter;
        this.windowExtensions = windowExtensions;
        this.safeWindowExtensionsProvider = new SafeWindowExtensionsProvider(classLoader);
    }

    public final ActivityEmbeddingComponent getActivityEmbeddingComponent() {
        SafeWindowExtensionsProvider$$ExternalSyntheticLambda0 safeWindowExtensionsProvider$$ExternalSyntheticLambda0;
        SafeWindowExtensionsProvider safeWindowExtensionsProvider = this.safeWindowExtensionsProvider;
        safeWindowExtensionsProvider.getClass();
        boolean zHasValidVendorApiLevel7$window_release = false;
        try {
            safeWindowExtensionsProvider.loader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
            safeWindowExtensionsProvider$$ExternalSyntheticLambda0 = new SafeWindowExtensionsProvider$$ExternalSyntheticLambda0();
            safeWindowExtensionsProvider$$ExternalSyntheticLambda0.f$0 = safeWindowExtensionsProvider;
            VarHandle.storeStoreFence();
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        boolean z = ReflectionUtils.validateReflection$window_release("WindowExtensionsProvider#getWindowExtensions is not valid", safeWindowExtensionsProvider$$ExternalSyntheticLambda0);
        if (z) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(13);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window_release("WindowExtensions#getActivityEmbeddingComponent is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3)) {
                int i = WindowSdkExtensions$Companion.getInstance().extensionVersion;
                if (i == 1) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel1$window_release();
                } else if (i == 2) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel2$window_release();
                } else if (3 <= i && i < 5) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel3$window_release();
                } else if (i == 5) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel5$window_release();
                } else if (i == 6) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel6$window_release();
                } else if (i == 7) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel7$window_release();
                } else if (8 <= i && i <= Integer.MAX_VALUE) {
                    zHasValidVendorApiLevel7$window_release = hasValidVendorApiLevel7$window_release();
                }
            }
        }
        if (!zHasValidVendorApiLevel7$window_release) {
            return null;
        }
        try {
            return this.windowExtensions.getActivityEmbeddingComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final Class getActivityEmbeddingComponentClass() {
        return this.loader.loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
    }

    public final boolean hasValidVendorApiLevel1$window_release() {
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(10);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#setEmbeddingRules is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(7);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#isActivityEmbedded is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(8);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33) && ReflectionUtils.validateReflection$window_release("SplitRule#getSplitRatio is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(23)) && ReflectionUtils.validateReflection$window_release("SplitRule#getLayoutDirection is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(1)) && ReflectionUtils.validateReflection$window_release("Class ActivityRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(15)) && ReflectionUtils.validateReflection$window_release("Class ActivityRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(14)) && ReflectionUtils.validateReflection$window_release("Class SplitInfo is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(10)) && ReflectionUtils.validateReflection$window_release("Class SplitPairRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(5)) && ReflectionUtils.validateReflection$window_release("Class SplitPairRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(2)) && ReflectionUtils.validateReflection$window_release("Class SplitPlaceholderRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(4)) && ReflectionUtils.validateReflection$window_release("Class SplitPlaceholderRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(7));
    }

    public final boolean hasValidVendorApiLevel2$window_release() {
        if (hasValidVendorApiLevel1$window_release()) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(9);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3)) {
                SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(5);
                safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32.f$0 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32)) {
                    SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(11);
                    safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33.f$0 = this;
                    VarHandle.storeStoreFence();
                    if (ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33) && ReflectionUtils.validateReflection$window_release("SplitInfo#getSplitAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(6)) && ReflectionUtils.validateReflection$window_release("SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(6)) && ReflectionUtils.validateReflection$window_release("SplitRule#getDefaultSplitAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(24)) && ReflectionUtils.validateReflection$window_release("Class ActivityRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(0)) && ReflectionUtils.validateReflection$window_release("Class EmbeddingRule is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(4)) && ReflectionUtils.validateReflection$window_release("Class SplitAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(21)) && ReflectionUtils.validateReflection$window_release("Class SplitAttributesCalculatorParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(11)) && ReflectionUtils.validateReflection$window_release("Class SplitAttributes.SplitType is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(22)) && ReflectionUtils.validateReflection$window_release("Class SplitPairRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(0)) && ReflectionUtils.validateReflection$window_release("Class SplitPlaceholderRule.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(28))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean hasValidVendorApiLevel3$window_release() {
        if (hasValidVendorApiLevel2$window_release()) {
            SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(6);
            safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            if (ReflectionUtils.validateReflection$window_release("#invalidateTopVisibleSplitAttributes is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3)) {
                SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(0);
                safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32.f$0 = this;
                VarHandle.storeStoreFence();
                if (ReflectionUtils.validateReflection$window_release("#updateSplitAttributes is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32) && ReflectionUtils.validateReflection$window_release("SplitInfo#getToken is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(5))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasValidVendorApiLevel5$window_release() {
        if (!hasValidVendorApiLevel3$window_release() || !ReflectionUtils.validateReflection$window_release("ActivityStack#getActivityToken is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(25))) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(14);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("registerActivityStackCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(15);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("unregisterActivityStackCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(2);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("#pin(unPin)TopActivityStack is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda34 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(12);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda34.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window_release("updateSplitAttributes is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda34) && ReflectionUtils.validateReflection$window_release("SplitInfo#getSplitInfoToken is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(3)) && ReflectionUtils.validateReflection$window_release("Class AnimationBackground is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(19)) && ReflectionUtils.validateReflection$window_release("Class ActivityStack.Token is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(1)) && ReflectionUtils.validateReflection$window_release("Class WindowAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(12)) && ReflectionUtils.validateReflection$window_release("SplitInfo.Token is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(13));
    }

    public final boolean hasValidVendorApiLevel6$window_release() {
        if (!hasValidVendorApiLevel5$window_release()) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(4);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(1);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        if (!ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda32)) {
            return false;
        }
        SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3 safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33 = new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda3(3);
        safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        return ReflectionUtils.validateReflection$window_release("ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid", safeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda33) && ReflectionUtils.validateReflection$window_release("SplitAttributes#getDividerAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(29)) && ReflectionUtils.validateReflection$window_release("SplitAttributes#setDividerAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(17)) && ReflectionUtils.validateReflection$window_release("Class EmbeddedActivityWindowInfo is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(27)) && ReflectionUtils.validateReflection$window_release("Class DividerAttributes is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(2)) && ReflectionUtils.validateReflection$window_release("Class DividerAttributes.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(16));
    }

    public final boolean hasValidVendorApiLevel7$window_release() {
        return hasValidVendorApiLevel6$window_release() && ReflectionUtils.validateReflection$window_release("SplitAttributes#getAnimationParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(8)) && ReflectionUtils.validateReflection$window_release("SplitAttributes#setAnimationParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda4(3)) && ReflectionUtils.validateReflection$window_release("DividerAttributes#isDraggingToFullscreenAllowed is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(26)) && ReflectionUtils.validateReflection$window_release("DividerAttributes.Builder#setDraggingToFullscreenAllowed is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(9)) && ReflectionUtils.validateReflection$window_release("Class AnimationParams is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(20)) && ReflectionUtils.validateReflection$window_release("Class AnimationParams.Builder is not valid", new SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda1(18));
    }
}
