package com.android.systemui.cursorposition.data.repository;

import com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingleDisplayCursorPositionRepositoryFactory implements PerDisplayInstanceProviderWithTeardown {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass188 factory;

    public SingleDisplayCursorPositionRepositoryFactory(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass188 anonymousClass188) {
        this.factory = anonymousClass188;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public final Object createInstance(int i) {
        return this.factory.create(i, SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1.INSTANCE$1, SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1.INSTANCE);
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown
    public final void destroyInstance(Object obj) {
        ProducerScope producerScope = ((SingleDisplayCursorPositionRepositoryImpl) obj).scope;
        if (producerScope != null) {
            ((ProducerCoroutine) producerScope).close(null);
        }
    }
}
