package com.fluxuspdv.app.data.remote;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Cliente HTTP para comunicação com a API REST do Supabase.
 * Usa OkHttp para todas as chamadas (Auth, PostgREST, Edge Functions, Storage).
 */
public class SupabaseClient {

    private static final String TAG = "SupabaseClient";

    // ====== CONFIGURAÇÃO ======
    // Atualize estes valores com os dados do seu projeto Supabase.
    public static final String SUPABASE_URL = "https://dldlwzczukfxcujekztq.supabase.co";
    public static final String SUPABASE_ANON_KEY = "sb_publishable_KiV-D0N11wJWJ8cyIqw2Ww_X1GkK-6G";
    // ==========================

    private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static final Gson gson = new Gson();

    private static OkHttpClient client;

    private static OkHttpClient getClient() {
        if (client == null) {
            client = new OkHttpClient.Builder()
                    .connectTimeout(15, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .build();
        }
        return client;
    }

    // ==================== AUTH ====================

    /**
     * Cadastrar nova conta (signup).
     * Retorna JsonObject com access_token, refresh_token e user.
     */
    public static JsonObject signUp(String email, String password) throws IOException {
        JsonObject body = new JsonObject();
        body.addProperty("email", email);
        body.addProperty("password", password);

        Request request = new Request.Builder()
                .url(SUPABASE_URL + "/auth/v1/signup")
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(gson.toJson(body), JSON))
                .build();

        try (Response response = getClient().newCall(request).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "";
            if (!response.isSuccessful()) {
                Log.e(TAG, "signUp failed: " + response.code() + " - " + responseBody);
                throw new IOException("Erro ao cadastrar: " + extractMessage(responseBody));
            }
            return JsonParser.parseString(responseBody).getAsJsonObject();
        }
    }

    /**
     * Login com email e senha.
     * Retorna JsonObject com access_token, refresh_token e user.
     */
    public static JsonObject signIn(String email, String password) throws IOException {
        JsonObject body = new JsonObject();
        body.addProperty("email", email);
        body.addProperty("password", password);

        Request request = new Request.Builder()
                .url(SUPABASE_URL + "/auth/v1/token?grant_type=password")
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(gson.toJson(body), JSON))
                .build();

        try (Response response = getClient().newCall(request).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "";
            if (!response.isSuccessful()) {
                Log.e(TAG, "signIn failed: " + response.code() + " - " + responseBody);
                throw new IOException("Login ou senha incorretos.");
            }
            return JsonParser.parseString(responseBody).getAsJsonObject();
        }
    }

    /**
     * Refresh do token de acesso usando o refresh_token.
     */
    public static JsonObject refreshToken(String refreshToken) throws IOException {
        JsonObject body = new JsonObject();
        body.addProperty("refresh_token", refreshToken);

        Request request = new Request.Builder()
                .url(SUPABASE_URL + "/auth/v1/token?grant_type=refresh_token")
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(gson.toJson(body), JSON))
                .build();

        try (Response response = getClient().newCall(request).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "";
            if (!response.isSuccessful()) {
                throw new IOException("Falha ao renovar sessão.");
            }
            return JsonParser.parseString(responseBody).getAsJsonObject();
        }
    }

    // ==================== DATA (PostgREST) ====================

    /**
     * SELECT de uma tabela. Retorna JsonArray de registros.
     * Exemplo: select("pdv_products", "owner_email=eq.user@mail.com&is_active=eq.true", token)
     */
    public static JsonArray select(String table, String queryParams, String accessToken) throws IOException {
        String url = SUPABASE_URL + "/rest/v1/" + table;
        if (queryParams != null && !queryParams.isEmpty()) {
            url += "?" + queryParams;
        }

        Request request = new Request.Builder()
                .url(url)
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Authorization", "Bearer " + accessToken)
                .addHeader("Accept", "application/json")
                .get()
                .build();

        try (Response response = getClient().newCall(request).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "[]";
            if (!response.isSuccessful()) {
                Log.e(TAG, "select " + table + " failed: " + response.code());
                throw new IOException("Erro ao buscar " + table);
            }
            return JsonParser.parseString(responseBody).getAsJsonArray();
        }
    }

    /**
     * INSERT/UPSERT em uma tabela.
     */
    public static JsonElement upsert(String table, JsonElement data, String accessToken) throws IOException {
        Request request = new Request.Builder()
                .url(SUPABASE_URL + "/rest/v1/" + table)
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Authorization", "Bearer " + accessToken)
                .addHeader("Content-Type", "application/json")
                .addHeader("Prefer", "resolution=merge-duplicates,return=representation")
                .post(RequestBody.create(gson.toJson(data), JSON))
                .build();

        try (Response response = getClient().newCall(request).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "";
            if (!response.isSuccessful()) {
                Log.e(TAG, "upsert " + table + " failed: " + response.code() + " - " + responseBody);
                throw new IOException("Erro ao gravar em " + table);
            }
            return JsonParser.parseString(responseBody);
        }
    }

    /**
     * UPDATE em uma tabela com filtro.
     */
    public static void update(String table, String queryParams, JsonObject data, String accessToken) throws IOException {
        String url = SUPABASE_URL + "/rest/v1/" + table + "?" + queryParams;

        Request request = new Request.Builder()
                .url(url)
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Authorization", "Bearer " + accessToken)
                .addHeader("Content-Type", "application/json")
                .patch(RequestBody.create(gson.toJson(data), JSON))
                .build();

        try (Response response = getClient().newCall(request).execute()) {
            if (!response.isSuccessful()) {
                String responseBody = response.body() != null ? response.body().string() : "";
                Log.e(TAG, "update " + table + " failed: " + response.code() + " - " + responseBody);
                throw new IOException("Erro ao atualizar " + table);
            }
        }
    }

    // ==================== RPC ====================

    /**
     * Chamar uma função RPC (Remote Procedure Call).
     */
    public static JsonElement rpc(String functionName, JsonObject params, String accessToken) throws IOException {
        String url = SUPABASE_URL + "/rest/v1/rpc/" + functionName;

        Request.Builder builder = new Request.Builder()
                .url(url)
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(gson.toJson(params), JSON));

        if (accessToken != null) {
            builder.addHeader("Authorization", "Bearer " + accessToken);
        }

        try (Response response = getClient().newCall(builder.build()).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "";
            if (!response.isSuccessful()) {
                throw new IOException("Erro em RPC " + functionName + ": " + extractMessage(responseBody));
            }
            return JsonParser.parseString(responseBody);
        }
    }

    // ==================== EDGE FUNCTIONS ====================

    /**
     * Chamar uma Edge Function.
     */
    public static JsonObject callFunction(String functionName, JsonObject body, String accessToken) throws IOException {
        String url = SUPABASE_URL + "/functions/v1/" + functionName;

        Request.Builder builder = new Request.Builder()
                .url(url)
                .addHeader("apikey", SUPABASE_ANON_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(gson.toJson(body), JSON));

        if (accessToken != null) {
            builder.addHeader("Authorization", "Bearer " + accessToken);
        }

        try (Response response = getClient().newCall(builder.build()).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "{}";
            return JsonParser.parseString(responseBody).getAsJsonObject();
        }
    }

    // ==================== UTILS ====================

    private static String extractMessage(String responseBody) {
        try {
            JsonObject obj = JsonParser.parseString(responseBody).getAsJsonObject();
            if (obj.has("message")) return obj.get("message").getAsString();
            if (obj.has("msg")) return obj.get("msg").getAsString();
            if (obj.has("error_description")) return obj.get("error_description").getAsString();
        } catch (Exception ignored) {}
        return "Erro desconhecido.";
    }
}
