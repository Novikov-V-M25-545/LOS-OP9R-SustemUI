package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BasicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1 basicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1 = new BasicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1();
                basicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1.$state$inlined = (TooltipState) obj2;
                VarHandle.storeStoreFence();
                return basicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1;
            default:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                SemanticsPropertiesKt.m646setLiveRegionhR3wRGc(semanticsConfiguration, 1);
                SemanticsPropertiesKt.setPaneTitle(semanticsConfiguration, (String) obj2);
                return Unit.INSTANCE;
        }
    }
}
