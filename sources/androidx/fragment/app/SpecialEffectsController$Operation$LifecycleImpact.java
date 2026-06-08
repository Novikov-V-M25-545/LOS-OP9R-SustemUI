package androidx.fragment.app;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpecialEffectsController$Operation$LifecycleImpact {
    public static final /* synthetic */ SpecialEffectsController$Operation$LifecycleImpact[] $VALUES;
    public static final SpecialEffectsController$Operation$LifecycleImpact ADDING;
    public static final SpecialEffectsController$Operation$LifecycleImpact NONE;
    public static final SpecialEffectsController$Operation$LifecycleImpact REMOVING;

    static {
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = new SpecialEffectsController$Operation$LifecycleImpact("NONE", 0);
        NONE = specialEffectsController$Operation$LifecycleImpact;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact2 = new SpecialEffectsController$Operation$LifecycleImpact("ADDING", 1);
        ADDING = specialEffectsController$Operation$LifecycleImpact2;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact3 = new SpecialEffectsController$Operation$LifecycleImpact("REMOVING", 2);
        REMOVING = specialEffectsController$Operation$LifecycleImpact3;
        SpecialEffectsController$Operation$LifecycleImpact[] specialEffectsController$Operation$LifecycleImpactArr = {specialEffectsController$Operation$LifecycleImpact, specialEffectsController$Operation$LifecycleImpact2, specialEffectsController$Operation$LifecycleImpact3};
        $VALUES = specialEffectsController$Operation$LifecycleImpactArr;
        EnumEntriesKt.enumEntries(specialEffectsController$Operation$LifecycleImpactArr);
    }

    public static SpecialEffectsController$Operation$LifecycleImpact valueOf(String str) {
        return (SpecialEffectsController$Operation$LifecycleImpact) Enum.valueOf(SpecialEffectsController$Operation$LifecycleImpact.class, str);
    }

    public static SpecialEffectsController$Operation$LifecycleImpact[] values() {
        return (SpecialEffectsController$Operation$LifecycleImpact[]) $VALUES.clone();
    }
}
