package com.android.systemui.display.data.repository;

import android.os.Trace;
import android.util.Log;
import com.android.app.displaylib.PerDisplayInstanceProvider;
import com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener;
import com.android.systemui.display.shared.DisplayNotFoundException;
import kotlin.jvm.JvmClassMappingKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExceptionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayComponentInstanceProvider implements PerDisplayInstanceProviderWithTeardown, PerDisplayInstanceProvider {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentFactory componentFactory;

    public DisplayComponentInstanceProvider(DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentFactory referenceSysUIDisplaySubcomponentFactory) {
        this.componentFactory = referenceSysUIDisplaySubcomponentFactory;
    }

    public static void setupInstance(Object obj) {
        try {
            for (Object obj2 : ((ReferenceSysUIDisplaySubcomponent) obj).getLifecycleListeners()) {
                String str = Trace.isTagEnabled(4096L) ? "Notifying listeners of a display component creation#" + ((Class) new DisplayComponentInstanceProvider$setupInstance$$inlined$forEachTraced$1(obj2, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName() : null;
                boolean z = str != null;
                if (z) {
                    str.getClass();
                    Trace.traceBegin(4096L, str);
                }
                try {
                    ((SystemUIDisplaySubcomponent$LifecycleListener) obj2).start();
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                } catch (Throwable th) {
                    if (!z) {
                        throw th;
                    }
                    Trace.traceEnd(4096L);
                    throw th;
                }
            }
        } catch (DisplayNotFoundException e) {
            Log.e("DisplayComponentInstanceProvider", "Display no longer exists. Can't setupInstance", e);
        }
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public final Object createInstance(int i) {
        try {
            return this.componentFactory.create(i);
        } catch (Exception e) {
            Log.e("DisplayComponentInstanceProvider", "DisplayComponentInstanceProvider cannot create instance for display " + i, e);
            return null;
        }
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown
    public final void destroyInstance(Object obj) {
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) obj;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "Destroying a display component instance");
        }
        try {
            CoroutineScopeKt.cancel(referenceSysUIDisplaySubcomponent.getDisplayCoroutineScope(), ExceptionsKt.CancellationException("Cancelling scope associated to the display.", null));
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            try {
                for (Object obj2 : referenceSysUIDisplaySubcomponent.getLifecycleListeners()) {
                    String str = Trace.isTagEnabled(4096L) ? "Notifying listeners of a display component destruction#" + ((Class) new DisplayComponentInstanceProvider$destroyInstance$$inlined$forEachTraced$1(obj2, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName() : null;
                    boolean z = str != null;
                    if (z) {
                        str.getClass();
                        Trace.traceBegin(4096L, str);
                    }
                    try {
                        ((SystemUIDisplaySubcomponent$LifecycleListener) obj2).stop();
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    } catch (Throwable th) {
                        if (!z) {
                            throw th;
                        }
                        Trace.traceEnd(4096L);
                        throw th;
                    }
                }
            } catch (DisplayNotFoundException e) {
                Log.e("DisplayComponentInstanceProvider", "Display no longer exists. Can't destroyInstance", e);
            }
        } finally {
        }
    }
}
