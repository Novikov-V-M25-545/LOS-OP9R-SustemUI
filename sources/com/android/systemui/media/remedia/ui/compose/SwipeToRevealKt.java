package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.unit.Density;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SwipeToRevealKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0281  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SwipeToReveal(kotlin.jvm.functions.Function3 r21, com.android.compose.gesture.effect.OffsetOverscrollEffect r22, kotlin.jvm.functions.Function4 r23, boolean r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 829
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.SwipeToRevealKt.SwipeToReveal(kotlin.jvm.functions.Function3, com.android.compose.gesture.effect.OffsetOverscrollEffect, kotlin.jvm.functions.Function4, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final float SwipeToReveal$lambda$11$revealAmount(SwipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1, RevealedContentDragController revealedContentDragController, Density density, OffsetOverscrollEffect offsetOverscrollEffect, OffsetOverscrollEffect offsetOverscrollEffect2) {
        float fFloatValue = ((Number) revealedContentDragController.offsetAnimatable.internalState.value$delegate.getValue()).floatValue();
        float f = OffsetOverscrollEffect.MaxDistance;
        return ((fFloatValue + OffsetOverscrollEffect.Companion.computeOffset(density, offsetOverscrollEffect.getOverscrollDistance())) + OffsetOverscrollEffect.Companion.computeOffset(density, offsetOverscrollEffect2.getOverscrollDistance())) / swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1.value;
    }
}
