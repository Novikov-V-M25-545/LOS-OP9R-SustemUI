package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ IconKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Painter painter = (Painter) this.f$0;
                String str = this.f$1;
                Modifier modifier = this.f$2;
                long j = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                IconKt.m269Iconww6aTOc(painter, str, modifier, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                ImageVector imageVector = (ImageVector) this.f$0;
                String str2 = this.f$1;
                Modifier modifier2 = this.f$2;
                long j2 = this.f$3;
                int i3 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).getClass();
                IconKt.m270Iconww6aTOc(imageVector, str2, modifier2, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
