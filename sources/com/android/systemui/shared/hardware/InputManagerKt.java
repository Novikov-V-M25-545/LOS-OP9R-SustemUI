package com.android.systemui.shared.hardware;

import android.hardware.input.InputManager;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class InputManagerKt {
    public static final FilteringSequence getInputDeviceSequence(InputManager inputManager) {
        Sequence sequenceAsSequence = ArraysKt.asSequence(inputManager.getInputDeviceIds());
        InputManagerKt$$ExternalSyntheticLambda0 inputManagerKt$$ExternalSyntheticLambda0 = new InputManagerKt$$ExternalSyntheticLambda0();
        inputManagerKt$$ExternalSyntheticLambda0.f$0 = inputManager;
        VarHandle.storeStoreFence();
        return SequencesKt.mapNotNull(sequenceAsSequence, inputManagerKt$$ExternalSyntheticLambda0);
    }
}
