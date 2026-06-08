package com.google.android.msdl.domain;

import com.google.android.msdl.data.model.MSDLToken;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EmptyMSDLPlayer implements MSDLPlayer {
    @Override // com.google.android.msdl.domain.MSDLPlayer
    public final List getHistory() {
        return EmptyList.INSTANCE;
    }

    public final String toString() {
        return "Empty MSDL player without a vibrator.";
    }

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public final void playToken(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
    }
}
