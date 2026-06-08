package com.android.systemui;

import android.content.ContentProvider;
import android.content.Context;
import android.util.Log;
import com.android.systemui.dagger.SysUIComponent;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 {
    public /* synthetic */ ContentProvider $contentProvider;
    public /* synthetic */ SystemUIAppComponentFactoryBase this$0;

    public final void onContextAvailable(Context context) {
        SysUIComponent sysUIComponent = SystemUIAppComponentFactoryBase.access$createSystemUIInitializerInternal(this.this$0, context).getSysUIComponent();
        try {
            sysUIComponent.getClass().getMethod("inject", this.$contentProvider.getClass()).invoke(sysUIComponent, this.$contentProvider);
        } catch (IllegalAccessException e) {
            Log.w("AppComponentFactory", "No injector for class: " + this.$contentProvider.getClass(), e);
        } catch (NoSuchMethodException e2) {
            Log.w("AppComponentFactory", "No injector for class: " + this.$contentProvider.getClass(), e2);
        } catch (InvocationTargetException e3) {
            Log.w("AppComponentFactory", "No injector for class: " + this.$contentProvider.getClass(), e3);
        }
    }
}
