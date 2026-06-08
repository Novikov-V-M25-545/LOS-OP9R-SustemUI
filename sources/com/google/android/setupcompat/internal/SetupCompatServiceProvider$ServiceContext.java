package com.google.android.setupcompat.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SetupCompatServiceProvider$ServiceContext {
    public SetupCompatServiceProvider$ServiceContext(SetupCompatServiceProvider$State setupCompatServiceProvider$State) {
        if (setupCompatServiceProvider$State == SetupCompatServiceProvider$State.CONNECTED) {
            throw new NullPointerException("CompatService cannot be null when state is connected");
        }
    }
}
