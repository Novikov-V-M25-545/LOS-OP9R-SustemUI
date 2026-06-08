package com.android.compose.animation.scene.content;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ElementKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContentScopeImpl$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScopeImpl f$0;
    public /* synthetic */ ElementKey f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScopeImpl contentScopeImpl = this.f$0;
                ElementKey elementKey = this.f$1;
                Modifier modifier = this.f$2;
                Function3 function3 = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).intValue();
                contentScopeImpl.ElementWithValues(elementKey, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ContentScopeImpl contentScopeImpl2 = this.f$0;
                ElementKey elementKey2 = this.f$1;
                Modifier modifier2 = this.f$2;
                Function3 function32 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                contentScopeImpl2.Element(elementKey2, modifier2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
