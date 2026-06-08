package com.android.systemui.media.controls.ui.animation;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSchemeTransition$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ ColorSchemeTransition f$1;

    public /* synthetic */ ColorSchemeTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = this.f$0;
                ColorSchemeTransition colorSchemeTransition = this.f$1;
                Integer numValueOf = Integer.valueOf(colorSchemeTransition.backgroundDefault);
                ColorSchemeTransition$backgroundColor$2$1 colorSchemeTransition$backgroundColor$2$1 = ColorSchemeTransition$backgroundColor$2$1.INSTANCE;
                ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda4 = new ColorSchemeTransition$$ExternalSyntheticLambda4(3);
                colorSchemeTransition$$ExternalSyntheticLambda4.f$0 = colorSchemeTransition;
                VarHandle.storeStoreFence();
                return (AnimatingColorTransition) function3.invoke(numValueOf, colorSchemeTransition$backgroundColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda4);
            case 1:
                Function3 function32 = this.f$0;
                ColorSchemeTransition colorSchemeTransition2 = this.f$1;
                Integer numValueOf2 = Integer.valueOf(colorSchemeTransition2.primaryDefault);
                ColorSchemeTransition$primaryColor$2$1 colorSchemeTransition$primaryColor$2$1 = ColorSchemeTransition$primaryColor$2$1.INSTANCE;
                ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda42 = new ColorSchemeTransition$$ExternalSyntheticLambda4(0);
                colorSchemeTransition$$ExternalSyntheticLambda42.f$0 = colorSchemeTransition2;
                VarHandle.storeStoreFence();
                return (AnimatingColorTransition) function32.invoke(numValueOf2, colorSchemeTransition$primaryColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda42);
            case 2:
                Function3 function33 = this.f$0;
                ColorSchemeTransition colorSchemeTransition3 = this.f$1;
                Integer numValueOf3 = Integer.valueOf(colorSchemeTransition3.onPrimaryDefault);
                ColorSchemeTransition$onPrimaryColor$2$1 colorSchemeTransition$onPrimaryColor$2$1 = ColorSchemeTransition$onPrimaryColor$2$1.INSTANCE;
                ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda43 = new ColorSchemeTransition$$ExternalSyntheticLambda4(1);
                colorSchemeTransition$$ExternalSyntheticLambda43.f$0 = colorSchemeTransition3;
                VarHandle.storeStoreFence();
                return (AnimatingColorTransition) function33.invoke(numValueOf3, colorSchemeTransition$onPrimaryColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda43);
            default:
                Function3 function34 = this.f$0;
                ColorSchemeTransition colorSchemeTransition4 = this.f$1;
                Integer numValueOf4 = Integer.valueOf(colorSchemeTransition4.outlineDefault);
                ColorSchemeTransition$outlineColor$2$1 colorSchemeTransition$outlineColor$2$1 = ColorSchemeTransition$outlineColor$2$1.INSTANCE;
                ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda44 = new ColorSchemeTransition$$ExternalSyntheticLambda4(2);
                colorSchemeTransition$$ExternalSyntheticLambda44.f$0 = colorSchemeTransition4;
                VarHandle.storeStoreFence();
                return (AnimatingColorTransition) function34.invoke(numValueOf4, colorSchemeTransition$outlineColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda44);
        }
    }
}
