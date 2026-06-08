package com.android.systemui.mediaprojection.appselector;

import android.R;
import android.content.Context;
import android.os.UserHandle;
import com.android.internal.app.AbstractMultiProfilePagerAdapter;
import com.android.internal.app.ResolverListAdapter;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionBlockerEmptyStateProvider implements AbstractMultiProfilePagerAdapter.EmptyStateProvider {
    public Context context;
    public UserHandle hostAppHandle;
    public UserHandle personalProfileHandle;
    public ScreenCaptureDevicePolicyResolver policyResolver;

    public final AbstractMultiProfilePagerAdapter.EmptyState getEmptyState(ResolverListAdapter resolverListAdapter) {
        boolean zIsScreenCaptureAllowed = this.policyResolver.isScreenCaptureAllowed(resolverListAdapter.getUserHandle(), this.hostAppHandle);
        int i = Intrinsics.areEqual(this.hostAppHandle, this.personalProfileHandle) ? R.string.roamingText11 : R.string.roamingText12;
        if (zIsScreenCaptureAllowed) {
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$subtitle = i;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.appselector.MediaProjectionBlockerEmptyStateProvider$getEmptyState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements AbstractMultiProfilePagerAdapter.EmptyState {
        public /* synthetic */ int $subtitle;
        public /* synthetic */ MediaProjectionBlockerEmptyStateProvider this$0;

        public final String getSubtitle() {
            return this.this$0.context.getResources().getString(this.$subtitle);
        }

        public final String getTitle() {
            return this.this$0.context.getResources().getString(com.android.wm.shell.R.string.screen_capturing_disabled_by_policy_dialog_title);
        }

        public final boolean shouldSkipDataRebuild() {
            return true;
        }

        public final void onEmptyStateShown() {
        }
    }
}
