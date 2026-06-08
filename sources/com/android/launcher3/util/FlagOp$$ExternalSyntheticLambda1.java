package com.android.launcher3.util;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlagOp$$ExternalSyntheticLambda1 implements FlagOp {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlagOp f$0;
    public /* synthetic */ int f$1;

    @Override // com.android.launcher3.util.FlagOp
    public final int apply() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$1 | this.f$0.apply();
            default:
                FlagOp flagOp = this.f$0;
                int i = this.f$1;
                return (~i) & flagOp.apply();
        }
    }
}
