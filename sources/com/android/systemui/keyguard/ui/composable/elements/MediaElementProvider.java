package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MediaElementProvider implements LockscreenElementProvider {
    public Context context;
    public Lazy elements$delegate;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass99 mediaViewModelFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaCarouselElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ MediaElementProvider this$0;

        /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r12, androidx.compose.runtime.Composer r13, int r14) {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.MediaCarouselElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final ElementKey getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
