package androidx.compose.foundation.layout;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BoxWithConstraintsKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ MeasurePolicy f$0;
    public /* synthetic */ Function3 f$1;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MeasurePolicy measurePolicy = this.f$0;
        Function3 function3 = this.f$1;
        SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
        Constraints constraints = (Constraints) obj2;
        long j = constraints.value;
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = new BoxWithConstraintsScopeImpl();
        boxWithConstraintsScopeImpl.$$delegate_0 = BoxScopeInstance.INSTANCE;
        boxWithConstraintsScopeImpl.density = subcomposeMeasureScope;
        boxWithConstraintsScopeImpl.constraints = j;
        VarHandle.storeStoreFence();
        BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1 boxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1 = new BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1();
        boxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1.$content = function3;
        boxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1.$scope = boxWithConstraintsScopeImpl;
        VarHandle.storeStoreFence();
        return measurePolicy.mo6measure3p2s80s(subcomposeMeasureScope, subcomposeMeasureScope.subcompose(Unit.INSTANCE, ComposableLambdaKt.composableLambdaInstance(-431986394, true, boxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1)), constraints.value);
    }
}
