package com.android.systemui.recordissue;

import com.android.systemui.settings.UserContextProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingServiceConnection extends UserAwareConnection {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Provider {
        public final UserContextProvider userContextProvider;

        public Provider(UserContextProvider userContextProvider) {
            this.userContextProvider = userContextProvider;
        }
    }
}
