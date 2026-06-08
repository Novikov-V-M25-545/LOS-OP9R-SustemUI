package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda3 implements LifecycleEventObserver {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComponentActivity f$0;

    public /* synthetic */ ComponentActivity$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Window window;
        View viewPeekDecorView;
        int i = this.$r8$classId;
        ComponentActivity componentActivity = this.f$0;
        switch (i) {
            case 0:
                if (event == Lifecycle.Event.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            default:
                if (event == Lifecycle.Event.ON_DESTROY) {
                    componentActivity.contextAwareHelper.context = null;
                    if (!componentActivity.isChangingConfigurations()) {
                        ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                        Iterator it = viewModelStore.map.values().iterator();
                        while (it.hasNext()) {
                            ((ViewModel) it.next()).clear$lifecycle_viewmodel();
                        }
                        viewModelStore.map.clear();
                    }
                    ComponentActivity.ReportFullyDrawnExecutorImpl reportFullyDrawnExecutorImpl = componentActivity.reportFullyDrawnExecutor;
                    reportFullyDrawnExecutorImpl.this$0.getWindow().getDecorView().removeCallbacks(reportFullyDrawnExecutorImpl);
                    reportFullyDrawnExecutorImpl.this$0.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(reportFullyDrawnExecutorImpl);
                }
                break;
        }
    }
}
