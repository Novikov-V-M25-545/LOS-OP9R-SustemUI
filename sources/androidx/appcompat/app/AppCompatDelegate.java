package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArraySet;
import androidx.collection.ArraySet.ElementIterator;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AppCompatDelegate {
    public static final ArraySet sActivityDelegates;
    public static final Object sActivityDelegatesLock;
    public static final int sDefaultNightMode;
    public static Boolean sIsAutoStoreLocalesOptedIn;
    public static boolean sIsFrameworkSyncChecked;
    public static final SerialExecutor sSerialExecutorForLocalesStorage;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SerialExecutor implements Executor {
        public Runnable mActive;
        public ThreadPerTaskExecutor mExecutor;
        public Object mLock;
        public Queue mTasks;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            synchronized (this.mLock) {
                try {
                    Queue queue = this.mTasks;
                    AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0 appCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0 = new AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0();
                    appCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0.f$0 = this;
                    appCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0.f$1 = runnable;
                    VarHandle.storeStoreFence();
                    queue.add(appCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0);
                    if (this.mActive == null) {
                        scheduleNext();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void scheduleNext() {
            synchronized (this.mLock) {
                try {
                    Runnable runnable = (Runnable) ((ArrayDeque) this.mTasks).poll();
                    this.mActive = runnable;
                    if (runnable != null) {
                        this.mExecutor.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ThreadPerTaskExecutor implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    static {
        ThreadPerTaskExecutor threadPerTaskExecutor = new ThreadPerTaskExecutor();
        SerialExecutor serialExecutor = new SerialExecutor();
        serialExecutor.mLock = new Object();
        serialExecutor.mTasks = new ArrayDeque();
        serialExecutor.mExecutor = threadPerTaskExecutor;
        VarHandle.storeStoreFence();
        sSerialExecutorForLocalesStorage = serialExecutor;
        sDefaultNightMode = -100;
        sIsAutoStoreLocalesOptedIn = null;
        sIsFrameworkSyncChecked = false;
        sActivityDelegates = new ArraySet(0);
        sActivityDelegatesLock = new Object();
    }

    public static boolean isAutoStorageOptedIn(Context context) {
        if (sIsAutoStoreLocalesOptedIn == null) {
            try {
                int i = AppLocalesMetadataHolderService.$r8$clinit;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), 640).metaData;
                if (bundle != null) {
                    sIsAutoStoreLocalesOptedIn = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                sIsAutoStoreLocalesOptedIn = Boolean.FALSE;
            }
        }
        return sIsAutoStoreLocalesOptedIn.booleanValue();
    }

    public static void removeDelegateFromActives(AppCompatDelegateImpl appCompatDelegateImpl) {
        synchronized (sActivityDelegatesLock) {
            try {
                ArraySet arraySet = sActivityDelegates;
                arraySet.getClass();
                ArraySet.ElementIterator elementIterator = arraySet.new ElementIterator();
                while (elementIterator.hasNext()) {
                    AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) elementIterator.next()).get();
                    if (appCompatDelegate == appCompatDelegateImpl || appCompatDelegate == null) {
                        elementIterator.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void installViewFactory();

    public abstract void onCreate();

    public abstract void onDestroy();

    public abstract boolean requestWindowFeature(int i);

    public abstract void setContentView(int i);

    public abstract void setContentView(View view);

    public abstract void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void setTitle(CharSequence charSequence);
}
