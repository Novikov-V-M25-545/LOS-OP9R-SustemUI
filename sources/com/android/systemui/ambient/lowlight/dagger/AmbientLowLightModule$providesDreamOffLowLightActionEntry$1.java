package com.android.systemui.ambient.lowlight.dagger;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmbientLowLightModule$providesDreamOffLowLightActionEntry$1 implements Provider {
    public /* synthetic */ DaggerReferenceGlobalRootComponent.AmbientSuppressionComponentFactory $factory;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AmbientLowLightModule$providesDreamOffLowLightActionEntry$1(int i) {
        this.$r8$classId = i;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return ((DaggerReferenceGlobalRootComponent.AmbientSuppressionComponentImpl) this.$factory.create(1)).getLowLightAction();
            default:
                return ((DaggerReferenceGlobalRootComponent.AmbientSuppressionComponentImpl) this.$factory.create(3)).getLowLightAction();
        }
    }
}
