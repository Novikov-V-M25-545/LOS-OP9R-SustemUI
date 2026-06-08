package com.android.systemui.statusbar.policy;

import android.content.Context;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.util.leak.LeakDetector;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExtensionControllerImpl {
    public Context mDefaultContext;
    public LeakDetector mLeakDetector;
    public PluginManager mPluginManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExtensionBuilder {
        public ExtensionImpl mExtension;

        public final ExtensionImpl build() {
            ExtensionImpl extensionImpl = this.mExtension;
            Collections.sort(extensionImpl.mProducers, Comparator.comparingInt(new ExtensionControllerImpl$ExtensionBuilder$$ExternalSyntheticLambda0()));
            ExtensionImpl.m2594$$Nest$mnotifyChanged(extensionImpl);
            return extensionImpl;
        }

        public final void withDefault(Supplier supplier) {
            ArrayList arrayList = this.mExtension.mProducers;
            ExtensionImpl.Default r0 = new ExtensionImpl.Default();
            r0.mSupplier = supplier;
            VarHandle.storeStoreFence();
            arrayList.add(r0);
        }

        public final void withPlugin(Class cls) {
            ExtensionImpl extensionImpl = this.mExtension;
            ArrayList arrayList = extensionImpl.mProducers;
            ExtensionImpl.PluginItem pluginItem = new ExtensionImpl.PluginItem();
            pluginItem.this$1 = extensionImpl;
            extensionImpl.this$0.mPluginManager.addPluginListener(pluginItem, cls, false);
            VarHandle.storeStoreFence();
            arrayList.add(pluginItem);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExtensionImpl {
        public ArrayList mCallbacks;
        public Object mItem;
        public Context mPluginContext;
        public ArrayList mProducers;
        public /* synthetic */ ExtensionControllerImpl this$0;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Default implements Item {
            public Supplier mSupplier;

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item
            public final Object get() {
                return this.mSupplier.get();
            }

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item
            public final int sortOrder() {
                return 4;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PluginItem implements Item, PluginListener {
            public Plugin mItem;
            public /* synthetic */ ExtensionImpl this$1;

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item
            public final Object get() {
                return this.mItem;
            }

            @Override // com.android.systemui.plugins.PluginListener
            public final void onPluginConnected(Plugin plugin, Context context) {
                ExtensionImpl extensionImpl = this.this$1;
                extensionImpl.mPluginContext = context;
                this.mItem = plugin;
                ExtensionImpl.m2594$$Nest$mnotifyChanged(extensionImpl);
            }

            @Override // com.android.systemui.plugins.PluginListener
            public final void onPluginDisconnected(Plugin plugin) {
                ExtensionImpl extensionImpl = this.this$1;
                extensionImpl.mPluginContext = null;
                this.mItem = null;
                ExtensionImpl.m2594$$Nest$mnotifyChanged(extensionImpl);
            }

            @Override // com.android.systemui.statusbar.policy.ExtensionControllerImpl.Item
            public final int sortOrder() {
                return 0;
            }
        }

        /* JADX INFO: renamed from: -$$Nest$mnotifyChanged, reason: not valid java name */
        public static void m2594$$Nest$mnotifyChanged(ExtensionImpl extensionImpl) {
            Object obj = extensionImpl.mItem;
            if (obj != null) {
                extensionImpl.this$0.mLeakDetector.trackGarbage(obj);
            }
            extensionImpl.mItem = null;
            int i = 0;
            while (true) {
                if (i >= extensionImpl.mProducers.size()) {
                    break;
                }
                Object obj2 = ((Item) extensionImpl.mProducers.get(i)).get();
                if (obj2 != null) {
                    extensionImpl.mItem = obj2;
                    break;
                }
                i++;
            }
            for (int i2 = 0; i2 < extensionImpl.mCallbacks.size(); i2++) {
                ((Consumer) extensionImpl.mCallbacks.get(i2)).accept(extensionImpl.mItem);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Item {
        Object get();

        int sortOrder();
    }

    public final ExtensionBuilder newExtension$1() {
        ExtensionBuilder extensionBuilder = new ExtensionBuilder();
        ExtensionImpl extensionImpl = new ExtensionImpl();
        extensionImpl.this$0 = this;
        extensionImpl.mProducers = new ArrayList();
        extensionImpl.mCallbacks = new ArrayList();
        VarHandle.storeStoreFence();
        extensionBuilder.mExtension = extensionImpl;
        VarHandle.storeStoreFence();
        return extensionBuilder;
    }
}
