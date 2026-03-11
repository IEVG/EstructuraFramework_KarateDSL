function retryRequest(fn, maxRetries) {
    var retries = 0;
    var response;

    while (retries < maxRetries) {
        try {
            response = fn();
            if (response.status < 5000) break;
        } catch (e) {}
        retries++;
    }
    return response;
}