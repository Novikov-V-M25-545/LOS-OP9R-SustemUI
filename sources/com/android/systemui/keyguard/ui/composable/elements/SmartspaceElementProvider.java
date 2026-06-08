package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.compose.animation.scene.Key;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SmartspaceElementProvider implements LockscreenElementProvider {
    public Context context;
    public Lazy elements$delegate;
    public KeyguardSmartspaceViewModel keyguardSmartspaceViewModel;
    public KeyguardUnlockAnimationController keyguardUnlockAnimationController;
    public LockscreenSmartspaceController smartspaceController;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CardsElement implements MovableLockscreenElement {
        public Context context;
        public MovableElementKey key;
        public /* synthetic */ SmartspaceElementProvider this$0;

        /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r22, androidx.compose.runtime.Composer r23, int r24) {
            /*
                Method dump skipped, instruction units count: 258
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.CardsElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final MovableElementKey getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DWAColumnElement implements MovableLockscreenElement {
        public Context context;
        public MovableElementKey key;
        public /* synthetic */ SmartspaceElementProvider this$0;

        /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r10, androidx.compose.runtime.Composer r11, int r12) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWAColumnElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final MovableElementKey getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DWARowElement implements MovableLockscreenElement {
        public final Context context;
        public final boolean isLargeClock;
        public final MovableElementKey key;

        public DWARowElement(MovableElementKey movableElementKey, boolean z) {
            this.key = movableElementKey;
            this.isLargeClock = z;
            this.context = SmartspaceElementProvider.this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r9, androidx.compose.runtime.Composer r10, int r11) {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWARowElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final MovableElementKey getKey() {
            return this.key;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
