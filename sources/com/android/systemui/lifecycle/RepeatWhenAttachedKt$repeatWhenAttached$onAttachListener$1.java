package com.android.systemui.lifecycle;

import android.view.View;
import com.android.systemui.util.Assert;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ SuspendLambda $block;
    public /* synthetic */ CoroutineContext $lifecycleCoroutineContext;
    public /* synthetic */ Ref$ObjectRef $lifecycleOwner;
    public /* synthetic */ View $view;

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function3] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Assert.isMainThread();
        ViewLifecycleOwner viewLifecycleOwner = (ViewLifecycleOwner) this.$lifecycleOwner.element;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.onDestroy();
        }
        this.$lifecycleOwner.element = RepeatWhenAttachedKt.createLifecycleOwnerAndRun(this.$view, this.$lifecycleCoroutineContext, this.$block);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewLifecycleOwner viewLifecycleOwner = (ViewLifecycleOwner) this.$lifecycleOwner.element;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.onDestroy();
        }
        this.$lifecycleOwner.element = null;
    }
}
