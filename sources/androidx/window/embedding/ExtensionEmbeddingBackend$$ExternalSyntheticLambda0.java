package androidx.window.embedding;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.window.core.BuildConfig;
import androidx.window.core.VerificationMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExtensionEmbeddingBackend$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ExtensionEmbeddingBackend f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PackageManager.Property property;
        ExtensionEmbeddingBackend extensionEmbeddingBackend = this.f$0;
        if (extensionEmbeddingBackend.embeddingExtension != null) {
            Context context = extensionEmbeddingBackend.applicationContext;
            SplitController$SplitSupportStatus splitController$SplitSupportStatus = SplitController$SplitSupportStatus.SPLIT_ERROR_PROPERTY_NOT_DECLARED;
            try {
                property = context.getPackageManager().getProperty("android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", context.getPackageName());
                property.getClass();
            } catch (PackageManager.NameNotFoundException unused) {
                if (BuildConfig.verificationMode == VerificationMode.LOG) {
                    Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must be set and enabled in AndroidManifest.xml to use splits APIs.");
                }
            } catch (Exception e) {
                if (BuildConfig.verificationMode == VerificationMode.LOG) {
                    Log.e("EmbeddingBackend", "PackageManager.getProperty is not supported", e);
                }
            }
            if (!property.isBoolean()) {
                if (BuildConfig.verificationMode == VerificationMode.LOG) {
                    Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must have a boolean value");
                    return splitController$SplitSupportStatus;
                }
                return splitController$SplitSupportStatus;
            }
            if (property.getBoolean()) {
                return SplitController$SplitSupportStatus.SPLIT_AVAILABLE;
            }
        }
        return SplitController$SplitSupportStatus.SPLIT_UNAVAILABLE;
    }
}
