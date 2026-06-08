package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.android.app.viewcapture.data.ViewNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DocumentDataParser implements ValueParser {
    public static final DocumentDataParser INSTANCE = new DocumentDataParser();
    public static final JsonReader.Options NAMES = JsonReader.Options.of("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object parse(JsonReader jsonReader, float f) {
        DocumentData.Justification justification;
        PointF pointF;
        jsonReader.beginObject();
        String strNextString = null;
        DocumentData.Justification justification2 = DocumentData.Justification.CENTER;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        DocumentData.Justification justification3 = justification2;
        int iNextInt = 0;
        int iJsonToColor = 0;
        int iJsonToColor2 = 0;
        boolean zNextBoolean = true;
        String strNextString2 = null;
        PointF pointF2 = null;
        PointF pointF3 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(NAMES)) {
                case 0:
                    strNextString = jsonReader.nextString();
                    break;
                case 1:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 2:
                    justification = justification2;
                    pointF = pointF2;
                    fNextDouble = (float) jsonReader.nextDouble();
                    justification2 = justification;
                    pointF2 = pointF;
                    break;
                case 3:
                    justification = justification2;
                    pointF = pointF2;
                    int iNextInt2 = jsonReader.nextInt();
                    if (iNextInt2 <= 2 && iNextInt2 >= 0) {
                        justification3 = DocumentData.Justification.values()[iNextInt2];
                        justification2 = justification;
                        pointF2 = pointF;
                    } else {
                        justification2 = justification;
                        justification3 = justification2;
                        pointF2 = pointF;
                    }
                    break;
                case 4:
                    iNextInt = jsonReader.nextInt();
                    break;
                case 5:
                    justification = justification2;
                    pointF = pointF2;
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    justification2 = justification;
                    pointF2 = pointF;
                    break;
                case 6:
                    justification = justification2;
                    pointF = pointF2;
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    justification2 = justification;
                    pointF2 = pointF;
                    break;
                case 7:
                    iJsonToColor = JsonUtils.jsonToColor(jsonReader);
                    break;
                case 8:
                    iJsonToColor2 = JsonUtils.jsonToColor(jsonReader);
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    justification = justification2;
                    pointF = pointF2;
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    justification2 = justification;
                    pointF2 = pointF;
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    jsonReader.beginArray();
                    pointF2 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    justification2 = justification2;
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    jsonReader.beginArray();
                    justification = justification2;
                    pointF = pointF2;
                    pointF3 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    justification2 = justification;
                    pointF2 = pointF;
                    break;
                default:
                    jsonReader.skipName();
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        DocumentData documentData = new DocumentData();
        documentData.text = strNextString;
        documentData.fontName = strNextString2;
        documentData.size = fNextDouble;
        documentData.justification = justification3;
        documentData.tracking = iNextInt;
        documentData.lineHeight = fNextDouble2;
        documentData.baselineShift = fNextDouble3;
        documentData.color = iJsonToColor;
        documentData.strokeColor = iJsonToColor2;
        documentData.strokeWidth = fNextDouble4;
        documentData.strokeOverFill = zNextBoolean;
        documentData.boxPosition = pointF2;
        documentData.boxSize = pointF3;
        return documentData;
    }
}
