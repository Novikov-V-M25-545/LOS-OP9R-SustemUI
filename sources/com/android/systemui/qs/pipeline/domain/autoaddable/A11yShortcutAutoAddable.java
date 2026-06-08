package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.ComponentName;
import com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class A11yShortcutAutoAddable implements AutoAddable {
    public AccessibilityQsShortcutsRepositoryImpl a11yQsShortcutsRepository;
    public AutoAddTracking.Always autoAddTracking;
    public CoroutineDispatcher bgDispatcher;
    public ComponentName componentName;
    public String description;
    public TileSpec spec;

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final Flow autoAddSignal(int i) {
        ReadonlySharedFlow readonlySharedFlow;
        AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl = this.a11yQsShortcutsRepository;
        synchronized (accessibilityQsShortcutsRepositoryImpl.userA11yQsShortcutsRepositories) {
            try {
                if (!accessibilityQsShortcutsRepositoryImpl.userA11yQsShortcutsRepositories.contains(i)) {
                    accessibilityQsShortcutsRepositoryImpl.userA11yQsShortcutsRepositories.put(i, accessibilityQsShortcutsRepositoryImpl.userA11yQsShortcutsRepositoryFactory.create(i));
                }
                readonlySharedFlow = ((UserA11yQsShortcutsRepository) accessibilityQsShortcutsRepositoryImpl.userA11yQsShortcutsRepositories.get(i)).targets;
            } catch (Throwable th) {
                throw th;
            }
        }
        A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1 a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1 = new A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1(0);
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1));
        A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1 a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12 = new A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1(1);
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12, this.bgDispatcher);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A11yShortcutAutoAddable)) {
            return false;
        }
        A11yShortcutAutoAddable a11yShortcutAutoAddable = (A11yShortcutAutoAddable) obj;
        return Intrinsics.areEqual(this.spec, a11yShortcutAutoAddable.spec) && Intrinsics.areEqual(this.componentName, a11yShortcutAutoAddable.componentName);
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final AutoAddTracking getAutoAddTracking() {
        return this.autoAddTracking;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final String getDescription() {
        return this.description;
    }

    public final int hashCode() {
        return Objects.hash(this.spec, this.componentName);
    }

    public final String toString() {
        return this.description;
    }
}
