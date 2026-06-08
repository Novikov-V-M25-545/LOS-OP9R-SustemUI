package com.android.systemui.shade;

import com.android.systemui.common.buffer.RingBuffer;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NPVCDownEventState {
    public static final List TABLE_HEADERS = Arrays.asList("Timestamp", "X", "Y", "QSTouchAboveFalsingThreshold", "Dozing", "Collapsed", "CanCollapseOnQQS", "ListenForHeadsUp", "AllowExpandForSmallExpansion", "TouchSlopExceededBeforeDown", "LastEventSynthesized");
    public boolean allowExpandForSmallExpansion;
    public Lazy asStringList$delegate;
    public boolean canCollapseOnQQS;
    public boolean collapsed;
    public boolean dozing;
    public boolean lastEventSynthesized;
    public boolean listenForHeadsUp;
    public boolean qsTouchAboveFalsingThreshold;
    public long timeStamp;
    public boolean touchSlopExceededBeforeDown;
    public float x;
    public float y;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Buffer {
        public RingBuffer buffer;
    }
}
