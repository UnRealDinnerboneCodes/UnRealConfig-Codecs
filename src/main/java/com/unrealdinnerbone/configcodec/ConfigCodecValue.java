package com.unrealdinnerbone.configcodec;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.unrealdinnerbone.config.api.Provider;
import com.unrealdinnerbone.config.api.exception.ConfigParseException;
import com.unrealdinnerbone.config.config.ConfigValue;
import org.jetbrains.annotations.NotNull;

public class ConfigCodecValue<T> extends ConfigValue<T> {

    private final Codec<T> codec;

    public ConfigCodecValue(Provider provider, String id, @NotNull Codec<T> codec, T value, String comment) {
        super(provider, id, value, comment);
        this.codec = codec;
    }

    public ConfigCodecValue(Provider provider, String id, @NotNull Codec<T> codec, T value) {
        this(provider, id, codec, value, null);
    }

    @Override
    protected JsonElement deserialize(Gson gson, T value) throws ConfigParseException {
        DataResult<JsonElement> jsonElementDataResult = codec.encodeStart(JsonOps.INSTANCE, value);
        return jsonElementDataResult.getOrThrow(ConfigParseException::new);
    }

    @Override
    protected T serialize(Gson gson, JsonElement jsonElement) throws ConfigParseException {
        DataResult<T> parse = codec.parse(JsonOps.INSTANCE, jsonElement);
        return parse.getOrThrow(ConfigParseException::new);
    }

    public Codec<T> getCodec() {
        return codec;
    }
}
