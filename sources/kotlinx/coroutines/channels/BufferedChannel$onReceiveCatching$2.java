package kotlinx.coroutines.channels;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class BufferedChannel$onReceiveCatching$2 extends FunctionReferenceImpl implements Function3 {
    public static final BufferedChannel$onReceiveCatching$2 INSTANCE = new BufferedChannel$onReceiveCatching$2();

    public BufferedChannel$onReceiveCatching$2() {
        super(3, BufferedChannel.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BufferedChannel bufferedChannel = (BufferedChannel) obj;
        bufferedChannel.getClass();
        Object obj4 = obj3;
        if (obj3 == BufferedChannelKt.CHANNEL_CLOSED) {
            Throwable closeCause = bufferedChannel.getCloseCause();
            ChannelResult.Closed closed = new ChannelResult.Closed();
            closed.cause = closeCause;
            VarHandle.storeStoreFence();
            obj4 = closed;
        }
        return ChannelResult.m2677boximpl(obj4);
    }
}
