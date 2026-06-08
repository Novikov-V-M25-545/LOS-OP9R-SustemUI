package androidx.activity;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.navigationevent.DirectNavigationEventInput;
import androidx.navigationevent.NavigationEventDispatcher;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComponentActivity f$0;

    public /* synthetic */ ComponentActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        int i2 = 1;
        ComponentActivity componentActivity = this.f$0;
        switch (i) {
            case 0:
                new ComponentActivity$$ExternalSyntheticLambda1(i2).f$0 = componentActivity;
                VarHandle.storeStoreFence();
                FullyDrawnReporter fullyDrawnReporter = new FullyDrawnReporter();
                fullyDrawnReporter.lock = new Object();
                fullyDrawnReporter.onReportCallbacks = new ArrayList();
                VarHandle.storeStoreFence();
                return fullyDrawnReporter;
            case 1:
                componentActivity.reportFullyDrawn();
                return Unit.INSTANCE;
            case 2:
                DirectNavigationEventInput directNavigationEventInput = new DirectNavigationEventInput();
                ((NavigationEventDispatcher) componentActivity.getOnBackPressedDispatcher().eventDispatcher$delegate.getValue()).addInput(directNavigationEventInput);
                return directNavigationEventInput;
            case 3:
                return new SavedStateViewModelFactory(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
            default:
                ComponentActivity$$ExternalSyntheticLambda0 componentActivity$$ExternalSyntheticLambda0 = new ComponentActivity$$ExternalSyntheticLambda0(1);
                componentActivity$$ExternalSyntheticLambda0.f$0 = componentActivity;
                VarHandle.storeStoreFence();
                OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher(componentActivity$$ExternalSyntheticLambda0);
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    LifecycleRegistry lifecycleRegistry = componentActivity.lifecycleRegistry;
                    ComponentActivity$$ExternalSyntheticLambda12 componentActivity$$ExternalSyntheticLambda12 = new ComponentActivity$$ExternalSyntheticLambda12();
                    componentActivity$$ExternalSyntheticLambda12.f$0 = onBackPressedDispatcher;
                    componentActivity$$ExternalSyntheticLambda12.f$1 = componentActivity;
                    VarHandle.storeStoreFence();
                    lifecycleRegistry.addObserver(componentActivity$$ExternalSyntheticLambda12);
                } else {
                    Handler handler = new Handler(Looper.getMainLooper());
                    ComponentActivity$$ExternalSyntheticLambda10 componentActivity$$ExternalSyntheticLambda10 = new ComponentActivity$$ExternalSyntheticLambda10();
                    componentActivity$$ExternalSyntheticLambda10.f$0 = componentActivity;
                    componentActivity$$ExternalSyntheticLambda10.f$1 = onBackPressedDispatcher;
                    VarHandle.storeStoreFence();
                    handler.post(componentActivity$$ExternalSyntheticLambda10);
                }
                return onBackPressedDispatcher;
        }
    }
}
