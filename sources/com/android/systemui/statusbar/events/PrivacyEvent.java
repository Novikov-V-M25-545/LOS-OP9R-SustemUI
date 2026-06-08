package com.android.systemui.statusbar.events;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.privacy.OngoingPrivacyChip;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyEvent implements StatusEvent {
    public String contentDescription;
    public boolean forceVisible;
    public OngoingPrivacyChip privacyChip;
    public List privacyItems;
    public boolean showAnimation;
    public PrivacyEvent$$ExternalSyntheticLambda0 viewCreator;

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final boolean getForceVisible() {
        return this.forceVisible;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final int getPriority() {
        return 100;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final boolean getShouldAnnounceAccessibilityEvent() {
        return false;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final boolean getShowAnimation() {
        return this.showAnimation;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final Function1 getViewCreator() {
        return this.viewCreator;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final void setForceVisible() {
        this.forceVisible = false;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final boolean shouldUpdateFromEvent(StatusEvent statusEvent) {
        if (!(statusEvent instanceof PrivacyEvent)) {
            return false;
        }
        PrivacyEvent privacyEvent = (PrivacyEvent) statusEvent;
        if (Intrinsics.areEqual(privacyEvent.privacyItems, this.privacyItems) && Intrinsics.areEqual(privacyEvent.contentDescription, this.contentDescription)) {
            return privacyEvent.forceVisible && !this.forceVisible;
        }
        return true;
    }

    public final String toString() {
        boolean z = this.forceVisible;
        List list = this.privacyItems;
        boolean z2 = this.showAnimation;
        StringBuilder sb = new StringBuilder("PrivacyEvent(forceVisible=");
        sb.append(z);
        sb.append(", privacyItems=");
        sb.append(list);
        sb.append(", showAnimation=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public final void updateFromEvent(StatusEvent statusEvent) {
        if (statusEvent instanceof PrivacyEvent) {
            PrivacyEvent privacyEvent = (PrivacyEvent) statusEvent;
            this.privacyItems = privacyEvent.privacyItems;
            this.contentDescription = privacyEvent.contentDescription;
            OngoingPrivacyChip ongoingPrivacyChip = this.privacyChip;
            if (ongoingPrivacyChip != null) {
                ongoingPrivacyChip.setContentDescription(privacyEvent.contentDescription);
            }
            OngoingPrivacyChip ongoingPrivacyChip2 = this.privacyChip;
            if (ongoingPrivacyChip2 != null) {
                ongoingPrivacyChip2.setPrivacyList(privacyEvent.privacyItems);
            }
            if (privacyEvent.forceVisible) {
                this.forceVisible = true;
            }
        }
    }
}
