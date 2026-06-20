package io.fastbi.sdk.exception;

/**
 * Thrown when the FastBI API returns a non-2xx HTTP response.
 */
public class FastBiApiException extends RuntimeException {

    private final int statusCode;
    private final String responseBody;

    public FastBiApiException(int statusCode, String responseBody) {
        super("FastBI API error [HTTP " + statusCode + "]: " + responseBody);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getResponseBody() {
        return responseBody;
    }
}
