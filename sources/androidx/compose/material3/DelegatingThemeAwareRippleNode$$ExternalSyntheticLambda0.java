package androidx.compose.material3;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material.ripple.AndroidRippleNode;
import androidx.compose.material.ripple.CommonRippleNode;
import androidx.compose.material.ripple.RippleNode;
import androidx.compose.material.ripple.Ripple_androidKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DelegatingThemeAwareRippleNode f$0;

    public /* synthetic */ DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RippleNode rippleNode;
        int i = this.$r8$classId;
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.f$0;
        switch (i) {
            case 0:
                if (((RippleConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.LocalRippleConfiguration)) == null) {
                    RippleNode rippleNode2 = delegatingThemeAwareRippleNode.rippleNode;
                    if (rippleNode2 != null) {
                        delegatingThemeAwareRippleNode.undelegate(rippleNode2);
                    }
                    delegatingThemeAwareRippleNode.rippleNode = null;
                } else if (delegatingThemeAwareRippleNode.rippleNode == null) {
                    DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 = new DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1();
                    delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1.this$0 = delegatingThemeAwareRippleNode;
                    VarHandle.storeStoreFence();
                    DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 = new DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0(1);
                    delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0.f$0 = delegatingThemeAwareRippleNode;
                    VarHandle.storeStoreFence();
                    InteractionSource interactionSource = delegatingThemeAwareRippleNode.interactionSource;
                    boolean z = delegatingThemeAwareRippleNode.bounded;
                    float f = delegatingThemeAwareRippleNode.radius;
                    TweenSpec tweenSpec = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec;
                    if (Ripple_androidKt.IsRunningInPreview) {
                        CommonRippleNode commonRippleNode = new CommonRippleNode(interactionSource, z, f, delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1, delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0);
                        commonRippleNode.ripples = new MutableScatterMap();
                        VarHandle.storeStoreFence();
                        rippleNode = commonRippleNode;
                    } else {
                        AndroidRippleNode androidRippleNode = new AndroidRippleNode(interactionSource, z, f, delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1, delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0);
                        androidRippleNode.rippleSize = 0L;
                        rippleNode = androidRippleNode;
                    }
                    delegatingThemeAwareRippleNode.delegate(rippleNode);
                    delegatingThemeAwareRippleNode.rippleNode = rippleNode;
                }
                return Unit.INSTANCE;
            default:
                return RippleDefaults.RippleAlpha;
        }
    }
}
