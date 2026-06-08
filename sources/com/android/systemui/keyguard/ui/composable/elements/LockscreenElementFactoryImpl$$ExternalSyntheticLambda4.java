package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenElementFactoryImpl$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ LockscreenScope f$0;
    public /* synthetic */ BaseLockscreenElement f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.getContext().getOnElementPositioned().invoke(this.f$1.getKey(), VRectF.m2480boximpl(VRectF.m2485constructorimpl(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj))));
        return Unit.INSTANCE;
    }
}
