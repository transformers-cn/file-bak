package jp.co.gesc.second.api.base;

import java.io.IOException;
import java.lang.reflect.Type;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

public class ByteArrayToBase64TypeAdapter implements JsonSerializer<byte[]>, JsonDeserializer<byte[]> {

    @Override
    public byte[] deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {

        try {
            return new BASE64Decoder().decodeBuffer(json.getAsString());
        } catch (IOException e) {

            throw new JsonParseException(e);
        }
    }

    @Override
    public JsonElement serialize(byte[] src, Type typeOfT, JsonSerializationContext context) {

        return new JsonPrimitive(new BASE64Encoder().encode(src));
    }

}
