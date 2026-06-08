package com.android.systemui.util.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.systemui.dreams.homecontrols.dagger.HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1;
import com.android.systemui.dreams.homecontrols.service.HomeControlsRemoteProxy;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ObservableServiceConnection implements ServiceConnection {
    public static final boolean DEBUG = Log.isLoggable("ObservableSvcConn", 3);
    public Executor mBgExecutor;
    public boolean mBoundCalled;
    public ArrayList mCallbacks;
    public Context mContext;
    public Optional mLastDisconnectReason;
    public HomeControlsRemoteProxy mProxy;
    public Intent mServiceIntent;
    public HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1 mTransformer;
    public UserTracker mUserTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onConnected(HomeControlsRemoteProxy homeControlsRemoteProxy);

        void onDisconnected(int i);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ServiceTransformer {
    }

    public final void addCallback(Callback callback) {
        if (DEBUG) {
            Log.d("ObservableSvcConn", "addCallback:" + callback);
        }
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(0);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda3.f$1 = callback;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }

    public final void applyToCallbacksLocked(Consumer consumer) {
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                consumer.accept(callback);
            } else {
                it.remove();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(4);
        observableServiceConnection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
    }

    public final void onDisconnected(int i) {
        if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline0.m(i, "onDisconnected:", "ObservableSvcConn");
        }
        if (this.mBoundCalled) {
            this.mBoundCalled = false;
            this.mLastDisconnectReason = Optional.of(Integer.valueOf(i));
            this.mContext.unbindService(this);
            this.mProxy = null;
            ObservableServiceConnection$$ExternalSyntheticLambda5 observableServiceConnection$$ExternalSyntheticLambda5 = new ObservableServiceConnection$$ExternalSyntheticLambda5(1);
            observableServiceConnection$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            applyToCallbacksLocked(observableServiceConnection$$ExternalSyntheticLambda5);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(3);
        observableServiceConnection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(2);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda3.f$1 = iBinder;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(0);
        observableServiceConnection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
    }
}
