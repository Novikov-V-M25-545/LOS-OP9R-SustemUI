package com.android.systemui.display;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.IWindowManager;
import com.android.app.displaylib.DaggerDisplayLibComponent$DisplayLibComponentImpl;
import com.android.app.displaylib.DisplayRepositoryImpl_Factory;
import com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat_Factory;
import com.android.app.displaylib.DisplaysWithDecorationsRepositoryImpl_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisplayLibModule_DisplayLibComponentFactory implements Provider {
    public static DaggerDisplayLibComponent$DisplayLibComponentImpl displayLibComponent(DisplayManager displayManager, IWindowManager iWindowManager, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        displayManager.getClass();
        iWindowManager.getClass();
        coroutineScope.getClass();
        coroutineDispatcher.getClass();
        DaggerDisplayLibComponent$DisplayLibComponentImpl daggerDisplayLibComponent$DisplayLibComponentImpl = new DaggerDisplayLibComponent$DisplayLibComponentImpl();
        daggerDisplayLibComponent$DisplayLibComponentImpl.displayManagerProvider = InstanceFactory.create(displayManager);
        daggerDisplayLibComponent$DisplayLibComponentImpl.bgHandlerProvider = InstanceFactory.create(handler);
        daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider = InstanceFactory.create(coroutineScope);
        InstanceFactory instanceFactoryCreate = InstanceFactory.create(coroutineDispatcher);
        daggerDisplayLibComponent$DisplayLibComponentImpl.backgroundCoroutineDispatcherProvider = instanceFactoryCreate;
        InstanceFactory instanceFactory = daggerDisplayLibComponent$DisplayLibComponentImpl.displayManagerProvider;
        InstanceFactory instanceFactory2 = daggerDisplayLibComponent$DisplayLibComponentImpl.bgHandlerProvider;
        InstanceFactory instanceFactory3 = daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider;
        DisplayRepositoryImpl_Factory displayRepositoryImpl_Factory = new DisplayRepositoryImpl_Factory();
        displayRepositoryImpl_Factory.displayManagerProvider = instanceFactory;
        displayRepositoryImpl_Factory.backgroundHandlerProvider = instanceFactory2;
        displayRepositoryImpl_Factory.bgApplicationScopeProvider = instanceFactory3;
        displayRepositoryImpl_Factory.backgroundCoroutineDispatcherProvider = instanceFactoryCreate;
        VarHandle.storeStoreFence();
        daggerDisplayLibComponent$DisplayLibComponentImpl.displayRepositoryImplProvider = DoubleCheck.provider(displayRepositoryImpl_Factory);
        InstanceFactory instanceFactoryCreate2 = InstanceFactory.create(iWindowManager);
        daggerDisplayLibComponent$DisplayLibComponentImpl.windowManagerProvider = instanceFactoryCreate2;
        InstanceFactory instanceFactory4 = daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider;
        Provider provider = daggerDisplayLibComponent$DisplayLibComponentImpl.displayRepositoryImplProvider;
        DisplaysWithDecorationsRepositoryImpl_Factory displaysWithDecorationsRepositoryImpl_Factory = new DisplaysWithDecorationsRepositoryImpl_Factory();
        displaysWithDecorationsRepositoryImpl_Factory.windowManagerProvider = instanceFactoryCreate2;
        displaysWithDecorationsRepositoryImpl_Factory.bgApplicationScopeProvider = instanceFactory4;
        displaysWithDecorationsRepositoryImpl_Factory.displayRepositoryProvider = provider;
        VarHandle.storeStoreFence();
        Provider provider2 = DoubleCheck.provider(displaysWithDecorationsRepositoryImpl_Factory);
        daggerDisplayLibComponent$DisplayLibComponentImpl.displaysWithDecorationsRepositoryImplProvider = provider2;
        InstanceFactory instanceFactory5 = daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider;
        DisplaysWithDecorationsRepositoryCompat_Factory displaysWithDecorationsRepositoryCompat_Factory = new DisplaysWithDecorationsRepositoryCompat_Factory();
        displaysWithDecorationsRepositoryCompat_Factory.bgApplicationScopeProvider = instanceFactory5;
        displaysWithDecorationsRepositoryCompat_Factory.displayRepositoryProvider = provider2;
        VarHandle.storeStoreFence();
        daggerDisplayLibComponent$DisplayLibComponentImpl.displaysWithDecorationsRepositoryCompatProvider = DoubleCheck.provider(displaysWithDecorationsRepositoryCompat_Factory);
        return daggerDisplayLibComponent$DisplayLibComponentImpl;
    }
}
