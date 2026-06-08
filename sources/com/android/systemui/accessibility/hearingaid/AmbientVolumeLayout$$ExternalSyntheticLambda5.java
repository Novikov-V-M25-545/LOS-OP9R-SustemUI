package com.android.systemui.accessibility.hearingaid;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda5 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Integer num = (Integer) obj;
        switch (this.$r8$classId) {
            case 0:
                int i = AmbientVolumeLayout.$r8$clinit;
                if (num.intValue() != 2) {
                }
                break;
            default:
                int i2 = AmbientVolumeLayout.$r8$clinit;
                if (num.intValue() == 1) {
                }
                break;
        }
        return true;
    }
}
