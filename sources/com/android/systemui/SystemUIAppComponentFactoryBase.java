package com.android.systemui;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.CoreComponentFactory;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.application.impl.SystemUIApplicationImpl;
import com.android.systemui.dagger.ContextComponentHelper;
import com.android.systemui.dagger.ContextComponentResolver;
import com.android.systemui.dagger.SysUIComponent;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SystemUIAppComponentFactoryBase extends AppComponentFactory {
    public static SystemUIInitializerImpl systemUIInitializer;
    public ContextComponentHelper componentHelper;

    public static final SystemUIInitializerImpl access$createSystemUIInitializerInternal(SystemUIAppComponentFactoryBase systemUIAppComponentFactoryBase, Context context) {
        SystemUIInitializerImpl systemUIInitializerImpl = systemUIInitializer;
        if (systemUIInitializerImpl != null) {
            return systemUIInitializerImpl;
        }
        SystemUIInitializerImpl systemUIInitializerImpl2 = new SystemUIInitializerImpl(context.getApplicationContext());
        try {
            systemUIInitializerImpl2.init(false);
            systemUIInitializerImpl2.getSysUIComponent().inject(systemUIAppComponentFactoryBase);
            systemUIInitializer = systemUIInitializerImpl2;
            return systemUIInitializerImpl2;
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to initialize SysUI", e);
        } catch (ExecutionException e2) {
            throw new RuntimeException("Failed to initialize SysUI", e2);
        }
    }

    @Override // android.app.AppComponentFactory
    public final Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        SystemUIInitializerImpl systemUIInitializerImpl;
        SysUIComponent sysUIComponent;
        if (this.componentHelper == null && (systemUIInitializerImpl = systemUIInitializer) != null && (sysUIComponent = systemUIInitializerImpl.getSysUIComponent()) != null) {
            sysUIComponent.inject(this);
        }
        ContextComponentHelper contextComponentHelper = this.componentHelper;
        if (contextComponentHelper == null) {
            contextComponentHelper = null;
        }
        Activity activity = (Activity) ContextComponentResolver.resolve(str, ((ContextComponentResolver) contextComponentHelper).mActivityCreators);
        if (activity == null) {
            try {
                Class[] clsArr = new Class[0];
                activity = (Activity) Class.forName(str, false, classLoader).asSubclass(Activity.class).getDeclaredConstructor(null).newInstance(null);
            } catch (NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException("Couldn't call constructor", e);
            }
        }
        return (Activity) CoreComponentFactory.checkCompatWrapper(activity);
    }

    @Override // android.app.AppComponentFactory
    public final Application instantiateApplication(ClassLoader classLoader, String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(Application.class);
            Class[] clsArr = new Class[0];
            Application application = (Application) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            if (!(application instanceof SystemUIApplicationImpl)) {
                throw new RuntimeException("App must implement ApplicationContextInitializer");
            }
            SystemUIAppComponentFactoryBase$instantiateApplicationCompat$1 systemUIAppComponentFactoryBase$instantiateApplicationCompat$1 = new SystemUIAppComponentFactoryBase$instantiateApplicationCompat$1();
            systemUIAppComponentFactoryBase$instantiateApplicationCompat$1.this$0 = this;
            VarHandle.storeStoreFence();
            ((SystemUIApplicationImpl) application).mContextAvailableCallback = systemUIAppComponentFactoryBase$instantiateApplicationCompat$1;
            return (Application) CoreComponentFactory.checkCompatWrapper(application);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.AppComponentFactory
    public final ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(ContentProvider.class);
            Class[] clsArr = new Class[0];
            ContentProvider contentProvider = (ContentProvider) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            if (contentProvider instanceof ContentProviderContextInitializer) {
                SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 systemUIAppComponentFactoryBase$instantiateProviderCompat$1 = new SystemUIAppComponentFactoryBase$instantiateProviderCompat$1();
                systemUIAppComponentFactoryBase$instantiateProviderCompat$1.this$0 = this;
                systemUIAppComponentFactoryBase$instantiateProviderCompat$1.$contentProvider = contentProvider;
                VarHandle.storeStoreFence();
                ((ContentProviderContextInitializer) contentProvider).setContextAvailableCallback(systemUIAppComponentFactoryBase$instantiateProviderCompat$1);
            }
            return (ContentProvider) CoreComponentFactory.checkCompatWrapper(contentProvider);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    @Override // android.app.AppComponentFactory
    public final BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        SystemUIInitializerImpl systemUIInitializerImpl;
        SysUIComponent sysUIComponent;
        if (this.componentHelper == null && (systemUIInitializerImpl = systemUIInitializer) != null && (sysUIComponent = systemUIInitializerImpl.getSysUIComponent()) != null) {
            sysUIComponent.inject(this);
        }
        ContextComponentHelper contextComponentHelper = this.componentHelper;
        if (contextComponentHelper == null) {
            contextComponentHelper = null;
        }
        BroadcastReceiver broadcastReceiver = (BroadcastReceiver) ContextComponentResolver.resolve(str, ((ContextComponentResolver) contextComponentHelper).mBroadcastReceiverCreators);
        if (broadcastReceiver == null) {
            try {
                Class[] clsArr = new Class[0];
                broadcastReceiver = (BroadcastReceiver) Class.forName(str, false, classLoader).asSubclass(BroadcastReceiver.class).getDeclaredConstructor(null).newInstance(null);
            } catch (NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException("Couldn't call constructor", e);
            }
        }
        return (BroadcastReceiver) CoreComponentFactory.checkCompatWrapper(broadcastReceiver);
    }

    @Override // android.app.AppComponentFactory
    public final Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        SystemUIInitializerImpl systemUIInitializerImpl;
        SysUIComponent sysUIComponent;
        if (this.componentHelper == null && (systemUIInitializerImpl = systemUIInitializer) != null && (sysUIComponent = systemUIInitializerImpl.getSysUIComponent()) != null) {
            sysUIComponent.inject(this);
        }
        ContextComponentHelper contextComponentHelper = this.componentHelper;
        if (contextComponentHelper == null) {
            contextComponentHelper = null;
        }
        Service service = (Service) ContextComponentResolver.resolve(str, ((ContextComponentResolver) contextComponentHelper).mServiceCreators);
        if (service == null) {
            try {
                Class[] clsArr = new Class[0];
                service = (Service) Class.forName(str, false, classLoader).asSubclass(Service.class).getDeclaredConstructor(null).newInstance(null);
            } catch (NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException("Couldn't call constructor", e);
            }
        }
        return (Service) CoreComponentFactory.checkCompatWrapper(service);
    }
}
