package androidx.lifecycle.viewmodel.internal;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewModelProviderImpl {
    public CreationExtras defaultExtras;
    public ViewModelProvider.Factory factory;
    public SynchronizedObject lock;
    public ViewModelStore store;

    public final ViewModel getViewModel$lifecycle_viewmodel(ClassReference classReference, String str) {
        ViewModel viewModel;
        ViewModel viewModelCreate;
        synchronized (this.lock) {
            try {
                viewModel = (ViewModel) this.store.map.get(str);
                if (classReference.isInstance(viewModel)) {
                    Object obj = this.factory;
                    if (obj instanceof ViewModelProvider.OnRequeryFactory) {
                        viewModel.getClass();
                        ((ViewModelProvider.OnRequeryFactory) obj).onRequery(viewModel);
                    }
                } else {
                    MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(this.defaultExtras);
                    mutableCreationExtras.set(ViewModelProvider.VIEW_MODEL_KEY, str);
                    ViewModelProvider.Factory factory = this.factory;
                    try {
                        try {
                            viewModelCreate = factory.create(classReference, mutableCreationExtras);
                        } catch (AbstractMethodError unused) {
                            viewModelCreate = factory.create(classReference.jClass);
                        }
                    } catch (AbstractMethodError unused2) {
                        viewModelCreate = factory.create(classReference.jClass, mutableCreationExtras);
                    }
                    viewModel = viewModelCreate;
                    ViewModel viewModel2 = (ViewModel) this.store.map.put(str, viewModel);
                    if (viewModel2 != null) {
                        viewModel2.clear$lifecycle_viewmodel();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return viewModel;
    }
}
