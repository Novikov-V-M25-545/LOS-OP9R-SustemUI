package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AccessibilityTilesInteractor {
    public final AccessibilityQsShortcutsRepositoryImpl a11yQsShortcutsRepository;
    public final CoroutineDispatcher backgroundDispatcher;
    public final AtomicBoolean initialized = new AtomicBoolean(false);
    public final CoroutineScope scope;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Data {
        public List currentTileSpecs;
        public Context userContext;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return Intrinsics.areEqual(this.currentTileSpecs, data.currentTileSpecs) && Intrinsics.areEqual(this.userContext, data.userContext);
        }

        public final int hashCode() {
            return this.userContext.hashCode() + (this.currentTileSpecs.hashCode() * 31);
        }

        public final String toString() {
            return "Data(currentTileSpecs=" + this.currentTileSpecs + ", userContext=" + this.userContext + ")";
        }
    }

    public AccessibilityTilesInteractor(AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.a11yQsShortcutsRepository = accessibilityQsShortcutsRepositoryImpl;
        this.backgroundDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
    }

    public final void init(CurrentTilesInteractor currentTilesInteractor) {
        if (this.initialized.compareAndSet(false, true)) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, this.backgroundDispatcher, null, new AccessibilityTilesInteractor$startObservingTiles$1(currentTilesInteractor, this, null), 5);
        }
    }
}
