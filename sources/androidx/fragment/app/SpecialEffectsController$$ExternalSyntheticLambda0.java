package androidx.fragment.app;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SpecialEffectsController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultSpecialEffectsController f$0;
    public /* synthetic */ SpecialEffectsController$FragmentStateManagerOperation f$1;

    public /* synthetic */ SpecialEffectsController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DefaultSpecialEffectsController defaultSpecialEffectsController = this.f$0;
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.f$1;
                if (defaultSpecialEffectsController.pendingOperations.contains(specialEffectsController$FragmentStateManagerOperation)) {
                    specialEffectsController$FragmentStateManagerOperation.finalState.applyState(specialEffectsController$FragmentStateManagerOperation.fragment.mView, defaultSpecialEffectsController.container);
                }
                break;
            default:
                DefaultSpecialEffectsController defaultSpecialEffectsController2 = this.f$0;
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = this.f$1;
                defaultSpecialEffectsController2.pendingOperations.remove(specialEffectsController$FragmentStateManagerOperation2);
                defaultSpecialEffectsController2.runningOperations.remove(specialEffectsController$FragmentStateManagerOperation2);
                break;
        }
    }
}
