package com.android.systemui;

import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.lifecycle.Lifecycle;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class InitOnBackPressedDispatcherOwnerKt {

    /* JADX INFO: renamed from: com.android.systemui.InitOnBackPressedDispatcherOwnerKt$initOnBackPressedDispatcherOwner$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements OnBackPressedDispatcherOwner {
        public Lifecycle lifecycle;
        public OnBackPressedDispatcher onBackPressedDispatcher;

        @Override // androidx.lifecycle.LifecycleOwner
        public final Lifecycle getLifecycle() {
            return this.lifecycle;
        }

        @Override // androidx.activity.OnBackPressedDispatcherOwner
        public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return this.onBackPressedDispatcher;
        }
    }

    public static final void initOnBackPressedDispatcherOwner(View view, Lifecycle lifecycle) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher(null);
        onBackPressedDispatcher.setOnBackInvokedDispatcher(view.getViewRootImpl().getOnBackInvokedDispatcher());
        anonymousClass1.onBackPressedDispatcher = onBackPressedDispatcher;
        anonymousClass1.lifecycle = lifecycle;
        VarHandle.storeStoreFence();
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, anonymousClass1);
    }
}
