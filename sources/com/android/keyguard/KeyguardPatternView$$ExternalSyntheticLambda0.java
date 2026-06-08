package com.android.keyguard;

import com.android.internal.widget.LockPatternView;
import com.android.settingslib.animation.AppearAnimationUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPatternView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPatternView f$0;

    public /* synthetic */ KeyguardPatternView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 1;
        KeyguardPatternView keyguardPatternView = this.f$0;
        switch (i) {
            case 0:
                int i3 = KeyguardPatternView.$r8$clinit;
                keyguardPatternView.setAlpha(1.0f);
                AppearAnimationUtils appearAnimationUtils = keyguardPatternView.mAppearAnimationUtils;
                LockPatternView.CellState[][] cellStates = keyguardPatternView.mLockPatternView.getCellStates();
                KeyguardPatternView$$ExternalSyntheticLambda0 keyguardPatternView$$ExternalSyntheticLambda0 = new KeyguardPatternView$$ExternalSyntheticLambda0(i2);
                keyguardPatternView$$ExternalSyntheticLambda0.f$0 = keyguardPatternView;
                VarHandle.storeStoreFence();
                appearAnimationUtils.startAnimation2d(cellStates, keyguardPatternView$$ExternalSyntheticLambda0, keyguardPatternView);
                break;
            default:
                int i4 = KeyguardPatternView.$r8$clinit;
                keyguardPatternView.enableClipping(true);
                keyguardPatternView.mLockPatternView.invalidate();
                break;
        }
    }
}
