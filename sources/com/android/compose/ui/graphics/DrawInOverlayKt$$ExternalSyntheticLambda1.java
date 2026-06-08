package com.android.compose.ui.graphics;

import android.content.Context;
import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DrawInOverlayKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ ViewGroupOverlay f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ CompositionContext f$3;
    public /* synthetic */ View f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        ViewGroupOverlay viewGroupOverlay = this.f$1;
        long j = this.f$2;
        CompositionContext compositionContext = this.f$3;
        View view = this.f$4;
        Function1 function1 = this.f$5;
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setParentCompositionContext(compositionContext);
        composeView.setTag(R.id.view_tree_lifecycle_owner, ViewTreeLifecycleOwner.get(view));
        composeView.setTag(R.id.view_tree_view_model_store_owner, ViewTreeViewModelStoreOwner.get(view));
        composeView.setTag(R.id.view_tree_saved_state_registry_owner, ViewTreeSavedStateRegistryOwner.get(view));
        DrawInOverlayKt$$ExternalSyntheticLambda3 drawInOverlayKt$$ExternalSyntheticLambda3 = new DrawInOverlayKt$$ExternalSyntheticLambda3();
        drawInOverlayKt$$ExternalSyntheticLambda3.f$0 = function1;
        drawInOverlayKt$$ExternalSyntheticLambda3.f$1 = composeView;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-1585226444, true, drawInOverlayKt$$ExternalSyntheticLambda3));
        viewGroupOverlay.add(composeView);
        int i = (int) (j >> 32);
        int i2 = (int) (4294967295L & j);
        composeView.measure(View.MeasureSpec.makeSafeMeasureSpec(i, 1073741824), View.MeasureSpec.makeSafeMeasureSpec(i2, 1073741824));
        composeView.layout(0, 0, i, i2);
        DrawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1 drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1 = new DrawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1();
        drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1.$overlay$inlined = viewGroupOverlay;
        drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1.$view$inlined = composeView;
        VarHandle.storeStoreFence();
        return drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1;
    }
}
