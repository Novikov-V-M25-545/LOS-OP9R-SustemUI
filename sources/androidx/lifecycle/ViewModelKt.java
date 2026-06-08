package androidx.lifecycle;

import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.lifecycle.viewmodel.internal.SynchronizedObject;
import androidx.lifecycle.viewmodel.internal.ViewModelImpl;
import java.lang.invoke.VarHandle;
import kotlin.NotImplementedError;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewModelKt {
    public static final SynchronizedObject VIEW_MODEL_SCOPE_LOCK = new SynchronizedObject();

    public static final CloseableCoroutineScope getViewModelScope(ViewModel viewModel) {
        AutoCloseable autoCloseable;
        CloseableCoroutineScope closeableCoroutineScope;
        CoroutineContext coroutineContext;
        synchronized (VIEW_MODEL_SCOPE_LOCK) {
            ViewModelImpl viewModelImpl = viewModel.impl;
            if (viewModelImpl != null) {
                synchronized (viewModelImpl.lock) {
                    autoCloseable = (AutoCloseable) viewModelImpl.keyToCloseables.get("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
                }
            } else {
                autoCloseable = null;
            }
            closeableCoroutineScope = (CloseableCoroutineScope) autoCloseable;
            if (closeableCoroutineScope == null) {
                try {
                    try {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        coroutineContext = MainDispatcherLoader.dispatcher.immediate;
                    } catch (IllegalStateException unused) {
                        coroutineContext = EmptyCoroutineContext.INSTANCE;
                    }
                } catch (NotImplementedError unused2) {
                    coroutineContext = EmptyCoroutineContext.INSTANCE;
                }
                CoroutineContext coroutineContextPlus = coroutineContext.plus(SupervisorKt.SupervisorJob$default());
                CloseableCoroutineScope closeableCoroutineScope2 = new CloseableCoroutineScope();
                closeableCoroutineScope2.coroutineContext = coroutineContextPlus;
                VarHandle.storeStoreFence();
                viewModel.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", closeableCoroutineScope2);
                closeableCoroutineScope = closeableCoroutineScope2;
            }
        }
        return closeableCoroutineScope;
    }
}
